package collection;

public class Books {
	String title;
	String author;
	int IssueNo;
	Books(String title,String author,int IssueNo){
		this.title=title;
		this.author=author;
		this.IssueNo=IssueNo;
	}
	@Override
	public String toString() {
		return "Books [title=" + title + ", author=" + author + ", IssueNo=" + IssueNo + "]";
	}
	

}
