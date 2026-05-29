const tasks = document.querySelectorAll('tr.task');

const arr_right = "/webjars/bootstrap-icons/1.10.5/icons/chevron-right.svg"
const arr_down = "/webjars/bootstrap-icons/1.10.5/icons/chevron-down.svg"

for (let task of tasks) {
    let task_id = task.id.slice(2);
    let img_1 = task.querySelector('img');

    let underlying_groups = document.querySelectorAll('#b_' + task_id);

    task.addEventListener('click', () => {
        task.classList.contains("unfolded") ? task.classList.remove("unfolded") : task.classList.add("unfolded")
        img_1.src = task.classList.contains("unfolded") ? arr_down : arr_right

        for (let i = 0; i < underlying_groups.length; i++) {
            let group = underlying_groups.item(i)
            group.hidden = !task.classList.contains("unfolded")

            if (!task.classList.contains("unfolded")) {
                let underlying_objects = document.querySelectorAll('#c_' + task_id + "_" + i);
                group.classList.remove("unfolded")
                group.querySelector('img').src = arr_right
                for (let object of underlying_objects) {
                    object.hidden = true
                }
            }
        }
    })

    for (let i = 0; i < underlying_groups.length; i++) {
        let group = underlying_groups.item(i)

        let img_2 = group.querySelector('img');
        let underlying_objects = document.querySelectorAll('#c_' + task_id + "_" + i);

        group.addEventListener('click', () => {
            group.classList.contains("unfolded") ? group.classList.remove("unfolded") : group.classList.add("unfolded")
            img_2.src = group.classList.contains("unfolded") ? "/webjars/bootstrap-icons/1.10.5/icons/chevron-down.svg" : "/webjars/bootstrap-icons/1.10.5/icons/chevron-right.svg";

            for (let object of underlying_objects) {
                object.hidden = !group.classList.contains("unfolded")
            }
        })
    }
}

for (let row of document.querySelectorAll('.clickable-href-row')) {
    row.addEventListener('click', () => {
        window.location.href = row.getAttribute('href')
    })
}

for (let history_button of document.querySelectorAll('td.history-column button')) {
    history_button.addEventListener('click', (e) => {
        e.stopPropagation()
    })
}

for (let edit_button of document.querySelectorAll('td.edit-column button')) {
    edit_button.addEventListener('click', (e) => {
        e.stopPropagation()
    })
}



