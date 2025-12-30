let page = 0;
let totalPages = 0;

function loadCategories() {
    api.get("http://localhost:8080/categories").then(res => {
        const select = document.getElementById("category");
        res.data.forEach(c => {
            select.innerHTML += `<option value="${c.id}">${c.name}</option>`;
        });
    });
}

function loadProducts() {
    api.get(`http://localhost:8080/products/search?page=${page}`)
        .then(res => render(res.data));
}

function search() {
    const name = document.getElementById("name").value;
    const price = document.getElementById("price").value;
    const category = document.getElementById("category").value;

    api.get("http://localhost:8080/products/search", {
        params: { name, price, categoryId: category, page }
    }).then(res => render(res.data));
}

function resetSearch() {
    page = 0;
    document.getElementById("name").value = "";
    document.getElementById("price").value = "";
    document.getElementById("category").value = "";
    loadProducts();
}

function render(data) {
    const tbody = document.getElementById("productTable");
    tbody.innerHTML = "";

    data.content.forEach((p, i) => {
        tbody.innerHTML += `
            <tr>
                <td>${i + 1 + page * 5}</td>
                <td><input type="checkbox" class="chk" value="${p.id}"></td>
                <td>${p.name}</td>
                <td>${p.price}</td>
                <td>${p.category.name}</td>
                <td>${p.status}</td>
            </tr>`;
    });

    totalPages = data.totalPages;
    document.getElementById("pageInfo").innerText =
        `Page ${page + 1} / ${totalPages}`;
}

function deleteSelected() {
    const ids = Array.from(document.querySelectorAll(".chk:checked"))
        .map(c => c.value);

    if (ids.length === 0) {
        alert("Chọn sản phẩm cần xóa!");
        return;
    }

    if (confirm("Bạn có muốn xóa tất cả sản phẩm đã chọn?")) {
        api.post("http://localhost:8080/products/delete-multiple", ids)
            .then(() => loadProducts());
    }
}

function checkAll(source) {
    document.querySelectorAll(".chk")
        .forEach(c => c.checked = source.checked);
}

function prevPage() {
    if (page > 0) {
        page--;
        loadProducts();
    }
}

function nextPage() {
    if (page < totalPages - 1) {
        page++;
        loadProducts();
    }
}

loadCategories();
loadProducts();
