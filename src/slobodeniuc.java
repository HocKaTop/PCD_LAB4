import java.util.ArrayList;

    class Store {
        ArrayList<Integer> stockList=new ArrayList<Integer>();

        public synchronized void get(String str) {
            while (stockList.isEmpty()) {
                try {
                    wait();
                } catch (InterruptedException e) { }
            }
            System.out.println(str + " взял со склада: "+ stockList.getLast());
            stockList.remove(stockList.size()-1);

            if(!stockList.isEmpty()){
                System.out.print("На складе имеется " + stockList.size()+" единиц -> ");
                for(int odd : stockList){
                    System.out.print(odd+ " ");
                }
                System.out.println(" ");}
            else{
                System.out.println("Склад пуст");
            }
            notifyAll();
        }

        public synchronized void put(String str,int a, int b) {
            while (stockList.size()>=5) {
                try {
                    wait();
                } catch (InterruptedException e) { }
            }
            System.out.print(str + " поместил в хранилище два числа: ");
            stockList.add(a);
            System.out.print(stockList.get(stockList.size()-1)+", ");
            stockList.add(b);
            System.out.println(stockList.get(stockList.size()-1));
            if(stockList.size()!=0){
                System.out.print("На складе имеется " + stockList.size()+" единиц -> ");
                for(int odd : stockList){
                    System.out.print(odd+ " ");
                }
                System.out.println(" ");}
            else{
                System.out.println("Склад пуст");
            }
            notifyAll();
        }
    }

class Producer extends Thread{

    Store s;

    public Producer(Store s) {
        this.s = s;
    }
    @Override
    public void run() {
        int[] odd = new int[]{1,3,5,7,9,11,13,15,17,19};
        while(true){
            s.put(getName(), odd[(int)(Math.random()*9)], odd[(int)(Math.random()*9)]);
        }
    }
}

class Consumer extends Thread{

    Store s;
    public Consumer(Store s) {
        this.s = s;
    }
    @Override
    public void run() {
        int cons = 0;
        for(int i = 0; i < 2; i++){
            s.get(getName());
        }
        System.out.println(getName() + " взял 2 числа. Поток завершен");
    }
}
