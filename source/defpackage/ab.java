package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ab implements gg2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ xb m;
    public final /* synthetic */ xs5 n;

    public /* synthetic */ ab(xb xbVar, xs5 xs5Var, byte b) {
        this.i = b;
        this.m = xbVar;
        this.n = xs5Var;
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.i;
        Unit unit = Unit.a;
        xs5 xs5Var = this.n;
        xb xbVar = this.m;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                bc bcVar = xbVar.a;
                bcVar.i.l(fFloatValue);
                bcVar.j.l(fFloatValue2);
                xs5Var.i = fFloatValue;
                break;
            default:
                bc bcVar2 = xbVar.a;
                bcVar2.i.l(fFloatValue);
                bcVar2.j.l(fFloatValue2);
                xs5Var.i = fFloatValue;
                break;
        }
        return unit;
    }
}
