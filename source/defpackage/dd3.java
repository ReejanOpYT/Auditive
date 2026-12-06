package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dd3 implements zu4 {
    public final /* synthetic */ byte a;

    @Override // defpackage.zt1
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new cu1("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                av4 av4Var = (av4) obj2;
                av4Var.a(mm5.f, entry.getKey());
                av4Var.a(mm5.g, entry.getValue());
                return;
            default:
                throw new cu1("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
