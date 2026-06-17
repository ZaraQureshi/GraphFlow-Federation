package com.order_service.demo.config;

import graphql.execution.AbortExecutionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class QueryProtectionInstrumentationTest {

    private final QueryProtectionInstrumentation instrumentation = new QueryProtectionInstrumentation();

    @Test
    void allowsExpectedOrderQuery() {
        String query = """
            query {
              order(id: "ORD-001") {
                items {
                  productId
                  quantity
                  price
                }
              }
            }
            """;

        assertDoesNotThrow(() -> instrumentation.validate(query));
    }

    @Test
    void rejectsDeeperQuery() {
        String query = """
            query {
              order(id: "ORD-001") {
                items {
                  product {
                    sku
                  }
                }
              }
            }
            """;

        assertThrows(AbortExecutionException.class, () -> instrumentation.validate(query));
    }

    @Test
    void rejectsComplexOrdersQuery() {
        String query = """
            query {
              orders(customerId: "CUST-001") {
                id
                status
                total
                items {
                  productId
                  quantity
                  price
                }
              }
            }
            """;

        assertThrows(AbortExecutionException.class, () -> instrumentation.validate(query));
    }
}