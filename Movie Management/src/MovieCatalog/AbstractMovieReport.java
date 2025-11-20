package MovieCatalog;

import java.util.List;

public abstract class AbstractMovieReport {
//        public final void generateReport(List<Movie> movies) {
//            printHeader();
//            printBody(movies);
//            printFooter();
//        }
//        protected abstract void printHeader();
//        protected abstract void printBody(List<Movie> movies);
//        protected abstract void printFooter();

   public abstract void see();
//        System.out.println("Good");
//    }
   public abstract void review();//{
//        System.out.println("Excellent");
//    }
    public abstract void rating();

static class Examle{
        public  void see(){
            System.out.println("Good");
        }
        public void review(){
            System.out.println("Excellent");
        }
        public void rating(){
            System.out.println("9.0");
        }
}

    }