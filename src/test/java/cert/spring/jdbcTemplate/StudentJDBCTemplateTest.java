package cert.spring.jdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import com.exploit.jdbc.StudentJDBCTemplate;

public class StudentJDBCTemplateTest {
	
	@Mock
	JdbcTemplate jdbcTemplate;
	
	@Test
	public void whenMockJdbcTemplate_thenReturnCorrectStudentCount() {
		
		StudentJDBCTemplate studentJDBCTemplate=new StudentJDBCTemplate();
		ReflectionTestUtils.setField(studentJDBCTemplate, "jdbcTemplate", jdbcTemplate);
		Mockito.when(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM Student", Integer.class)).thenReturn(4);
		assertEquals(4, studentJDBCTemplate.countStudents());
	}

}
