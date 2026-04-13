# Courier Delivery Tracking System

A console-based parcel tracking application built using Core Java and Object-Oriented Programming (OOP) concepts.

---

## Developer Information

* **Name:** M Sai Neeraj
* **ERP ID:** RU-25-10760
* **Course:** Object Oriented Programming With Java (RU-100-01-00012)
* **University:** Rungta International Skills University, Bhilai, CG
* **Session:** 2025–26

---

## Features

* Add new parcels using a Parcel ID
* Update parcel delivery status
  *(Dispatched / In Transit / Out for Delivery / Delivered)*
* Track parcel details using Parcel ID
* View all registered parcels
* Delete a parcel record
* Interactive menu-driven command-line interface

---

## Requirements

* Java JDK 8 or above
* Any IDE or text editor (VS Code, Eclipse, IntelliJ IDEA, etc.)

---

## How to Run

### 1. Compile

```bash
javac Courier.java
```

### 2. Run

```bash
java Courier
```

---

## Project Structure

```
Courier.java
│
├── class Parcel
│   ├── String parcelId
│   ├── String status
│   ├── Parcel(...)                → initializes parcel ID with default status "Dispatched"
│   ├── updateStatus(...)         → updates delivery status
│   └── viewStatus()              → displays parcel details
│
└── class Courier (Main)
    ├── ArrayList<Parcel> parcels → in-memory storage
    └── main(...)                 → menu-driven program
```

---

## Menu Options

| Option | Description          |
| ------ | -------------------- |
| 1      | Add a new parcel     |
| 2      | Update parcel status |
| 3      | Track parcel by ID   |
| 4      | View all parcels     |
| 5      | Delete a parcel      |
| 6      | Exit                 |

---

## Sample Output

```
==========================================
   COURIER DELIVERY TRACKING SYSTEM
   Developed in Java by Neeraj
==========================================

---------- MAIN MENU ----------
1. Add New Parcel
2. Update Parcel Status
3. Track Parcel by ID
4. View All Parcels
5. Delete Parcel
6. Exit
Enter your choice:
```

---

## Limitations

* Data is not stored permanently (resets after program exit)
* No user authentication
* Console-based interface only
* Parcel ID uniqueness is not enforced

---

## Future Enhancements

* File handling for persistent storage
* Database integration (JDBC + MySQL)
* GUI using Swing or JavaFX
* Auto-generated Parcel IDs
* Delivery timestamps
* Search/filter by status
* Multi-user login system

---

## References

* Herbert Schildt, *Java: The Complete Reference*, 11th Edition, McGraw-Hill, 2018
* Oracle Java Documentation: https://docs.oracle.com

---

# Java Project
