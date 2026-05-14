package pu.fmi.webprogramming.service;

import org.springframework.stereotype.Component;

import pu.fmi.webprogramming.model.Courier;
import pu.fmi.webprogramming.model.Customer;
import pu.fmi.webprogramming.model.Delivery;
import pu.fmi.webprogramming.model.Warehouse;

import java.time.LocalDateTime;
import java.util.Objects;

@Component
public class DeliveryEstimator {

  public LocalDateTime estimateArrivalTime(Delivery delivery) {
	  int days = 0;
	  
	  //ползвах localDateTime.now в началото, но това е грешка, изминава време докато минат изчисленията и тестовете падаха
	  LocalDateTime deliveryTime = delivery.getCreatedAt();
	  String custCity = delivery.getCustomer().getCity();
	  String wareCity = delivery.getWarehouse().getCity();
	  Courier courier = delivery.getCourier();

    // В Delivery е добавено ново поле LocalDateTime estimatedArrivalAt
    // Този метод се използва в createDelivery на DeliveryService
	  
	  

    // TODO: Довършване на имплементацията за изчисляване на очаквана дата на доставка
    // * Провери дали градовете на склада и клиента съвпадат:
    //   → При съвпадащи градове:
    //     - очаквана дата на доставка трябва да е 1 ден след датата на създаване на доставка
    //   → При различни градове между склада и този на клиента:
    //     - очаквана дата на доставка трябва да е 3 дни след датата на създаване на доставка
    //
    // * Провери и наличността на куриер:
    //   → Ако няма назначен куриер:
    //     - Добави още 2 дни закъснение към вече изчислената дата
    //
    // ВАЖНО:
    // * Всички предоставени Unit тестове (DeliveryServiceTest) трябва да минават успешно
    // * Не променяйте тестовете
    // * Не променяйте сигнатурата на метода
	  
	  
	  
	  
	//  Objects.equals(delivery, delivery);
	//по принцип ако те си сочат към една референция в хиипа, няма проблем, че ги сравнявам по референция,
	  // но ако трябва да ги проверя като стойност, ако са две отделни референци към два различни обекта в хиипа ще ползвам objects.equals
	  
	  if(Objects.equals(wareCity, custCity) ) { days = 1;}
	  else { days = 3;}
	  
	  //if(delivery.getCustomer() == null || delivery.getWarehouse() == null) {days = 3;}
	  
//	 if(Objects.equals(delivery.getCustomer().getCity(), delivery.getWarehouse().getCity())){ days = 1;}
//     else { days = 3;}
//	 
    // if(!Objects.equals(delivery.getCustomer().getCity(), delivery.getWarehouse().getCity())){ days = 3;}
	  
	  if(courier == null) { days+=2;}
	  
	  
	   return deliveryTime.plusDays(days);
	  
  //  return null;
  }
}
