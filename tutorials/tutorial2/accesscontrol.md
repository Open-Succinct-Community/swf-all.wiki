# Controlling user access 
User access control is an important aspect in any web application worth its salt. We will again try to use the contact application discussed [earlier][contacts] to learn how user access is controlled in _Succinct_. 


In _Succinct_, user access can be controlled in two ways.

1. Role based authorization.
2. Participant based authorization.


## Role Based Authorization
_Succinct_'s default user *root* is the initial admin user id who has all permissions. This user can control permissions for others as well as Self! 
So root needs to be careful not to harm himself.


### Lets create some roles.
Let's login as root and create *ADMIN* and *NORMAL* Roles (menu Manage->Role->![][blank])

Lets create 2 users by name say _admin_ and _user_. (menu Manage->User->![][blank])

Add user _admin_ to role *ADMIN* (menu Manage->UserRole->![][blank])

Add user _user_ to role *NORMAL* 

**NOTE** Users of a _Succinct_ application can be assigned to one or more roles (e.g ADMIN,USER,SUPERVISOR etc...)

### Understanding _Succinct_ urls
When you look at urls in a _Succinct_ application, its of the following form:
http://..../:controller_name/:action_name/:optional_id 

_Succinct_ Parses the request url and delegates to the appropriate controller whose class name is obtained by concatinating camelized(controller\_name) and the literal "Controller". (e.g. UsersController for /users or /users/index , OrderLinesController for /order\_lines/index etc...) .In case the controller class was not found, _Succinct_ delegates to a generic controller called _ModelController_ if the :controller\_name from the path maps to a model according to the convention :controller\_name = underscorized(pluralized(modelName)). e.g. _users_ = underscorized(pluralized(_User_)) , _order_lines_ = underscorized(pluralized(_OrderLine_)) 

:action\_name from the url is a method in a Controller class and the last :optional\_id is the parameter passed to that method.

In ModelController, the following actions are supported.
<table>
  <thead><tr><th>Action </th><th>Parameter</th><th>Purpose</th></tr></thead>
  <tbody>
       	<tr><td>blank         </td><td>   </td><td>Create a new record </td></tr>
       	<tr><td>clone         </td><td>:id</td><td>Create a new record by using the record with id=:id in the entity as a template</td></tr>
       	<tr><td>edit          </td><td>:id</td><td>Edit a record with id=:id in the entity</td></tr>
       	<tr><td>save          </td><td>   </td><td>Persist any changes made in the blank , clone or edit form</td></tr>
        <tr><td>show          </td><td>:id</td><td>View a record with id=:id in the entity</td> </tr>
       	<tr><td>destroy       </td><td>:id</td><td>Destroy a record with id=:id in the entity</td></tr>
  </tbody>
</table>

### Controlling permissions to access _Succinct_ Urls.
Permissions to access URLS are controlled in _Succinct_ by adding appropriate entries in RolePermissions table.

Lets say, we want to ensure that only *ADMIN* users can manage _cities_ but not *NORMAL* users.

We can create 2 role permission records:

  Role=>ADMIN , Controller=>Cities, Action=>save  Allowed=>true _//Allowed is default behavior, so this record is not really required._

  Role=>NORMAL , Controller=>Cities, Action=>save  Allowed=>false

  Preventing "save" action prevents a ROLE from doing (blank,clone and edit actions) 

  As we want to disallow *NORMAL* users from deleting cities too, lets create one more role permission record: 
  
  Role=>NORMAL , Controller=>Cities, Action=>destroy  Allowed=>false


Q. What happens when user belongs to multiple ROLES?

A. A user is allowed a particular action if there is atleast one role assigned to the user for which that action is allowed.


Q. Does Succinct support wild cards for controller, action  or role while creating Role Permissions?

A. Yes, If you leave any of the fields blank (it means all). 


Q. What is this field Participation? 

A. This is used in _Particiant based authorization_

## Participant based authorization. 
This is a little tricky concept to understand but once you 'get it' is obvious. 

### Mail Application Example
Lets take an example of a mail application. No one else should be able to see your mails and you should not be able to see others mail. 

If you are implementing a mail application, you would probably have a column called owner\_user\_id (which is really a user\_id) in your MAILS table, which would represent who can see a particular record in MAILS table (a mail). In _succinct_ lingo, OWNER\_USER is a _Particpant in the model Mail_. 

### A Leave Application Example. 
In an HR leave application, an employee would create a leave requisition, another employee (his boss) would need to approve it. To implement this application, in the LeaveRequisition model, you may have 2 columns "requestor\_user\_id" and "manager\_user\_id" both of which respectively are in _Succinct_ lingo, participants REQUESTOR\_USER and MANAGER\_USER. 


### Understanding how permissions are managed by Participant. 
1. A user has to be a participant in a transaction to be able to access a record. 
2. When there are multiple participants in a transaction, which participant can do what action is controllable in _Succinct_ similar to the permissions granted to roles.  (For e.g. REQUESTOR_USER of a LeaveRequisition  cannot approve a leave while a MANAGER_USER on a LeaveApplication can approve only that leave). 

**NOTE** It is clearly a Data specific privilege and not static privilege as in the case of ROLE. That is the key difference in the concept of participant and role. 

Q. How does _Succinct_ know what column represents a participant? 

A. Getters of reference ids to other models can be annotated using the @PARTICIPANT annotation. 






  [blank]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/blank.png "New"
  [clone]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/clone.png "Clone"
  [destroy]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/destroy.png "Destroy"
  [edit]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/edit.png "Edit"
  [show]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/images/show.png "Show"
  [contacts]: contacts "Contacts"








