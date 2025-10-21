let menu = document.querySelector('#menu-bars');
let navbar = document.querySelector('.navbar');

menu.onclick = () =>{
  menu.classList.toggle('fa-times');
  navbar.classList.toggle('active');
}

let section = document.querySelectorAll('section');
let navLinks = document.querySelectorAll('header .navbar a');

window.onscroll = () =>{

  menu.classList.remove('fa-times');
  navbar.classList.remove('active');

  section.forEach(sec =>{

    let top = window.scrollY;
    let height = sec.offsetHeight;
    let offset = sec.offsetTop - 150;
    let id = sec.getAttribute('id');

    if(top >= offset && top < offset + height){
      navLinks.forEach(links =>{
        links.classList.remove('active');
        document.querySelector('header .navbar a[href*='+id+']').classList.add('active');
      });
    };

  });

}

function shooo(){
    var taa=document.getElementById('togglesearch');
    var a=1;
    console.log(taa.style.display)
    if(taa.style.display=="" || taa.style.display=="none"){
        taa.style.display="block";
        a=2;
    }
    if(a==1){
        taa.style.display="none";
    }
}

if (typeof Swiper != "undefined") {

var swiper = new Swiper(".home-slider", {
  spaceBetween: 30,
  centeredSlides: true,
  autoplay: {
    delay: 7500,
    disableOnInteraction: false,
  },
  pagination: {
    el: ".swiper-pagination",
    clickable: true,
  },
  loop:true,
});

var swiper = new Swiper(".review-slider", {
  spaceBetween: 20,
  centeredSlides: true,
  autoplay: {
    delay: 7500,
    disableOnInteraction: false,
  },
  loop:true,
  breakpoints: {
    0: {
        slidesPerView: 1,
    },
    640: {
      slidesPerView: 2,
    },
    768: {
      slidesPerView: 2,
    },
    1024: {
      slidesPerView: 3,
    },
  },
});
}
function loader(){
  document.querySelector('.loader-container').classList.add('fade-out');
}
function diminuer(p1){
    var inputs;
    inputs = document.getElementsByTagName('input');
    for(var p=0;p<inputs.length;p++){
        console.log(inputs[p].id);
        if( inputs[p].id.localeCompare("ae"+p1)==0 && inputs[p].value>0){
            inputs[p].value=inputs[p].value-1;    
        }        
    }
}
function augmenter(p1){
var inputs;
    inputs = document.getElementsByTagName('input');
    for(var p=0;p<inputs.length;p++){
        if( inputs[p].id.localeCompare("ae"+p1)==0){
            inputs[p].value=parseInt(inputs[p].value)+1;    
        }
    }
}


function fadeOut(){
  setInterval(loader, 3000);
}

window.onload = fadeOut;