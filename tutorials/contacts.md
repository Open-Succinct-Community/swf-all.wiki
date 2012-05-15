# Writing applications using SWF.

In learning to use a framework, an example is often probably the best way to
learn. In this article, we will see how to create an application to manage
personal contacts.

Before you start you need to have the following:

  1. Maven >= 3.0.4 
  2. Eclipse maven plugin m2e 

## Creating an swf application project using swf archetype

Run the following command to create the application folder

mvn archetype:generate -DarchetypeGroupId=com.github.venkatramanm.swf-all
-DarchetypeArtifactId=swf-archetype -DarchetypeVersion=&lt;check latest version&gt;
-DgroupId=my.group -DartifactId=contacts -Dversion=1.0-SNAPSHOT

A folder called contacts is created in the directory where you ran the last
command.

In Eclipse create a new java project pointing to this newly created folder
contacts. m2e takes care of configuring your project correctly.

## Creating models.

Under "src/main/java", Navigate to my.group.db.model package.

[Sample.java](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/java/my/group/db/model/Sample.java) file contains instructions on how to create models. You could use this file as reference and delete it later.

Let us create model [City](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/java/my/group/db/model/City.java) with just one column called NAME.

```java
package my.group.db.model;

import java.util.List;

import com.venky.swf.db.model.Model;

public interface City extends Model{
	public String getName();
	public void setName(String name);
	
	public List<Contact> getContacts(); // Relationship getter tells SWF that contact table has a reference to this model's id column and this method would list all contacts in current city. 
}
```

  * Note: The column\_name , "NAME" is special. It is what you would see in autocomplete of cities in other models that store reference to the city. It is however, possible to change the column\_name to be used for autocomplete by marking the model class with the @HAS_DESCRIPTION_COLUMN("SOME\_COLUMN\_NAME") annotation. 

Let us now create model [Contact](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/java/my/group/db/model/Contact.java) with 3 columns NAME , PHONE_NUMBER and CITY_ID.

```java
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
```
The relationship getters in both models link the 2 models from both sides.

## Bring up the application.

mvn compile exec:java -Dexec.mainClass="com.venky.swf.JettyServer"

You will now see the application up on port 8080 (which could be changed by
setting environment variable PORT=8081 or what ever)

Navigate on your favourite browser to the application [url](http://localhost:8080/) and login as
root/root ( Default administrator user )

You will see application menu as follows:

![](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/menu.png)

Under menu Manage, you will see entries for our new models Contact and City.

### Viewing lists

Click on Manage -> City,

### Creating a city

Click on ![](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/blank.png) to create new City. Enter name of a city in which one of your
contacts recides and submit. The application would return to the list screen
and show the city you just created in the list.

## Creating a Contact.

As explained above Navigate to Manage -> Contacts , click of ![](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/blank.png) to create
a new Contact.

Enter the Name and PhoneNumber of your contact.

Now just type the first letter of the city to activate autosuggestion of
cities. Select the city form the selection and press Submit. The application
returns to the list screen and shows the contact you just created.

### Viewing , modifying , deleting or cloning a contact

Click on ![](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/show.png) to view details of a contact. 

Click on ![](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/destroy.png) to destroy(delete) a contact. 

Click on ![](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/edit.png) to edit details of a contact. 

Click on ![](https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/clone.png) to create another contact with the chosen contact as template.

### Viewing all contacts in a city.

If you go back to the Cities list page from menu and View details of a city,
you would see all contacts that live in this city. 

#### Creating contacts within this city.
If you create contacts from this city detail page, the city will be defaulted for the new contact.


