function showDeleteOptions() {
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
      $("#ajaxContent").append(
        "<button id='choose' onclick='chooseDeleteEmployee()'>CHOOSE EMPLOYEE</button>"
      );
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

function chooseDeleteEmployee() {
    var e = document.getElementById("employeeSelect");
    var req = new XMLHttpRequest();
    req.onload = function () {
        if (req.readyState === 4 && req.status === 200) {
            console.log("JS Start deleting employee");
        } else if (req.status !== 200) {
            console.log("JS failed to start deleting employee");
        }
    };
    var value = "&nOfId=" + e.value;
    console.log(value);
    req.open("POST", "RetireEmployeeServlet?"+value);
    req.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
    req.send();
}
