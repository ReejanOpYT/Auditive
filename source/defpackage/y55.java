package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y55 extends z55 implements wt0 {
    public static final y55 o = new y55(ag7.e, 0);

    @Override // defpackage.z55
    public final b65 a() {
        x55 x55Var = new x55(this);
        x55Var.r = this;
        return x55Var;
    }

    @Override // defpackage.z55
    public final b65 b() {
        x55 x55Var = new x55(this);
        x55Var.r = this;
        return x55Var;
    }

    @Override // defpackage.z55, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof pm5) {
            return super.containsKey((pm5) obj);
        }
        return false;
    }

    @Override // defpackage.z55, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof zl7) {
            return super.containsValue((zl7) obj);
        }
        return false;
    }

    public final y55 d(pm5 pm5Var, zl7 zl7Var) {
        jk0 jk0VarU = this.i.u(pm5Var.hashCode(), pm5Var, zl7Var, 0);
        return jk0VarU == null ? this : new y55((ag7) jk0VarU.b, this.m + (jk0VarU.a ? 1 : 0));
    }

    @Override // defpackage.z55, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof pm5) {
            return (zl7) super.get((pm5) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof pm5) ? obj2 : (zl7) super.getOrDefault((pm5) obj, (zl7) obj2);
    }
}
