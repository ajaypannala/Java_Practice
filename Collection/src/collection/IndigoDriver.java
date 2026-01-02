package collection;

public class IndigoDriver {

	public static void main(String[] args) {
		Indigo i=new Indigo("65E980","hyd");
		i.bookingSeat("Ajay");
		i.bookingSeat("raju");
		i.bookingSeat("uday");
		i.bookingSeat("shiva");
		i.showDetails();
		i.cancelSeat("shiva");
		i.showDetails();
		// TODO Auto-generated method stub

	}

}
//desing a library management system
//create a class book with attributes title,author,copies;
//if some one trys to borrow a book when no copies are throw a custom exception Booknot available;
//if books are available give proprer message of borrowing sucessful and decrese copies available of books;
//note; library will have many books;
//1: each book will have title
