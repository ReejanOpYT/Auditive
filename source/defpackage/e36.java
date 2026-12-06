package defpackage;

import android.net.Uri;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class e36 {
    public static String a(String str) {
        str.getClass();
        String strEncode = Uri.encode(str);
        String strH = strEncode != null ? dw6.H(dw6.H(dw6.H(dw6.H(strEncode, "/", "%2F"), "?", "%3F"), "&", "%26"), "#", "%23") : null;
        return strH == null ? VideoStream.RESOLUTION_UNKNOWN : strH;
    }
}
