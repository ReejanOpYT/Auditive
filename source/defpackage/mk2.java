package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mk2 extends a2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, mk2> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ij7 unknownFields;

    public mk2() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ij7.f;
    }

    public static mk2 d(Class cls) {
        mk2 mk2Var = defaultInstanceMap.get(cls);
        if (mk2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mk2Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (mk2Var != null) {
            return mk2Var;
        }
        try {
            mk2 mk2Var2 = (mk2) ((mk2) wj7.a.allocateInstance(cls)).c(6);
            if (mk2Var2 != null) {
                defaultInstanceMap.put(cls, mk2Var2);
                return mk2Var2;
            }
            lo0.i();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object e(Method method, mk2 mk2Var, Object... objArr) {
        try {
            return method.invoke(mk2Var, objArr);
        } catch (IllegalAccessException e) {
            cr4.l("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            cr4.l("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(mk2 mk2Var, boolean z) {
        byte bByteValue = ((Byte) mk2Var.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        jm5 jm5Var = jm5.c;
        jm5Var.getClass();
        boolean zC = jm5Var.a(mk2Var.getClass()).c(mk2Var);
        if (z) {
            mk2Var.c(2);
        }
        return zC;
    }

    public static void j(Class cls, mk2 mk2Var) {
        mk2Var.h();
        defaultInstanceMap.put(cls, mk2Var);
    }

    @Override // defpackage.a2
    public final int a(x26 x26Var) {
        int i;
        int i2;
        if (g()) {
            if (x26Var == null) {
                jm5 jm5Var = jm5.c;
                jm5Var.getClass();
                i2 = jm5Var.a(getClass()).i(this);
            } else {
                i2 = x26Var.i(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            ed0.l(gn4.l(i2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i3 = this.memoizedSerializedSize;
        if ((i3 & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE) != Integer.MAX_VALUE) {
            return i3 & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        }
        if (x26Var == null) {
            jm5 jm5Var2 = jm5.c;
            jm5Var2.getClass();
            i = jm5Var2.a(getClass()).i(this);
        } else {
            i = x26Var.i(this);
        }
        k(i);
        return i;
    }

    @Override // defpackage.a2
    public final void b(kn0 kn0Var) {
        jm5 jm5Var = jm5.c;
        jm5Var.getClass();
        x26 x26VarA = jm5Var.a(getClass());
        az5 az5Var = kn0Var.a;
        if (az5Var == null) {
            az5Var = new az5();
            Charset charset = j93.a;
            az5Var.i = kn0Var;
            kn0Var.a = az5Var;
        }
        x26VarA.f(this, az5Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        jm5 jm5Var = jm5.c;
        jm5Var.getClass();
        return jm5Var.a(getClass()).e(this, (mk2) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    }

    public final int hashCode() {
        if (g()) {
            jm5 jm5Var = jm5.c;
            jm5Var.getClass();
            return jm5Var.a(getClass()).g(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        jm5 jm5Var2 = jm5.c;
        jm5Var2.getClass();
        int iG = jm5Var2.a(getClass()).g(this);
        this.memoizedHashCode = iG;
        return iG;
    }

    public final mk2 i() {
        return (mk2) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            ed0.l(gn4.l(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = ib4.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        ib4.c(this, sb, 0);
        return sb.toString();
    }
}
