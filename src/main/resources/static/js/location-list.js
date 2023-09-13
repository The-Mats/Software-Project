const locations = document.querySelectorAll('tr.location');



for (let location of locations) {
    let loc_id = location.id.slice(-1);
    let img = location.querySelector('img');


    location.addEventListener('click', () => {
        location.classList.contains("unfolded") ? location.classList.remove("unfolded") : location.classList.add("unfolded")
        img.src = location.classList.contains("unfolded") ? "/webjars/bootstrap-icons/1.10.5/icons/chevron-down.svg" : "/webjars/bootstrap-icons/1.10.5/icons/chevron-right.svg";
        for (let object of document.querySelectorAll('#group_elem_1_' + loc_id)) {
            object.hidden = !object.hidden;
        }
    })
}