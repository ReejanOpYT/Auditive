package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f2 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Collection m;

    public /* synthetic */ f2(Collection collection, byte b) {
        this.i = b;
        this.m = collection;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        boolean zContains;
        byte b = this.i;
        Collection<?> collection = this.m;
        switch (b) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            default:
                zContains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
