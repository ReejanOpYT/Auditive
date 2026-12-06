package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface d24 {
    default int a(ma3 ma3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new d81((la3) list.get(i2), na3.m, ra3.i, b));
        }
        return d(new bb3(ma3Var, ma3Var.getLayoutDirection()), arrayList, fw0.b(0, 0, 0, i, 7)).e();
    }

    e24 d(f24 f24Var, List list, long j);

    default int e(ma3 ma3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new d81((la3) list.get(i2), na3.i, ra3.i, b));
        }
        return d(new bb3(ma3Var, ma3Var.getLayoutDirection()), arrayList, fw0.b(0, 0, 0, i, 7)).e();
    }

    default int g(ma3 ma3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new d81((la3) list.get(i2), na3.m, ra3.m, b));
        }
        return d(new bb3(ma3Var, ma3Var.getLayoutDirection()), arrayList, fw0.b(0, i, 0, 0, 13)).c();
    }

    default int i(ma3 ma3Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new d81((la3) list.get(i2), na3.i, ra3.m, b));
        }
        return d(new bb3(ma3Var, ma3Var.getLayoutDirection()), arrayList, fw0.b(0, i, 0, 0, 13)).c();
    }
}
