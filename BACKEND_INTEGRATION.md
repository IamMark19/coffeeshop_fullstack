# Backend Integration Guide (Spring Boot)

This document outlines the expected API endpoints for the Coffee Management System's Spring Boot backend.

## Base URL

All API endpoints are prefixed with `/api`.

## Authentication

- **`POST /api/auth/register`**: Register a new user.
  - **Request Body**: `{ "username": "...", "password": "...", "email": "..." }`
  - **Response**: `{ "token": "...", "user": { ... } }`

- **`POST /api/auth/login`**: Log in a user.
  - **Request Body**: `{ "email": "...", "password": "..." }`
  - **Response**: `{ "token": "...", "user": { ... } }`

## Products

- **`GET /api/products`**: Get a list of all available products.
- **`GET /api/products/{id}`**: Get details for a single product.

## Cart

- **`GET /api/cart`**: Get the current user's cart. (Requires authentication)
- **`POST /api/cart/items`**: Add an item to the cart. (Requires authentication)
  - **Request Body**: `{ "productId": "...", "quantity": 1 }`
- **`DELETE /api/cart/items/{itemId}`**: Remove an item from the cart. (Requires authentication)

## Orders

- **`POST /api/orders`**: Create a new order from the cart. (Requires authentication)
- **`GET /api/orders/me`**: Get the current user's order history. (Requires authentication)
- **`GET /api/orders/{id}`**: Get details for a specific order. (Requires authentication)

## Manager: Orders

- **`GET /api/manager/orders`**: Get a list of all customer orders. (Requires manager role)
- **`PUT /api/manager/orders/{id}`**: Update the status of an order. (Requires manager role)
  - **Request Body**: `{ "status": "PREPARING" | "READY" | "COMPLETED" }`

## Manager: Inventory

- **`GET /api/manager/inventory`**: Get the current inventory status. (Requires manager role)
- **`PUT /api/manager/inventory/{productId}`**: Update the stock level of a product. (Requires manager role)
  - **Request Body**: `{ "stock": 100 }`

## Manager: Promotions

- **`GET /api/promotions`**: Get all active promotions.
- **`POST /api/manager/promotions`**: Create a new promotion. (Requires manager role)
  - **Request Body**: `{ "code": "...", "discount": 0.10, "productId": "..." }`
