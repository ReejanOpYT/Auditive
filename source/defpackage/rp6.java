package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rp6 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ float m;
    public final /* synthetic */ xs5 n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ rp6(float f, xs5 xs5Var, Object obj, Object obj2, byte b) {
        this.i = b;
        this.m = f;
        this.n = xs5Var;
        this.o = obj;
        this.p = obj2;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        float fA = 0.0f;
        Unit unit = Unit.a;
        Object obj2 = this.p;
        Object obj3 = this.o;
        xs5 xs5Var = this.n;
        float f = this.m;
        switch (b) {
            case 0:
                l46 l46Var = (l46) obj3;
                sf2 sf2Var = (sf2) obj2;
                hl hlVar = (hl) obj;
                float fAbs = Math.abs(((Number) hlVar.e.getValue()).floatValue());
                float fAbs2 = Math.abs(f);
                r35 r35Var = hlVar.e;
                if (fAbs < fAbs2) {
                    dk6.b(hlVar, l46Var, sf2Var, ((Number) r35Var.getValue()).floatValue() - xs5Var.i);
                    xs5Var.i = ((Number) r35Var.getValue()).floatValue();
                } else {
                    float fD = dk6.d(((Number) r35Var.getValue()).floatValue(), f);
                    dk6.b(hlVar, l46Var, sf2Var, fD - xs5Var.i);
                    hlVar.a();
                    xs5Var.i = fD;
                }
                break;
            case 1:
                l46 l46Var2 = (l46) obj3;
                sf2 sf2Var2 = (sf2) obj2;
                hl hlVar2 = (hl) obj;
                float fD2 = dk6.d(((Number) hlVar2.e.getValue()).floatValue(), f);
                float f2 = fD2 - xs5Var.i;
                try {
                    fA = l46Var2.a(f2);
                } catch (CancellationException unused) {
                    hlVar2.a();
                }
                sf2Var2.invoke(Float.valueOf(fA));
                if (Math.abs(f2 - fA) > 0.5f || fD2 != ((Number) hlVar2.e.getValue()).floatValue()) {
                    hlVar2.a();
                }
                xs5Var.i += fA;
                break;
            default:
                yb ybVar = (yb) obj3;
                xs5 xs5Var2 = (xs5) obj2;
                hl hlVar3 = (hl) obj;
                r35 r35Var2 = hlVar3.e;
                if ((((Number) r35Var2.getValue()).floatValue() < f && xs5Var.i > f) || (((Number) r35Var2.getValue()).floatValue() > f && xs5Var.i < f)) {
                    float fFloatValue = ((Number) r35Var2.getValue()).floatValue();
                    if (f == 0.0f) {
                        f = 0.0f;
                    } else if (f <= 0.0f ? fFloatValue >= f : fFloatValue <= f) {
                        f = fFloatValue;
                    }
                    ybVar.a(f, ((Number) hlVar3.b()).floatValue());
                    xs5Var2.i = Float.isNaN(((Number) hlVar3.b()).floatValue()) ? 0.0f : ((Number) hlVar3.b()).floatValue();
                    xs5Var.i = f;
                    hlVar3.a();
                } else {
                    ybVar.a(((Number) r35Var2.getValue()).floatValue(), ((Number) hlVar3.b()).floatValue());
                    xs5Var2.i = ((Number) hlVar3.b()).floatValue();
                    xs5Var.i = ((Number) r35Var2.getValue()).floatValue();
                }
                break;
        }
        return unit;
    }
}
