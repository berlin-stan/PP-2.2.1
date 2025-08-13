package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
   public static void main(String[] args) {
      AnnotationConfigApplicationContext context =
              new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.deleteAllUsers();

      // Создаем машины
      Car car1 = new Car("Toyota", 123);
      Car car2 = new Car("BMW", 456);
      Car car3 = new Car("Audi", 789);

      User user1 = new User("User1", "Lastname1", "user1@mail.ru");
      user1.setCar(car1);
      car1.setUser(user1);
      userService.add(user1);

      User user2 = new User("User2", "Lastname2", "user2@mail.ru");
      user2.setCar(car2);
      car2.setUser(user2);
      userService.add(user2);

      userService.add(new User("User3", "Lastname3", "user3@mail.ru"));
      userService.add(new User("User4", "Lastname4", "user4@mail.ru"));

      System.out.println("All users:");
      userService.listUsers().forEach(user -> {
         System.out.println("Id = " + user.getId());
         System.out.println("First Name = " + user.getFirstName());
         System.out.println("Last Name = " + user.getLastName());
         System.out.println("Email = " + user.getEmail());
         if (user.getCar() != null) {
            System.out.println("Car = " + user.getCar().getModel() + " " + user.getCar().getSeries());
         }
         System.out.println();
      });

      System.out.println("\nSearching for user with car BMW 456:");
      User foundUser = userService.getUserByCarModelAndSeries("BMW", 456);
      System.out.println("Found user: " + foundUser.getFirstName() + " " + foundUser.getLastName() +
              " | Car: " + foundUser.getCar().getModel() + " " + foundUser.getCar().getSeries());

      context.close();
   }
}