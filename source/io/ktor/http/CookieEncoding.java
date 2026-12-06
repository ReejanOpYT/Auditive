package io.ktor.http;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class CookieEncoding {
    public static final CookieEncoding i;
    public static final CookieEncoding m;
    public static final /* synthetic */ CookieEncoding[] n;

    static {
        CookieEncoding cookieEncoding = new CookieEncoding("RAW", 0);
        i = cookieEncoding;
        CookieEncoding cookieEncoding2 = new CookieEncoding("DQUOTES", 1);
        CookieEncoding cookieEncoding3 = new CookieEncoding("URI_ENCODING", 2);
        m = cookieEncoding3;
        n = new CookieEncoding[]{cookieEncoding, cookieEncoding2, cookieEncoding3, new CookieEncoding("BASE64_ENCODING", 3)};
    }

    public static CookieEncoding valueOf(String str) {
        return (CookieEncoding) Enum.valueOf(CookieEncoding.class, str);
    }

    public static CookieEncoding[] values() {
        return (CookieEncoding[]) n.clone();
    }
}
