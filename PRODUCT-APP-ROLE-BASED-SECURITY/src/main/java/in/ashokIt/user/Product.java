package in.ashokIt.user;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
@Table(name="Product")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pid;
	
	@NotBlank(message= "Name is mandatory")
	@Size(min=3,max=15,message="Name should have only 3 to 15 character")
	private String name;
	
	@NotNull(message= "Price is mandatory")
	@Positive(message="price should be positive")
	private Integer price;
	
	@NotNull(message="Quantity is mandatory")
	@Positive(message="quantity should be positive")
	private Integer qty;
}	
