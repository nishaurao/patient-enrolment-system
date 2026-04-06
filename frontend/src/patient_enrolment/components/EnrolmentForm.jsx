import { useForm } from "react-hook-form";
import { useState } from "react";
import "../Form.css";

export default function EnrolmentForm({ facility, refData, onSubmit }) {
  const [submitSuccess, setSubmitSuccess] = useState(false)

  const { register, handleSubmit, formState: { errors }} = useForm({
    defaultValues: {
      familyName: "",
      givenName: "",
      email: "",
      gender: "",
      sexAtBirth: "",
      countryOfBirth: "",
      placeOfBirth: "",
      ethnicity: "",
      apartmentBuilding: "",
      street: "",
      city: "",
      postcode: "",
      country: "",
    },
  });

  const submitForm  = async (data) => {
    const payload = {
      facilityId: facility?.code,
      hpiOrganisationId: facility?.hpiOrganisationId,
      enrolmentProviderReference: facility?.enrolmentProviderReference,
      familyName: data.familyName,
      givenName: data.givenName,
      email: data.email,
      gender: data.gender,
      sexAtBirth: data.sexAtBirth,
      countryOfBirth: data.countryOfBirth,
      placeOfBirth: data.placeOfBirth,
      ethnicity: data.ethnicity,
      apartmentBuilding : data.apartmentBuilding,
      street: data.street,
      city: data.city,
      postcode: data.postcode,
      country: data.country,
    
    };
    try {
          console.log("Submitting payload:", payload);
          if (onSubmit) {
            await onSubmit(payload);
          }
          setSubmitSuccess(true);
        } 
    catch (error) {
          console.error(error);
          alert("Error submitting patient enrolment");
        }
  };

  return (
    <div className="container">
      <h2 className="pageTitle"> Enrolment Form</h2>

      {!submitSuccess ? (
        <form onSubmit={handleSubmit(submitForm)} className="formTable">
          <div className="tableHeader">
            <div className="headerCell">Field</div>
            <div className="headerCell">Value</div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Facility ID</div>
            <div className="valueCell">
              <input className="formInput" type="text" value={facility?.code || ""} readOnly />
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Family Name</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="text"
                {...register("familyName", {
                  required: "Family name is required",
                })}
              />
              {errors.familyName && (
                <p className="errorText">{errors.familyName.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Given Name</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="text"
                {...register("givenName", {
                  required: "Given name is required",
                })}
              />
              {errors.givenName && (
                <p className="errorText">{errors.givenName.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Email</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="email"
                {...register("email", {
                  required: "Email is required",
                  pattern: {
                    value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/,
                    message: "Enter a valid email",
                  },
                })}
              />
              {errors.email && (
                <p className="errorText">{errors.email.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Gender</div>
            <div className="valueCell">
              <select
                className="formInput"
                {...register("gender", {
                  required: "Gender is required",
                })}
              >
                <option value="">Select Gender</option>
                {refData?.genders?.map((item) => (
                  <option key={item.code} value={item.code}>
                    {item.description}
                  </option>
                ))}
              </select>
              {errors.gender && (
                <p className="errorText">{errors.gender.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Sex at Birth</div>
            <div className="valueCell">
              <select
                className="formInput"
                {...register("sexAtBirth", {
                  required: "Sex at birth is required",
                })}
              >
                <option value="">Select Sex at Birth</option>
                {refData?.sexAtBirthOptions?.map((item) => (
                  <option key={item.code} value={item.code}>
                    {item.description}
                  </option>
                ))}
              </select>
              {errors.sexAtBirth && (
                <p className="errorText">{errors.sexAtBirth.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Country of Birth</div>
            <div className="valueCell">
              <select
                className="formInput"
                {...register("countryOfBirth", {
                  required: "Country of birth is required",
                })}
              >
                <option value="">Select Country</option>
                {refData?.countries?.map((item) => (
                  <option key={item.code} value={item.code}>
                    {item.description}
                  </option>
                ))}
              </select>
              {errors.countryOfBirth && (
                <p className="errorText">{errors.countryOfBirth.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Place of Birth</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="text"
                {...register("placeOfBirth", {
                  required: "Place of birth is required",
                })}
              />
              {errors.placeOfBirth && (
                <p className="errorText">{errors.placeOfBirth.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Ethnicity</div>
            <div className="valueCell">
              <select
                className="formInput"
                {...register("ethnicity", {
                  required: "At least one ethnicity is required",
                })}
              >
                {refData?.ethnicities?.map((item) => (
                  <option key={item.code} value={item.code}>
                    {item.description}
                  </option>
                ))}
              </select>
              {errors.ethnicity && (
                <p className="errorText">{errors.ethnicity.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Apartment/Building</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="text"
                {...register("apartmentBuilding", {
                  required: "Apartment/Building is required",
                })}
              />
              {errors.apartmentBuilding && (
                <p className="errorText">{errors.apartmentBuilding.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Street</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="text"
                {...register("street", {
                  required: "Street is required",
                })}
              />
              {errors.street && (
                <p className="errorText">{errors.street.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">City</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="text"
                {...register("city", {
                  required: "City is required",
                })}
              />
              {errors.city && (
                <p className="errorText">{errors.city.message}</p>
              )}
            </div>
          </div>

          <div className="tableRow">
            <div className="labelCell">Postcode</div>
            <div className="valueCell">
              <input
                className="formInput"
                type="text"
                {...register("postcode", {
                  required: "Postcode is required",
                })}
              />
              {errors.postcode && (
                <p className="errorText">{errors.postcode.message}</p>
              )}
            </div>
          </div>

           <div className="tableRow">
            <div className="labelCell">Country</div>
            <div className="valueCell">
              <select
                className="formInput"
                {...register("country", {
                  required: "Country is required",
                })}
              >
                <option value="">Select Country</option>
                {refData?.countries?.map((item) => (
                  <option key={item.code} value={item.code}>
                    {item.description}
                  </option>
                ))}
              </select>
              {errors.country && (
                <p className="errorText">{errors.country.message}</p>
              )}
            </div>
          </div>

          <div className="buttonSection">
            <button type="submit" className="submitButton">
              Submit Enrolment
            </button>
          </div>
        </form>
      ) : (
        <div className="successBox">
          <h2>Patient enrolment form submitted</h2>
        </div>
      )}
    </div>
  );
}