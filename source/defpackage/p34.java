package defpackage;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class p34 extends o51 {
    public final String i;

    public p34(IllegalStateException illegalStateException, r34 r34Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        String diagnosticInfo = null;
        sb.append(r34Var == null ? null : r34Var.a);
        super(sb.toString(), illegalStateException);
        if (nl7.a >= 21 && (illegalStateException instanceof MediaCodec.CodecException)) {
            diagnosticInfo = ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.i = diagnosticInfo;
    }
}
