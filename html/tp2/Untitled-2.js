x=document.getElementById("x");
y=document.getElementById("y");
op=document.getElementById("op");
function calculer(){
    test = true;
    if(x.value=""){
        document.querySelector(".error").textContent = "indiquer la valeurde x";
        test = false;
    }
    if(y.value=""){
        document.querySelector(".error").textContent = "indiquer la valeurde y";
        test = false;
    }
    if(op.value="/"|| y.value == 0){
        op.document.querySelector(".error").textContent = "on ne peut pas diviser par 0";
        test = false ;
    }
    if(test){
        let r;
        switch(op.selectedIndex()){
            case 0:
                Number(x)+Number(y);
            case 1 :
                Number(x)-Number(y)
                

        }
    }

}