package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface n45 {
    static void a(wg wgVar, n45 n45Var) {
        Path path = wgVar.a;
        if (n45Var instanceof wg) {
            path.addPath(((wg) n45Var).a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            ed0.h("Unable to obtain android.graphics.Path");
        }
    }

    static void b(n45 n45Var, cz5 cz5Var) {
        wg wgVar = (wg) n45Var;
        RectF rectF = wgVar.b;
        if (rectF == null) {
            rectF = new RectF();
            wgVar.b = rectF;
        }
        float f = cz5Var.a;
        long j = cz5Var.h;
        long j2 = cz5Var.g;
        long j3 = cz5Var.f;
        long j4 = cz5Var.e;
        rectF.set(f, cz5Var.b, cz5Var.c, cz5Var.d);
        float[] fArr = wgVar.c;
        if (fArr == null) {
            fArr = new float[8];
            wgVar.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = wgVar.a;
        RectF rectF2 = wgVar.b;
        rectF2.getClass();
        float[] fArr2 = wgVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }
}
