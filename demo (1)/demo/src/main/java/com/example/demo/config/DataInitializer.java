package com.example.demo.config;

import com.example.demo.model.Client;
import com.example.demo.model.Order;
import com.example.demo.model.Trainer;
import com.example.demo.model.Inventory;
import com.example.demo.repository.ClientRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.TrainerRepository;
import com.example.demo.repository.InventoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final TrainerRepository trainerRepository;
    private final OrderRepository orderRepository;
    private final InventoryRepository inventoryRepository; // Додали репозиторій інвентарю

    public DataInitializer(ClientRepository cr, TrainerRepository tr, OrderRepository or, InventoryRepository ir) {
        this.clientRepository = cr;
        this.trainerRepository = tr;
        this.orderRepository = or;
        this.inventoryRepository = ir;
    }

    @Override
    public void run(String... args) {
        // Якщо база порожня - наповнюємо її (спрацьовує при кожному запуску для in-memory бази)
        if (trainerRepository.count() == 0) {

            // 1. СТВОРЕННЯ ТРЕНЕРІВ
            Trainer t1 = new Trainer(); t1.setFullName("Василь Вірастюк"); t1.setSpecialization("Важка атлетика"); t1.setRating(5.0);
            Trainer t2 = new Trainer(); t2.setFullName("Олександр Усик"); t2.setSpecialization("Бокс"); t2.setRating(4.9);
            Trainer t3 = new Trainer(); t3.setFullName("Аніта Луценко"); t3.setSpecialization("Фітнес"); t3.setRating(4.8);
            trainerRepository.saveAll(List.of(t1, t2, t3));

            // 2. СТВОРЕННЯ КЛІЄНТІВ
            Client c1 = new Client(); c1.setFullName("Олексій (Курсант)"); c1.setEmail("leha@ldubs.edu.ua"); c1.setPhone("0991112233"); c1.setActive(true);
            c1.setTrainer(t1); // Закріплюємо Вірастюка

            Client c2 = new Client(); c2.setFullName("Степан Гіга"); c2.setEmail("stepan@mail.com"); c2.setPhone("0990000001"); c2.setActive(true);
            c2.setTrainer(t2); // Закріплюємо Усика

            // Інші клієнти (без тренера)
            Client c3 = new Client(); c3.setFullName("Іван Франко"); c3.setEmail("ivan@mail.com"); c3.setPhone("0990000002"); c3.setActive(true);
            Client c4 = new Client(); c4.setFullName("Ліна Костенко"); c4.setEmail("lina@mail.com"); c4.setPhone("0990000003"); c4.setActive(true);
            Client c5 = new Client(); c5.setFullName("Тарас Шевченко"); c5.setEmail("taras@mail.com"); c5.setPhone("0990000004"); c5.setActive(true);

            clientRepository.saveAll(List.of(c1, c2, c3, c4, c5));
            // 3. СТВОРЕННЯ АБОНЕМЕНТІВ
            Order o1 = new Order(); o1.setClient(c1); o1.setMembershipType("Абонемент на рік"); o1.setPrice(5000.0);
            o1.setStartDate(LocalDate.now()); o1.setEndDate(LocalDate.now().plusDays(365)); o1.setStatus(Order.Status.ACTIVE);

            Order o2 = new Order(); o2.setClient(c2); o2.setMembershipType("Абонемент на місяць"); o2.setPrice(500.0);
            o2.setStartDate(LocalDate.now().minusDays(10)); o2.setEndDate(LocalDate.now().plusDays(20)); o2.setStatus(Order.Status.ACTIVE);

            orderRepository.saveAll(List.of(o1, o2));

            // 4. СТВОРЕННЯ ІНВЕНТАРЮ (НОВИЙ БЛОК)
            // Кардіо зона
            Inventory i1 = new Inventory(); i1.setEquipmentName("Бігова доріжка Matrix T-1"); i1.setGymZone("Кардіо зона"); i1.setLastMaintenanceDate(LocalDate.now().minusMonths(1));
            Inventory i2 = new Inventory(); i2.setEquipmentName("Бігова доріжка Matrix T-2"); i2.setGymZone("Кардіо зона"); i2.setLastMaintenanceDate(LocalDate.now().minusMonths(1));
            Inventory i3 = new Inventory(); i3.setEquipmentName("Орбітрек Precor"); i3.setGymZone("Кардіо зона"); i3.setLastMaintenanceDate(LocalDate.now().minusDays(15));
            Inventory i4 = new Inventory(); i4.setEquipmentName("Велотренажер Concept2"); i4.setGymZone("Кардіо зона"); i4.setLastMaintenanceDate(LocalDate.now().minusDays(10));

            // Вільні ваги
            Inventory i5 = new Inventory(); i5.setEquipmentName("Машина Сміта (Силова рама)"); i5.setGymZone("Вільні ваги"); i5.setLastMaintenanceDate(LocalDate.now().minusMonths(2));
            Inventory i6 = new Inventory(); i6.setEquipmentName("Лава для жиму лежачи (Горизонтальна)"); i6.setGymZone("Вільні ваги"); i6.setLastMaintenanceDate(LocalDate.now().minusDays(5));
            Inventory i7 = new Inventory(); i7.setEquipmentName("Кросовер багатофункціональний"); i7.setGymZone("Вільні ваги"); i7.setLastMaintenanceDate(LocalDate.now().minusMonths(3));
            Inventory i8 = new Inventory(); i8.setEquipmentName("Гантельний ряд (1-10 кг)"); i8.setGymZone("Вільні ваги"); i8.setLastMaintenanceDate(LocalDate.now().minusDays(20));
            Inventory i9 = new Inventory(); i9.setEquipmentName("Гантельний ряд (12-32 кг)"); i9.setGymZone("Вільні ваги"); i9.setLastMaintenanceDate(LocalDate.now().minusDays(20));

            // Кросфіт
            Inventory i10 = new Inventory(); i10.setEquipmentName("Рама для присідань (Power Rack)"); i10.setGymZone("Кросфіт"); i10.setLastMaintenanceDate(LocalDate.now().minusMonths(1));
            Inventory i11 = new Inventory(); i11.setEquipmentName("Гребний тренажер Concept2"); i11.setGymZone("Кросфіт"); i11.setLastMaintenanceDate(LocalDate.now().minusDays(2));
            Inventory i12 = new Inventory(); i12.setEquipmentName("Тумба для стрибків (Пліобокс)"); i12.setGymZone("Кросфіт"); i12.setLastMaintenanceDate(LocalDate.now().minusDays(50));
            Inventory i13 = new Inventory(); i13.setEquipmentName("Бойові канати для кросфіту"); i13.setGymZone("Кросфіт"); i13.setLastMaintenanceDate(LocalDate.now().minusDays(12));

            // Групові заняття
            Inventory i14 = new Inventory(); i14.setEquipmentName("Килимки для фітнесу (15 шт)"); i14.setGymZone("Групові заняття"); i14.setLastMaintenanceDate(LocalDate.now().minusDays(5));
            Inventory i15 = new Inventory(); i15.setEquipmentName("Фітболи (10 шт)"); i15.setGymZone("Групові заняття"); i15.setLastMaintenanceDate(LocalDate.now().minusDays(8));
            Inventory i16 = new Inventory(); i16.setEquipmentName("Степ-платформи (15 шт)"); i16.setGymZone("Групові заняття"); i16.setLastMaintenanceDate(LocalDate.now().minusDays(18));

            inventoryRepository.saveAll(List.of(i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16));
        }
    }
}