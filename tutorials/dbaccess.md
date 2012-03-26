# Performing CRUD operations on model *M* 
### Create a new record 
    M m = Database.getInstance().getTable(M.class).newRecord();
    //Call some setters on m.
    m.save();


### Reading a record with id(:id) 
    M m = Database.getInstance().getTable(M.class).get(:id); 


### Reading multiple records for a where clause. 
    Select selectQuery = new Select().from(M.class)
                        .where(new Expression("COLUMN_NAME",Operator.EQ, new BindVariable(column\_value)))
                        .and(new Expression("ANOTHER\_COLUMN\_NAME",Operator.GT, new BindVariable(another\_column\_value)));

    List&lt;M&gt; col = selectQuery.execute(M.class);

### Updating a record. 
	  M m = obtained from some read.
	
	  //Call some setters on m.
	
	  m.save();

### Delete a record. 
    m.destroy();

