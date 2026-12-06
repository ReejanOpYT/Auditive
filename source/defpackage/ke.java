package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ke implements ViewTranslationCallback {
    public static final ke a = new ke();

    public final boolean onClearTranslation(View view) {
        qf2 qf2Var;
        view.getClass();
        ue contentCaptureManager$ui = ((ae) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.p = pe.i;
        a83 a83VarD = contentCaptureManager$ui.d();
        Object[] objArr = a83VarD.c;
        long[] jArr = a83VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        jm4 jm4Var = ((m96) objArr[(i << 3) + i3]).a.d.i;
                        Object objG = jm4Var.g(p96.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = jm4Var.g(e96.n);
                            g3 g3Var = (g3) (objG2 != null ? objG2 : null);
                            if (g3Var != null && (qf2Var = (qf2) g3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        sf2 sf2Var;
        view.getClass();
        ue contentCaptureManager$ui = ((ae) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.p = pe.i;
        a83 a83VarD = contentCaptureManager$ui.d();
        Object[] objArr = a83VarD.c;
        long[] jArr = a83VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        jm4 jm4Var = ((m96) objArr[(i << 3) + i3]).a.d.i;
                        Object objG = jm4Var.g(p96.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (ua3.m(objG, Boolean.TRUE)) {
                            Object objG2 = jm4Var.g(e96.m);
                            g3 g3Var = (g3) (objG2 != null ? objG2 : null);
                            if (g3Var != null && (sf2Var = (sf2) g3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        sf2 sf2Var;
        view.getClass();
        ue contentCaptureManager$ui = ((ae) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.p = pe.m;
        a83 a83VarD = contentCaptureManager$ui.d();
        Object[] objArr = a83VarD.c;
        long[] jArr = a83VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        jm4 jm4Var = ((m96) objArr[(i << 3) + i3]).a.d.i;
                        Object objG = jm4Var.g(p96.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (ua3.m(objG, Boolean.FALSE)) {
                            Object objG2 = jm4Var.g(e96.m);
                            g3 g3Var = (g3) (objG2 != null ? objG2 : null);
                            if (g3Var != null && (sf2Var = (sf2) g3Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
