package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ar2 extends c30 {
    public int g;

    @Override // defpackage.xy1
    public final void b(long j, long j2, long j3, List list, i34[] i34VarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.g, jElapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, jElapsedRealtime)) {
                    this.g = i;
                    return;
                }
            }
            lo0.i();
        }
    }

    @Override // defpackage.xy1
    public final int d() {
        return this.g;
    }

    @Override // defpackage.xy1
    public final int o() {
        return 0;
    }

    @Override // defpackage.xy1
    public final Object r() {
        return null;
    }
}
