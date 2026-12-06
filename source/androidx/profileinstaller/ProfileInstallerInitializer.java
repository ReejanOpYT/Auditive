package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import defpackage.i98;
import defpackage.y33;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements y33 {
    @Override // defpackage.y33
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.y33
    public final Object b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: bl5
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new cl5(applicationContext, (byte) 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new i98((byte) 24);
    }
}
