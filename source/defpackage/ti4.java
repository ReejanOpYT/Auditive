package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ti4 {
    public static void a(Context context, AudioManager audioManager, ci4 ci4Var) {
        context.getClass();
        Spatializer spatializer = audioManager.getSpatializer();
        spatializer.getClass();
        spatializer.addOnSpatializerStateChangedListener(context.getMainExecutor(), new pa1(ci4Var, (byte) 1));
    }
}
