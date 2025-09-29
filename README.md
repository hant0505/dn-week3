# Spring Boot REST API with JWT Authentication

## Project Overview
This project implements a simple **REST API** using **Spring Boot**, including **CRUD operations** for `users` and `blogs`, along with **JWT-based authentication and role-based authorization**.  

- Users have roles: `ADMIN` or `USER`.
- `ADMIN` can delete any user.
- `USER` can only view or update their own blogs.

---
### Đăng ký
![alt text](<Screenshot 2025-09-29 121910.png>)
### Đăng nhập + lấy token
![alt text](<Screenshot 2025-09-29 122018.png>)

### Lấy danh sách User + nhập Bearer token 
![alt text](<Screenshot 2025-09-29 124242.png>)

### PUT USER
![alt text](<Screenshot 2025-09-29 173821.png>)

### POST BLOG
![alt text](<Screenshot 2025-09-29 180206.png>)

## Phân quyền ADMIN/USER
Chỉ ADMIN mới có quyền xóa user
còn USER chỉ được xem/cập nhật blog của chính mình.

### ADMIN mới có quyền DELETE

#### USER ko xóa được 
![alt text](<Screenshot 2025-09-29 181307.png>)

### ADMIN thì được
![alt text](image.png)

-- Đã xóa user1

![alt text](<Screenshot 2025-09-29 190258.png>)

### USER chỉ được xem/update blog của chính mình
### vd user1 chỉ post dc blog của mình 
![alt text](<Screenshot 2025-09-29 180206-1.png>)
![alt text](<Screenshot 2025-09-29 181023.png>)