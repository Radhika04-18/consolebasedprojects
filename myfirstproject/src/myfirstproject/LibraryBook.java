package myfirstproject;

public class LibraryBook {
	int bookid;
	String bookname;
	String authorname;
	int availablecopies;
	String libraryname;
	String librianName;
	void displaybookdetails(){
		System.out.println(bookid);
		System.out.println(bookname);
		System.out.println(authorname);
		System.out.println(availablecopies);
	}
	void displaylibrarydetails() {
		System.out.println("library:"+libraryname);
		System.out.println("librarian:"+librianname);
	}
	void changelibrian() {
		librianname="ramesh";
	}
	public static void main(String[]args) {
		LibraryBook b1=new LibraryBook();
		LibraryBook b2=new LibraryBook();
		b1.bookid=101;
		b1.bookname="java";
		b1.authorname="james";
		b1.availablecopies=5;
		b1.libraryname="hyderabad";
		b1.librianname="radhika";
		
		b2.bookid=102;
		b2.bookname="python";
		b2.authorname="Guido";
		b2.availablecopies=3;
		b2.libraryname="centrallibrary";
		b2.librarianName="Anitha";
		
		b1.displayLibraryDetails();
		b2.displayLibrarianDetails();
	}
}
		
		
		
		
		
		
		
		 
		
		
	}
	

}
