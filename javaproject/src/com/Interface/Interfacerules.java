/*
Types of Interfaces in Java

We have 3 types of interfaces in Java:

Regular (Normal) interfaces

Functional interfaces

Marker interfaces

i) Regular (Normal) Interfaces:
--------------------------------------

interface is a keyword used to create interfaces.

An interface is similar to a class, but it is not a class.

An interface is a blueprint of a class.

An interface acts like an SRS (Software Requirement Specification), meaning it defines what needs to be done but not how to do it (no implementation).

An interface is a contract between the client and the developer.

Before Java 1.8, an interface could contain only:

Abstract methods (no implementation).

Public static final variables (constants).

From Java 1.8 onwards, an interface can also have:

Default methods (to achieve backward compatibility).

Static methods (to provide common utility implementations for all classes).

From Java 1.9 onwards, interfaces can also contain:

Private methods (to avoid code duplication in default methods).

Interfaces cannot have constructors and we cannot instantiate an interface directly (objects cannot be created for interfaces).

Interface methods are implemented inside classes using the implements keyword.

📌 Examples: List, Set, Map

ii) Functional Interfaces (SAM – Single Abstract Method)
------------------------------------------------------------

An interface that contains exactly one abstract method is called a Functional Interface (FI).

A functional interface can have any number of default, static, and private methods, but it must have only one abstract method.

Functional interfaces were introduced in Java 1.8 mainly to work with Lambda Expressions, which enable concise coding.

📌 Examples:

Predefined: Runnable, Comparable, Comparator

Java 8 Functional Interfaces: Predicate, Function, Consumer, Supplier

iii) Marker Interfaces
------------------------

An interface that contains no methods is called a Marker Interface (MI).

Even though a marker interface has no methods, it provides metadata/capabilities to the classes that implement it, enabling special behavior at runtime 
(handled by JVM or frameworks).

📌 Examples: RandomAccess, Cloneable, Serializable
======================================================================


Rules for Method Overriding in Java 
********

 1)Method Signature Must Match 
 ----------------------------------

The method name and parameters (arguments) must be the same in both parent and child classes.

Note: The return type is not part of the method signature.

 2)Return Type Rules
 --------------------- 

Before Java 1.5: The return type in the child method had to be exactly the same as in the parent method.

After Java 1.5: Java introduced covariant return types:

If the parent method returns an Object type, the child can return the same type or its subclass.

If the parent method returns a primitive type, the child must return the same primitive type (covariant return types don’t apply to primitives).

Example:

Parent: Number method() → Child: Number or Integer or Double

Parent: String method() → Child: String only (String is final and has no subclasses).

 3)Access Modifiers Cannot Be Reduced 
 ---------------------------------------

The visibility of the overridden method cannot be more restrictive than the parent’s.

Order of visibility:
private < default < protected < public

If parent is public → child must be public.

If parent is protected → child can be protected or public.

If parent is default → child can be default, protected, or public.

If parent is private → cannot override.

 4) Private Methods Are Not Overridden 

 Private methods are accessible only within the same class.

If a child class declares a method with the same name, it is treated as a new method, not an overridden one.

Using @Override on a private method will cause a compile-time error.

For public, protected, and default methods, @Override is optional but recommended for clarity.

 5) Final Methods Cannot Be Overridden 

A method marked as final in a parent class cannot be overridden in a child class.

If a class itself is declared as final, it cannot be extended.

Note: Final class variables are not automatically final.

 6)Static Methods Are Not Truly Overridden (Method Hiding) 

If a static method exists in both parent and child classes, it is considered method hiding, not overriding.

Overriding applies only to instance methods.

 7)Exception Handling Rules 

If a parent method throws a checked exception, the child method can:

Throw no exception, or

Throw the same exception, or

Throw a subclass of that exception.

If a child method declares a checked exception, the parent must declare the same or a superclass exception.

 8)Abstract Methods Must Be Overridden 

If a parent class is abstract and has abstract methods, all those methods must be implemented in the first concrete subclass.

If the subclass is also abstract, it can declare the methods as abstract again.

✅ Summary Table: 

Rule  Topic               	Key Point
1	Method Signature	  Must match exactly (name + parameters).
   
2	Return Type Covariant  return types allowed for objects, not for primitives.

3	Access Modifiers	   Cannot reduce visibility.

4	Private Methods	       Cannot be overridden, treated as a new method.

5	Final Methods	       Cannot override.

6	Static Methods	       Not overridden, but hidden.
 
7	Exceptions             Child can throw the same or narrower checked exceptions.

8	Abstract Methods	   Must be implemented in the first concrete subclass.

=================================================================================
Constructor Rules in Java
===========================

1) Constructor name and class name must be the same.

2) Constructor cannot have a return type (not even void).
   - If you write a return type, it becomes a method, not a constructor.

3) If a class has no constructor, compiler adds a default no-arg constructor.
   - If you create any constructor, compiler won’t add the default one.
   - Write a no-arg constructor if you want to create objects without values.

4) Constructor overloading is possible.
   - Multiple constructors allowed with different parameter lists.

5) Access modifiers:
   - private   → Cannot create objects outside the class.
   - default   → Accessible within same package.
   - protected → Accessible within package + subclasses.
   - public    → Accessible everywhere.

6) Scope of compiler-generated default constructor:
   - If class is public → constructor is public.
   - If class is default → constructor is default.

7) this and super:
   - this → Refers to current object.
   - super → Refers to parent object.
   - this() → Calls another constructor in same class.
   - super() → Calls parent class constructor.
   - Both must be first statement in constructor.
   - Cannot use both in same constructor.

8) Recursive constructor calls are not allowed.
   - Example: this() in no-arg constructor causes compile error.

9) Constructor chaining in inheritance:
   - Child constructor calls parent constructor first.
   - If parent has no no-arg constructor, call parameterized constructor explicitly.

10) Constructors cannot be inherited, only called using super().
    - Abstract and final classes can have constructors.*/