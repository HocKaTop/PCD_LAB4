import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.println("Выберите вариант: 1) Слободенюк 2)Кравченко");
        switch (sc.nextInt()) {
            case 1:
                Store store = new Store();
                Producer p1 = new Producer(store);
                p1.setDaemon(true);
                p1.setName("Производитель №1");

                Producer p2 = new Producer(store);
                p2.setDaemon(true);
                p2.setName("Производитель №2");

                Producer p3 = new Producer(store);
                p3.setDaemon(true);
                p3.setName("Производитель №3");

                Consumer c1 = new Consumer(store);
                c1.setName("Потребитель №1");

                Consumer c2 = new Consumer(store);
                c2.setName("Потребитель №2");

                Consumer c3 = new Consumer(store);
                c3.setName("Потребитель №3");

                Consumer c4 = new Consumer(store);
                c4.setName("Потребитель №4");

                p1.start();
                p2.start();
                p3.start();
                c1.start();
                c2.start();
                c3.start();
                c4.start();
                while(c1.isAlive() || c2.isAlive() || c3.isAlive() || c4.isAlive()){ }
                System.out.println("Все потоки завершены");
                break;
                case 2:
                    CravcencoStore s = new CravcencoStore();
                    CravcencoProducer cp1 = new CravcencoProducer(s);
                    cp1.setDaemon(true);
                    cp1.setName("Производитель №1");
                    CravcencoProducer cp2 = new CravcencoProducer(s);
                    cp2.setDaemon(true);
                    cp2.setName("Производитель №2");
                    CravcencoProducer cp3 = new CravcencoProducer(s);
                    cp3.setDaemon(true);
                    cp3.setName("Производитель №3");
                    CravcencoProducer cp4 = new CravcencoProducer(s);
                    cp4.setDaemon(true);
                    cp4.setName("Производитель №4");
                    CravcencoConsumer cc1 = new CravcencoConsumer(s);
                    cc1.setName("Потребитель №1");
                    CravcencoConsumer cc2 = new CravcencoConsumer(s);
                    cc2.setName("Потребитель №1");
                    CravcencoConsumer cc3 = new CravcencoConsumer(s);
                    cc3.setName("Потребитель №1");

                    cp1.start();
                    cp2.start();
                    cp3.start();
                    cp4.start();
                    cc1.start();
                    cc2.start();
                    cc3.start();
                    while(cc1.isAlive() || cc2.isAlive() || cc3.isAlive()){ }
                    System.out.println("Все потоки завершены");
        }

    }
}
