package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r52 implements vf3 {
    public final boolean a;

    public r52(boolean z) {
        this.a = z;
    }

    @Override // defpackage.vf3
    public final String a(Object obj, kz4 kz4Var) {
        File file = (File) obj;
        if (!this.a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
