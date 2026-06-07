# TravelFlow ✈️

TravelFlow is a premium, local-first Android travel planning application. This project was developed as a final assignment for the **Mobile Application Development (Android)** course, demonstrating a full implementation of the Android ecosystem using Java and the MVVM architecture.

## 📖 Project Overview
TravelFlow is designed for modern travelers who need a reliable, offline-capable tool to manage their adventures. It allows users to plan trips, track multi-entity logistics (hotels, transport, activities), and monitor their budget in real-time.

### 🎯 Target Audience
Independent travelers, backpackers, and holiday planners who prioritize data privacy and offline access.

---

## 🚀 Key Features
- **User Authentication:** Secure local registration and login system.
- **Trip Management:** Full CRUD operations (Create, Read, Update, Delete) for travel plans.
- **Logistics Tracking:** 
  - Visual **Hotel** cards with internal photo storage.
  - **Transport** and route management.
  - **Itinerary** planning and day-by-day scheduling.
- **Budgeting Engine:** Automated expense tracking and real-time total cost calculation.
- **Smart Dashboard:** Comprehensive travel stats (total trips, upcoming counts, countries visited).
- **Modern UI/UX:** High-contrast design featuring Glassmorphism, Parallax headers, and fluid animations.

---

## 🛠 Technical Stack
- **Language:** Java
- **Database:** Room Persistence Library (SQLite) — **100% Offline (No Retrofit/REST API used per requirements).**
- **Architecture:** MVVM (Model-View-ViewModel) with Repository pattern.
- **UI Framework:** Material Design 3, CoordinatorLayout, ViewBinding.
- **Image Handling:** Internal Private Storage with `FileProvider` integration.
- **System Components:** Broadcast Receiver (Network monitoring) and Content Provider.

---

## 🏗 System Design & Architecture

### Database Schema (7 Tables)
The app utilizes a relational Room database consisting of 7 interconnected entities:
1. **Users:** Handles profile and credentials.
2. **Trips:** The core entity linked to a specific user.
3. **Hotels:** Accommodations linked to a trip (Supports Image Paths).
4. **Transports:** Travel routes (Flight, Bus, Train, Car).
5. **Itineraries:** Individual activities planned per day.
6. **Expenses:** Individual costs categorized for budgeting.
7. **Reviews:** Post-trip ratings and notes.

### MVVM Pattern
- **Model:** Room Entities and DAOs.
- **Repository:** Centralized data access logic with background thread execution.
- **ViewModel:** Managing UI data state using `LiveData`.
- **View:** Activities and Fragments observing data for reactive updates.

---

## 🎨 Design Language
- **Primary Color:** Deep Ocean Blue (`#0F4C81`)
- **Secondary Color:** Sunset Orange (`#FF7A59`)
- **Accent Color:** Emerald Green (`#2ECC71`)
- **Background:** Light Gray (`#F8F9FA`)
- **Visual Style:** Solid brand colors with high-contrast White text for maximum accessibility.

---

## 🎓 Academic Context
- **Institution:** St. Mary's University
- **Course:** Mobile Application Development (Android)
- **Development Team:**
  1. Eyob Lingerih
  2. Biniyam Afework
  3. Natnael Desalegn
  4. Ebsa Temesgen
- **Date:** 2018 E.C. (2026 G.C.)

---

## ⚙️ Installation & Setup
1. Clone the repository: `git clone https://github.com/eyob42/TravelFlow.git`
2. Open the project in **Android Studio (Giraffe or newer)**.
3. Sync Project with Gradle Files.
4. Run the app on an emulator or physical device (API 24+).
