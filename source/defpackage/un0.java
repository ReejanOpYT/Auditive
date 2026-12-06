package defpackage;

import io.ktor.http.Url;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class un0 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ List m;

    public /* synthetic */ un0(List list, byte b) {
        this.i = b;
        this.m = list;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        List list = this.m;
        switch (b) {
            case 0:
                return list.iterator();
            case 1:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            default:
                return Url.segments_delegate$lambda$0(list);
        }
    }
}
