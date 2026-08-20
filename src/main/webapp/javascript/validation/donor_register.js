function validateForm() {
    let nameElem = document.getElementById("name");
    let bloodTypeElem = document.getElementById("blood_type");
    let cityElem = document.getElementById("city");
    let contactElem = document.getElementById("contact_number");
    let emailElem = document.getElementById("email");

    if (!nameElem || !bloodTypeElem || !cityElem || !contactElem) {
        return true;
    }

    let name = nameElem.value.trim();
    let bloodType = bloodTypeElem.value;
    let city = cityElem.value.trim();
    let contact = contactElem.value.trim();
    let email = emailElem ? emailElem.value.trim() : "";

    if (name === "" || name.length < 2) {
        alert("Please enter a valid full name (at least 2 characters).");
        nameElem.focus();
        return false;
    }

    if (!bloodType || bloodType === "") {
        alert("Please select your blood type.");
        bloodTypeElem.focus();
        return false;
    }

    if (city === "") {
        alert("Please enter your city.");
        cityElem.focus();
        return false;
    }

    let cleanContact = contact.replace(/\D/g, '');
    if (cleanContact.length < 10 || cleanContact.length > 15) {
        alert("Please enter a valid contact number (10 to 15 digits).");
        contactElem.focus();
        return false;
    }

    if (emailElem) {
        let emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRegex.test(email)) {
            alert("Please enter a valid email address.");
            emailElem.focus();
            return false;
        }
    }

    return true;
}