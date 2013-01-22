#Creating Models (a.k.a. Entities) for your _Succint_ application

In _Succint_ you can create your models as simple java interfaces that extend the "Model" interface and declare Getter and setter methods for each column you need, in your model. See [conventions][conventions]. _Succinct_ supports the following return types for your column getters:

    boolean byte short int long float double BigDecimal java.sql.Date java.sql.Timestamp java.sql.Time String.  InputStream Reader

 
## Relationship getter to parent.

When a model stores reference to a parent model say Blah then in addition to the usual methods, 

    public int getBlahId()
    public void setBlahId(int blahId)

    //The following additional method can be defined to establish 
    //parental relationship from the model to its parent Blah. 
    public Blah getBlah()




## Relationship getter to child.

To establish relationship from a model to it child Blah, you would need to define an additional method:

        public List<Blah> getBlahs(); // In plural form.

and also ensure that parental relationship from Blah is established with the current model.



## Annotations
_Succint_ provides several annotations out of the box to be used on models, column getters and relationship getters. These annotations are processed at runtime to address common concerns such as defaulting, validations, security etc...

### Column Getter Annotations. 
The following annotations are available to be used on column getters.
<table>
<tr><th>Annotation</th><th>Purpose</th></tr>
<tr><td>@COLUMN_NAME</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@COLUMN_SIZE</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@DATA_TYPE</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@DECIMAL_DIGITS</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@IS_AUTOINCREMENT</td><td>To indicate if the column is auto generated. Used by Succinct internally for id column.</td></tr>
<tr><td>@IS_NULLABLE</td><td>To indicate if the column is nullable. columns with getters having primitive return types are implicity assumed IS_NULLABLE(false)</td></tr>

<tr><td>@COLUMN_DEF(StandardDefault.*)</td><td>For defaulting values while creating a new record</td></tr>
<tr><td>@IS_VIRTUAL</td><td>To indicate if the column must not be persisted in DB and is only a computed column. For such computed columns, you would need to put in an Impl Class in the same package that extends ModelInvocationHandler or one of its subclasses and have the logic put in there. You may also want to declare any local variables to store such values to prevent recompution on each call.</td></tr>
<tr><td>@PASSWORD</td><td>To indicate if the column is a password field and must be shown in ui as *****.</td></tr>
<tr><td>@HIDDEN</td><td>To hide this column in the UI. e.g. LOCK_ID column </td></tr>
<tr><td>@PROTECTED</td><td>To indicate that this column can be shown to users but must not be allowed editing its values. e.g. CREATED_AT timestamp that is internally managed.</td></tr>
<tr><td>@CONTENT_TYPE(MimeType.*)</td><td>Used to indicate type of objects stored in blob/clob columns whose getters return InputStream or Reader</td></tr>


<tr><td>@PARTICIPANT</td><td>To indicate if the column represents a particpant in a transactional entity. It is used for security purposes</td></tr>

<tr><td>@Enumeration("comma separated values")</td> <td>To validate if the column value is one the enumerated values</td></tr>
<tr><td>@ExactLength(integer)</td> <td>To validate if the column value is of length specified</td></tr>
<tr><td>@MaxLength(integer)</td> <td>To validate if the column value is of shorter length than the one specified</td></tr>
<tr><td>@RegEx("regex pattern")</td><td>To validate if a column value matches a regular expression.e.g @RegEx("[A-z|0-9]+@[A-z|0-9]+[.][A-z]+") may be used to validate  an email id simplistically</td></tr>
<tr><td>@IntegerRange(min=,max=)</td><td>To validate if an integer column value is between min and max value</td></tr>
<tr><td>@NumericRange(min=,max=)</td><td>To validate if a double column value is between min and max value</td></tr>
</table>

