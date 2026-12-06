package org.jsoup.helper;

import defpackage.gc2;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import org.jsoup.Connection;
import org.jsoup.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
final class UrlBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String unsafeCharacters = "<>\"{}|\\^[]`";
    StringBuilder q;
    URL u;

    public UrlBuilder(URL url) {
        this.u = url;
        if (url.getQuery() != null) {
            StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
            sbBorrowBuilder.append(this.u.getQuery());
            this.q = sbBorrowBuilder;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    private static void appendToAscii(String str, boolean z, StringBuilder sb) {
        int i = 0;
        while (i < str.length()) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 32) {
                sb.append(z ? '+' : "%20");
            } else if (iCodePointAt == 37) {
                if (i < str.length() - 2) {
                    int i2 = i + 1;
                    if (isHex(str.charAt(i2))) {
                        int i3 = i + 2;
                        if (isHex(str.charAt(i3))) {
                            sb.append('%');
                            sb.append(str.charAt(i2));
                            sb.append(str.charAt(i3));
                            i = i3;
                        } else {
                            sb.append("%25");
                        }
                    } else {
                        sb.append("%25");
                    }
                } else {
                    sb.append("%25");
                }
            } else if (iCodePointAt > 127 || unsafeCharacters.indexOf(iCodePointAt) != -1) {
                sb.append(URLEncoder.encode(new String(Character.toChars(iCodePointAt)), DataUtil.UTF_8.name()));
                if (Character.charCount(iCodePointAt) == 2) {
                    i++;
                }
            } else {
                sb.append((char) iCodePointAt);
            }
            i++;
        }
    }

    private static String decodePart(String str) {
        try {
            return URLDecoder.decode(str, DataUtil.UTF_8.name());
        } catch (UnsupportedEncodingException e) {
            gc2.m(e);
            return null;
        }
    }

    private static boolean isHex(char c) {
        if (c >= '0' && c <= '9') {
            return true;
        }
        if (c >= 'A' && c <= 'F') {
            return true;
        }
        if (c < 'a' || c > 'f') {
            return $assertionsDisabled;
        }
        return true;
    }

    public void appendKeyVal(Connection.KeyVal keyVal) {
        StringBuilder sb = this.q;
        if (sb == null) {
            this.q = StringUtil.borrowBuilder();
        } else {
            sb.append('&');
        }
        StringBuilder sb2 = this.q;
        String strKey = keyVal.key();
        Charset charset = DataUtil.UTF_8;
        sb2.append(URLEncoder.encode(strKey, charset.name()));
        sb2.append('=');
        sb2.append(URLEncoder.encode(keyVal.value(), charset.name()));
    }

    public URL build() {
        try {
            URI uri = new URI(this.u.getProtocol(), this.u.getUserInfo(), IDN.toASCII(decodePart(this.u.getHost())), this.u.getPort(), null, null, null);
            StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
            sbBorrowBuilder.append(uri.toASCIIString());
            appendToAscii(this.u.getPath(), $assertionsDisabled, sbBorrowBuilder);
            if (this.q != null) {
                sbBorrowBuilder.append('?');
                appendToAscii(StringUtil.releaseBuilder(this.q), true, sbBorrowBuilder);
            }
            if (this.u.getRef() != null) {
                sbBorrowBuilder.append('#');
                appendToAscii(this.u.getRef(), $assertionsDisabled, sbBorrowBuilder);
            }
            URL url = new URL(StringUtil.releaseBuilder(sbBorrowBuilder));
            this.u = url;
            return url;
        } catch (UnsupportedEncodingException | MalformedURLException | URISyntaxException unused) {
            return this.u;
        }
    }
}
