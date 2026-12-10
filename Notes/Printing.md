println makes a new line.
print just adds to a line.

Example:
```java
System.out.println("Testing print line.")
```
Would print:
> Testing print line.


But 
```java
System.out.println("Testing print line.")
System.out.print("Testing print line.")
```
Would print:
> Testing print line.Testing print line.

So you would want to add spaces like 
```java
System.out.println("Testing print line. ")
System.out.print("Testing print line.")
```
or
```java
System.out.println("Testing print line.")
System.out.print(" Testing print line.")
```
To get 
> Testing print line. Testing print line.