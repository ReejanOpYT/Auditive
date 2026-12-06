package defpackage;

import com.auditive.app.playback.resolve.TrackIdentity;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pt6 extends CancellationException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt6(TrackIdentity trackIdentity) {
        super("Stale resolve for ".concat(trackIdentity.a()));
        trackIdentity.getClass();
    }
}
