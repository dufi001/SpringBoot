-- Inventory Management System (IMS)

-- Overview

This project is a simple Inventory Management System(IMS) used to manage company devices such as laptops, desktops, phones, routers, and other equipment.

It helps users to:

- Log in securely
- Add new devices
- View all saved devices
- Assign devices to employees
- Track device status
- Manage inventory in one place

---

-- How the Project Works

-- 1. Login

When the system starts, the user first logs in.

Use these admin credentials:

- Username:24RP01734
- Password:24RP04260

If the login details are correct, the user is redirected to the dashboard.

---

-- 2. Dashboard

The dashboard is the main menu of the system.

From there, the user can access:

- Devices List
- Add Device
- Assign Device

---
-- 3. Add Device
This page allows the user to save a new device into the database.

Example information:

- Device Name
- Device Type
- Serial Number

After saving, the system redirects to the devices list page.

---

-- 4. Devices List

This page shows all devices stored in the database.

Example columns:

- ID
- Name
- Type
- Serial Number
- Status
- Assigned To
- Department

Users can also manage records from this page.

---

-- 5. Assign Device

This page is used when giving a device to an employee.

The user enters:

- Device ID
- Employee Name
- Department

The system updates the device and marks it as assigned.

---

-- Technologies Used

- Java
- Spring Boot
- HTML
- CSS
- MySQL
- Thymeleaf
- MVC Architecture

---

-- Database

The project uses a MySQL database named: ims