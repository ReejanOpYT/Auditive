package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ll0 implements KClass, dl0, dg3 {
    public static final Map m;
    public final Class i;

    static {
        List listE = o90.E(qf2.class, sf2.class, gg2.class, ig2.class, jg2.class, kg2.class, lg2.class, mg2.class, ng2.class, og2.class, rf2.class, tf2.class, uf2.class, vf2.class, wf2.class, xf2.class, yf2.class, zf2.class, ag2.class, bg2.class, dg2.class, eg2.class, fg2.class);
        ArrayList arrayList = new ArrayList(pn0.S(listE, 10));
        int i = 0;
        for (Object obj : listE) {
            int i2 = i + 1;
            if (i < 0) {
                o90.O();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        m = r04.S(arrayList);
    }

    public ll0(Class cls) {
        cls.getClass();
        this.i = cls;
    }

    @Override // kotlin.reflect.KClass
    public final String a() {
        String strM;
        Class cls = this.i;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strM2 = l5.m(cls.getName());
            return strM2 == null ? cls.getCanonicalName() : strM2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strM = l5.m(componentType.getName())) != null) {
            strConcat = strM.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    @Override // defpackage.dl0
    public final Class b() {
        return this.i;
    }

    @Override // kotlin.reflect.KClass
    public final String c() {
        String strS;
        Class cls = this.i;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strS2 = l5.S(cls.getName());
                return strS2 == null ? cls.getSimpleName() : strS2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strS = l5.S(componentType.getName())) != null) {
                strConcat = strS.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return wv6.y0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return wv6.x0('$', simpleName, simpleName);
        }
        return wv6.y0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    @Override // kotlin.reflect.KClass
    public final boolean d(Object obj) {
        Class clsV = this.i;
        clsV.getClass();
        Map map = m;
        map.getClass();
        Integer num = (Integer) map.get(clsV);
        if (num != null) {
            return kh7.A(num.intValue(), obj);
        }
        if (clsV.isPrimitive()) {
            clsV = nb1.v(dt5.a(clsV));
        }
        return clsV.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ll0) && nb1.v(this).equals(nb1.v((KClass) obj));
    }

    @Override // defpackage.dg3
    public final GenericDeclaration findJavaDeclaration() {
        return this.i;
    }

    @Override // kotlin.reflect.KClass
    public final int hashCode() {
        return nb1.v(this).hashCode();
    }

    public final String toString() {
        return this.i.toString() + " (Kotlin reflection is not available)";
    }
}
