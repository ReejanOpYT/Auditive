package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q91 implements l46 {
    public final /* synthetic */ r91 a;

    public q91(r91 r91Var) {
        this.a = r91Var;
    }

    @Override // defpackage.l46
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        r91 r91Var = this.a;
        float fFloatValue = ((Number) r91Var.a.invoke(Float.valueOf(f))).floatValue();
        r91Var.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        r91Var.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
