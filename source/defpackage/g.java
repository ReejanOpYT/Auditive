package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.Closeable;
import java.util.ArrayList;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final Bitmap.Config[] a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};
    public static final Bitmap.Config b = Bitmap.Config.HARDWARE;
    public static final up2 c = new up2((String[]) new ArrayList(20).toArray(new String[0]));

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || wv6.f0(str)) {
            return null;
        }
        String strE0 = wv6.E0(wv6.E0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(wv6.A0('.', wv6.A0('/', strE0, strE0), VideoStream.RESOLUTION_UNKNOWN));
    }

    public static final boolean c(Uri uri) {
        return ua3.m(uri.getScheme(), "file") && ua3.m((String) on0.m0(uri.getPathSegments()), "android_asset");
    }

    public static final int d(be1 be1Var, m26 m26Var) {
        if (be1Var instanceof zd1) {
            return ((zd1) be1Var).e;
        }
        int iOrdinal = m26Var.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        }
        ed0.b();
        return 0;
    }
}
