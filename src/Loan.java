import java.time.LocalDate;

public class Loan {
    private String loanId;
    private Book book;
    private Member member;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private boolean returned = false;

    public void borrowBook() {
        if (book==null) {
            System.out.println("no book assigned");
            return;
        }

        if(!book.isAvailable()){
            system.out.println ("Book is already borrowed");
            return;
        }



        book.setAvailable(false);
        loanDate = LocalDate.now();
        dueDate = loanDate.plusDays(14);
    }

    public void returnBook() {
        if(book !=null){
        returned = true;
        book.setAvailable(true);
        }
    }

    public boolean isOverdue() {
        return !returned && dueDate !=null && LocalDate.now().isAfter(dueDate);
    }
}
