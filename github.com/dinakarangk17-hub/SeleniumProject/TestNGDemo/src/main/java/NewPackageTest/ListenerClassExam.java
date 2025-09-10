package NewPackageTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenerClass.class)
public class ListenerClassExam {
	
	@Test
	public void CheckMethod () {
		System.out.println("Test Check 1st Method");
	}
	@Test
	public void CheckMethodTest () {
		System.out.println("Test Check 2nd Method");
	}
}
