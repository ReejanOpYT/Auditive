package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r91 implements z46 {
    public final sf2 a;
    public final q91 b = new q91(this);
    public final ym4 c = new ym4();
    public final r35 d;
    public final r35 e;
    public final r35 f;

    public r91(sf2 sf2Var) {
        this.a = sf2Var;
        Boolean bool = Boolean.FALSE;
        this.d = jm6.k(bool);
        this.e = jm6.k(bool);
        this.f = jm6.k(bool);
    }

    @Override // defpackage.z46
    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.z46
    public final Object c(tm4 tm4Var, gg2 gg2Var, dy0 dy0Var) {
        Object objQ = oe.q(new u((Object) this, (Object) tm4Var, (Object) gg2Var, (cy0) null, (byte) 20), dy0Var);
        return objQ == vz0.i ? objQ : Unit.a;
    }

    @Override // defpackage.z46
    public final float e(float f) {
        return ((Number) this.a.invoke(Float.valueOf(f))).floatValue();
    }
}
