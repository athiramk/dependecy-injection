package dependecyinjection.dto;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Lazy
@Component
@Qualifier("OnlineOrderName")
public class OnlineOrder implements Order {
	
	public OnlineOrder() {
		System.out.println("Online Order bean created");
	}

}
