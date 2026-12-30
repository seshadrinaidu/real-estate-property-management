# 🏡 Real Estate Property Management REST API

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Georgia&weight=600&size=28&duration=3000&pause=1000&color=C9A66B&center=true&vCenter=true&width=850&lines=Real+Estate+Property+Management;Property+Records+Made+Simple;Built+with+Java+%26+Spring+Boot" alt="Animated project title" />

<br/>

**A backend REST API for managing real estate property records through CRUD operations.**

<br/>

<img src="https://img.shields.io/badge/Java-Spring%20Boot-292929?style=for-the-badge&logo=springboot&logoColor=white" />
<img src="https://img.shields.io/badge/Backend-REST%20API-8B7355?style=for-the-badge&logo=fastapi&logoColor=white" />
<img src="https://img.shields.io/badge/Architecture-Layered-C9A66B?style=for-the-badge" />

<br/><br/>

<img src="https://img.shields.io/badge/Project-06-C9A66B?style=flat-square" />
<img src="https://img.shields.io/badge/Domain-Real%20Estate-292929?style=flat-square" />
<img src="https://img.shields.io/badge/Operations-CRUD-8B7355?style=flat-square" />

</div>

---

## 🏙️ About the Project

The **Real Estate Property Management REST API** is a backend application developed using Java and Spring Boot to manage property records.

It exposes REST endpoints that allow clients to:

- Add new property records.
- Retrieve all available property records.
- Find an individual property using its ID.
- Update existing property information.
- Delete a property record.

The project demonstrates how to structure REST endpoints and delegate operations to a service layer using Spring Boot.

## ✨ Implemented Features

| Feature | Description |
|---|---|
| 🏠 Add Property | Create a property record |
| 🏢 View Properties | Retrieve all property records |
| 🔍 Find Property | Retrieve a property using its ID |
| ✏️ Update Property | Modify an existing property record |
| 🗑️ Delete Property | Remove a property record by ID |

## 🧰 Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API implementation |
| Spring Framework | Dependency injection and application components |

*The database, persistence provider, and build-tool details can be added after confirming the project's configuration.*

## 🏛️ Application Architecture

The controller receives HTTP requests and delegates property operations to the `PropertyService` layer.

```mermaid
flowchart TD
    A["🌐 Client / Postman"] --> B["🏡 PropertyController"]
    B --> C["⚙️ PropertyService"]
    C --> D["Property Operation"]
    D --> C
    C --> B
    B --> A

    style A fill:#292929,color:#fff
    style B fill:#8B7355,color:#fff
    style C fill:#C9A66B,color:#292929
    style D fill:#5B5147,color:#fff
```

## 📁 Project Structure

The following structure reflects the controller and service references visible in the supplied source code. Add the remaining packages after confirming their actual names.

```text
real-estate-property-management/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/msn/real_estate_property_management/
│       │       │
│       │       ├── controller/
│       │       │   └── PropertyController.java
│       │       │
│       │       ├── service/
│       │       │   └── PropertyService.java
│       │       │
│       │       └── entity/
│       │           └── PropertyEntity.java
│       │
│       └── resources/
│           └── application.properties
│
└── README.md
```

## 🔗 REST API Endpoints

**Base URL:** `http://localhost:8431/property`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/property` | Add a property |
| GET | `/property` | Retrieve all properties |
| GET | `/property/getPropertyById/{id}` | Retrieve property by ID |
| PUT | `/property/updatePropertyById/{id}` | Update property details |
| DELETE | `/property/deletePropertyById/{id}` | Delete property by ID |

## 📬 API Testing with Postman

### 1. Add Property

**POST** `/property`

Send a JSON request body matching the fields defined in `PropertyEntity`.

```json
{
  "propertyField": "Replace with an actual entity field",
  "anotherField": "Replace with an actual value"
}
```

*The example above is a placeholder. Replace it with the actual `PropertyEntity` fields before testing.*

### 2. Retrieve All Properties

**GET** `/property`

Retrieves the property records returned by the service.

### 3. Retrieve Property by ID

**GET** `/property/getPropertyById/1`

Retrieves the property associated with the specified ID.

### 4. Update Property

**PUT** `/property/updatePropertyById/1`

Send the updated property information as a JSON request body matching `PropertyEntity`.

### 5. Delete Property

**DELETE** `/property/deletePropertyById/1`

Example response:

```text
Property With Id 1 has removed
```

## ⚙️ Getting Started

### Prerequisites

- Java JDK
- IntelliJ IDEA or another Java IDE
- Postman for API testing
- The database configured by the project, if applicable

### 1. Clone the Repository

```bash
git clone https://github.com/seshadrinaidu/real-estate-property-management.git
```

### 2. Navigate to the Project

```bash
cd real-estate-property-management
```

### 3. Configure the Application

The controller documents port `8431`.

If your application does not already specify the port, add this to `application.properties`:

```properties
server.port=8431
```

Configure database connection properties according to your actual database setup.

### 4. Run the Application

Run the main Spring Boot application class from your IDE, or use the build tool configured in the project.

### 5. Test the API

Open Postman and use:

```text
http://localhost:8431/property
```

## 🧠 Concepts Practiced

- Building RESTful APIs with Spring Boot.
- Handling HTTP methods and path variables.
- Creating controller endpoints.
- Separating request handling from service operations.
- Implementing CRUD-oriented backend functionality.
- Testing REST endpoints using Postman.

## 🚀 Potential Future Enhancements

These are possible extensions, not features currently confirmed in the implementation:

- Search properties by location.
- Filter properties by type and price range.
- Add property availability status.
- Implement property image uploads.
- Add pagination and sorting.
- Introduce DTOs and request validation.
- Implement centralized exception handling.
- Add user authentication and role-based authorization.

## 👨‍💻 Author

<div align="center">

### Seshadri Naidu

**Java Backend Developer | MCA Graduate**

Building practical backend applications using Java and Spring Boot.

<br/>

<a href="https://github.com/seshadrinaidu">
  <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" />
</a>
<a href="https://www.linkedin.com/in/seshadrinaidu/">
  <img src="https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" />
</a>

<br/><br/>

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:292929,45:5B5147,100:C9A66B&height=130&section=footer&text=Building%20Better%20Backend%20Solutions&fontColor=FFFFFF&fontSize=21&animation=fadeIn" width="100%" />

**Designed with Java, built with Spring Boot.**

</div>
