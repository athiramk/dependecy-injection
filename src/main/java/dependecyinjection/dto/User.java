package dependecyinjection.dto;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class User {
	
	
	Order order;
	
	Invoice invoice;
	
	public User(@Qualifier("OnlineOrderName") Order order, Invoice invoice) {
		this.order = order;
		this.invoice = invoice;
		System.out.println("User bean created with order and invoice");
	}
	

}
