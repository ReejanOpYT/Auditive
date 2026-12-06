package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bj1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ qf2 m;

    public /* synthetic */ bj1(qf2 qf2Var, byte b) {
        this.i = b;
        this.m = qf2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        float f;
        byte b = this.i;
        Unit unit = Unit.a;
        qf2 qf2Var = this.m;
        switch (b) {
            case 0:
                qf2Var.b();
                return unit;
            case 1:
                qf2Var.b();
                return unit;
            case 2:
                qf2Var.b();
                break;
            case 3:
                qf2Var.b();
                break;
            case 4:
                return new d91(0, 0.0f, qf2Var);
            case 5:
                float fFloatValue = ((Number) qf2Var.b()).floatValue();
                f = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
                return Float.valueOf(f <= 1.0f ? f : 1.0f);
            case 6:
                float fFloatValue2 = ((Number) qf2Var.b()).floatValue();
                f = fFloatValue2 >= 0.0f ? fFloatValue2 : 0.0f;
                return Float.valueOf(f <= 1.0f ? f : 1.0f);
            default:
                qf2Var.b();
                return unit;
        }
        return Boolean.TRUE;
    }
}
