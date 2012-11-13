##  Reverse Engineering: 
  Support for generation of models from db with automatic generation of getters for parent/reference Models. 

## SWF Core. 
  1. Support for Adding entities to application menu via @MENU("MenuItem") annotation.
  2. Some columns may be annotated with @UNIQUE_KEY to indicate that the table's records may be uniquely referred via these columns in place of ID Column. While no validation on uniqueness is currently made. It is used primarily while exporting tables into xls to avoid exporting generated ids an using more stable unique keys to have portable exports. 

      Generally Description/Name columns are candidates for @UNIQUE_KEY annotation. At times other reference columns may also be annotated to indicate combination unique key. 

      Uniqueness validation is a TODO Task currently. 

  3. Model annotated with @CONFIGURATION can be preloaded at application start by including these properties in swf.properties file.
    
      swf.default.configuration.installer=...AppInstaller,\
                                            <p>**com.venky.swf.configuration.ConfigLoader**</p>

      swf.load.complete.config.tables.if.count.less.than=**500**
   
   4. /importxls url is made available to import a multi sheet xls into corresponding models.
      if however in the context of a model, ../<model>/imporxls can be used to import only one sheet from a multi-sheet xls pertaining to the current model. 
      Sheet naming convention is:
          SheetName = Pluralized Camelized modelName

  5. exportxls is now available in the context of an entity to export all relevant records of that entity. (e.g exporting from a child list shown against a parent record, only the child records of the current parent record in context would be exported.) 

  6. exportcsv is no longer available use export xls instead. 

  7. Records of an entity may need to have a default sorting order to enable meaningful list screens. This is now possible using the @ORDER\_BY annotation. The default order when not specified is "ID DESC"

  8. added ability to trunate any entity from the entity's list screen. As all actions, this is a secure action the permission for which can be given only to specific users or roles. 

  9. Certain exceptions cause Transactions to automatically rollback causing Savepoints to get cleared etc. SWF tries to elegantly recover from those errors. 

  10. Just as heroku, Succint applications can now be deployed to cloudfoundry. 

  11. @HAS\_DESCRIPTION\_COLUMN  renamed to @HAS\_DESCRIPTION\_FIELD. 

  12. Convinience abstract class ParticipantExtension can be extended while implementing participant extensions for models. 

  13. More robust alter tables scripts generated when models change. 



      


