package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tp0 implements Comparator {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ tp0(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.i;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                for (sf2 sf2Var : (sf2[]) obj3) {
                    int iN = kh7.n((Comparable) sf2Var.invoke(obj), (Comparable) sf2Var.invoke(obj2));
                    if (iN != 0) {
                        return iN;
                    }
                }
                return 0;
            default:
                a44 a44Var = (a44) obj3;
                return a44Var.d(obj2) - a44Var.d(obj);
        }
    }
}
