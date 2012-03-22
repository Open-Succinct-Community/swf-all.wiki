package my.group.db.model;

import com.venky.swf.db.annotations.column.COLUMN_SIZE;
import com.venky.swf.db.annotations.column.validations.ExactLength;
import com.venky.swf.db.annotations.column.validations.RegEx;
import com.venky.swf.db.model.Model;

public interface Contact extends Model{
	public String getName();
	public void setName(String name);
	
	@COLUMN_SIZE(13)
	@RegEx("\\+[0-9]+") //Ensures that it starts with + and all other characters are numbers.
	@ExactLength(13) // Ensures that user types in 13 characters in all in a phone field.
	public String getPhoneNumber();
	public void setPhoneNumber(String phonenumber);

	public Integer getCityId();   // Reference to city in which the contact stays. 
								  // Return type could be int too which would also implicitly 
								// mean that city id is not nullable. 
	public void setCityId(Integer cityId);
	public City getCity();    // Relationship getter Telling SWF that cityId points to id in Model City. 
	
}
