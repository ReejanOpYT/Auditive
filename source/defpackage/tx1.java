package defpackage;

import android.app.ApplicationExitInfo;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tx1 implements sf2 {
    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        g01 g01Var;
        int reason = ((ApplicationExitInfo) obj).getReason();
        if (reason == 3) {
            g01Var = g01.LOW_MEMORY;
        } else if (reason == 4) {
            g01Var = g01.UNCAUGHT_EXCEPTION;
        } else if (reason == 5) {
            g01Var = g01.NATIVE_CRASH;
        } else if (reason != 6) {
            g01Var = reason != 9 ? null : g01.EXCESSIVE_RESOURCE_USE;
        } else {
            g01Var = g01.ANR;
        }
        return Boolean.valueOf(g01Var != null);
    }
}
