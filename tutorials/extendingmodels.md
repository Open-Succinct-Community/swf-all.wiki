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

## Consequences of Model Extension.
_Succinct_ creates/alter tables by reflecting into models declared in packages listed under the property *swf.model.package.root* in [src/main/resources/config/swf.properies][swf_properties] at application deployment according to the usual [conventions][conventions]. When a new model is created by extending an existing model, a new table would be created on deployment with columns listed in the original and new model according to the same conventions. 

## Implementation for an extended Model. 
Consider: 

1. public interface X extends Model {...}
2. public interface Y extends X {}

When Proxy classes are created in _Succint_ using ModelImpl.getProxy method, the InvocationHandler for Y are checked in the following order. 

1. YImpl in same package as Y
2. XImpl in same package as X
3. ModelImpl 

**Note of caution:** The Impl classes need to be in the same package that contains the model interface they are implementing. It is generally a good idea to write Implementations only for model intefaces you create. Creating Impls for framework models or plugin models can cause unintendend behaviour unless you are "**absolutely sure**" that your Impl class extends the only existing Impl class for that model. If you need to customize behavior in a plugin or framework model, you must only use extension points they may expose. For e.g. the base User model, exposes the extension point "user.authenticate" to implement custom authentication logic.


## Extending the user model.
_Succint_ provides only basic attributes (name and password) in its user model. As an application developer, you may want to store more attributes against your user model like email, phone number, encrypted password, salt, etc... To support these needs, you will need to define another "User" model under your own package and extend com.venky.swf.db.model.User. Add whatever additional getter/setters you need. At deployment, the USERS Table will be altered to have all the columns you need. 

**NOTES** 

* Why the user table got altered is because, you extended the User model but also retained the name User, although in a different package. According to _Succint_ conventions, the table that would correspond to your model is also USERS! hence it would alter the existing USER table.
* If you alter the user table, it is generally a good idea to override the getUserClass() method in AppController, to return Your User.class. This ensures that when user record is read by base controller during login, etc, the correct User object is loaded in cache/session and not the Framework object.



  [swf_properties]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/resources/config/swf.properties 
  [conventions]: conventions 
  
