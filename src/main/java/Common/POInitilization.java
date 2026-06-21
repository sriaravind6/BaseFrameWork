package Common;

import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.support.PageFactory;


public class POInitilization extends WebPropertyHelpper {

    private final Map<Class<?>, Object> pageCache = new HashMap<>();

    @SuppressWarnings("unchecked")
    public <T> T getPage(Class<T> pageClass) {
        // If the page isn't initialized yet, initialize it via PageFactory and cache it
        if (!pageCache.containsKey(pageClass)) {
            T pageInstance = PageFactory.initElements(driver, pageClass);
            pageCache.put(pageClass, pageInstance);
        }
        // Return the cached instance cast back to its original Type T
        return (T) pageCache.get(pageClass);
    }
}
