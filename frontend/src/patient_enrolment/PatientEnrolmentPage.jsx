import { useEffect, useState } from "react";
import FacilityCard from "./components/FacilityCard";
import EnrolmentForm from "./components/EnrolmentForm";

export default function PatientEnrolmentPage() {

   const [facility, setFacility] = useState(null);

   const [refData, setRefData] = useState({
    genders: [],
    sexAtBirthOptions: [],
    countries: [],    
    ethnicities : []   
})

  const [message, setMessage] = useState("");
  const [isSuccess, setIsSuccess] = useState(false);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect (() => {
     const loadData = async () => {
      try {
        setIsLoading(true);
        const [ facilityResponse,gendersResponse,sexAtBirthResponse, countriesResponse,ethnicitiesResponse] = await Promise.all([
          fetch("http://localhost:8080/api/enrolment/facility"),
          fetch("http://localhost:8080/api/enrolment/genders"),
          fetch("http://localhost:8080/api/enrolment/sexAtBirthOptions"),
          fetch("http://localhost:8080/api/enrolment/countries"),
          fetch("http://localhost:8080/api/enrolment/ethnicities"),
        ]);
         if (!facilityResponse.ok ||   !gendersResponse.ok || !sexAtBirthResponse.ok || !countriesResponse.ok || !ethnicitiesResponse.ok) {
          throw new Error("Failed to load initial data");
        }
        const facilityData = await facilityResponse.json();
        const gendersData = await gendersResponse.json();
        const sexAtBirthData = await sexAtBirthResponse.json();
        const countriesData = await countriesResponse.json();
        const ethnicitiesData = await ethnicitiesResponse.json();



        setFacility(facilityData);
        setRefData({
          genders: gendersData,
          sexAtBirthOptions: sexAtBirthData,
          countries: countriesData,
          ethnicities: ethnicitiesData,
        });
      } catch (error) {
          console.error(error);
          setError("Failed to load facility or reference data");
        }
        finally {
          setIsLoading(false);
        } 
      };

    loadData();
  }, []);


  const handleSubmit = async (formData) => {
    setMessage("");
    try {
      const response = await fetch("http://localhost:8080/api/enrolment/submit", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(formData),
      });
      const contentType = response.headers.get("content-type");
      let result;
      if (contentType && contentType.includes("application/json")) {
        result = await response.json();
      } else {
        result = await response.text();
      }
      if (!response.ok) {
        throw new Error(result.message || result || "Failed to submit enrolment");
      }
      console.log("Enrolment submitted successfully:", result);
      setIsSuccess(true);
      setMessage("Patient enrolment submitted successfully.");
    } catch (error) {
      console.error(error);
      setIsSuccess(false);
      setMessage(error.message || "Error submitting patient enrolment.");
    } 
};

  return (
    <div className="container">
      <h1 className="pageTitle">Patient Enrolment</h1>
      {isLoading ? (
        <p>Loading...</p>
      ) : error ? (
        <p className="errorMessage">{error}</p>
      )  : (
      <>
      {facility && <FacilityCard facility={facility} />}
        <EnrolmentForm
          facility={facility}
          refData={refData}
          onSubmit={handleSubmit}
        />
    </>
    )}
     {message && (
        <div className={isSuccess ? "successMessageBlock" : "failedMessageBlock"}>
          {message}
        </div>
      )}
    </div>
  );
}

