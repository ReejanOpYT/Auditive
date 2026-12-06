package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class k12 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;
    public final /* synthetic */ int n;

    public /* synthetic */ k12(Object obj, int i, byte b) {
        this.i = b;
        this.m = obj;
        this.n = i;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        int i = this.n;
        Object obj = this.m;
        switch (b) {
            case 0:
                ((sf2) obj).invoke(Integer.valueOf(i));
                break;
            case 1:
                ((sf2) obj).invoke(Integer.valueOf(i));
                break;
            default:
                ((zs4) obj).f(i);
                break;
        }
        return unit;
    }
}
