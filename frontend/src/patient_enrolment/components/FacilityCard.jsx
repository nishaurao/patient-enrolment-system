

export default function FacilityCard({ facility }) {
  return (
    <div
      style={{
        marginBottom: "20px",
        padding: "16px",
        border: "1px solid #ccc",
        borderRadius: "8px",
      }}
    >
      <h2>Facility Information</h2>
      <p>
        <strong>Facility Code:</strong> {facility.code}
      </p>
      <p>
        <strong>HPI Organisation ID:</strong> {facility.hpiOrganisationId}
      </p>
      <p>
        <strong>Enrolment Provider Reference:</strong> {facility.enrolmentProviderReference}
      </p>
    </div>
  );
}