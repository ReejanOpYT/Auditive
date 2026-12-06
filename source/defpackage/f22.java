package defpackage;

import java.util.Comparator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f22 implements Comparator {
    public final /* synthetic */ byte i;
    public final /* synthetic */ LinkedHashSet m;

    public /* synthetic */ f22(LinkedHashSet linkedHashSet, byte b) {
        this.i = b;
        this.m = linkedHashSet;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.i;
        LinkedHashSet linkedHashSet = this.m;
        switch (b) {
            case 0:
                break;
        }
        return Boolean.valueOf(linkedHashSet.contains(((kw7) obj).a)).compareTo(Boolean.valueOf(linkedHashSet.contains(((kw7) obj2).a)));
    }
}
