package defpackage;

import android.media.MediaDrm;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eq1 {
    public static boolean a(Throwable th) {
        return th instanceof MediaDrm.MediaDrmStateException;
    }

    public static int b(Throwable th) {
        return nl7.u(nl7.v(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
    }
}
