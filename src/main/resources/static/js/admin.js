// Scale each category bar relative to the largest count
const bars = document.querySelectorAll(".bar-fill");
const maxValue = Math.max(0, ...Array.from(bars, function (bar) {
    return Number(bar.dataset.value);
}));

if (maxValue > 0) {
    setTimeout(function () {
        bars.forEach(function (bar) {
            bar.style.width = (Number(bar.dataset.value) / maxValue) * 100 + "%";
        });
    }, 200);
}
