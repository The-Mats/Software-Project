const locations = document.querySelectorAll('tr.location');



for (let location of locations) {
    let loc_id = location.id.slice(2);
    let img_1 = location.querySelector('img');

    let underlying_groups = document.querySelectorAll('#b_' + loc_id);

    location.addEventListener('click', () => {
        location.classList.contains("unfolded") ? location.classList.remove("unfolded") : location.classList.add("unfolded")
        img_1.src = location.classList.contains("unfolded") ? "/webjars/bootstrap-icons/1.10.5/icons/chevron-down.svg" : "/webjars/bootstrap-icons/1.10.5/icons/chevron-right.svg"

        for (let group of underlying_groups) {
            group.hidden = !location.classList.contains("unfolded")
        }

    })

    for (let i = 0; i < underlying_groups.length; i++) {
        let group = underlying_groups.item(i)

        let img_2 = group.querySelector('img');

        let underlying_objects = document.querySelectorAll('#c_' + loc_id + "_" + i);
        console.log(underlying_objects)

        group.addEventListener('click', () => {
            group.classList.contains("unfolded") ? group.classList.remove("unfolded") : group.classList.add("unfolded")
            img_2.src = group.classList.contains("unfolded") ? "/webjars/bootstrap-icons/1.10.5/icons/chevron-down.svg" : "/webjars/bootstrap-icons/1.10.5/icons/chevron-right.svg";

            for (let object of underlying_objects) {
                object.hidden = !group.classList.contains("unfolded")
            }
        })

    }


}
