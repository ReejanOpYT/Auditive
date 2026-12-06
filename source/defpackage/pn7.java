package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pn7 {
    public final nr a;
    public final nr b;
    public final nr c;

    public pn7(nr nrVar, nr nrVar2, nr nrVar3) {
        this.a = nrVar;
        this.b = nrVar2;
        this.c = nrVar3;
    }

    public abstract qn7 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        nr nrVar = this.c;
        Class cls2 = (Class) nrVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        nrVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        nr nrVar = this.a;
        Method method = (Method) nrVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, pn7.class.getClassLoader()).getDeclaredMethod("read", pn7.class);
        nrVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        nr nrVar = this.b;
        Method method = (Method) nrVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, pn7.class);
        nrVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((qn7) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((qn7) this).e.readParcelable(qn7.class.getClassLoader());
    }

    public final rn7 h() {
        String string = ((qn7) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (rn7) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            cr4.l("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            cr4.l("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            cr4.l("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            cr4.l("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((qn7) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((qn7) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(rn7 rn7Var) {
        if (rn7Var == null) {
            ((qn7) this).e.writeString(null);
            return;
        }
        try {
            ((qn7) this).e.writeString(b(rn7Var.getClass()).getName());
            qn7 qn7VarA = a();
            try {
                d(rn7Var.getClass()).invoke(null, rn7Var, qn7VarA);
                Parcel parcel = qn7VarA.e;
                int i = qn7VarA.i;
                if (i >= 0) {
                    int i2 = qn7VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                cr4.l("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                cr4.l("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                cr4.l("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                cr4.l("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            cr4.l(rn7Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
