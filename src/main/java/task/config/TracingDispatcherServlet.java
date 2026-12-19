package task.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.*;

import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** For learning only: prints what DispatcherServlet gets back at each step. */
public class TracingDispatcherServlet extends DispatcherServlet {

    public TracingDispatcherServlet(WebApplicationContext context) { super(context); }

//    @Override
//    protected HandlerExecutionChain getHandler(HttpServletRequest request) throws Exception {
//        System.out.println("\n1. DispatcherServlet: " + request.getMethod() + " " + request.getRequestURI());
//        HandlerExecutionChain chain = super.getHandler(request);
//        System.out.println("2. HandlerMapping returned: " + (chain == null ? "nothing" : chain.getHandler()));
//        return chain;
//    }

    @Override
    protected HandlerExecutionChain getHandler(HttpServletRequest request) throws Exception {
        System.out.println("\n1. DispatcherServlet: " + request.getMethod() + " " + request.getRequestURI());

        for (HandlerMapping mapping : Objects.requireNonNull(getHandlerMappings())) {
            HandlerExecutionChain chain = mapping.getHandler(request);
            String name = mapping.getClass().getSimpleName();

            if (chain != null) {
                System.out.println("2. " + name + " found: " + chain.getHandler());
                return chain;
            }
            System.out.println("   " + name + ": not mine");
        }
        System.out.println("2. No HandlerMapping found a handler");
        return null;
    }

    @Override
    protected HandlerAdapter getHandlerAdapter(Object handler) throws ServletException {
        HandlerAdapter adapter = super.getHandlerAdapter(handler);
        System.out.println("3. HandlerAdapter chosen: " + adapter.getClass().getSimpleName());
        return adapter;
    }

    @Override
    protected View resolveViewName(String name, Map<String, Object> model,
                                   Locale locale, HttpServletRequest request) throws Exception {
        View view = super.resolveViewName(name, model, locale, request);
        System.out.println("5. ViewResolver: \"" + name + "\" -> " + view);
        return view;
    }
}
