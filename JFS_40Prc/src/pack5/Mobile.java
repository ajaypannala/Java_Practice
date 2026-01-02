package pack5;

import java.util.Objects;

public class Mobile {
	String name="Redmi";
	double price=10000;
	@Override
	public String toString() {
		return "Mobile [name=" + name + ", price=" + price + "]";
	}
	@Override 
	public int hashCode() {
		return Objects.hash(name, price);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mobile other = (Mobile) obj;
		return Objects.equals(name, other.name)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price);
	}
	

}
