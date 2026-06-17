# GraphQL Microservices Demo

A Spring Boot + GraphQL microservices project using Netflix DGS.

## Overview

This repository contains two GraphQL microservices:

- **Order Service** — port `8082`
- **Inventory Service** — port `8081`

It also includes:

- Redis-based rate limiting
- query depth and complexity validation
- Docker support
- Apollo Router federation setup

---

## Services

### Order Service
- Package: `com.order_service.demo`
- Port: `8082`
- Endpoint: `http://localhost:8082/graphql`

### Inventory Service
- Package: `com.inventory_service.demo`
- Port: `8081`
- Endpoint: `http://localhost:8081/graphql`

---

## Features

- GraphQL APIs using Netflix DGS
- in-memory sample data
- GraphQL schema per service
- query protection
- Redis rate limiting
- Dockerized local runtime
- Apollo Router / federation groundwork

---

## Prerequisites

- Java 21
- Maven
- Docker Desktop
- Redis if running locally outside Docker

## Run with Docker

From the repository root:

```
docker compose up --build
```

This starts:
- Redis
- Order Service
- Inventory Service

---

## GraphQL Queries

### Get an order
```graphql
query {
  order(id: "ORD-001") {
    id
    customerId
    status
    total
    createdAt
    items {
      productId
      quantity
      price
    }
  }
}
```

### Get a product
```graphql
query {
  product(sku: "SKU-A1") {
    sku
    name
    description
    price
    stock
    warehouse
  }
}
```

### Get multiple products
```graphql
query {
  products(skus: ["SKU-A1", "SKU-B2"]) {
    sku
    name
    price
    stock
  }
}
```

### Get inventory count
```graphql
query {
  inventory(sku: "SKU-A1")
}
```

---

## Redis Rate Limiting

Requests are rate-limited per client using Redis.

### Client identification
- uses `X-Client-Id` header
- falls back to request IP if header is missing

### Result when limit is exceeded
HTTP `429 Too Many Requests`

---

## Query Validation

The project includes:
- depth limiting
- complexity scoring

This protects the GraphQL endpoints from overly deep or expensive queries.

---

## Tests

Run tests for each service separately.

### Order service tests
```
mvn test
```

### Inventory service tests
```
mvn test
```

---

## Project Structure

### Order service
- `src/main/java/com/order_service/demo`
- `src/main/resources/schema`
- `src/test/java/com/order_service/demo`

### Inventory service
- `src/main/java/com/inventory_service/demo`
- `src/main/resources/schema`
- `src/test/java/com/inventory_service/demo`


---

