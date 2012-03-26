# Extending Models.
In the chapter, [Creating Models](creatingmodels) we have seen how to create models as interfaces that extend the Model interface. 

_Succint_ however also allows you to extend an existing model to create new model.

    If 
        (X is a model) 
    and 
        (Y extends X) 
    then 
        Y is a model.
        

**NOTE** A Subtle point though is that a model can extend atmost one Model. It is perfectly legal java code for an Interface to extend multple interfaces, however for _Succinct_ models that extend multiple interfaces, only one of them can be a model.

## Consequences of Entity Extension.
_Succinct_ creates/alter tables by reflecting into models declared in packages listed under the property *swf.model.package.root* in src/main/resources/config/swf.properies [See e.g][swf_properties] at application deployment according to the usual [conventions][conventions]. When a new model is created by extending an existing model, a new table would be created on deployment with columns listed in the original and new model according to the same conventions. 


## Extending the user model.
_Succint_ provides only basic attributes (name and password) in its user model. As an application developer, you may want to store more attributes against your user model like email,phone number, etc... To support these needs, you will need to define another "User" model under your own package and extend com.venky.swf.db.model.User. Add whatever additional getter/setters you need. At deployment, the USERS Table be altered to have all the columns you need. 

**NOTES** 
* Why the user table got altered is because, you extended the User model but also retained the name User, although in a different package. According to _Succint_ conventions, the table that would correspond to your model is also USERS! hence it would alter the existing USER table.
* If you alter the user table, it is generally a good idea to override the getUserClass() method in AppController, to return Your User.class. This ensures that when user record is read by base controller during login, etc, the correct User object is loaded in cache/session and not the Framework object.


  [swf_properties]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/resources/config/swf.properties 
  [conventions]: conventions 
  
