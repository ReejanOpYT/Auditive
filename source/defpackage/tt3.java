package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class tt3 {
    public static volatile byte a;
    public static final en4 b = new en4((byte) 1);
    public static final en4 c = new en4((byte) 0);
    public static volatile en4 d;
    public static final String[] e;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            property.equalsIgnoreCase("true");
        }
        e = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = tt3.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        en4 en4Var = null;
        if (property != null && !property.isEmpty()) {
            try {
                String str = "Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property";
                if (gn4.b(2) >= gn4.b(hv5.b)) {
                    hv5.b().println("SLF4J(I): ".concat(str));
                }
                en4Var = (en4) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                hv5.a("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e2);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
                hv5.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e3);
            }
        }
        if (en4Var != null) {
            arrayList.add(en4Var);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(en4.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: st3
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(en4.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((en4) it.next());
            } catch (ServiceConfigurationError e4) {
                hv5.b().println("SLF4J(E): ".concat("A service provider failed to instantiate:\n" + e4.getMessage()));
            }
        }
        return arrayList;
    }

    public static qt3 b(String str) {
        en4 en4Var;
        j03 j03Var;
        if (a == 0) {
            synchronized (tt3.class) {
                try {
                    if (a == 0) {
                        a = (byte) 1;
                        c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        byte b2 = a;
        if (b2 == 1) {
            en4Var = b;
        } else {
            if (b2 == 2) {
                ed0.l("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
                return null;
            }
            if (b2 == 3) {
                en4Var = d;
            } else {
                if (b2 != 4) {
                    ed0.l("Unreachable code");
                    return null;
                }
                en4Var = c;
            }
        }
        switch (en4Var.a) {
            case 0:
                j03Var = (g98) en4Var.b;
                break;
            default:
                j03Var = (yw6) en4Var.b;
                break;
        }
        return j03Var.a(str);
    }

    public static final void c() {
        try {
            ArrayList arrayListA = a();
            g(arrayListA);
            if (arrayListA.isEmpty()) {
                a = (byte) 4;
                hv5.c("No SLF4J providers were found.");
                hv5.c("Defaulting to no-operation (NOP) logger implementation");
                hv5.c("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = tt3.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e2) {
                    hv5.a("Error getting resources from path", e2);
                }
                f(linkedHashSet);
            } else {
                d = (en4) arrayListA.get(0);
                d.getClass();
                d.getClass();
                a = (byte) 3;
                e(arrayListA);
            }
            d();
            if (a == 3) {
                try {
                    switch (d.a) {
                        case 0:
                            boolean z = false;
                            for (String str : e) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            hv5.c("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(e).toString());
                            hv5.c("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    hv5.a("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e3) {
            a = (byte) 2;
            hv5.a("Failed to instantiate SLF4J LoggerFactory", e3);
            throw new IllegalStateException("Unexpected initialization failure", e3);
        }
    }

    public static void d() {
        en4 en4Var = b;
        synchronized (en4Var) {
            try {
                ((yw6) en4Var.b).i = true;
                for (xw6 xw6Var : new ArrayList(((yw6) en4Var.b).m.values())) {
                    xw6Var.m = b(xw6Var.i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = ((yw6) b.b).n;
        int size = linkedBlockingQueue.size();
        ArrayList<zw6> arrayList = new ArrayList(Token.CASE);
        int i = 0;
        while (linkedBlockingQueue.drainTo(arrayList, Token.CASE) != 0) {
            for (zw6 zw6Var : arrayList) {
                if (zw6Var != null) {
                    xw6 xw6Var2 = zw6Var.b;
                    String str = xw6Var2.i;
                    if (xw6Var2.m == null) {
                        ed0.l("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(xw6Var2.m instanceof dn4)) {
                        if (!xw6Var2.k()) {
                            hv5.c(str);
                        } else if (xw6Var2.i(zw6Var.a) && xw6Var2.k()) {
                            try {
                                xw6Var2.o.invoke(xw6Var2.m, zw6Var);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i2 = i + 1;
                if (i == 0) {
                    if (zw6Var.b.k()) {
                        hv5.c("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        hv5.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        hv5.c("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(zw6Var.b.m instanceof dn4)) {
                        hv5.c("The following set of substitute loggers may have been accessed");
                        hv5.c("during the initialization phase. Logging calls during this");
                        hv5.c("phase were not honored. However, subsequent logging calls to these");
                        hv5.c("loggers will work as normally expected.");
                        hv5.c("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i = i2;
            }
            arrayList.clear();
        }
        yw6 yw6Var = (yw6) b.b;
        yw6Var.m.clear();
        yw6Var.n.clear();
    }

    public static void e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            ed0.l("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            String str = "Actual provider is of type [" + arrayList.get(0) + "]";
            if (gn4.b(2) >= gn4.b(hv5.b)) {
                hv5.b().println("SLF4J(I): ".concat(str));
                return;
            }
            return;
        }
        String str2 = "Connected with provider of type [" + ((en4) arrayList.get(0)).getClass().getName() + "]";
        int i = hv5.a;
        if (gn4.b(1) >= gn4.b(hv5.b)) {
            hv5.b().println("SLF4J(D): ".concat(str2));
        }
    }

    public static void f(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        hv5.c("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            hv5.c("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        hv5.c("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void g(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            hv5.c("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hv5.c("Found provider [" + ((en4) it.next()) + "]");
            }
            hv5.c("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
