package NewPackageTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestngFramework {
	
	@Test
	
	public void AssertCompare(){
		String ExpectedValue = "Hello";
		String ActualValue = "HelloTest";
		Assert.assertEquals(ActualValue, ExpectedValue, "Titel is mismatched");
		System.out.println("String Compare");
	}
	
	@Test(priority =1,groups =("CompareGroups"))
	public void CompareValue(){
		int ExpValue = 10;
		int Actalue = 10;
		Assert.assertEquals(ExpValue, Actalue, "Value is matched");
		System.out.println("Int Compare");
	}
	
	@Test(priority =2,groups =("CompareGroups"))
	public void Hello1() {
		System.out.println("Test1");
	}
	
	@Test(priority =3,enabled = true)
	public void Hello2() {
		System.out.println("Test2");
	}
	@Test(priority =4, dependsOnMethods = "Hello2")
	public void Hello3() {
		System.out.println("Test3");
	}
	@Test(priority =5)
	public void Hello6() {
		System.out.println("Test4");
	}
	@Test(priority =6,enabled = false)
	public void Hello5() {
		System.out.println("Test5");
	}
	
	
	
}
