package defpackage;

import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dr3 {
    public static final Map a = r04.L(new Pair("mp3", "audio/mpeg"), new Pair("flac", "audio/flac"), new Pair("wav", "audio/wav"), new Pair("wave", "audio/wav"), new Pair("ogg", "audio/ogg"), new Pair("oga", "audio/ogg"), new Pair("opus", "audio/ogg"), new Pair("m4a", "audio/mp4"), new Pair("m4b", "audio/mp4"), new Pair("mp4", "audio/mp4"), new Pair("alac", "audio/mp4"), new Pair("aac", "audio/aac"), new Pair("mka", "audio/x-matroska"), new Pair("webm", "audio/webm"), new Pair("amr", "audio/amr"), new Pair("ac3", "audio/ac3"));
    public static final Set b = qr.m0(new String[]{"aif", "aiff", "aifc", "ape", "wma", "dsf", "dff", "wv", "mpc", "tta", "mid", "midi"});

    public static String a(String str) {
        str.getClass();
        String lowerCase = wv6.A0('.', wv6.A0('/', str, str), VideoStream.RESOLUTION_UNKNOWN).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String strN0 = wv6.n0("file://", str);
        if (qk2.b(strN0) && wv6.P(strN0, "/local_music/", false)) {
            return strN0;
        }
        return null;
    }
}
