package defpackage;

import android.media.DeniedByServerException;
import android.media.NotProvisionedException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dq1 {
    public static boolean a(Throwable th) {
        return th instanceof DeniedByServerException;
    }

    public static boolean b(Throwable th) {
        return th instanceof e71;
    }

    public static boolean c(Throwable th) {
        return th instanceof NotProvisionedException;
    }
}
