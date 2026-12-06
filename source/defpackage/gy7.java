package defpackage;

import android.util.Log;
import android.webkit.CookieManager;
import com.metrolist.innertubex.models.YouTubeClient;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gy7 {
    private static final ay7 Companion = new ay7();
    public final f08 a;
    public final iu6 b;
    public final rp5 c;

    static {
        gj5 gj5Var = f08.l;
    }

    public gy7(f08 f08Var) {
        f08Var.getClass();
        this.a = f08Var;
        px6 px6VarI = tl6.i();
        n91 n91Var = wg1.a;
        jc0 jc0VarB = oe.b(kh7.G(px6VarI, e81.n));
        zx7.Companion.getClass();
        iu6 iu6VarF = ua3.f(zx7.i);
        this.b = iu6VarF;
        this.c = vf1.l(iu6VarF);
        ua3.Y(jc0VarB, null, null, new ui7(this, null, (byte) 4), 3);
    }

    public static String a(gy7 gy7Var, zx7 zx7Var, int i) {
        if ((i & 2) != 0) {
            zx7Var = (zx7) gy7Var.c.i.getValue();
        }
        gy7Var.getClass();
        zx7Var.getClass();
        Map map = zx7Var.a;
        String str = (String) map.get("__Secure-3PAPISID");
        if (str == null && (str = (String) map.get("SAPISID")) == null) {
            str = (String) map.get("APISID");
        }
        if (str == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String str2 = jCurrentTimeMillis + Stream.ID_UNKNOWN + str + " https://music.youtube.com";
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = str2.getBytes(cj0.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return "SAPISIDHASH " + jCurrentTimeMillis + "_" + qr.c0(bArrDigest, VideoStream.RESOLUTION_UNKNOWN, new gm7((byte) 14), 30);
    }

    public static String d(zx7 zx7Var) {
        zx7Var.getClass();
        Map map = zx7Var.a;
        if (map.isEmpty()) {
            return null;
        }
        return on0.s0(map.entrySet(), "; ", null, null, new gm7((byte) 13), 30);
    }

    public static String e(gy7 gy7Var) {
        zx7 zx7Var = (zx7) gy7Var.c.i.getValue();
        gy7Var.getClass();
        return d(zx7Var);
    }

    public static Map f(String str) {
        List<String> listT0 = wv6.t0(str, new char[]{';'}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : listT0) {
            int iC0 = wv6.c0(str2, '=', 0, 6);
            Pair pair = null;
            if (iC0 > 0) {
                String string = wv6.I0(str2.substring(0, iC0)).toString();
                String string2 = wv6.I0(str2.substring(iC0 + 1)).toString();
                if (!wv6.f0(string) && !wv6.f0(string2)) {
                    pair = new Pair(string, string2);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return r04.S(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(dy0 dy0Var) {
        by7 by7Var;
        if (dy0Var instanceof by7) {
            by7Var = (by7) dy0Var;
            int i = by7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                by7Var.n = i - Integer.MIN_VALUE;
            } else {
                by7Var = new by7(this, dy0Var);
            }
        } else {
            by7Var = new by7(this, dy0Var);
        }
        Object objV = by7Var.i;
        int i2 = by7Var.n;
        cy0 cy0Var = null;
        vz0 vz0Var = vz0.i;
        if (i2 == 0) {
            mt.R(objV);
            pz7 pz7Var = this.a.d;
            by7Var.n = 1;
            objV = be1.V(pz7Var, by7Var);
            if (objV != vz0Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mt.R(objV);
                return objV;
            }
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(objV);
        cy7 cy7Var = new cy7((zx7) objV, cy0Var, (byte) 0);
        by7Var.n = 2;
        Object objW = be1.W(this.c, cy7Var, by7Var);
        return objW == vz0Var ? vz0Var : objW;
    }

    public final Object c(String str, uy6 uy6Var) {
        Map mapF = f(str);
        if (mapF.isEmpty()) {
            return Unit.a;
        }
        String str2 = VideoStream.RESOLUTION_UNKNOWN;
        if (wv6.f0(VideoStream.RESOLUTION_UNKNOWN)) {
            str2 = "Google account";
        }
        String str3 = str2;
        zx7 zx7Var = new zx7(mapF, str3, 240);
        iu6 iu6Var = this.b;
        iu6Var.getClass();
        iu6Var.j(null, zx7Var);
        gj5 gj5Var = f08.l;
        return this.a.h(mapF, str3, null, null, null, null, VideoStream.RESOLUTION_UNKNOWN, uy6Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(dy0 dy0Var) {
        dy7 dy7Var;
        boolean z;
        if (dy0Var instanceof dy7) {
            dy7Var = (dy7) dy0Var;
            int i = dy7Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dy7Var.n = i - Integer.MIN_VALUE;
            } else {
                dy7Var = new dy7(this, dy0Var);
            }
        } else {
            dy7Var = new dy7(this, dy0Var);
        }
        dy7 dy7Var2 = dy7Var;
        Object obj = dy7Var2.i;
        int i2 = dy7Var2.n;
        boolean z2 = false;
        try {
            if (i2 == 0) {
                mt.R(obj);
                zx7 zx7Var = (zx7) this.c.i.getValue();
                if (!zx7Var.a()) {
                    return Boolean.FALSE;
                }
                CookieManager cookieManager = CookieManager.getInstance();
                String cookie = cookieManager.getCookie(YouTubeClient.ORIGIN_YOUTUBE_MUSIC);
                String str = VideoStream.RESOLUTION_UNKNOWN;
                if (cookie == null) {
                    cookie = VideoStream.RESOLUTION_UNKNOWN;
                }
                String cookie2 = cookieManager.getCookie("https://www.youtube.com");
                if (cookie2 != null) {
                    str = cookie2;
                }
                if (wv6.f0(cookie)) {
                    cookie = str;
                } else if (!wv6.f0(str)) {
                    cookie = cookie + "; " + str;
                }
                if (wv6.f0(cookie)) {
                    return Boolean.FALSE;
                }
                Map mapF = f(cookie);
                List listE = o90.E("__Secure-3PAPISID", "SAPISID", "APISID");
                if (!listE.isEmpty()) {
                    Iterator it = listE.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (mapF.containsKey((String) it.next())) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                boolean zContainsKey = mapF.containsKey("LOGIN_INFO");
                if (z && zContainsKey) {
                    if (ua3.m(zx7Var.a, mapF)) {
                        return Boolean.FALSE;
                    }
                    f08 f08Var = this.a;
                    String str2 = zx7Var.b;
                    if (wv6.f0(str2)) {
                        str2 = "Google account";
                    }
                    String str3 = zx7Var.c;
                    String str4 = zx7Var.d;
                    String str5 = zx7Var.f;
                    Integer num = zx7Var.g;
                    String str6 = zx7Var.h;
                    dy7Var2.n = 1;
                    Object objH = f08Var.h(mapF, str2, str3, str4, str5, num, str6, dy7Var2);
                    vz0 vz0Var = vz0.i;
                    if (objH == vz0Var) {
                        return vz0Var;
                    }
                }
                return Boolean.FALSE;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj);
            Log.i("YtMusicAuthManager", "Auto-refreshed YouTube Music session cookies from CookieManager");
            z2 = true;
        } catch (Throwable th) {
            Log.w("YtMusicAuthManager", "Could not auto-refresh cookies from CookieManager", th);
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (defpackage.ua3.x0(r6, r7, r0) == r5) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.dy0 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.ey7
            if (r0 == 0) goto L13
            r0 = r7
            ey7 r0 = (defpackage.ey7) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            ey7 r0 = new ey7
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.i
            int r1 = r0.n
            r2 = 0
            r3 = 1
            r4 = 2
            vz0 r5 = defpackage.vz0.i
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r4) goto L2b
            defpackage.mt.R(r7)     // Catch: java.lang.Throwable -> L61
            goto L61
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r6)
            return r2
        L31:
            defpackage.mt.R(r7)
            goto L4f
        L35:
            defpackage.mt.R(r7)
            yx7 r7 = defpackage.zx7.Companion
            r7.getClass()
            zx7 r7 = defpackage.zx7.i
            iu6 r1 = r6.b
            r1.setValue(r7)
            r0.n = r3
            f08 r6 = r6.a
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r5) goto L4f
            goto L60
        L4f:
            n91 r6 = defpackage.wg1.a     // Catch: java.lang.Throwable -> L61
            yo2 r6 = defpackage.gz3.a     // Catch: java.lang.Throwable -> L61
            sz5 r7 = new sz5     // Catch: java.lang.Throwable -> L61
            r7.<init>(r4, r2)     // Catch: java.lang.Throwable -> L61
            r0.n = r4     // Catch: java.lang.Throwable -> L61
            java.lang.Object r6 = defpackage.ua3.x0(r6, r7, r0)     // Catch: java.lang.Throwable -> L61
            if (r6 != r5) goto L61
        L60:
            return r5
        L61:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy7.h(dy0):java.lang.Object");
    }

    public final Object i(String str, String str2, String str3, uy6 uy6Var) {
        zx7 zx7Var = (zx7) this.c.i.getValue();
        if (!zx7Var.a()) {
            return Unit.a;
        }
        return this.a.h(zx7Var.a, str, str2, str3, zx7Var.f, zx7Var.g, zx7Var.h, uy6Var);
    }
}
