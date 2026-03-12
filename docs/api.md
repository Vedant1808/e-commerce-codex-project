# API Reference

## Auth
- `POST /api/auth/register`
- `POST /api/auth/login`
- `POST /api/auth/logout`

## Products
- `GET /api/products?search=&page=0&size=10&sortBy=id`
- `GET /api/products/{id}`
- `POST /api/admin/products`
- `PUT /api/admin/products/{id}`
- `DELETE /api/admin/products/{id}`

## Cart
- `GET /api/cart`
- `POST /api/cart/add`
- `PUT /api/cart/update`
- `DELETE /api/cart/remove?productId={id}`

## Orders
- `POST /api/orders`
- `GET /api/orders/user`
- `GET /api/orders/admin`
- `PUT /api/orders/status`

## Notes
- Include `Authorization: Bearer <JWT>` for protected endpoints.
- Use role `ADMIN` to access `/api/admin/**` and `/api/orders/admin`.
