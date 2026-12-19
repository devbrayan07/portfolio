const filterButtons = document.querySelectorAll(".filter-btn");
const technologyCards = document.querySelectorAll(".technology-card");

filterButtons.forEach(button => {
    button.addEventListener("click", () => {
        const selectedCategory = button.dataset.filter;

        filterButtons.forEach(btn => {
            const isActive = btn === button;

            btn.classList.toggle("active", isActive);
            btn.setAttribute("aria-pressed", String(isActive));
        });

        technologyCards.forEach(card => {
            const category = card.dataset.category;

            const shouldShow = selectedCategory === "all" || category === selectedCategory;

            card.hidden = !shouldShow;
        });
    });
});