
Patient Enrolment Integration System
------------------------------------

##Overview

  This is a simple full-stack application to capture patient enrolment details and submit them to an external enrolment API.
  The goal was to build a working end-to-end flow rather than over-engineer the solution.

  ** Frontend built with React	
  ** Backend built with Spring Boot (Java 17)
  ** Backend integrates with the Medtech API

##Frontend

  When the page loads:

  ** It fetches facility details
  ** It loads reference data like gender, sexAtBirth, country, ethnicity
 
  The form: 

  ** Uses react-hook-form for validation
  ** Keeps the UI simple and structured
  ** Sends a flat payload to the backend on submit

##Backend

  The backend:

  ** Provides endpoints for facility and reference data
  ** Accepts the form payload
  ** Maps it into the required nested format
  ** Calls the external /enrol API

##Getting started 

  Backend :   Run `./gradlew bootrun` (Server starts on port 8080)
  Frontend :  Run `npm install`, `npm run dev  (Access via http://localhost:5174)

##Assumptions made:

  ** File Upload is not scope
  ** External API is available and reachable

##Simplications:

  ** Implemented only required fields instead of full swagger list.
  ** UI kept basic to focus on functionality

##To Improve

  ** Add file Upload 
  ** Enhance UI/UX
  ** Expand unit test coverage

##AI Tools - ChatGPT
 
  ** speed up code 
  ** validate API integration approach
  ** troubleshoot errors during development
  ** All generated codes are reviewed, tested and adjusted as needed
  





