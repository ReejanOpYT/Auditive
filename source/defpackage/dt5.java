package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dt5 {
    public static final et5 a;
    public static final KClass[] b;

    static {
        et5 et5Var = null;
        try {
            et5Var = (et5) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (et5Var == null) {
            et5Var = new et5();
        }
        a = et5Var;
        b = new KClass[0];
    }

    public static ll0 a(Class cls) {
        a.getClass();
        return new ll0(cls);
    }

    public static nh7 b(Class cls) {
        ll0 ll0VarA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        list.getClass();
        return new nh7(ll0VarA, list, 1);
    }

    public static void c(mh7 mh7Var, nh7 nh7Var) {
        et5 et5Var = a;
        List listSingletonList = Collections.singletonList(nh7Var);
        et5Var.getClass();
        listSingletonList.getClass();
        if (mh7Var.p == null) {
            mh7Var.p = listSingletonList;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + mh7Var + "' have already been initialized.").toString());
    }

    public static nh7 d(Class cls) {
        ll0 ll0VarA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        list.getClass();
        return new nh7(ll0VarA, list, 0);
    }

    public static nh7 e(Class cls, ff3 ff3Var) {
        ll0 ll0VarA = a(cls);
        List listSingletonList = Collections.singletonList(ff3Var);
        a.getClass();
        listSingletonList.getClass();
        return new nh7(ll0VarA, listSingletonList, 0);
    }

    public static nh7 f(Class cls, ff3... ff3VarArr) {
        ll0 ll0VarA = a(cls);
        List listL0 = qr.l0(ff3VarArr);
        a.getClass();
        return new nh7(ll0VarA, listL0, 0);
    }
}
