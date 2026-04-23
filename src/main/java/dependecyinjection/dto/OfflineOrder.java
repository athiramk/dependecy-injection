package dependecyinjection.dto;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Lazy
@Component
//@Primary
@Qualifier("OfflineOrderName")
public class OfflineOrder implements Order {
	
	public OfflineOrder() {
		System.out.println("Offline Order bean created");
	}

}
