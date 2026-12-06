package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sr implements fa6 {
    public final /* synthetic */ byte a;
    public final Object b;

    public sr() {
        this.a = (byte) 6;
        this.b = new ArrayList();
    }

    public void c(Object obj, String str) {
        ((ArrayList) this.b).add(new wl7(str, obj));
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new f1((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return new jo3(this);
            case 3:
                return ad1.B((gg2) obj);
            case 4:
                return (Iterator) obj;
            case 5:
                return new io3((CharSequence) obj);
            default:
                return ((ArrayList) obj).iterator();
        }
    }

    public /* synthetic */ sr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
