package defpackage;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yg {
    public final PathMeasure a;

    public yg(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final void a(float f, float f2, wg wgVar) {
        this.a.getSegment(f, f2, wgVar.a, true);
    }
}
