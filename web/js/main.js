const inputs = document.querySelectorAll(".input");


function addcl(){
	let parent = this.parentNode.parentNode;
	parent.classList.add("focus");
}

function remcl(){
	let parent = this.parentNode.parentNode;
	if(this.value == ""){
		parent.classList.remove("focus");
	}
}
const image_input = document.querySelector("#image-input");
if(image_input!=null){
    image_input.addEventListener("change", function() {
      const reader = new FileReader();
      reader.addEventListener("load", () => {
        const uploaded_image = reader.result;
        document.querySelector("#display-image").style.backgroundImage = `url(${uploaded_image})`;
      });
      reader.readAsDataURL(this.files[0]);
      document.getElementById("labe").style.color='green';
    });    
}


inputs.forEach(input => {
	input.addEventListener("focus", addcl);
	input.addEventListener("blur", remcl);
});
var code = document.getElementById("password");

var bar = document.getElementById("check");
var ico = document.getElementById("ico");
var desc = document.getElementById("desc");

var display = document.getElementsByClassName("textbox")[0];
var sug = document.getElementById("suggestion");
if(code!=null){
    code.addEventListener("keyup", function() {
      checkpassword(code.value);
    });
}
if(desc!=null){
    desc.addEventListener("keyup", function() {
      sug.innerHTML =desc.innerHTML;
    });
}

function hoverer(){
    if(check.style.borderColor!="red"){
        check.style.borderColor=" #38d39f";
    }
}
function add(nom){
    desc.innerHTML=desc.innerHTML+"<a>"+nom+"</a>";
}
function get_suggestion(password) {
    var tab=["pas cher","adolescent","tous generation"];
    var stra="";
    for(i=0;i<tab.length;i++){
        if (password.match(tab[i])){
            stra=stra+"<button onclick=add("+tab[i]+")>"+tab[i]+"</button>";
        }
    }
    sug.innerHTML = stra;
}
function checkpassword(password) {
  var strength = 0;
  if (password.match(/[a-z]+/)) {
    strength += 1;
  }
  if (password.match(/[A-Z]+/)) {
    strength += 1;
  }
  if (password.match(/[0-9]+/)) {
    strength += 1;
  }
  if (password.match(/[$@#&!]+/)) {
    strength += 1;

  }
    if (strength < 4){
        var str="doit contenir au moins 2 chiffres,1 minuscule,1 caractère spéciale,1 majuscule";
        display.innerHTML = str.fontcolor("red");  
        ico.style.color="red";
        check.style.borderColor="red";
    }
    if(password.length>6 && password.length < 12 && strength >= 4){
        display.innerHTML = "";  
        ico.style.color=" #38d39f";
        check.style.borderColor="#38d39f";
    }
    if (password.length < 6) {
        
        display.innerHTML = "minimum number of characters is 6".fontcolor("red");
    }

  if (password.length > 12) {
    display.innerHTML = "maximum number of characters is 12".fontcolor("red");
  }
}
function displaya(){
      var x = document.getElementById("password");
  if (x.type === "password") {
    x.type = "text";
  } else {
    x.type = "password";
  }
}
