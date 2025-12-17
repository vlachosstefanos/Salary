function init() {
  var xhr = new XMLHttpRequest();
  xhr.onload = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      var res = xhr.responseText;
      $("#ajaxContent").html("Database initialized");
    } else if (xhr.status !== 200) {
      alert("Database init failed. Returned status of " + xhr.status);
    }
  };
  xhr.open("POST", "InitDB");
  xhr.setRequestHeader("Content-type", "application/x-www-form-urlencoded");
  xhr.send();
}
