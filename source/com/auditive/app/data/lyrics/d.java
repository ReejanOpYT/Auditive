package com.auditive.app.data.lyrics;

import defpackage.dw6;
import defpackage.dy0;
import defpackage.ed0;
import defpackage.eq;
import defpackage.g21;
import defpackage.hw4;
import defpackage.jq;
import defpackage.kh7;
import defpackage.kq;
import defpackage.lq;
import defpackage.mq;
import defpackage.mt;
import defpackage.o90;
import defpackage.on0;
import defpackage.rd3;
import defpackage.sf2;
import defpackage.uv3;
import defpackage.vn;
import defpackage.vz0;
import defpackage.wv3;
import defpackage.wv6;
import defpackage.xn0;
import defpackage.y81;
import defpackage.y91;
import defpackage.yp5;
import defpackage.yz2;
import defpackage.zg7;
import defpackage.zz2;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final jq Companion = new jq();
    public final hw4 a;
    public final rd3 b;

    public d(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = y81.m(new eq((byte) 2));
    }

    public static int a(String str, String str2) {
        if (wv6.f0(str2) || wv6.f0(str)) {
            return 0;
        }
        wv3.Companion.getClass();
        return uv3.a(uv3.b(str), uv3.b(str2)) ? 2 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String d(JsonElement jsonElement) {
        String strD;
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isString()) {
                String content = jsonPrimitive.getContent();
                String lowerCase = content.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (wv6.P(lowerCase, "<tt", false)) {
                    return content;
                }
            }
        } else if (jsonElement instanceof JsonArray) {
            Iterator it = ((Iterable) jsonElement).iterator();
            while (it.hasNext()) {
                String strD2 = d((JsonElement) it.next());
                if (strD2 != null) {
                    return strD2;
                }
            }
        } else {
            if (!(jsonElement instanceof JsonObject)) {
                ed0.b();
                return null;
            }
            Iterator it2 = o90.E("ttml", "ttmlContent", "lyrics", "lrc", "content", "text", "data", "result").iterator();
            do {
                if (!it2.hasNext()) {
                    strD = null;
                    break;
                }
                JsonElement jsonElement2 = (JsonElement) ((JsonObject) jsonElement).get(it2.next());
                strD = jsonElement2 != null ? d(jsonElement2) : null;
            } while (strD == null);
            if (strD != null) {
                return strD;
            }
            Iterator<T> it3 = ((JsonObject) jsonElement).values().iterator();
            while (it3.hasNext()) {
                String strD3 = d((JsonElement) it3.next());
                if (strD3 != null) {
                    return strD3;
                }
            }
        }
        return null;
    }

    public static int f(ITunesSong iTunesSong, String str, String str2, Long l) {
        int i;
        String trackName = iTunesSong.getTrackName();
        String str3 = VideoStream.RESOLUTION_UNKNOWN;
        if (trackName == null) {
            trackName = VideoStream.RESOLUTION_UNKNOWN;
        }
        int iG = g(trackName, str);
        String artistName = iTunesSong.getArtistName();
        if (artistName != null) {
            str3 = artistName;
        }
        int iA = a(str3, str2) + iG;
        Long trackTimeMillis = iTunesSong.getTrackTimeMillis();
        if (l == null || l.longValue() <= 0 || trackTimeMillis == null || trackTimeMillis.longValue() <= 0) {
            return iA;
        }
        long jAbs = Math.abs(trackTimeMillis.longValue() - l.longValue());
        if (0 > jAbs || jAbs >= 3001) {
            i = (3001 > jAbs || jAbs >= 12001) ? 0 : 1;
        } else {
            i = 3;
        }
        return iA + i;
    }

    public static int g(String str, String str2) {
        wv3.Companion.getClass();
        String strC = uv3.c(str);
        String strC2 = uv3.c(str2);
        if (dw6.C(strC, strC2, true)) {
            return 3;
        }
        return uv3.g(strC, strC2) ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, dy0 dy0Var) {
        kq kqVar;
        zz2 zz2VarC;
        String lrc;
        String plain;
        if (dy0Var instanceof kq) {
            kqVar = (kq) dy0Var;
            int i = kqVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                kqVar.n = i - Integer.MIN_VALUE;
            } else {
                kqVar = new kq(this, dy0Var);
            }
        } else {
            kqVar = new kq(this, dy0Var);
        }
        Object objS = kqVar.i;
        int i2 = kqVar.n;
        try {
            if (i2 == 0) {
                mt.R(objS);
                String str = "https://lyrics.paxsenix.org/apple-music/lyrics?id=" + j + "&v=2";
                try {
                    yz2 yz2Var = new yz2();
                    yz2Var.e(null, str);
                    zz2VarC = yz2Var.c();
                } catch (IllegalArgumentException unused) {
                    zz2VarC = null;
                }
                if (zz2VarC != null) {
                    xn0 xn0Var = new xn0((byte) 6);
                    xn0Var.m = zz2VarC;
                    xn0Var.A("User-Agent", "Auditive");
                    xn0Var.A("Accept", "application/json");
                    xn0Var.u();
                    vn vnVarM = xn0Var.m();
                    hw4 hw4Var = this.a;
                    hw4Var.getClass();
                    yp5 yp5Var = new yp5(hw4Var, vnVarM);
                    kqVar.n = 1;
                    objS = y91.s(yp5Var, kqVar);
                    vz0 vz0Var = vz0.i;
                    if (objS == vz0Var) {
                        return vz0Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objS);
            String str2 = (String) objS;
            if (str2 != null) {
                Object objB = this.b.b(PaxEnvelope.Companion.serializer(), str2);
                PaxEnvelope paxEnvelope = (PaxEnvelope) objB;
                if (paxEnvelope.getLyrics().isEmpty() && (((lrc = paxEnvelope.getLrc()) == null || wv6.f0(lrc)) && ((plain = paxEnvelope.getPlain()) == null || wv6.f0(plain)))) {
                    objB = null;
                }
                return (PaxEnvelope) objB;
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, dy0 dy0Var) {
        lq lqVar;
        zz2 zz2VarC;
        String strD;
        if (dy0Var instanceof lq) {
            lqVar = (lq) dy0Var;
            int i = lqVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                lqVar.n = i - Integer.MIN_VALUE;
            } else {
                lqVar = new lq(this, dy0Var);
            }
        } else {
            lqVar = new lq(this, dy0Var);
        }
        Object objS = lqVar.i;
        int i2 = lqVar.n;
        try {
            if (i2 == 0) {
                mt.R(objS);
                String str = "https://lyrics.paxsenix.org/apple-music/lyrics?id=" + j + "&ttml=true";
                try {
                    yz2 yz2Var = new yz2();
                    yz2Var.e(null, str);
                    zz2VarC = yz2Var.c();
                } catch (IllegalArgumentException unused) {
                    zz2VarC = null;
                }
                if (zz2VarC != null) {
                    xn0 xn0Var = new xn0((byte) 6);
                    xn0Var.m = zz2VarC;
                    xn0Var.A("User-Agent", "Auditive");
                    xn0Var.A("Accept", "application/json, text/xml, */*");
                    xn0Var.u();
                    vn vnVarM = xn0Var.m();
                    hw4 hw4Var = this.a;
                    hw4Var.getClass();
                    yp5 yp5Var = new yp5(hw4Var, vnVarM);
                    lqVar.n = 1;
                    objS = y91.s(yp5Var, lqVar);
                    vz0 vz0Var = vz0.i;
                    if (objS == vz0Var) {
                        return vz0Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objS);
            String str2 = (String) objS;
            if (str2 != null) {
                String string = wv6.I0(str2).toString();
                if (string.length() != 0) {
                    if (dw6.K(string, "{", false) || dw6.K(string, "[", false)) {
                        try {
                            strD = d(this.b.d(string));
                        } catch (Exception unused2) {
                            strD = null;
                        }
                    } else {
                        strD = string;
                    }
                    if (strD != null) {
                        string = strD;
                    }
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (wv6.P(lowerCase, "<tt", false) || wv6.P(string, "http://www.w3.org/ns/ttml", false)) {
                        List listH = zg7.h(string);
                        if (listH.isEmpty()) {
                            return null;
                        }
                        return listH;
                    }
                }
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused3) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:95:0x0195  */
    public final Object e(final String str, final String str2, Integer num, dy0 dy0Var) {
        mq mqVar;
        final Long l;
        String str3;
        ITunesSong iTunesSong;
        if (dy0Var instanceof mq) {
            mqVar = (mq) dy0Var;
            int i = mqVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                mqVar.q = i - Integer.MIN_VALUE;
            } else {
                mqVar = new mq(this, dy0Var);
            }
        } else {
            mqVar = new mq(this, dy0Var);
        }
        Object objS = mqVar.o;
        int i2 = mqVar.q;
        try {
            try {
                if (i2 == 0) {
                    mt.R(objS);
                    if (!wv6.f0(str)) {
                        String strO = g21.o("https://itunes.apple.com/search?term=", URLEncoder.encode(!wv6.f0(str2) ? g21.o(str, Stream.ID_UNKNOWN, str2) : str, "UTF-8"), "&media=music&entity=song&limit=5");
                        xn0 xn0Var = new xn0((byte) 6);
                        xn0Var.N(strO);
                        xn0Var.A("User-Agent", "Auditive");
                        xn0Var.A("Accept", "application/json");
                        xn0Var.u();
                        vn vnVarM = xn0Var.m();
                        hw4 hw4Var = this.a;
                        hw4Var.getClass();
                        yp5 yp5Var = new yp5(hw4Var, vnVarM);
                        mqVar.i = str;
                        mqVar.m = str2;
                        mqVar.n = num;
                        mqVar.q = 1;
                        objS = y91.s(yp5Var, mqVar);
                        vz0 vz0Var = vz0.i;
                        if (objS == vz0Var) {
                            return vz0Var;
                        }
                    }
                    return null;
                }
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                num = mqVar.n;
                str2 = mqVar.m;
                str = mqVar.i;
                mt.R(objS);
                String str4 = (String) objS;
                if (str4 != null) {
                    try {
                        List<ITunesSong> results = ((ITunesSearchResponse) this.b.b(ITunesSearchResponse.Companion.serializer(), str4)).getResults();
                        if (num == null) {
                            l = null;
                        } else {
                            if (num.intValue() <= 0) {
                                num = null;
                            }
                            if (num != null) {
                                l = new Long(((long) num.intValue()) * 1000);
                            } else {
                                l = null;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : results) {
                            if (((ITunesSong) obj).getTrackId() > 0) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            str3 = VideoStream.RESOLUTION_UNKNOWN;
                            if (!zHasNext) {
                                break;
                            }
                            Object next = it.next();
                            uv3 uv3Var = wv3.Companion;
                            String trackName = ((ITunesSong) next).getTrackName();
                            if (trackName != null) {
                                str3 = trackName;
                            }
                            uv3Var.getClass();
                            if (uv3.e(str, str3)) {
                                arrayList2.add(next);
                            }
                        }
                        if (!arrayList2.isEmpty() && (iTunesSong = (ITunesSong) on0.x0(arrayList2, kh7.m(new sf2() { // from class: com.auditive.app.data.lyrics.a
                            @Override // defpackage.sf2
                            public final Object invoke(Object obj2) {
                                ITunesSong iTunesSong2 = (ITunesSong) obj2;
                                iTunesSong2.getClass();
                                this.i.getClass();
                                return Integer.valueOf(d.f(iTunesSong2, str, str2, l));
                            }
                        }, new sf2() { // from class: com.auditive.app.data.lyrics.b
                            @Override // defpackage.sf2
                            public final Object invoke(Object obj2) {
                                long jAbs;
                                ITunesSong iTunesSong2 = (ITunesSong) obj2;
                                iTunesSong2.getClass();
                                this.i.getClass();
                                Long trackTimeMillis = iTunesSong2.getTrackTimeMillis();
                                if (trackTimeMillis != null) {
                                    long jLongValue = trackTimeMillis.longValue();
                                    Long l2 = l;
                                    jAbs = 0;
                                    if (l2 != null && l2.longValue() > 0 && jLongValue > 0) {
                                        jAbs = Math.abs(jLongValue - l2.longValue());
                                    }
                                } else {
                                    jAbs = Long.MAX_VALUE;
                                }
                                return Long.valueOf(-jAbs);
                            }
                        }))) != null) {
                            uv3 uv3Var2 = wv3.Companion;
                            String trackName2 = iTunesSong.getTrackName();
                            if (trackName2 == null) {
                                trackName2 = VideoStream.RESOLUTION_UNKNOWN;
                            }
                            uv3Var2.getClass();
                            if (uv3.e(str, trackName2)) {
                                String trackName3 = iTunesSong.getTrackName();
                                if (trackName3 == null) {
                                    trackName3 = VideoStream.RESOLUTION_UNKNOWN;
                                }
                                if (g(trackName3, str) <= 0) {
                                    iTunesSong = null;
                                } else if (wv6.f0(str2)) {
                                    String trackName4 = iTunesSong.getTrackName();
                                    if (trackName4 != null) {
                                        str3 = trackName4;
                                    }
                                    if (g(str3, str) < 3 || f(iTunesSong, str, str2, l) < 3) {
                                        iTunesSong = null;
                                    }
                                } else {
                                    String artistName = iTunesSong.getArtistName();
                                    if (artistName != null) {
                                        str3 = artistName;
                                    }
                                    if (a(str3, str2) <= 0 || f(iTunesSong, str, str2, l) < 5) {
                                        iTunesSong = null;
                                    }
                                }
                            } else {
                                iTunesSong = null;
                            }
                            if (iTunesSong != null) {
                                return new Long(iTunesSong.getTrackId());
                            }
                        }
                    } catch (CancellationException e) {
                        throw e;
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        } catch (CancellationException e2) {
            throw e2;
        }
    }
}
