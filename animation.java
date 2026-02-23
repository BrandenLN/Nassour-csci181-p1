/* sticky nav */

window.addEventListener("scroll", function() {
    const nav = document.getElementById("navbar");
    nav.classList.toggle("sticky", window.scrollY > 50);
});


/* order hover cycle */

const donuts = [
    { img: "./images/Blueberry_old_fashion.jpg", desc: "Blueberry Old Fashion" },
    { img: "./images/O.G._vanilla.jpg", desc: "O.G. Vanila" },
    { img: "./images/Motherload.jpg", desc: "Motherload" }
];

let donutIndex = -1;

const orderBtn = document.getElementById("orderBtn");
const description = document.getElementById("orderDescription");

orderBtn.addEventListener("mouseenter", () => {
    donutIndex = (donutIndex + 1) % donuts.length;

    orderBtn.style.backgroundImage = `url(${donuts[donutIndex].img})`;
    orderBtn.style.backgroundSize = "cover";
    orderBtn.style.backgroundPosition = "center";
    orderBtn.textContent = "";

    description.textContent = donuts[donutIndex].desc;
});

orderBtn.addEventListener("mouseleave", () => {
    orderBtn.style.backgroundImage = "none";
    orderBtn.textContent = "ORDER NOW";
    description.textContent = "Click to order your favorite donuts!";
});


/* slider rotation */

const slides = ["./images/donut_stack.jpg", "./images/wall_mural.jpg", "./images/donut_case.jpg"];
let slideIndex = 0;

const slideImage = document.getElementById("slideImage");

function nextSlide() {
    slideIndex = (slideIndex + 1) % slides.length;
    slideImage.src = slides[slideIndex];
}

function prevSlide() {
    slideIndex = (slideIndex - 1 + slides.length) % slides.length;
    slideImage.src = slides[slideIndex];
}

setInterval(nextSlide, 4000);