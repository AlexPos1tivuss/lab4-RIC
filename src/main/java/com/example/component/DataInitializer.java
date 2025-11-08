
package com.example.component;

import com.example.entity.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        // Добавляем 5 пользователей в базу данных
        
        // 1. Себя (замените на ваши данные)
        User user1 = new User(
            "Иван", 
            "Иванов", 
            "ivan.ivanov@example.com", 
            LocalDate.of(1990, 5, 15),
            "+7-900-123-45-67"
        );
        
        // 2. Второй пользователь
        User user2 = new User(
            "Мария", 
            "Петрова", 
            "maria.petrova@example.com", 
            LocalDate.of(1992, 8, 22),
            "+7-901-234-56-78"
        );
        
        // 3. Третий пользователь
        User user3 = new User(
            "Алексей", 
            "Сидоров", 
            "alexey.sidorov@example.com", 
            LocalDate.of(1988, 12, 10),
            "+7-902-345-67-89"
        );
        
        // 4. Четвертый пользователь
        User user4 = new User(
            "Елена", 
            "Козлова", 
            "elena.kozlova@example.com", 
            LocalDate.of(1995, 3, 8),
            "+7-903-456-78-90"
        );
        
        // 5. Пятый пользователь
        User user5 = new User(
            "Дмитрий", 
            "Волков", 
            "dmitry.volkov@example.com", 
            LocalDate.of(1987, 11, 25),
            "+7-904-567-89-01"
        );
        
        userService.createUser(user1);
        userService.createUser(user2);
        userService.createUser(user3);
        userService.createUser(user4);
        userService.createUser(user5);
        
        System.out.println("Добавлено 5 пользователей в базу данных");
    }
}
