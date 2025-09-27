function Availablebooks() {
    fetch("http://localhost:8080/Show")
    .then(response => response.json())
    .then(Books => {
        const data = document.getElementById("Available");
        data.innerHTML = ""; // clear previous rows
        Books.forEach(element => {
            const row = `
            <tr>
               <td>${element.id}</td>
               <td>${element.name}</td>
               <td>${element.authorName}</td>
               <td>${element.price}</td>
               <td>
                  <button onclick="addToMyBooks(${element.id}, '${element.name}', '${element.authorName}', ${element.price})">
                      <i class="fa-solid fa-book" style="color: greenyellow;"></i>
                  </button>
               </td>
               <td><button onclick="editBook(${element.id}, '${element.name}', '${element.authorName}', ${element.price})">
 <i class="fa-solid fa-edit" style="color: green;"></i></button></td>
               <td><button onclick="deleteBook(${element.id})"><i class="fa-solid fa-trash" style="color: crimson;"></i></button></td>
            </tr>
            `;
            data.innerHTML += row;
        });
    })
    .catch(error => console.error("Error fetching books:", error));
}

function addToMyBooks(id, name, authorName, price) {
    const book = { id, name, authorName, price };

    fetch("http://localhost:8080/AddToMyBooks", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(book)
    })
    .then(response => {
        if(response.ok){
            alert("Book added to MyBooks successfully!");
            // window.location.href = "./MyBooks.html"; // ensure file exists
        } else {
            alert("Error adding book!");
        }
    })
    .catch(error => console.error("Error:", error));
}








function addToMyBook(id, name, author, price) {
  let myBook = { id, name, author, price };

  fetch("http://localhost:8080/register", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(myBook)
  })
  .then(response => {
    if (response.ok) {
      alert("Book added to My Book!");
      // Optionally redirect to MyBook page
      // window.location.href = "/myBook.html";
    } else {
      alert("Error adding to My Book");
    }
  })
  .catch(error => console.error("Error:", error));
}





   function deleteBook(id) {
  if (confirm("Are you sure you want to delete book ID " + id + "?")) {
    fetch("http://localhost:8080/Deletedata/" + id, {
      method: "DELETE"
    })
    .then(response => {
      if (response.ok) {
        alert("Book deleted successfully!");
        location.reload(); // 🔄 Refresh page after delete
      } else {
        alert("Error deleting book");
      }
    })
    .catch(error => {
      console.error("Error:", error);
      alert("Something went wrong!");
    });
  }
}

  

