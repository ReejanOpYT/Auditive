package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.Locale;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vi4 extends o34 {
    public final /* synthetic */ byte c1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi4(Context context, w34 w34Var, boolean z, Handler handler, ly1 ly1Var, yx yxVar, byte b) {
        super(context, l34.j, w34Var, z, handler, ly1Var, yxVar);
        this.c1 = b;
    }

    @Override // defpackage.o34, defpackage.v34
    public final int p0(w34 w34Var, pc2 pc2Var) {
        byte b = this.c1;
        String str = VideoStream.RESOLUTION_UNKNOWN;
        String lowerCase = null;
        pc2Var.getClass();
        switch (b) {
            case 0:
                String str2 = pc2Var.w;
                if (str2 != null) {
                    lowerCase = str2.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                if (lowerCase != null) {
                    str = lowerCase;
                }
                return (wv6.P(str, "eac3", false) || wv6.P(str, "ec-3", false) || wv6.P(str, "ac-3", false) || wv6.P(str, "ac3", false) || wv6.P(str, "ac4", false) || wv6.P(str, "mha1", false) || wv6.P(str, "mhm1", false)) ? super.p0(w34Var, pc2Var) : a30.e(0, 0, 0, 0);
            default:
                String str3 = pc2Var.w;
                if (str3 != null) {
                    lowerCase = str3.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                if (lowerCase != null) {
                    str = lowerCase;
                }
                return (wv6.P(str, "eac3", false) || wv6.P(str, "ec-3", false) || wv6.P(str, "ac-3", false) || wv6.P(str, "ac3", false) || wv6.P(str, "ac4", false) || wv6.P(str, "mha1", false) || wv6.P(str, "mhm1", false)) ? super.p0(w34Var, pc2Var) : a30.e(0, 0, 0, 0);
        }
    }
}
