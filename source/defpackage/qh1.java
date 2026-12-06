package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qh1 implements um5 {
    public static final Object c = new Object();
    public volatile um5 a;
    public volatile Object b = c;

    public qh1(um5 um5Var) {
        this.a = um5Var;
    }

    public static qh1 a(um5 um5Var) {
        if (um5Var instanceof qh1) {
            return (qh1) um5Var;
        }
        um5Var.getClass();
        return new qh1(um5Var);
    }

    public static um5 b(um5 um5Var) {
        return um5Var instanceof qh1 ? um5Var : new qh1(um5Var);
    }

    @Override // defpackage.tm5
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
