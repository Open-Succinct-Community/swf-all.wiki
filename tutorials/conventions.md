# Succinct Conventions
In _Succinct_ applications the following naming conventions are followed. While there ways to override some of these conventions, it is generally recommended to follow these conventions so that it makes it easy for new developers to get started and fellow developers to collaborate.

1. Table names are underscored plural forms. (e.g. USERS, CITIES, ORDER\_HEADERS, LEAVE\_REQUESTS etc...)
* Model Class names are Camelcased singular forms (e.g. User, City, OrderHeader, LeaveRequest etc...)
        
        column_getter name = "get" + camelize(column_name) 
        column_setter name = "set" + camelize(column_name)
        
* Controller Class names are Camelcased plural form concatenated with "Controller" literal.(e.g *Users*Controller, *Cities*Controller, *LeaveRequests*Controller, etc...) 
* Request urls are of the form **http://some stuff/\[controller\_path\_element/\[action\_path\_element/\[parameter\_path\_element\]\]\]** where \[enclosed things\] indicates them being optional. 

