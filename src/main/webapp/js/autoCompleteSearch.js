function setUpAutoComplete(fieldId,url){
   const input = document.getElementById(fieldId);
   const dataListId = fieldId + "-list";

   let datalist = document.getElementById(dataListId);
   if(!dataList){
    datalist.id = datalistId;
    document.body.appendChild(datalist);
   }
   input.setAttribute("list",dataListId);

   input.addEventListener("input", function () {
       const query = this.value;
       if (query.length < 1) return;

   fetch(url + "?query=" + encodeURIComponent(query))
                   .then(response => response.json())
                   .then(data => {
                       datalist.innerHTML = "";
                       data.forEach(name => {
                           const option = document.createElement("option");
                           option.value = name;
                           datalist.appendChild(option);
                       });
                   });
           });
}