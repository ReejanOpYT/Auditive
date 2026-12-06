package defpackage;

import android.view.MotionEvent;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vf4 {
    public static final vf4 a = new vf4();

    public final boolean a(MotionEvent motionEvent, int i) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i)) & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i)) & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE) < 2139095040;
    }
}
