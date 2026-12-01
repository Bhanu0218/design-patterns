**_Singleton Design Pattern - this patterns ensures that there is a single instance of a given class and provides global access to this instance._**

The singleton pattern restricts a class to one instance and gives every caller the same way to reach it.

The pattern solves the problem of multiple services having their own instance of a globally shared data and this can be solved by singleton pattern by making the class itself responsible for how many of it exists.

rules involved in making a skeleton of this pattern:
1. constructor is private - no outer one can be able to create an instance.
2. one public method that allows the callers to access the object.
3. The class itself is responsible for creating the single instance by itself
4. creating the object only for first time if the instance doesn't exist.
5. Be aware of multithreaded environment and use synchronization possible.
6. one method for instantiating the instance and other one for providing global access for the classes, to access this object.


Magic: with singleton, the class itself own its lifecycle and there will be no possibility to get wrong

Variations of singleton are available in the code.

**Eager initialization ->
Eager package:**
1. If you see the code, the field of the INSTANCE is static final and jvm ensures that that will be initialized during class loading itself before someone calls getInstance and this is thread safe and ensures only one object gets initialized and this is the correct singleton implememtation.
2. But there is a cost: the code is eagerly creating the object when no one even asked it, no one asked for it and we don't even know whether someone can ask for it.
3. And in some cases, where constructor used to do complex operations like getting some details from disk and storing it somewhere or anything expensive operation and later no one asks for it actually, and this is where we get resource wastage, right?

Hence, the requirement is, whenever some call and asks something to this singleton object then it should be instantiated and this is the first time someone calling it and this is the only time the instantiation should work and then rest other calls should access this one instancee which means only the first call should instantiate the object where as remaining shouldn;t and they just get data or reach out to this one single instance.

**Lazy Initialization: lazy package -> notThreadSafe package:**
1. We have implemented a lazy version of constructor and we are generating the instance of the class only when someone calls for fist time and the instance == null check make sure every caller get the same object instance.
2. Here there is a cost, what if this code is there in a multi-threaded environment?
3. what if two threads at a time calls getInstance(), both threads will see instance == null and hence instance is null, both threads instantiate the class and thus we are going to have twpo objects for the class, singleton rule broken.
4. Hence this code in this package is not thread safe and brokes the singleton pattern rule.
5. Not we need to bring up multithreading concept like synchronization and using synchronized keyword we can achieve it
6. Check single check package of thread safe package of lazy package.

** lazy package -> thread safe package -> singleCheck package:**
1. we have successfully implemented the thread safe lazy initialization code using synchronized keyword.
2. If multiple threads tries to access getInstance() method one gets lock and if instance is null, it creates the instance and releases the lock and now it is thread safe.
3. Again here we have a cost and that is performance cost.
4. If 3 threads lets say trying to access synchronized getInstance() method and thread-1 gets the lock and it creating the object and then instancce is created and then it releases the lock and then thread-2 gets the lock and then it enters the method and it sees instance != null and then it just returns the already created instance (by thread-1)
5. same happens with thread-3 which acquires the lock, now the point is why thread needs to acquire lock when the instance is not null for the first thread its fine but what about other threads?
6. once the class gets instantiated, what's the need of acquiring lock just to get back the instance?
7. This is where the performane cost happens this trade off gets addressed by double checker pakcage in the same thread safe package of lazy package.

**lazy package -> thread safe package -> doubleCheck package**
1. we implemeneted performance optimized double check lazy initialized singleton pattern implementation by addressing the tradeoffs happened with single check.
2. We declare the Singleton instance as volatile in Double-Checked Locking to prevent unsafe instruction reordering and guarantee visibility of the fully initialized object across threads.

**model package -> holder package:
The best java implementation by Bill Pugh:**
It is also called Initialization-on-demand Holder idiom approach.
1. The best thing is that JVM class loader does the heavy lifting here.
2. when the Singleton class loads during class loading, jvm doesn;t load the Holder class,
3. Holder class gets loaded when someone calls the getInstance() method of holder, and we can get the singleton bean or object on demand by holder class
4. The Bill Pugh Singleton implementation, while more complex than Eager Initialization provides a perfect balance of lazy initialization, thread safety, and performance, without the complexities of some other patterns like double-checked locking.
5. Why is this pattern interesting?
- Lazy initialization: Holder.INSTANCE is initialized only when Holder is first accessed.
- Thread safety: Java class initialization is thread-safe.
- No explicit synchronized required.
- No explicit volatile required.
  This is called the Initialization-on-demand holder idiom, and it's one of the cleanest ways to implement a lazy, thread-safe Singleton in Java.
6. Suppose 10 threads simultaneously call:
   SingletonHolderImpl.getInstance(); 
   Here's what happens:
   1. All 10 threads attempt to access Holder.INSTANCE.
   2. The JVM ensures that class initialization happens only once.
   3. One thread performs the initialization
   4. Other threads wait until that class initialization completes.
   5. Once initialization finishes, all 10 threads receive the same INSTANCE reference.
7. Java guarantees that class initialization is synchronized by the JVM.


Here comes even simpler approach in java by Joshua Bloch using java enums
**package model -> enumSingleton**
1. Enum constants are initialized exactly once when the enum class is loaded, and class loading is thread-safe.
2. The only limitation is that enums cannot extend other classes (they implicitly extend java.lang.Enum), so if your Singleton needs a base class, you cannot use this approach.
3. As we have only constant there will be only a single object and if u add more constants then it breaks the singleton
4. Because All enum constants are instances of the same enum class, so they share the same class definition (fields and methods), but each constant has its own instance fields.
5. Key takeaway: Instance fields belong to individual enum constants; static fields belong to the enum class itself.

one more approach using static block initialization which is another type of eager initializing
and u can find it in **eager package -> staticBlockInit package**
1. The advantage is the ability to handle exceptions during instance creation
2. The static block is executed when the class is loaded by the JVM.
3. If an exception occurs, it's wrapped in a RuntimeException
4. Use this when the constructor might throw checked exceptions and you want to handle them gracefully during class loading rather than propagating them as unhandled errors
5. It is thread safe but not lazy-loaded, which might be a drawback if the initialization is resource-intensive or time-consuming.

**Practical Example : A real world Use Case =>**
_IN-Memory Cache Manager_

Lets say you are building an application where multiple components (HTTP handlers, database layer, background jobs) all need to cache expensive data like user profiles, configuration, and query results.

You want one shared cache so that any component's writes are immediately visible to all others, without duplicate maps, stale reads, or wasted memory.

Benefits Achieved:
1. Single shared cache, no duplicate data or wasted memory
2. Any component's put() is immediately visible to all others
3. Thread-safe with internal synchronization
4. TTL expiry handled in one place with lazy cleanup
5. No need to pass cache references through constructors

**Pros of Singleton**
1. Ensures a single instance of a class and provides a global point of access to it.
2. Only one object is created, which can be particularly beneficial for resource-heavy classes.
3. Provides a way to maintain global state within an application.
4. Supports lazy loading, where the instance is only created when it's first needed.
5. Guarantees that every object in the application uses the same global resource.

**Cons of Singleton**
1. Violates the Single Responsibility Principle: The pattern solves two problems at the same time.
2. In multithreaded environments, special care must be taken to implement Singletons correctly to avoid race conditions.
3. Introduces global state into an application, which might be difficult to manage.
4. Classes using the singleton can become tightly coupled to the singleton class.
5. Singleton patterns can make unit testing difficult due to the global state it introduces.






