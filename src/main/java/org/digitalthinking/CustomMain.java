package org.digitalthinking;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class CustomMain {
    public static void main(String ... args) {
//        Normal call when we dont have any other custom main
//        Quarkus.run(args);

//        Quarkus call when we use custom main
        Quarkus.run(CustomApp.class, args);
    }

    public static class CustomApp implements QuarkusApplication {

        @Override
        public int run(String ... args) throws Exception {
            System.out.println("Running main method from CustomApp");
            Quarkus.waitForExit();
            return 0;
        }
    }
}
