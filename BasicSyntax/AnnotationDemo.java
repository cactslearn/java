import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface RunCount {
    int times() default 1;
}

class TaskRunner {
    @RunCount(times = 3)
    public void sayHello() {
        System.out.println("Hello from annoated method!");
    }

    @Deprecated
    public void oldMethod() {
        System.out.println("this method is deprecated");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public List<String> createRawList() {
        List raw = new ArrayList<>();
        raw.add("Java");
        return raw;
    }
}

public class AnnotationDemo {
    public static void main(String[] args) throws Exception {
        TaskRunner runner = new TaskRunner();
        Method method = TaskRunner.class.getMethod("sayHello");
        if (method.isAnnotationPresent(RunCount.class)) {
            RunCount runCount = method.getAnnotation(RunCount.class);
            for (int i = 0; i < runCount.times(); i++) {
                method.invoke(runner);
            }
        }

        System.out.println("List items: " + runner.createRawList());

        Optional<Integer> nickName = Optional.ofNullable(null);
        nickName.
    }
}