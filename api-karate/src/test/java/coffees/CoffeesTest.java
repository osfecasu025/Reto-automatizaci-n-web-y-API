package coffees;

import com.intuit.karate.junit5.Karate;

class CoffeesTest {

    @Karate.Test
    Karate pruebasCoffees() {
        return Karate.run("coffees-crud").relativeTo(getClass());
    }
}
