# Succinct Request Routing.

All requests reaching a _Succinct_ application are intercepted by a Router that routes the request to an appropriate controller. 

## Controller identification
Make sure you understand the [Conventions][(wiki/conventions) followed in _Succinct_ before reading further.

In identifying the controller, the router splits request\_url\_path into into an array of path elements and tries to find controller\_path\_element as the last element that corresponds to a controller class with name = camelized(path element) + "Controller" (e.g UsersController for _/users/..._) in one of the comma separated packages listed under the property *swf.controller.package.root* in src/main/resources/config/swf.properies [e.g.][swf_properties]. 

Once the controller\_path\_element is identified, the path element next to it is identified as the action\_path\_element. And the path element next to the action\_path\_element is identified as parameter\_path\_element. 

*NOTE* A URL path may not always have controller\_path\_element, action\_path\_element or parameter\_path\_element. In absence of controller\_path\_element, it's value is defaulted to "app", in absence of action\_path\_element, it's value is defaulted to "index".

Having identified the controller\_path\_element, _Succinct_ instantiates the controller class and invokes a method on it by the name of the action\_path\_element. This method is expected to return a View and have at most one String/int/long parameter. If parameter\_path\_element exists on the called url, then its value is passed as parameter to the invoked method. 

<u>The above logic is illustrated with some examples below:</u>
<table>
        <tr><th>url</th><th>Priority</th><th>Controller</th><th>Action</th><th>Parameter</th></tr>
	<tr><td>/</td><td>1</td><td>AppController</td><td>index()</td><td>none</td></tr>
	<tr><td>/x</td><td>1</td><td>XController</td><td>index()</td><td>none</td></tr>
	<tr><td>  </td><td>2</td><td>AppController</td><td>x()</td><td>none</td></tr>
	<tr><td>/x/y</td><td>1</td><td>YController</td><td>index()</td><td>none</td></tr>
	<tr><td>    </td><td>2</td><td>XController</td><td>y()</td><td>none</td></tr>
	<tr><td>    </td><td>3</td><td>AppController</td><td>x(String)</td><td>y</td></tr>
	<tr><td>/x/y/z</td><td>1</td><td>ZController</td><td>index()</td><td>none</td></tr>
	<tr><td>    </td><td>2</td><td>YController</td><td>z()</td><td>none</td></tr>
	<tr><td>    </td><td>3</td><td>XController</td><td>y(String)</td><td>z</td></tr>
	<tr><td>    </td><td>4</td><td>AppController</td><td>x(String)</td><td>y</td></tr>
</table>

## Generic controller classes
_Succinct_ Convention for naming model specific controller is controller\_class\_name = pluralized(model\_class\_name) + "Controller" (e.g UsersController for model class _User_)

While trying to identify controller classes , _Succinct_ also tries to check if there exists a model whose name = Camelized(Singularized(path\_element)). Similar to controllers, packages where model classes reside are also listed under the property *swf.model.package.root*. If  a specific controller class was not found but a model was identified for a path\_element, then the generic ModelController is identified as the controller. ModelController provides basic CRUD actions as listed below.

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


### Beyond CRUD
_Succint's_ ModelController and generic Views like ModelListView, ModelShowView , ModelEditView to be used for a model's CRUD actions. Many a times, we want to provide  business actions in addition to crud on certain models. (e.g. authorize on a LeaveRequest model). 

To provide this additional action, you need to do the following. 

```java
//On LeaveRequestsController, add method authorize
public _LeaveRequestsController_ extends ModelController {

  public LeaveRequestsController(Path p){
    super(p);
  }

  //Add this action authorize and Associate it with a jpg.
  @SingleRecordAction(icon="/resources/images/authorize.png")
  public View authorize(int id){
    LeaveRequest lreq = Database.getInstance().getTable(LeaveRequest.class).get(id); 
    if (!lreq.isAccessibleBy(getSessionUser()){
      throw new AccessDeniedException(); 
    }
    // Call a model method. 
    lreq.authorize();; //
    return back(); //
  }
}
```

```java 
// On _LeaveRequest_ model, add method authorize.
public interface _LeaveRequest_ extends Model { 
   ...
   public void authorize(); 
}

```


```java
// Define _LeaveRequestImpl_ class in the same package as _LeaveRequest_ model and add authorize method.

public class _LeaveRequestImpl_ extends ModelImpl&lt;LeaveRequest&gt; {
        
        public LeaveRequestImpl(Class<LeaveRequest> modelClass, Record record){
                super(modelClass,record);
        }
        
        public void authorize() {
                LeaveRequest req = getProxy(); 
                req.setStatus("AUTHORIZE");
                req.save();
        }
}

``` 


  [plugins]: plugins "Plugins"
  [swf_properties]: https://raw.github.com/wiki/venkatramanm/swf-all/tutorials/common/contacts/src/main/resources/config/swf.properties "swf.properties"


