#New in Version 1.10. 
In this release we have released 2 new plugins and some enhancements in the core framework. 

## The New plugins:
## Mail plugin
  swf-mail-plugin provides ability to send mail from the application to an application user. 

To be able to do this, however the application's swf.properties file needs to have following properties 

```java
swf.sendmail.smtp.host=an smtp host used for sending mails.
swf.sendmail.smtp.port=smtp port to be used in conjunction with smtp host to send mails.
swf.sendmail.user=email id of the application admin
swf.sendmail.user.name=Name of the application admin
swf.sendmail.password=password of the application admin with the smtp host.
```

To enable this plugin, the application's pom.xml needs to include swf-mail-plugin as a dependency. 

Mails can be sent to any app user as succinctly as user.sendMail(subject,text). The communication with smtp host happens over SSL.

## Issue Tracker
  swf-plugin-bugs - Provides simple bug tracking within a Succinct application. The idea is for customers to log their issues with in the same application. While this philosophy would not work under a one situation of production down, all other issues can be tracked within the application itself. 

  To be able use this plugin, the application's pom needed to include swf-plugin-bugs as a dependency. This plugin can also send mails to the root user (application admin) if swf-mail-plugin properties are available and the application admin has an email associated.


## Core Enhancements 
1. All Columns marked @UniqueKey are validated for uniqueness as a composite key. 
   A Model can have multiple Composite unique keys. A field can be annotated @UniqueKey("K1,K2...") to denote all composite keys to which it belongs. When no parameters are passed to @UniqueKey the value "DEFAULT" is assumed. 
2. Added ability to integrate with succcinct applications using restful web services ( with XML and JSON formats). 
  * Standard model controller actions are automatically available as restful apis. 
  * Before being able to call the apis, a user who needs api support would get an api key generated for himself  and decide what protocol one would use for the integration. Succinct currently supports  "application/xml" and "application/json" as the api protocols. 
  * An example to get list of users would look like 
      * curl "http://host:port/users" -H "ApiKey: <something like 7fda67fd128c77933e13db7fe59f0bf5ee69470f>" -H "ApiProtocol: application/xml"
  * An example to get a particular user's detail, 
      * curl "http://host:port/users/show/:id" -H "ApiKey: <something like 7fda67fd128c77933e13db7fe59f0bf5ee69470f>" -H "ApiProtocol: application/xml" 
  * An example to save an email against user "guest" you would need to call user_emails/save as follows: 
      * curl "http://host:port/user_emails/save" -H "ApiKey: <something like 7fda67fd128c77933e13db7fe59f0bf5ee69470f>" -H "ApiProtocol: application/xml"  -d "<UserEmails><UserEmail Email="guest@abc.com"><User Name="guest"/></UserEmail></UserEmails>"
      

3. A column can be annotated with @WATERMARK or @TOOLTIP to provide appropriate textual help messages on input fields

4. In list view, avoid showing empty action button space at line level if the user is not allowed that action for any of the listed records. 

