package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ol0 {
    public static final ol0 c = new ol0();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, nl0 nl0Var, om3 om3Var, Class cls) {
        om3 om3Var2 = (om3) map.get(nl0Var);
        if (om3Var2 == null || om3Var == om3Var2) {
            if (om3Var2 == null) {
                map.put(nl0Var, om3Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + nl0Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + om3Var2 + ", new value " + om3Var);
    }

    public final ml0 a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            ml0 ml0VarA = (ml0) map2.get(superclass);
            if (ml0VarA == null) {
                ml0VarA = a(superclass, null);
            }
            map.putAll(ml0VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            ml0 ml0VarA2 = (ml0) map2.get(cls2);
            if (ml0VarA2 == null) {
                ml0VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : ml0VarA2.b.entrySet()) {
                b(map, (nl0) entry.getKey(), (om3) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            kx4 kx4Var = (kx4) method.getAnnotation(kx4.class);
            if (kx4Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!ym3.class.isAssignableFrom(parameterTypes[0])) {
                        ed0.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                om3 om3VarValue = kx4Var.value();
                if (parameterTypes.length > 1) {
                    if (!om3.class.isAssignableFrom(parameterTypes[1])) {
                        ed0.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (om3VarValue != om3.ON_ANY) {
                        ed0.j("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ed0.j("cannot have more than 2 params");
                    return null;
                }
                b(map, new nl0(method, i), om3VarValue, cls);
                z = true;
            }
        }
        ml0 ml0Var = new ml0(map);
        map2.put(cls, ml0Var);
        this.b.put(cls, Boolean.valueOf(z));
        return ml0Var;
    }
}
