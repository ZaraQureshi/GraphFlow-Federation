package com.inventory_service.demo.config;

import graphql.execution.AbortExecutionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class QueryProtectionInstrumentationTest {

  private final QueryProtectionInstrumentation instrumentation = new QueryProtectionInstrumentation();

  @Test
  void allowsExpectedProductQuery() {
    String query = """
        query {
          product(sku: "SKU-A1") {
            sku
            name
            price
            stock
          }
        }
        """;

    assertDoesNotThrow(() -> instrumentation.validate(query));
  }

  @Test
  void rejectsDeeperQuery() {
    String query = """
        query {
          product(sku: "SKU-A1") {
            supplier {
              address {
                city
              }
            }
          }
        }
        """;

    assertThrows(AbortExecutionException.class, () -> instrumentation.validate(query));
  }

  @Test
  void rejectsComplexProductsQuery() {
    String query = """
        query {
          products(skus: ["SKU-A1", "SKU-B2"]) {
            sku
            name
            price
            stock
          }
        }
        """;

    assertThrows(AbortExecutionException.class, () -> instrumentation.validate(query));
  }
}