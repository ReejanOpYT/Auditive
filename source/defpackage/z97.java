package defpackage;

import java.util.concurrent.CancellationException;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z97 extends CancellationException implements oy0 {
    public final transient fc3 i;

    public z97(String str, fc3 fc3Var) {
        super(str);
        this.i = fc3Var;
    }

    @Override // defpackage.oy0
    public final Throwable a() {
        String message = getMessage();
        if (message == null) {
            message = VideoStream.RESOLUTION_UNKNOWN;
        }
        z97 z97Var = new z97(message, this.i);
        z97Var.initCause(this);
        return z97Var;
    }
}
