CBF Project Title: Risk Analysis API
Delivery Deadline: 7 September 2025

Risk Analysis API –Requirement Specification

1. Project Overview
   The client requires a backend API to manage investment portfolios and assess their financial risk exposure using industry-standard metrics. The system must provide portfolio CRUD operations, risk calculations (Value at Risk and Stress Testing), and return results in a structured JSON format. The solution will be implemented in Java using Spring Boot and Spring Data JPA.

2. Functional Requirements
   2.1 Portfolio & Asset Management
    • The system must allow creation, retrieval, update, and deletion of investment portfolios.
    • The system must allow creation, retrieval, update, and deletion of financial assets within a portfolio.
    • Assets must include at least three types:
    o Stock
    o Bond
    o Fund
    • Asset types must inherit from a common Asset base class.
    • The system must allow filtering assets by:
    o Asset type
    o Risk level
    o Sector/category

    2.2 Risk Analysis Features
        • The system must provide a Value at Risk (VaR) calculation using the Historical Method.
        o Input: portfolio ID, confidence level (e.g., 95%), historical period (e.g., 30 days)
        o Output: VaR value (in currency) and VaR percentage.
        • The system must provide Stress Testing functionality.
        o At least two predefined scenarios must be available:
         Market Crash (e.g., 30% drop in asset prices)
         Interest Rate Spike (e.g., 2% increase in bond yields)
        o Output: scenario name, pre- and post-stress portfolio values, percentage loss.
    2.3 Error Handling
        • The system must return a structured JSON error response for:
        o Invalid portfolio or asset IDs
        o Invalid request parameters (e.g., negative price)
        o Insufficient historical data for risk calculations

    2.4 Testing
        • The system must include unit tests for:
        o Portfolio and asset management services
        o VaR calculation logic
        o Stress test logic
        • The system must achieve at least 70% code coverage.

    2.5 Documentation must include:
        o A README.md with:
           Project overview
           Setup instructions
           List of API endpoints with example requests/responses
           Simple explanation of VaR and stress testing
        o API documentation generated with Swagger/OpenAPI showing:
           All endpoints
           Request/response schemas

3. Technical Requirements
    • Developed using Java 17+, Spring Boot, Spring Data JPA, and H2/PostgreSQL database.
    • Follows RESTful API design principles.
    • Uses Controller-Service-Repository layered architecture.
    • Uses JPA inheritance mapping for asset types.

Technical Issues:

1. Core Functionality
   Portfolio CRUD
   • Create, read, update, delete portfolios.
   • Each portfolio can hold multiple assets.
   Asset CRUD
   • Create, read, update, delete assets within a portfolio.
   • Support at least three asset types: Stock, Bond, Fund using inheritance from a base Asset class.
   Filtering
   • Retrieve assets filtered by:
   o Asset type
   o Risk level (low, medium, high)
   o Sector or category

2. Risk Features
   Value at Risk (VaR)
   • Implement Historical Method calculation.
   • API endpoint returns:
   o Confidence level used (e.g., 95%)
   o Time period used (e.g., last 30 days)
   o Calculated VaR amount and percentage loss
   Stress Testing
   • At least two predefined scenarios (e.g., “Market Crash”, “Interest Rate Spike”).
   • API endpoint returns:
   o Scenario name
   o Portfolio value before and after
   o Percentage loss

3. Error Handling
   API returns clear, structured error messages for:
   • Nonexistent portfolio/asset IDs
   • Invalid inputs (e.g., negative prices)
   • Missing or insufficient historical data for VaR calculation

---

4. Testing
   Unit tests for:
   • VaR calculation logic
   • Stress test calculations
   • Portfolio/asset service layer methods
   Tests achieve at least 80% code coverage.

---

5. Documentation
   README.md includes:
   • Project overview
   • Setup instructions
   • API endpoints table (with example requests/responses)
   • Explanation of VaR and stress test logic in simple terms
   Swagger/OpenAPI auto-generated docs:
   • All endpoints documented
   • Request/response schemas visible

6. Technical Quality
   Uses:
   • Spring Boot + Spring Data JPA
   • Inheritance mapping for assets (@Inheritance(strategy=...))
   • RESTful API design principles
   • Proper separation of concerns (Controller, Service, Repository layers)
   Code is:
   • Well-commented (brief purpose per method)
   • Consistent naming conventions
   • Organised package structure
