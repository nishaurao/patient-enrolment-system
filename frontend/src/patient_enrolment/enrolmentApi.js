export async function getBootstrapData() {
  const response = await fetch("http://localhost:8080/api/bootstrap");
  if (!response.ok) {
    throw new Error("Failed to load bootstrap data");
  }
  return response.json();
}

export async function submitEnrolment(payload) {
  const response = await fetch("http://localhost:8080/api/enrolments", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(payload),
  });

  if (!response.ok) {
    const errorText = await response.text();
    throw new Error(errorText || "Failed to submit enrolment");
  }

  return response.json();
}