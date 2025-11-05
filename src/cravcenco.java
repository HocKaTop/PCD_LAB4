import java.util.ArrayList;

class CravcencoStore {
    ArrayList<String> stockList=new ArrayList<String>();

    public synchronized void get(String str) {
        while (stockList.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }

        String item = stockList.getLast();
        stockList.remove(stockList.size() - 1);

        String vowels = item.replaceAll("(?i)[^aeiouаеёиоуыэюя]", "");

        System.out.println(str + " взял со склада строку: " + item);
        System.out.println(str + " извлёк гласные: " + vowels);

        if (!stockList.isEmpty()) {
            System.out.print("На складе имеется " + stockList.size() + " единиц -> ");
            for (String s : stockList) System.out.print(s + " ");
            System.out.println();
        } else {
            System.out.println("Склад пуст");
        }
        notifyAll();
    }

    public synchronized void put(String str,String a, String b) {
        while (stockList.size()>=10) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }
        System.out.print(str + " поместил в хранилище две строки: ");
        stockList.add(a);
        System.out.print(stockList.get(stockList.size()-1)+", ");
        stockList.add(b);
        System.out.println(stockList.get(stockList.size()-1));
        if(!stockList.isEmpty()){
            System.out.print("На складе имеется " + stockList.size()+" единиц -> ");
            for(String letters : stockList){
                System.out.print(letters+ " ");
            }
            System.out.println(" ");}
        else{
            System.out.println("Склад пуст");
        }
        notifyAll();
    }
}

class CravcencoProducer extends Thread{

    CravcencoStore s;

    public CravcencoProducer(CravcencoStore s) {
        this.s = s;
    }
    @Override
    public void run() {
        String[] words ={"aboba","programare","java","battlefield","playstation"};
        while(true){
            String a = words[(int)(Math.random()* words.length)];
            String b = words[(int)(Math.random()* words.length)];
            s.put(getName(),a, b);
        }
    }
}

class CravcencoConsumer extends Thread{

    CravcencoStore s;
    public CravcencoConsumer(CravcencoStore s) {
        this.s = s;
    }
    @Override
    public void run() {
        int cons = 0;
        for(int i = 0; i < 3; i++){
            s.get(getName());
        }
        System.out.println(getName() + " взял 3 буквы. Поток завершен");
    }
}