### Model Annotations 
The following annotations are available to be used on models.
<table>
<tr><th>Annotation</th><th>Purpose</th></tr>
<tr><td>@HAS_DESCRIPTION_COLUMN(COLUMN_NAME)</td><td>To indicate if the description column in a model is some thing other than "NAME". It is used by Succinct to decide what description to show while autocompleting a reference to this model in another model.</td></tr>
<tr><td>@IS_VIRTUAL</td><td>Extended models ([Click here to learn about extending models.](extendingmodels.md)) may be marked IS_VIRTUAL to provide alternate views to the same model.</td></tr>
<tr><td>@CONFIGURATION</td><td>To indicate if a model stores configuration data for an application. Models marked so are assumed to change less frequently and are cached at a JVM level.</td>
<tr><td>@TRANSACTION</td><td>To indicate if a model stores transaction data for an application. Models marked so are assumed to change  frequently and are not cached beyond a Transaction. Models by default are understood as transaction data.</td>
</table>


### Relationship getter annotations.
The following annotations are available to be used on relationship getter.

<table>
<tr><th>Annotation</th><th>Purpose</th></tr>
<tr><td>@CONNECTED_VIA("COLUMN_NAME")</td><td>Usable on related children getters, if the child has multiple references to the same parent. e.g. in a TransportOrder model, we may have columns origin_city_id and destination_city_id. If we wanted to have child relationships defined in city as getOutgoingOrders and getIncomingOrders, we could use this annotation with column_name as ORIGIN_CITY_ID and DESTINATION_CITY_ID respectively. </td></tr>
</table>

# Creating tables for your models.
_Succinct_ creates/alter tables by reflecting into models declared in packages listed under the property *swf.model.package.root* in [src/main/resources/config/swf.properies][swf_properties] at application deployment according to the usual [conventions][conventions].


# Visibility of models in the UI. 
Based on the model classes available in the application, _Succint_ automatically adds a menu item to manage each of these models. The default model views show fields in the order in which they are declared in the model.
        

# Where are models implemented? 
_Succinct_ uses the concept of dynamic proxies to implement Model interfaces. Generic InvocationHandler ModelInvocationHandler, provided out of the box keeps a reference to the dbRecord (an instance of the class Record that is _Succinct's_ representation of a database record) it is proxying and implements these features.

1. column\_getters, column\_setters
*  relationship\_getters. 
*  caching of configuration data at JVM Level. 
*  caching of transaction data at database Transaction level.

Proxy classes are instantiated in _Succint_ using the static method getProxy, on ModelInvocationHandler as follows:
        
        model.package.M m  = ModelInvocationHandler.getProxy(model.package.M.class, dbRecord); 

The above method creates an instance of ModelInvocationHandler that would handle all method invocations on m. For methods other than getters,setters or relationship getters, ModelInvocationHandler tries to complete the invocation by calling into an instance of model.package.MImpl (if it exists). 

MImpl is expected to either extend ModelImpl, ModelInvocationHandler or have a constructor that takes a **model.package.M** as a parameter. It is recommended to extend ModelImpl (a convenience subclass of ModelInvocationHandler) to avoid implementing *.equals* and other utility methods. 


## Implementing Virtual fields. 
Field getters marked @IS\_VIRTUAL, are not backed by db columns and would therefore require such getters to be implemented within the application. 

Lets see an example from a bug tracking application on how we could implement a virtual column called age on the "Bug" model. 



```java
public interface Bug extends Model { 
        @IS_VIRTUAL
        @PROTECTED
        public int getAgeInDays();
}
```
```java
import java.sql.Date;

import com.venky.core.date.DateUtils;
import com.venky.swf.db.table.Record;

public class BugImpl extends ModelImpl<Bug> {  //Note you don't have to implement Bug as the methods on Bug are invoked via Reflection on this Invocation handler.
        public BugImpl(Bug bug){ 
                super(bug);
        }

        //A system managed timestamp column, "created_at" is available on every Succinct model, we would use it to compute the age of a bug.
        public int getAgeInDays(){
                Bug bug = getProxy();
                return DateUtils.compareToMinutes(new Date(System.currentTimeMillis()) , bug.getCreatedAt()) / (60 * 24) ;
        }

}
```

Thats it! Now you should start seeing this computed column in the UI.


  [swf_properties]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/resources/config/swf.properties 
  [conventions]: conventions 
  
