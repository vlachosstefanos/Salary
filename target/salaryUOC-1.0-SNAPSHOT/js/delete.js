function cleanTables() {
  var xhr = new XMLHttpRequest();
  xhr.onload = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      $("#ajaxContent").html("Success");
    } else if (xhr.status != 200) {
      $("#ajaxContent").html("Delete Tables Failed");
    }
  };
  console.log("PROSPATHO");
  xhr.open("POST", "CleanDB");
  xhr.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
  xhr.send();
}
