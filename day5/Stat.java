package day5;
                    
// generic class Stat
public class Stat <T extends Number>{
    T [] obj;

    public Stat(T[] obj) {
        this.obj = obj;
    }
     
    public double getAverage(){
        double total = 0.0;
        for(T item:obj){
            total +=item.doubleValue();
        }
        return total/obj.length;
    }
    public static void main(String[] args) {
        Integer [] iarr = {1,2,3,4,5,6,7};
        Double [] darr = {1.1,2.1,3.1,4.1,5.1,6.1,7.1};

        Stat<Integer> iobj = new Stat<Integer>(iarr);
        System.out.println(iobj.getAverage());
        Stat<Double> dobj = new Stat<Double>(darr);
        System.out.println(dobj.getAverage());
    }

}
