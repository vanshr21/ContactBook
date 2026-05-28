# ContactBook
Simple Contact Manager to manage contacts.
# Contact Book CLI (Java)

A lightweight, file-based Contact Management System built in Java.  
It supports CRUD operations, search, sorting, and persistent storage using a CSV file.

---

## Overview

This project is a command-line contact manager that allows users to store, retrieve, search, and manage contacts efficiently.  
Data is persisted using a simple CSV-based storage system and loaded into a `TreeSet` for automatic sorting and duplicate handling.

---

## Features

- Add new contacts
- Delete existing contacts
- Search contacts by name or phone number
- Mark contacts as favorites *
- Sorted contact list (by name, then phone)
- Persistent storage using CSV file
- Duplicate prevention using `TreeSet`
- Clean command-line interface

---

## Commands

| Command  | Description                    |
|----------|--------------------------------|
| `!add`   | Add a new contact              |
| `!list`  | Display all contacts           |
| `!find`  | Search contacts                |
| `!del`   | Delete a contact               |
| `!clear` | Remove all contacts            |
| `!help`  | Show available commands        |
| `!exit`  | Exit the application           |

---

## Data Storage Format

Contacts are stored in `contacts.csv` using pipe-separated values:
