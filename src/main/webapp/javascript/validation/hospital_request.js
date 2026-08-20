function validateForm() {
    let hospitalElem = document.getElementById("hospital_name");
    let bloodTypeElem = document.getElementById("blood_type");
    let unitsElem = document.getElementById("blood_units");
    let urgencyElem = document.getElementById("urgency_level");
    let emailElem = document.getElementById("email");

    if (!hospitalElem || !bloodTypeElem || !unitsElem || !emailElem) {
        return true;
    }

    let hospitalName = hospitalElem.value.trim();
    let bloodType = bloodTypeElem.value;
    let bloodUnits = Number(unitsElem.value);
    let email = emailElem.value.trim();

    if (hospitalName === "" || hospitalName.length < 3) {
        alert("Please enter a valid hospital name.");
        hospitalElem.focus();
        return false;
    }

    if (!bloodType || bloodType === "") {
        alert("Please select the required blood type.");
        bloodTypeElem.focus();
        return false;
    }

    if (isNaN(bloodUnits) || bloodUnits <= 0 || bloodUnits > 100) {
        alert("Please enter a valid number of blood units (1 to 100).");
        unitsElem.focus();
        return false;
    }

    let emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(email)) {
        alert("Please enter a valid contact email address.");
        emailElem.focus();
        return false;
    }

    return true;
}
