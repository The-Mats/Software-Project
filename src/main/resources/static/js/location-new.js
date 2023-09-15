const button = document.querySelector('.new-maintenance');
const maintenance_objects_div = document.querySelector(".maintenanceObjects");

let count = 0;



function get_maintenance_group(i) {
    return `<div class="maintenance-group" id="g${i}"><input type="text" name="object${i}" class="form-text" placeholder="Bezeichnung" required>
            <button type="button" onclick="delete_group(${i})" class="btn btn-close"></button></div>`
}

button.addEventListener('click', () => {
    maintenance_objects_div.innerHTML = maintenance_objects_div.innerHTML + get_maintenance_group(count);
    count += 1;
})

function delete_group(i) {
    let group_div = document.querySelector("#g" + i);
    group_div.innerHTML = ""
    group_div.remove();

}
