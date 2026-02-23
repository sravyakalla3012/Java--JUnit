package assignment1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
public class TestStudentGradeCalculator 
{
	@Test
	public void testCalcualteAverageForMultipleMarks()
	{
		StudentGradeCalculator ref= new StudentGradeCalculator();
		ref.addMarks(70);
		ref.addMarks(70);
		ref.addMarks(70);
		ref.addMarks(70);
		double avg=ref.calculateAverage();
		assertEquals(70,avg);
	}
	//2. Ensure "PASS" is returned when average ≥ 40.  
	@Test
	public void testPassResult()
	{
		StudentGradeCalculator ref= new StudentGradeCalculator();
		ref.addMarks(40);
		ref.addMarks(40);
		// double avg=ref.calculateAverage(); // actual
		assertEquals("PASS",ref.getResult());
	}
  
}