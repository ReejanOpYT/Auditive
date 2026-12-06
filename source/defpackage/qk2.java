package defpackage;

import android.net.Uri;
import com.auditive.app.data.generate.StoredTrack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.channel.tabs.ChannelTabs;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qk2 {
    public static final gt5 a = new gt5("\\s+");
    public static final gt5 b = new gt5("[A-Za-z0-9_-]{11}");

    public static final List a(List list) {
        list.getClass();
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nk2 nk2Var = (nk2) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!e((nk2) it2.next(), nk2Var));
            }
            arrayList.add(nk2Var);
        }
        return arrayList;
    }

    public static final boolean b(String str) {
        return str != null && dw6.K(str, "/", false);
    }

    public static final boolean c(nk2 nk2Var) {
        nk2Var.getClass();
        return b(nk2Var.d);
    }

    public static final String d(String str) {
        str.getClass();
        return a.g(wv6.I0(str).toString(), Stream.ID_UNKNOWN);
    }

    public static final boolean e(nk2 nk2Var, nk2 nk2Var2) {
        nk2Var.getClass();
        String str = nk2Var.a;
        nk2Var2.getClass();
        String str2 = nk2Var2.a;
        String strH = h(nk2Var);
        String strH2 = h(nk2Var2);
        if (strH != null && strH.equals(strH2)) {
            return true;
        }
        if (wv6.f0(str) && wv6.f0(str2)) {
            return false;
        }
        if (nk2Var.b().equals(nk2Var2.b())) {
            return true;
        }
        return dw6.C(wv6.I0(str).toString(), wv6.I0(str2).toString(), true) && dw6.C(wv6.I0(nk2Var.b).toString(), wv6.I0(nk2Var2.b).toString(), true);
    }

    public static final nk2 f(StoredTrack storedTrack) {
        storedTrack.getClass();
        String name = storedTrack.getName();
        String str = VideoStream.RESOLUTION_UNKNOWN;
        if (name == null) {
            name = VideoStream.RESOLUTION_UNKNOWN;
        }
        String artist = storedTrack.getArtist();
        if (artist == null) {
            artist = VideoStream.RESOLUTION_UNKNOWN;
        }
        String image = storedTrack.getImage();
        String url = storedTrack.getUrl();
        if (url != null) {
            str = url;
        }
        String str2 = str;
        return new nk2(name, artist, image, str2, storedTrack.getAlbum(), Token.ASSIGN_MOD);
    }

    public static final StoredTrack g(nk2 nk2Var) {
        nk2Var.getClass();
        return new StoredTrack(nk2Var.a, nk2Var.b, nk2Var.d, nk2Var.c, nk2Var.h);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    public static final String h(nk2 nk2Var) {
        Object dx5Var;
        String host;
        String str;
        nk2Var.getClass();
        String string = wv6.I0(nk2Var.d).toString();
        gt5 gt5Var = b;
        if (gt5Var.e(string)) {
            return string;
        }
        try {
            dx5Var = Uri.parse(string);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        Uri uri = (Uri) dx5Var;
        if (uri == null || (host = uri.getHost()) == null) {
            return null;
        }
        String lowerCase = host.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase.equals("youtu.be")) {
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.getClass();
            str = (String) on0.m0(pathSegments);
        } else if (lowerCase.equals("youtube.com") || dw6.B(lowerCase, ".youtube.com", false)) {
            String queryParameter = uri.getQueryParameter("v");
            if (queryParameter == null) {
                List<String> pathSegments2 = uri.getPathSegments();
                Set setM0 = qr.m0(new String[]{"embed", ChannelTabs.SHORTS, "live"});
                pathSegments2.getClass();
                if (!on0.d0(setM0, on0.m0(pathSegments2))) {
                    pathSegments2 = null;
                }
                if (pathSegments2 != null) {
                    str = (String) on0.n0(1, pathSegments2);
                } else {
                    str = null;
                }
            } else {
                str = queryParameter;
            }
        } else {
            str = null;
        }
        if (str == null || !gt5Var.e(str)) {
            return null;
        }
        return str;
    }
}
