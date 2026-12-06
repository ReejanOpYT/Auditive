package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pe8 extends ce8 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb;
    protected w28 zzc;

    public pe8() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = w28.e;
    }

    public static pe8 f(Class cls) {
        Map map = zzd;
        pe8 pe8Var = (pe8) map.get(cls);
        if (pe8Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                pe8Var = (pe8) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (pe8Var != null) {
            return pe8Var;
        }
        try {
            pe8 pe8Var2 = (pe8) ((pe8) y28.a.allocateInstance(cls)).i(6, null);
            if (pe8Var2 != null) {
                map.put(cls, pe8Var2);
                return pe8Var2;
            }
            lo0.i();
            return null;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static void g(Class cls, pe8 pe8Var) {
        pe8Var.k();
        zzd.put(cls, pe8Var);
    }

    public static Object h(Method method, pe8 pe8Var, Object... objArr) {
        try {
            return method.invoke(pe8Var, objArr);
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

    @Override // defpackage.ce8
    public final int a() {
        if (j()) {
            int iD = gf8.c.a(getClass()).d(this);
            if (iD >= 0) {
                return iD;
            }
            e18.a(String.valueOf(iD).length() + 42, iD);
            return 0;
        }
        int i = this.zzb & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iD2 = gf8.c.a(getClass()).d(this);
        if (iD2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iD2;
            return iD2;
        }
        e18.a(String.valueOf(iD2).length() + 42, iD2);
        return 0;
    }

    @Override // defpackage.ce8
    public final int b(jf8 jf8Var) {
        if (j()) {
            int iD = jf8Var.d(this);
            if (iD >= 0) {
                return iD;
            }
            e18.a(String.valueOf(iD).length() + 42, iD);
            return 0;
        }
        int i = this.zzb & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iD2 = jf8Var.d(this);
        if (iD2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iD2;
            return iD2;
        }
        e18.a(String.valueOf(iD2).length() + 42, iD2);
        return 0;
    }

    public final oe8 d() {
        return (oe8) i(5, null);
    }

    public final void e() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return gf8.c.a(getClass()).e(this, (pe8) obj);
    }

    public final int hashCode() {
        if (j()) {
            return gf8.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iF = gf8.c.a(getClass()).f(this);
        this.zza = iF;
        return iF;
    }

    public abstract Object i(int i, pe8 pe8Var);

    public final boolean j() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void k() {
        this.zzb &= ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = cf8.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        cf8.b(this, sb, 0);
        return sb.toString();
    }
}
