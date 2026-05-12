public class worker implements Comparable<worker>{
    private String name;
    private Integer hoursWorked;

    public worker(String name, Integer hoursworked){
        this.name= name;
        this.hoursWorked = hoursworked;

    }

    @Override
    public String toString() {
       return this.name;
    }

    // @Override
    // public int compareTo(worker otherWorker) {
    //     if(this.hoursWorked > otherWorker.hoursWorked){
    //         return 1;
    //     }
    //     if(this.hoursWorked<otherWorker.hoursWorked){
    //         return -1;
    //     }
    //     return 0;
    // }
    // @Override
    // public int compareTo(worker otherWorker) {
    //     return this.hoursWorked -otherWorker.hoursWorked;
    // }
    @Override
    public int compareTo(worker otherWorker) {
        return this.hoursWorked.compareTo(otherWorker.hoursWorked);
    }

    
}
