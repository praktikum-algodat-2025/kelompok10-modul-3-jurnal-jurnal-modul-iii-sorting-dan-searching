public class ProductSystem {
    private ProductNode head;

    public ProductSystem() {
        this.head = null;
    }

    // Menambahkan produk baru ke akhir linkedlist
    public void addProduct(String namaProduk, int harga, double rating) {
        Product newProduct = new Product(namaProduk, harga, rating);
        ProductNode newNode = new ProductNode(newProduct);

        if (head == null) {
            head = newNode;
        } else {
            ProductNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Linear Search
    public Product linearSearch(String targetName) {
        ProductNode current = head;
        while (current != null) {
            if (current.data.getNamaProduk().equalsIgnoreCase(targetName)) {
                return current.data;
            }
            current = current.next;
            
        }
        return null; // Tidak ditemukan
    }

    // Binary Search (menggunakan linear search karena linked list tidak cocok untuk binary search)
    public Product binarySearch(String targetName) {
        return linearSearch(targetName); 
    }

    // Bubble Sort Ascending berdasarkan nama
    public void bubbleSortByNameAsc() {
        if (head == null || head.next == null) return;
        
        boolean swapped;
        do {
            swapped = false;
            ProductNode current = head;
            ProductNode previous = null;
            
            while (current.next != null) {
                ProductNode nextNode = current.next;
                // Compare nama produk
                if (current.data.getNamaProduk().compareToIgnoreCase(nextNode.data.getNamaProduk()) > 0) {
                    // Swap nodes
                    if (previous == null) {
                        head = nextNode;
                    } else {
                        previous.next = nextNode;
                    }
                    current.next = nextNode.next;
                    nextNode.next = current;
                    swapped = true;
                }
                previous = current;
                current = nextNode;
            }
        } while (swapped);
    }

    // Selection Sort Descending berdasarkan nama
    public void selectionSortByNameDesc() {
        if (head == null || head.next == null) return;
        
        ProductNode current = head;
        while (current != null) {
            ProductNode maxNode = current;
            ProductNode temp = current.next;
            
            // Cari node dengan nama terbesar
            while (temp != null) {
                if (temp.data.getNamaProduk().compareToIgnoreCase(maxNode.data.getNamaProduk()) > 0) {
                    maxNode = temp;
                }
                temp = temp.next;
            }
            
            // Swap data antara current dan maxNode
            if (maxNode != current) {
                Product tempData = current.data;
                current.data = maxNode.data;
                maxNode.data = tempData;
            }
            
            current = current.next;
        }
    }

    // Bubble Sort Ascending berdasarkan harga
    public void bubbleSortByPriceAsc() {
        if (head == null || head.next == null) return;
        
        boolean swapped;
        do {
            swapped = false;
            ProductNode current = head;
            ProductNode previous = null;
            
            while (current.next != null) {
                ProductNode nextNode = current.next;
                // Compare harga
                if (current.data.getHarga() > nextNode.data.getHarga()) {
                    // Swap nodes
                    if (previous == null) {
                        head = nextNode;
                    } else {
                        previous.next = nextNode;
                    }
                    current.next = nextNode.next;
                    nextNode.next = current;
                    swapped = true;
                }
                previous = current;
                current = nextNode;
            }
        } while (swapped);
    }

    // Selection Sort Descending berdasarkan harga
    public void selectionSortByPriceDesc() {
        if (head == null || head.next == null) return;
        
        ProductNode current = head;
        while (current != null) {
            ProductNode maxNode = current;
            ProductNode temp = current.next;
            
            // Cari node dengan harga terbesar
            while (temp != null) {
                if (temp.data.getHarga() > maxNode.data.getHarga()) {
                    maxNode = temp;
                }
                temp = temp.next;
            }
            
            // Swap data antara current dan maxNode
            if (maxNode != current) {
                Product tempData = current.data;
                current.data = maxNode.data;
                maxNode.data = tempData;
            }
            
            current = current.next;
        }
    }

    // Bubble Sort Ascending berdasarkan rating
    public void bubbleSortByRatingAsc() {
        if (head == null || head.next == null) return;
        
        boolean swapped;
        do {
            swapped = false;
            ProductNode current = head;
            ProductNode previous = null;
            
            while (current.next != null) {
                ProductNode nextNode = current.next;
                // Compare rating
                if (current.data.getRating() > nextNode.data.getRating()) {
                    // Swap nodes
                    if (previous == null) {
                        head = nextNode;
                    } else {
                        previous.next = nextNode;
                    }
                    current.next = nextNode.next;
                    nextNode.next = current;
                    swapped = true;
                }
                previous = current;
                current = nextNode;
            }
        } while (swapped);
    }

    // Selection Sort Descending berdasarkan rating
    public void selectionSortByRatingDesc() {
        if (head == null || head.next == null) return;
        
        ProductNode current = head;
        while (current != null) {
            ProductNode maxNode = current;
            ProductNode temp = current.next;
            
            // Cari node dengan rating terbesar
            while (temp != null) {
                if (temp.data.getRating() > maxNode.data.getRating()) {
                    maxNode = temp;
                }
                temp = temp.next;
            }
            
            // Swap data antara current dan maxNode
            if (maxNode != current) {
                Product tempData = current.data;
                current.data = maxNode.data;
                maxNode.data = tempData;
            }
            
            current = current.next;
        }
    }

    // Method untuk membuat salinan linked list
    public ProductSystem copy() {
        ProductSystem newList = new ProductSystem();
        ProductNode current = head;
        while (current != null) {
            newList.addProduct(current.data.getNamaProduk(), 
                             current.data.getHarga(), 
                             current.data.getRating());
            current = current.next;
        }
        return newList;
    }

    public void printAllProducts() {
        System.out.println("Nama Produk                       | Harga      | Rating");
        System.out.println("----------------------------------|------------|-------");
        ProductNode current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println();
    }
}