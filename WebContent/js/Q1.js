$(document).ready(function(){
    $(".search").click(function(){
     $(".search").toggleClass("intro");
    });
  });

  window.onscroll = function(){scrollFuntion()}

  function scrollFuntion(){
      if(document.body.scrollTop>50 || document.documentElement.scrollTop>50){
    	document.getElementById("topBtn").style.display="block";
        document.getElementsByTagName("body")[0].style.margin="0";
        document.getElementsByClassName("top")[0].style.position="fixed";
        document.getElementsByClassName("top")[0].style.width="100%";
        document.getElementsByClassName("top")[0].style.height="50px";
        document.getElementsByClassName("logo")[0].style.margin="0px";
        document.getElementsByClassName("search")[0].style.margin="0px 0px 0px 25px";
        document.getElementsByClassName("title")[0].style.margin="0px";
        document.getElementsByTagName("nav")[0].style.position="fixed";
        document.getElementsByTagName("nav")[0].style.marginTop="50px";
        document.getElementsByClassName("container")[0].style.marginTop="150px";
        document.getElementsByClassName("footer")[0].style.width="100%";
        
        //document.getElementsByClassName("question")[0].style.width="100px";
        //document.getElementsByClassName("question")[0].style.zIndex="97";
        //document.getElementsByClassName("question")[0].style.margin="0";
      }
      else {
    	document.getElementById("topBtn").style.display="none";
        document.getElementsByTagName("body")[0].style.margin="8px";
        document.getElementsByClassName("top")[0].style.position="unset";
        document.getElementsByClassName("top")[0].style.width="99.99%";
        document.getElementsByClassName("top")[0].style.height="80px";
        document.getElementsByClassName("logo")[0].style.margin="15px 0px 15px 0px";
        document.getElementsByClassName("search")[0].style.margin="15px 0px 15px 25px";
        document.getElementsByClassName("title")[0].style.margin="15px 0px";
        document.getElementsByTagName("nav")[0].style.position="unset";
        document.getElementsByTagName("nav")[0].style.marginTop="5px";
        document.getElementsByClassName("container")[0].style.marginTop="0";
        document.getElementsByClassName("footer")[0].style.width="98.8%";
        
        /*document.getElementsByClassName("question")[0].style.width="0px";
        document.getElementsByClassName("question")[0].style.zIndex="-1";
        document.getElementsByClassName("question")[0].style.marginRight="10px";*/
      }
  }
  function topFunction(){
      document.body.scrollTop=0;
      document.documentElement.scrollTop=0;
  } 

 //text fields
  var acc = document.getElementsByClassName("accordion");
  var i;

  for (i = 0; i < acc.length; i++) {
    acc[i].addEventListener("click", function() {
      this.classList.toggle("active");
      var panel = this.nextElementSibling;
      if (panel.style.maxHeight && panel.style.padding){
        panel.style.maxHeight = null;
        panel.style.padding = "0 18px";
      } else {
        panel.style.maxHeight = panel.scrollHeight + "px";
        panel.style.padding = "18px";
      } 
    });
  }
  
  

  /* When the user clicks on the button, 
  toggle between hiding and showing the dropdown content */
  function mySearch() {
    document.getElementById("myDropdown").classList.toggle("show");
  }

  // Close the dropdown if the user clicks outside of it
  window.onmouseover = function(event) {
    if (!event.target.matches('.span')) {
      var dropdowns = document.getElementsByClassName("dropdown-content");
      var i;
      for (i = 0; i < dropdowns.length; i++) {
        var openDropdown = dropdowns[i];
        if (openDropdown.classList.contains('show')) {
          openDropdown.classList.remove('show');
        }
      }
    }
  }
  
  
  