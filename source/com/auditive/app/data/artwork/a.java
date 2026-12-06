package com.auditive.app.data.artwork;

import defpackage.dy0;
import defpackage.ed0;
import defpackage.fy2;
import defpackage.g21;
import defpackage.gt5;
import defpackage.gw4;
import defpackage.ht5;
import defpackage.hw4;
import defpackage.mt;
import defpackage.rd3;
import defpackage.u03;
import defpackage.uv3;
import defpackage.vz0;
import defpackage.wv3;
import defpackage.wv6;
import defpackage.xn0;
import defpackage.y81;
import defpackage.y91;
import defpackage.yp5;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final hw4 a;
    public final rd3 b;
    public final gt5 c;

    public a(hw4 hw4Var) {
        hw4Var.getClass();
        gw4 gw4VarA = hw4Var.a();
        gw4VarA.a(6L, TimeUnit.SECONDS);
        this.a = new hw4(gw4VarA);
        this.b = y81.m(new fy2((byte) 4));
        this.c = new gt5("/\\d+x\\d+bb\\.(jpg|png|webp)$", ht5.IGNORE_CASE);
    }

    public static int b(ITunesResult iTunesResult, String str, String str2) {
        String trackName = iTunesResult.getTrackName();
        boolean zA = false;
        String str3 = VideoStream.RESOLUTION_UNKNOWN;
        int i = 1;
        if (trackName == null || !trackName.equalsIgnoreCase(str)) {
            String trackName2 = iTunesResult.getTrackName();
            if (trackName2 == null) {
                trackName2 = VideoStream.RESOLUTION_UNKNOWN;
            }
            if (!c(trackName2, str)) {
                i = 0;
            }
        } else {
            i = 3;
        }
        if (wv6.f0(str2)) {
            return i;
        }
        String artistName = iTunesResult.getArtistName();
        if (artistName != null) {
            str3 = artistName;
        }
        if (!wv6.f0(str2) && !wv6.f0(str3)) {
            wv3.Companion.getClass();
            zA = uv3.a(uv3.b(str3), uv3.b(str2));
        }
        return zA ? i + 2 : i;
    }

    public static boolean c(String str, String str2) {
        if (wv6.f0(str) || wv6.f0(str2)) {
            return false;
        }
        if (str.equalsIgnoreCase(str2)) {
            return true;
        }
        wv3.Companion.getClass();
        if (uv3.e(str2, str)) {
            return uv3.g(uv3.c(str), uv3.c(str2));
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0139 A[Catch: Exception -> 0x014e, CancellationException -> 0x014f, TryCatch #2 {CancellationException -> 0x014f, Exception -> 0x014e, blocks: (B:12:0x0026, B:25:0x0072, B:28:0x0078, B:29:0x0095, B:31:0x009b, B:33:0x00a8, B:40:0x00bb, B:35:0x00ae, B:37:0x00b4, B:41:0x00bf, B:53:0x00f2, B:55:0x00f6, B:58:0x00ff, B:77:0x0139, B:79:0x013f, B:81:0x0145, B:61:0x0106, B:63:0x010c, B:67:0x0114, B:69:0x011a, B:72:0x0121, B:44:0x00cb, B:47:0x00d6, B:48:0x00dd, B:51:0x00ec, B:21:0x004f), top: B:87:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x013f A[Catch: Exception -> 0x014e, CancellationException -> 0x014f, TryCatch #2 {CancellationException -> 0x014f, Exception -> 0x014e, blocks: (B:12:0x0026, B:25:0x0072, B:28:0x0078, B:29:0x0095, B:31:0x009b, B:33:0x00a8, B:40:0x00bb, B:35:0x00ae, B:37:0x00b4, B:41:0x00bf, B:53:0x00f2, B:55:0x00f6, B:58:0x00ff, B:77:0x0139, B:79:0x013f, B:81:0x0145, B:61:0x0106, B:63:0x010c, B:67:0x0114, B:69:0x011a, B:72:0x0121, B:44:0x00cb, B:47:0x00d6, B:48:0x00dd, B:51:0x00ec, B:21:0x004f), top: B:87:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0145 A[Catch: Exception -> 0x014e, CancellationException -> 0x014f, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x014f, Exception -> 0x014e, blocks: (B:12:0x0026, B:25:0x0072, B:28:0x0078, B:29:0x0095, B:31:0x009b, B:33:0x00a8, B:40:0x00bb, B:35:0x00ae, B:37:0x00b4, B:41:0x00bf, B:53:0x00f2, B:55:0x00f6, B:58:0x00ff, B:77:0x0139, B:79:0x013f, B:81:0x0145, B:61:0x0106, B:63:0x010c, B:67:0x0114, B:69:0x011a, B:72:0x0121, B:44:0x00cb, B:47:0x00d6, B:48:0x00dd, B:51:0x00ec, B:21:0x004f), top: B:87:0x001e }] */
    public final Object a(String str, String str2, dy0 dy0Var) {
        u03 u03Var;
        Object next;
        boolean zA;
        String artworkUrl100;
        String artworkUrl60;
        if (dy0Var instanceof u03) {
            u03Var = (u03) dy0Var;
            int i = u03Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                u03Var.p = i - Integer.MIN_VALUE;
            } else {
                u03Var = new u03(this, dy0Var);
            }
        } else {
            u03Var = new u03(this, dy0Var);
        }
        Object objS = u03Var.n;
        int i2 = u03Var.p;
        try {
            if (i2 == 0) {
                mt.R(objS);
                String strO = g21.o("https://itunes.apple.com/search?term=", URLEncoder.encode(!wv6.f0(str2) ? g21.A(str, Stream.ID_UNKNOWN, str2) : str, "UTF-8"), "&media=music&entity=song&limit=5");
                xn0 xn0Var = new xn0((byte) 6);
                xn0Var.N(strO);
                yp5 yp5Var = new yp5(this.a, xn0Var.m());
                u03Var.i = str;
                u03Var.m = str2;
                u03Var.p = 1;
                objS = y91.s(yp5Var, u03Var);
                vz0 vz0Var = vz0.i;
                if (objS == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = u03Var.m;
                str = u03Var.i;
                mt.R(objS);
            }
            String str3 = (String) objS;
            if (str3 != null) {
                List<ITunesResult> results = ((ITunesSearchResponse) this.b.b(ITunesSearchResponse.Companion.serializer(), str3)).getResults();
                ArrayList arrayList = new ArrayList();
                for (Object obj : results) {
                    ITunesResult iTunesResult = (ITunesResult) obj;
                    String artworkUrl101 = iTunesResult.getArtworkUrl100();
                    if ((artworkUrl101 != null && !wv6.f0(artworkUrl101)) || ((artworkUrl60 = iTunesResult.getArtworkUrl60()) != null && !wv6.f0(artworkUrl60))) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int iB = b((ITunesResult) next, str, str2);
                        do {
                            Object next2 = it.next();
                            int iB2 = b((ITunesResult) next2, str, str2);
                            if (iB < iB2) {
                                next = next2;
                                iB = iB2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                ITunesResult iTunesResult2 = (ITunesResult) next;
                if (iTunesResult2 != null) {
                    String str4 = VideoStream.RESOLUTION_UNKNOWN;
                    String trackName = iTunesResult2.getTrackName();
                    if (trackName == null) {
                        trackName = VideoStream.RESOLUTION_UNKNOWN;
                    }
                    if (c(trackName, str)) {
                        if (!wv6.f0(str2)) {
                            String artistName = iTunesResult2.getArtistName();
                            if (artistName != null) {
                                str4 = artistName;
                            }
                            if (wv6.f0(str2) || wv6.f0(str4)) {
                                zA = false;
                            } else {
                                wv3.Companion.getClass();
                                zA = uv3.a(uv3.b(str4), uv3.b(str2));
                            }
                            if (!zA) {
                            }
                        }
                        if (iTunesResult2 != null) {
                            artworkUrl100 = iTunesResult2.getArtworkUrl100();
                            if (artworkUrl100 == null) {
                                artworkUrl100 = iTunesResult2.getArtworkUrl60();
                            }
                            if (artworkUrl100 != null) {
                                return this.c.g(artworkUrl100, "/1200x1200bb.jpg");
                            }
                        }
                    }
                    iTunesResult2 = null;
                    if (iTunesResult2 != null) {
                        artworkUrl100 = iTunesResult2.getArtworkUrl100();
                        if (artworkUrl100 == null) {
                            artworkUrl100 = iTunesResult2.getArtworkUrl60();
                        }
                        if (artworkUrl100 != null) {
                            return this.c.g(artworkUrl100, "/1200x1200bb.jpg");
                        }
                    }
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }
}
