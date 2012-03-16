package my.group.db.model;

import java.util.List;

import com.venky.swf.db.model.Model;

public interface City extends Model{
	public String getName();
	public void setName(String name);
	
	public List<Contact> getContacts(); // Relationship getter tells SWF that contact table has a reference to this model's id column and this method would list all contacts in current city. 
}
