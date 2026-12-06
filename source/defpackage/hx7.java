package defpackage;

import java.util.Locale;
import org.schabi.newpipe.extractor.MediaFormat;
import org.schabi.newpipe.extractor.NewPipe;
import org.schabi.newpipe.extractor.stream.AudioStream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hx7 {
    public static final fx7 Companion = new fx7();
    public final hw4 a;
    public final iw4 b;
    public volatile boolean c;

    public hx7(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = new iw4(hw4Var);
    }

    public static int a(AudioStream audioStream, boolean z) {
        String codec;
        MediaFormat format = audioStream.getFormat();
        String str = format != null ? format.mimeType : null;
        if (str == null) {
            str = VideoStream.RESOLUTION_UNKNOWN;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        boolean z2 = wv6.P(lowerCase, "webm", false) || ((codec = audioStream.getCodec()) != null && wv6.P(codec, "opus", true));
        boolean z3 = wv6.P(lowerCase, "mp4", false) || wv6.P(lowerCase, "m4a", false);
        if (z && z2) {
            return 0;
        }
        if (audioStream.getItag() == 140 || z3) {
            return 1;
        }
        return (audioStream.getItag() == 251 || z2) ? 2 : 3;
    }

    public static Object c(hx7 hx7Var, String str, uy6 uy6Var, int i) {
        boolean z = (i & 4) == 0;
        hx7Var.getClass();
        n91 n91Var = wg1.a;
        return ua3.x0(e81.n, new ui7(hx7Var, str, z, (cy0) null), uy6Var);
    }

    public final void b() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            if (this.c) {
                return;
            }
            NewPipe.init(this.b);
            this.c = true;
        }
    }
}
