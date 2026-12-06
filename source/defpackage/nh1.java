package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nh1 implements fa6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public nh1(i62 i62Var, vg0 vg0Var) {
        this.a = (byte) 1;
        ma6 ma6Var = ma6.i;
        this.b = i62Var;
        this.c = vg0Var;
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return new mh1(new ze7((w17) obj2), (sf2) obj);
            case 1:
                return new d72(this);
            case 2:
                return new uk2(this);
            default:
                ArrayList arrayList = new ArrayList();
                h62 h62Var = new h62((i62) obj2);
                while (h62Var.hasNext()) {
                    arrayList.add(h62Var.next());
                }
                sn0.V(arrayList, (Comparator) obj);
                return arrayList.iterator();
        }
    }

    public /* synthetic */ nh1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
