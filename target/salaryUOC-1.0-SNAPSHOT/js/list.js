function showAllEmployees() {
    var xhr = new XMLHttpRequest();
    xhr.onload = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var res = xhr.responseText;
            document.getElementById("ajaxContent").innerHTML = res;
        } else if (xhr.status !== 200) {
            alert('Request failed. Returned status of ' + xhr.status);
        }
    };
    xhr.open("GET", "ShowAllEmployeesServlet", true);
    xhr.send();
}

function showAllContract() {
    var xhr = new XMLHttpRequest();
    xhr.onload = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var res = xhr.responseText;
            document.getElementById("ajaxContent").innerHTML = res;
        } else if (xhr.status !== 200) {
            alert('Request failed. Returned status of ' + xhr.status);
        }
    };
    xhr.open("GET", "ShowAllContractServlet", true);
    xhr.send();
}

function showAllPermanent() {
    var xhr = new XMLHttpRequest();
    xhr.onload = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var res = xhr.responseText;
            document.getElementById("ajaxContent").innerHTML = res;
        } else if (xhr.status !== 200) {
            alert('Request failed. Returned status of ' + xhr.status);
        }
    };
    xhr.open("GET", "ShowAllPermanentServlet", true);
    xhr.send();
}

function showAllAdmin() {
    var xhr = new XMLHttpRequest();
    xhr.onload = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var res = xhr.responseText;
            document.getElementById("ajaxContent").innerHTML = res;
        } else if (xhr.status !== 200) {
            alert('Request failed. Returned status of ' + xhr.status);
        }
    };
    xhr.open("GET", "ShowAllAdminServlet", true);
    xhr.send();
}

function showAllEdu() {
    var xhr = new XMLHttpRequest();
    xhr.onload = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            var res = xhr.responseText;
            document.getElementById("ajaxContent").innerHTML = res;
        } else if (xhr.status !== 200) {
            alert('Request failed. Returned status of ' + xhr.status);
        }
    };
    xhr.open("GET", "ShowAllEduServlet", true);
    xhr.send();
}
