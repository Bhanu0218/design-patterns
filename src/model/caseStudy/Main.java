package model.caseStudy;

public class Main {
    static void main() throws InterruptedException {
        CacheManager cacheManager1 = CacheManager.INSTANCE;
        CacheManager cacheManager2 = CacheManager.INSTANCE;

        // checking whether two objects are same or not,
        // both references need to point to same instance
        System.out.println(cacheManager1 == cacheManager2);

        // cacheManager1 writes
        cacheManager1.put("user1", "name : Bhanu", 10); // 10 seconds expiry
        cacheManager1.put("user2", "name : prakash"); // no expiry

        // cacheManager2 reads
        System.out.println(cacheManager2.getValue("user1"));
        System.out.println(cacheManager2.size());

        // we will make main thread sleep for 12 seconds so that cached data will expire and then we check for size again
        Thread.sleep(12000);

        // after 10 seconds the size should be one, as there is one data with 10 seconds ttl
        System.out.println(cacheManager2.size());
    }
}
