nom.parentElement.querySelector(".error").textContent="erreur nom";
document.querySelectorAll(".error").textContent = "";
function getage(){
    datej = date();
    datex = date(DataTransfer.value);
    let age = (datej-datex)/(1000*24*360*365);
    return age

}