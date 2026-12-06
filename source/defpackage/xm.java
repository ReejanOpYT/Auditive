package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xm implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ qf2 m;

    public /* synthetic */ xm(qf2 qf2Var, byte b) {
        this.i = b;
        this.m = qf2Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        qf2 qf2Var = this.m;
        switch (b) {
            case 0:
                ((wn2) obj).setAlpha(((Number) qf2Var.b()).floatValue());
                return unit;
            case 1:
                return qf2Var.b();
            case 2:
                qf2Var.b();
                return unit;
            case 3:
                qf2Var.b();
                return unit;
            case 4:
                qf2Var.b();
                return unit;
            case 5:
                wn2 wn2Var = (wn2) obj;
                wn2Var.getClass();
                float fFloatValue = ((Number) qf2Var.b()).floatValue();
                wn2Var.setAlpha(fFloatValue * fFloatValue);
                wn2Var.setTranslationY((1.0f - fFloatValue) * (-Float.intBitsToFloat((int) (wn2Var.mo75getSizeNHjbRc() & 4294967295L))) * 0.6f);
                return unit;
            case 6:
                s96 s96Var = (s96) obj;
                Object objB = qf2Var.b();
                Float f = (Float) (Float.isNaN(((Number) objB).floatValue()) ? null : objB);
                q96.h(s96Var, new gl5(f != null ? f.floatValue() : 0.0f, new wm0(0.0f, 1.0f), 0));
                return unit;
            case 7:
                s96 s96Var2 = (s96) obj;
                Object objB2 = qf2Var.b();
                Float f2 = (Float) (Float.isNaN(((Number) objB2).floatValue()) ? null : objB2);
                q96.h(s96Var2, new gl5(f2 != null ? f2.floatValue() : 0.0f, new wm0(0.0f, 1.0f), 0));
                return unit;
            case 8:
                ((Float) obj).floatValue();
                return Float.valueOf(((Number) qf2Var.b()).floatValue());
            case 9:
                return (pv4) qf2Var.b();
            default:
                ((Boolean) obj).booleanValue();
                qf2Var.b();
                return unit;
        }
    }
}
