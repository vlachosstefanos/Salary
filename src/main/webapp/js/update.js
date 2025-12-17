function showUpdateOptions() {
  var xhr = new XMLHttpRequest();
  xhr.onload = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      const myObj = JSON.parse(this.responseText);
      let text = "<select name='employeeSelect' id='employeeSelect'>";
      for (let x in myObj) {
        const id = myObj[x].employee_id;
        const start = "<option value=";
        text +=
          '<option value="' +
          id +
          '">id:' +
          id +
          " name: " +
          myObj[x].name +
          "</option>";
      }
      text += "</select>";
      console.log(text);
      document.getElementById("ajaxContent").innerHTML = text;
      $("#ajaxContent2").load("update.html");
    } else if (xhr.status !== 200) {
      alert("Request failed. Returned status of " + xhr.status);
    }
  };
  const action = "select";
  var data = "&action=";
  data = data.concat(action);
  console.log(data);
  xhr.open("GET", "EmployeeServlet?" + data);
  xhr.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
  xhr.send();
}

function chooseUpdateEmployee() {
  var e = document.getElementById("employeeSelect");
  var emp_id = e.value;
  console.log(value);
  var xhr = new XMLHttpRequest();
  xhr.onload = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      const responseData = JSON.parse(xhr.responseText);
      console.log(responseData);
      $("#ajaxContent2").load("update.html");
    } else if (xhr.status !== 200) {
      alert("Request failed. Returned status of " + xhr.status);
    }
  };
  var data = "&action=";
  data = data.concat(value);
  console.log(data);
  xhr.open("GET", "EmployeeServlet?" + data);
  xhr.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
  xhr.send();
}

function updateEmployee() {
  var e = document.getElementById("employeeSelect");
  const val = e.value;
  let myForm = document.getElementById("myForm");
  let formData = new FormData(myForm);
  const data = {};
  data["id"] = val;
  formData.forEach((value, key) => (data[key] = value));
  var xhr = new XMLHttpRequest();
  xhr.onload = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      console.log("KAIKALA");
    } else if (xhr.status !== 200) {
      console.log("failed updating employee");
    }
  };
  console.log(JSON.stringify(data));
  //console.log('"id":"' + val + '"' + JSON.stringify(data));
  xhr.open("PUT", "EmployeeServlet");
  xhr.setRequestHeader("Content-type", "application/json");
  xhr.send(JSON.stringify(data));
}
