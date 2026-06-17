package com.order_service.demo.config;
import graphql.ExecutionInput;
import graphql.execution.AbortExecutionException;
import graphql.execution.instrumentation.SimpleInstrumentation;
import graphql.execution.instrumentation.parameters.InstrumentationExecutionParameters;
import graphql.language.Argument;
import graphql.language.ArrayValue;
import graphql.language.Document;
import graphql.language.Field;
import graphql.language.FragmentDefinition;
import graphql.language.FragmentSpread;
import graphql.language.InlineFragment;
import graphql.language.OperationDefinition;
import graphql.language.Selection;
import graphql.language.SelectionSet;
import graphql.parser.Parser;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class QueryProtectionInstrumentation extends SimpleInstrumentation {
     private static final int MAX_OBJECT_NESTING = 2;
    private static final int MAX_COMPLEXITY = 9;
    private static final Set<String> LIST_FIELDS = Set.of("orders", "items");

   

    public void validate(String query) {
        if (query == null || query.isBlank()) {
            return;
        }

        Document document = new Parser().parseDocument(query);
        Map<String, FragmentDefinition> fragments = document.getDefinitionsOfType(FragmentDefinition.class)
                .stream()
                .collect(Collectors.toMap(FragmentDefinition::getName, Function.identity()));

        for (OperationDefinition operation : document.getDefinitionsOfType(OperationDefinition.class)) {
            int depth = calculateObjectNesting(operation.getSelectionSet(), fragments);
            if (depth > MAX_OBJECT_NESTING) {
                throw new AbortExecutionException("Query too deep. Max object nesting is " + MAX_OBJECT_NESTING);
            }

            int complexity = calculateComplexity(operation.getSelectionSet(), fragments);
            if (complexity > MAX_COMPLEXITY) {
                throw new AbortExecutionException("Query too complex. Max complexity is " + MAX_COMPLEXITY);
            }
        }
    }

    private int calculateObjectNesting(SelectionSet selectionSet, Map<String, FragmentDefinition> fragments) {
        if (selectionSet == null) {
            return 0;
        }

        int max = 0;

        for (Selection selection : selectionSet.getSelections()) {
            if (selection instanceof Field field) {
                if (field.getSelectionSet() != null) {
                    max = Math.max(max, 1 + calculateObjectNesting(field.getSelectionSet(), fragments));
                }
            } else if (selection instanceof InlineFragment inlineFragment) {
                max = Math.max(max, calculateObjectNesting(inlineFragment.getSelectionSet(), fragments));
            } else if (selection instanceof FragmentSpread spread) {
                FragmentDefinition definition = fragments.get(spread.getName());
                if (definition != null) {
                    max = Math.max(max, calculateObjectNesting(definition.getSelectionSet(), fragments));
                }
            }
        }

        return max;
    }

    private int calculateComplexity(SelectionSet selectionSet, Map<String, FragmentDefinition> fragments) {
        if (selectionSet == null) {
            return 0;
        }

        int total = 0;

        for (Selection selection : selectionSet.getSelections()) {
            if (selection instanceof Field field) {
                int childCost = calculateComplexity(field.getSelectionSet(), fragments);

                if (LIST_FIELDS.contains(field.getName())) {
                    int requestedItems = requestedListSize(field);
                    total += 2 + (Math.max(requestedItems, 1) * Math.max(childCost, 1));
                } else {
                    total += 1 + childCost;
                }
            } else if (selection instanceof InlineFragment inlineFragment) {
                total += calculateComplexity(inlineFragment.getSelectionSet(), fragments);
            } else if (selection instanceof FragmentSpread spread) {
                FragmentDefinition definition = fragments.get(spread.getName());
                if (definition != null) {
                    total += calculateComplexity(definition.getSelectionSet(), fragments);
                }
            }
        }

        return total;
    }

    private int requestedListSize(Field field) {
        for (Argument argument : field.getArguments()) {
            if (argument.getValue() instanceof ArrayValue arrayValue) {
                return arrayValue.getValues().size();
            }
        }
        return 2;
    }
}
