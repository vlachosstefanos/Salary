function showChildrenOptions() {
  $("#children").show();
  document.getElementById("numberOfChildren").setAttribute("required", "");
  document.getElementById("numberOfUnderaged").setAttribute("required", "");
}

function hideChildrenOptions() {
  document.getElementById("numberOfChildren").removeAttribute("required");
  document.getElementById("numberOfUnderaged").removeAttribute("required");
  $("#children").hide();
}

function showContractOptions() {
  $("#contractOptions").show();
  document.getElementById("contractEnd").setAttribute("required", "");
  document.getElementById("salary").setAttribute("required", "");
}

function hideContractOptions() {
  document.getElementById("contractEnd").removeAttribute("required");
  document.getElementById("salary").removeAttribute("required");
  $("#contractOptions").hide();
}
