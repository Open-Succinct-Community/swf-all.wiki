#Creating Models (a.k.a. Entities) for your _Succint_ application

In _Succint_ you can create your models as simple java interfaces that extend the "Model" interface and declare Getter and setter methods for each column you need, in your model. See [conventions][conventions]. _Succinct_ supports the following return types for your column getters:

        boolean 
        byte
        short 
        int 
        long 
        float
        double
        BigDecimal 
        java.sql.Date
        java.sql.Timestamp
        java.sql.Time 
        String. 
        InputStream 
        Reader

## Relationship getter to parent.

If a model stores reference to a parent model say Blah then in addition to the usual methods, 

        public int getBlahId()
        public void setBlahId(int blahId)

the following additional method 

        public Blah getBlah()

can be defined to establish the parental relationship from the model to its parent Blah. 


## Relationship getter to child.

To establish relationship from a model to it child Blah, you would need to define an additional method:

        public List<Blah> getBlahs(); // In plural form.

and also ensure that parental relationship from Blah is established with the current model.



## Annotations
_Succint_ addresses several common concerns such as defaulting, validations etc... if Model interfaces, column getters and relationship getters are Annotated appropriately.

### Column Getter Annotations. 
The following annotations are available to be used on column getters.
<table>
<tr><th>Annotation</th><th>Purpose</th></tr>
<tr><td>@COLUMN\_NAME</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@COLUMN\_SIZE</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@DATA\_TYPE</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@DECIMAL\_DIGITS</td><td>To alter framework defaults while creating table</td></tr>
<tr><td>@IS_AUTOINCREMENT</td><td>To indicate if the column is auto generated. Used by Succinct internally for id column.</td></tr>
<tr><td>@IS\_NULLABLE</td><td>To indicate if the column is nullable. columns with getters having primitive return types are implicity assumed IS\_NULLABLE(false)</td></tr>

<tr><td>@COLUMN_DEF(StandardDefault.*)</td><td>For defaulting values while creating a new record</td></tr>
<tr><td>@IS\_VIRTUAL</td><td>To indicate if the column must not be persisted in DB and is only a computed column. For such computed columns, you would need to put in an Impl Class in the same package that extends ModelImpl or one of its subclasses and have the logic put in there. You may also want to declare any local variables to store such values to prevent recompution on each call.</td></tr>
<tr><td>@PASSWORD</td><td>To indicate if the column is a password field and must be shown in ui as \*\*\*\*\*.</td></tr>
<tr><td>@HIDDEN</td><td>To hide this column in the UI. e.g. LOCK_ID column </td></tr>
<tr><td>@PROTECTED</td><td>To indicate that this column can be shown to users but must not be allowed editing its values. e.g. CREATED_AT timestamp that is internally managed.</td></tr>
<tr><td>@CONTENT_TYPE(MimeType.*)</td><td>Used to indicate type of objects stored in blob/clob columns whose getters are InputStream or Reader</td></tr>


<tr><td>@PARTICIPANT</td><td>To indicate if the column represents a particpant in a transactional entity. It is used for security purposes</td></tr>

<tr><td>@Mandatory</td><td>To ensure that a field marked mandatory is not left blank</td></tr>
<tr><td>@Enumeration("comma separated values")</td> <td>To validate if the column value is one the enumerated values</td></tr>
<tr><td>@ExactLength(integer)</td> <td>To validate if the column value is of length specified</td></tr>
<tr><td>@MaxLength(integer)</td> <td>To validate if the column value if of shorter length than the one specified</td></tr>
<tr><td>@RegEx("regex pattern")</td><td>To validate if a column value matches a regular expression.e.g @RegEx("\[A-z|0-9\]+@\[A-z|0-9\]+\[.\]\[A-z\]+") may be used to validate  an email id simplistically</td></tr>
</table>

### Model Annotations 
The following annotations are available to be used on models.
<table>
<tr><th>Annotation</th><th>Purpose</th></tr>
<tr><td>@HAS\_DESCRIPTION\_COLUMN(COLUMN\_NAME)</td><td>To indicate if the description column in a model is some thing other than "NAME". It is used by Succinct to decide what description to show while autocompleting a reference to this model in another model.</td></tr>
<tr><td>@CONFIGURATION</td><td>To indicate if a model stores configuration data for an application. Models marked so are assumed to change less frequently and are cached at a JVM level.</td>
<tr><td>@TRANSACTION</td><td>To indicate if a model stores transaction data for an application. Models marked so are assumed to change  frequently and are not cached beyond a Transaction. This is the default behaviour.</td>
</table>


### Relationship getter annotations.
The following annotations are available to be used on relationship getter.

<table>
<tr><th>Annotation</th><th>Purpose</th></tr>
<tr><td>@CONNECTED_VIA("COLUMN\_NAME")</td><td>Usable on related children getters, if the child has multiple references to the same parent. e.g. in a TransportOrder model, we may have columns origin\_city\_id and destination\_city\_id. If we wanted to have child relationships defined in city as getOutgoingOrders and getIncomingOrders, we could use this annotation with column\_name as ORIGIN\_CITY\_ID and DESTINATION\_CITY\_ID respectively. </td></tr>
</table>

# Creating tables for your models.
_Succinct_ creates/alter tables by reflecting into models declared in packages listed under the property *swf.model.package.root* in src/main/resources/config/swf.properies [e.g][swf_properties] at application deployment according to the usual [conventions][conventions].

  [swf_properties]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/resources/config/swf.properties 
  [conventions]: conventions 
