package com.metrolist.innertubex.extraction;

import defpackage.d14;
import defpackage.dj6;
import defpackage.dw6;
import defpackage.dx5;
import defpackage.f14;
import defpackage.f83;
import defpackage.g21;
import defpackage.gn4;
import defpackage.gt5;
import defpackage.ua3;
import defpackage.uo5;
import defpackage.wv6;
import io.ktor.http.Url;
import org.schabi.newpipe.extractor.services.youtube.YoutubeParsingHelper;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackNonceKt {
    private static final String CPN_ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_";
    private static final gt5 CPN_REGEX = new gt5("([?&])cpn=[^&#]*");

    private static final String addQueryBeforeFragment(String str, String str2) {
        int iC0 = wv6.c0(str, '#', 0, 6);
        String strSubstring = iC0 < 0 ? str : str.substring(0, iC0);
        return g21.o(strSubstring, gn4.p(wv6.Q(strSubstring, '?') ? "&" : "?", str2), iC0 < 0 ? VideoStream.RESOLUTION_UNKNOWN : str.substring(iC0));
    }

    public static final String appendClientPlaybackNonce(String str, String str2) {
        Url urlApprovedMediaUrl;
        str.getClass();
        str2.getClass();
        return (!validNonce(str2) || (urlApprovedMediaUrl = approvedMediaUrl(str)) == null || urlApprovedMediaUrl.getParameters().contains(YoutubeParsingHelper.CPN)) ? str : addQueryBeforeFragment(str, "cpn=".concat(str2));
    }

    private static final Url approvedMediaUrl(String str) {
        Object dx5Var;
        try {
            dx5Var = dj6.c(str);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        if (dx5Var instanceof dx5) {
            dx5Var = null;
        }
        Url url = (Url) dx5Var;
        if (url == null || !url.getProtocol().i.equals("https") || url.getPort() != 443) {
            return null;
        }
        if ((ua3.m(url.getHost(), "googlevideo.com") || dw6.B(url.getHost(), ".googlevideo.com", false)) && ua3.m(url.getEncodedPath(), "/videoplayback") && url.getUser() == null && url.getPassword() == null) {
            return url;
        }
        return null;
    }

    public static final String generateClientPlaybackNonce() {
        StringBuilder sb = new StringBuilder(16);
        for (int i = 0; i < 16; i++) {
            sb.append(CPN_ALPHABET.charAt(uo5.m.d(64)));
        }
        return sb.toString();
    }

    public static final String replaceClientPlaybackNonce(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!validNonce(str2) || approvedMediaUrl(str) == null) {
            return str;
        }
        f14 f14VarB = gt5.b(CPN_REGEX, str);
        if (f14VarB == null) {
            return appendClientPlaybackNonce(str, str2);
        }
        f83 f83VarB = f14VarB.b();
        String str3 = ((d14) f14VarB.a()).get(1) + "cpn=" + str2;
        f83VarB.getClass();
        return wv6.q0(str, f83VarB.i, f83VarB.m + 1, str3).toString();
    }

    private static final boolean validNonce(String str) {
        if (str.length() == 16) {
            for (int i = 0; i < str.length(); i++) {
                if (wv6.Q(CPN_ALPHABET, str.charAt(i))) {
                }
            }
            return true;
        }
        return false;
    }
}
