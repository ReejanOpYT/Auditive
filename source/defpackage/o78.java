package defpackage;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o78 implements n78 {
    public final /* synthetic */ byte i;
    public final vd0 m;
    public Object n;
    public volatile Object o;

    public o78(byte b) {
        this.i = b;
        switch (b) {
            case 1:
                this.m = new vd0();
                this.n = pd8.class.getName();
                break;
            default:
                x07 x07Var = x07.n;
                this.m = new vd0();
                this.o = x07Var;
                break;
        }
    }

    @Override // defpackage.n78
    public Object a() {
        n78 n78Var = (n78) this.o;
        x07 x07Var = x07.m;
        if (n78Var != x07Var) {
            synchronized (this.m) {
                try {
                    if (((n78) this.o) != x07Var) {
                        Object objA = ((n78) this.o).a();
                        this.n = objA;
                        this.o = x07Var;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.n;
    }

    public Logger b() {
        Logger logger = (Logger) this.o;
        if (logger != null) {
            return logger;
        }
        synchronized (this.m) {
            try {
                Logger logger2 = (Logger) this.o;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger((String) this.n);
                this.o = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.i) {
            case 0:
                Object objP = (n78) this.o;
                if (objP == x07.m) {
                    String strValueOf = String.valueOf(this.n);
                    objP = oj5.p(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
                }
                String strValueOf2 = String.valueOf(objP);
                return oj5.p(new StringBuilder(strValueOf2.length() + 19), "Suppliers.memoize(", strValueOf2, ")");
            default:
                return super.toString();
        }
    }
}
