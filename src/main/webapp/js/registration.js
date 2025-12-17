function showRegistrationForm() {
  $("#ajaxContent").load("registration.html");
}

function register() {
  let myForm = document.getElementById("myForm");
  let formData = new FormData(myForm);
  const data = {};
  formData.forEach((value, key) => (data[key] = value));

  addEmployee(data);
}

function addEmployee(data) {
  var xhr = new XMLHttpRequest();
  xhr.onload = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      console.log("added employee");
    } else if (xhr.status !== 200) {
      console.log("failed adding employee");
    }
  };
  xhr.open("POST", "EmployeeServlet");
  xhr.setRequestHeader("Content-type", "application/json");
  xhr.send(JSON.stringify(data));
}

function addFamily(data) {
  var pspsps = new XMLHttpRequest();
  pspsps.onload = function () {
    if (pspsps.readyState === 4 && pspsps.status === 200) {
      console.log("added family");
    } else if (pspsps.status !== 200) {
      console.log("failed adding family");
    }
  };
  var children =
    "&nOfChildren=" +
    data.numberOfChildren +
    "&nOfUnderaged=" +
    data.numberOfUnderaged;
  console.log(children);
  pspsps.open("POST", "FamilyServlet?" + children);
  pspsps.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
  pspsps.send();
}

function addContractAdministrative(data) {
  var xhr = new XMLHttpRequest();
  xhr.onload = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      console.log("added contract administravtive");
    } else if (xhr.status !== 200) {
      console.log("failed adding contract administravtive");
    }
  };
  console.log("EDOFTANOUME");
  xhr.open("POST", "ContractAdminSerlvet");
  xhr.setRequestHeader("Content-type", "application/json");
  xhr.send(JSON.stringify(data));
}
