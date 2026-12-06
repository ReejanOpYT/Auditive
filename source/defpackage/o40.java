package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o40 {
    public static final l40 Companion = new l40();
    public static final gt5 f;
    public static final gt5 g;
    public static final gt5 h;
    public static final gt5 i;
    public final hw4 a;
    public final rd3 b;
    public final gt5 c;
    public final gt5 d;
    public final gt5 e;

    static {
        ht5 ht5Var = ht5.DOT_MATCHES_ALL;
        ht5 ht5Var2 = ht5.IGNORE_CASE;
        f = new gt5("<p\\b[^>]*>(.*?)</p>", qr.m0(new ht5[]{ht5Var, ht5Var2}));
        g = new gt5("\\b(begin|end|dur)\\s*=\\s*\"([^\"]+)\"", ht5Var2);
        h = new gt5("<span\\b[^>]*>(.*?)</span>", qr.m0(new ht5[]{ht5Var, ht5Var2}));
        i = new gt5("<[^>]+>");
    }

    public o40(hw4 hw4Var) {
        hw4Var.getClass();
        this.a = hw4Var;
        this.b = y81.m(new eq((byte) 23));
        this.c = new gt5("^\\[(\\d{1,8}),(\\d{1,8})](.*)$");
        this.d = new gt5("\\((\\d{1,8}),(\\d{1,8})(?:,\\d{1,8})?\\)([^()]*)");
        this.e = new gt5("\\(\\d{1,8},\\d{1,8}(?:,\\d{1,8})?\\)");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String a(JsonElement jsonElement) {
        Object dx5Var;
        Object dx5Var2;
        String strA;
        rd3 rd3Var = this.b;
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isString()) {
                String string = wv6.I0(jsonPrimitive.getContent()).toString();
                if (string.length() != 0) {
                    if (!dw6.K(string, "{", false) && !dw6.K(string, "[", false)) {
                        return string;
                    }
                    try {
                        dx5Var = rd3Var.d(string);
                    } catch (Throwable th) {
                        dx5Var = new dx5(th);
                    }
                    if (dx5Var instanceof dx5) {
                        dx5Var = null;
                    }
                    if (dx5Var == null) {
                        return string;
                    }
                    try {
                        dx5Var2 = rd3Var.d(string);
                    } catch (Throwable th2) {
                        dx5Var2 = new dx5(th2);
                    }
                    JsonElement jsonElement2 = (JsonElement) (dx5Var2 instanceof dx5 ? null : dx5Var2);
                    return (jsonElement2 == null || (strA = a(jsonElement2)) == null) ? string : strA;
                }
            }
        } else if (jsonElement instanceof JsonArray) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) jsonElement).iterator();
            while (it.hasNext()) {
                String strA2 = a((JsonElement) it.next());
                if (strA2 != null) {
                    arrayList.add(strA2);
                }
            }
            String strS0 = on0.s0(arrayList, "\n", null, null, null, 62);
            if (!wv6.f0(strS0)) {
                return strS0;
            }
        } else {
            if (!(jsonElement instanceof JsonObject)) {
                ed0.b();
                return null;
            }
            JsonObject jsonObject = (JsonObject) jsonElement;
            JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "isError");
            if (!ua3.m(jsonElement3 != null ? jsonElement3.toString() : null, "true")) {
                JsonElement jsonElement4 = (JsonElement) jsonObject.get((Object) "ok");
                if (!ua3.m(jsonElement4 != null ? jsonElement4.toString() : null, "false")) {
                    return (String) ka6.Q(ka6.U(new sr(o90.E("ttml", "ttmlContent", "lyrics", "lrc", "content", "text", "plainLyrics", "syncedLyrics", "line", "lines", "lyric", "data", "result", "response"), (byte) 1), new r(jsonObject, this, (byte) 12)));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, String str2, String str3, Integer num, String str4, dy0 dy0Var) {
        m40 m40Var;
        zz2 zz2VarC;
        List listC;
        if (dy0Var instanceof m40) {
            m40Var = (m40) dy0Var;
            int i2 = m40Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m40Var.n = i2 - Integer.MIN_VALUE;
            } else {
                m40Var = new m40(this, dy0Var);
            }
        } else {
            m40Var = new m40(this, dy0Var);
        }
        Object objS = m40Var.i;
        int i3 = m40Var.n;
        try {
            try {
                if (i3 == 0) {
                    mt.R(objS);
                    str.getClass();
                    try {
                        yz2 yz2Var = new yz2();
                        yz2Var.e(null, str);
                        zz2VarC = yz2Var.c();
                    } catch (IllegalArgumentException unused) {
                        zz2VarC = null;
                    }
                    if (zz2VarC != null) {
                        yz2 yz2VarF = zz2VarC.f();
                        yz2VarF.b("s", wv6.I0(str2).toString());
                        yz2VarF.b("a", wv6.I0(str3).toString());
                        if (num != null && num.intValue() > 0) {
                            yz2VarF.b("d", String.valueOf(num.intValue()));
                        }
                        if (str4 != null && !wv6.f0(str4)) {
                            yz2VarF.b("al", wv6.I0(str4).toString());
                        }
                        xn0 xn0Var = new xn0((byte) 6);
                        xn0Var.m = yz2VarF.c();
                        xn0Var.A("User-Agent", "LastWave-Android/1.0 (https://github.com/clash-projects/lastwave)");
                        xn0Var.A("Accept", "application/json");
                        xn0Var.u();
                        vn vnVarM = xn0Var.m();
                        hw4 hw4Var = this.a;
                        hw4Var.getClass();
                        yp5 yp5Var = new yp5(hw4Var, vnVarM);
                        m40Var.n = 1;
                        objS = y91.s(yp5Var, m40Var);
                        vz0 vz0Var = vz0.i;
                        if (objS == vz0Var) {
                            return vz0Var;
                        }
                    }
                    return null;
                }
                if (i3 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(objS);
                String str5 = (String) objS;
                if (str5 == null || (listC = c(str5)) == null || listC.isEmpty()) {
                    return null;
                }
                return listC;
            } catch (IOException | Exception unused2) {
            }
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x026f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0327 A[PHI: r3
      0x0327: PHI (r3v59 ??) = (r3v43 ??), (r3v47 ??) binds: [B:132:0x0325, B:140:0x034c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x034a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v59, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final List c(String str) {
        String string;
        List list;
        long j;
        List listL0;
        ?? ValueOf;
        long jLongValue;
        long jLongValue2;
        Long lO;
        String string2 = wv6.I0(dw6.H(str, "\ufeff", VideoStream.RESOLUTION_UNKNOWN)).toString();
        if (wv6.f0(string2)) {
            string2 = null;
        } else if (dw6.K(string2, "{", false) || dw6.K(string2, "[", false)) {
            try {
                String strA = a(this.b.d(string2));
                if (strA != null && (string = wv6.I0(strA).toString()) != null) {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        string2 = string;
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (string2 == null || wv6.f0(string2)) {
            return null;
        }
        String lowerCase = string2.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (wv6.P(lowerCase, "<tt", false) || wv6.P(string2, "http://www.w3.org/ns/ttml", false)) {
            List listH = zg7.h(string2);
            if (listH.isEmpty()) {
                listH = null;
            }
            if (listH != null) {
                return listH;
            }
        }
        int i2 = 1;
        int i3 = 2;
        if (wv6.P(string2, "[", false) && wv6.P(string2, "(", false)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = wv6.j0(string2).iterator();
            while (it.hasNext()) {
                f14 f14VarD = this.c.d(wv6.I0((String) it.next()).toString());
                if (f14VarD != null && (lO = dw6.O((String) ((d14) f14VarD.a()).get(1))) != null) {
                    long jLongValue3 = lO.longValue();
                    Long lO2 = dw6.O((String) ((d14) f14VarD.a()).get(2));
                    long jLongValue4 = lO2 != null ? lO2.longValue() : 0L;
                    String str2 = (String) ((d14) f14VarD.a()).get(3);
                    List listW = ka6.W(ka6.U(gt5.c(this.d, str2), new eq((byte) 24)));
                    if (!listW.isEmpty()) {
                        lw3 lw3Var = ix3.Companion;
                        String strG = this.e.g(str2, VideoStream.RESOLUTION_UNKNOWN);
                        lw3Var.getClass();
                        String string3 = wv6.I0(lw3.a(strG)).toString();
                        if (string3.length() != 0) {
                            arrayList.add(new yv3(Math.min(jLongValue3, ((zv3) on0.k0(listW)).a), jLongValue4 < 0 ? 0L : jLongValue4, string3, listW, 48));
                        }
                    }
                }
            }
            list = null;
            j = 0;
            listL0 = on0.L0(arrayList, new sa2((byte) 15));
        } else {
            list = null;
            j = 0;
            listL0 = pt1.i;
        }
        if (listL0.isEmpty()) {
            listL0 = list;
        }
        if (listL0 != null) {
            return listL0;
        }
        ix3.Companion.getClass();
        List listF = lw3.f(string2);
        if (listF.isEmpty()) {
            listF = list;
        }
        if (listF != null) {
            return listF;
        }
        List listG = lw3.g(string2);
        if (listG.isEmpty()) {
            listG = list;
        }
        if (listG != null) {
            return listG;
        }
        Companion.getClass();
        List listH2 = zg7.h(string2);
        if (listH2.isEmpty()) {
            listH2 = list;
        }
        if (listH2 == null) {
            ArrayList arrayList2 = new ArrayList();
            uk2 uk2Var = new uk2(gt5.c(f, string2));
            while (uk2Var.hasNext()) {
                f14 f14Var = (f14) ((b14) uk2Var.next());
                char c = '>';
                String strC0 = wv6.C0(f14Var.c(), '>');
                gt5 gt5Var = g;
                nh1 nh1VarC = gt5.c(gt5Var, strC0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                uk2 uk2Var2 = new uk2(nh1VarC);
                while (uk2Var2.hasNext()) {
                    f14 f14Var2 = (f14) ((b14) uk2Var2.next());
                    String lowerCase2 = ((String) ((d14) f14Var2.a()).get(i2)).toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    linkedHashMap.put(lowerCase2, ((d14) f14Var2.a()).get(i3));
                }
                String str3 = (String) linkedHashMap.get("begin");
                if (str3 == null) {
                    str3 = VideoStream.RESOLUTION_UNKNOWN;
                }
                Long lA = l40.a(str3);
                if (lA != null) {
                    long jLongValue5 = lA.longValue();
                    String str4 = (String) linkedHashMap.get("end");
                    if (str4 == null) {
                        str4 = VideoStream.RESOLUTION_UNKNOWN;
                    }
                    Long lA2 = l40.a(str4);
                    if (lA2 != null) {
                        jLongValue = lA2.longValue();
                    } else {
                        String str5 = (String) linkedHashMap.get("dur");
                        if (str5 != null) {
                            Companion.getClass();
                            Long lA3 = l40.a(str5);
                            if (lA3 != null) {
                                ValueOf = Long.valueOf(lA3.longValue() + jLongValue5);
                            } else {
                                ValueOf = list;
                            }
                        } else {
                            ValueOf = list;
                        }
                        jLongValue = ValueOf != 0 ? ValueOf.longValue() : jLongValue5 + 1500;
                    }
                    String str6 = (String) ((d14) f14Var.a()).get(i2);
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    uk2 uk2Var3 = new uk2(gt5.c(h, str6));
                    while (uk2Var3.hasNext()) {
                        f14 f14Var3 = (f14) ((b14) uk2Var3.next());
                        nh1 nh1VarC2 = gt5.c(gt5Var, wv6.C0(f14Var3.c(), c));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        uk2Var = uk2Var;
                        uk2 uk2Var4 = new uk2(nh1VarC2);
                        while (uk2Var4.hasNext()) {
                            f14 f14Var4 = (f14) ((b14) uk2Var4.next());
                            uk2 uk2Var5 = uk2Var4;
                            String lowerCase3 = ((String) ((d14) f14Var4.a()).get(1)).toLowerCase(Locale.ROOT);
                            lowerCase3.getClass();
                            linkedHashMap2.put(lowerCase3, ((d14) f14Var4.a()).get(2));
                            gt5Var = gt5Var;
                            uk2Var4 = uk2Var5;
                        }
                        gt5Var = gt5Var;
                        String str7 = (String) linkedHashMap2.get("begin");
                        if (str7 == null) {
                            str7 = VideoStream.RESOLUTION_UNKNOWN;
                        }
                        Long lA4 = l40.a(str7);
                        if (lA4 != null) {
                            long jLongValue6 = lA4.longValue();
                            String str8 = (String) linkedHashMap2.get("end");
                            if (str8 == null) {
                                str8 = VideoStream.RESOLUTION_UNKNOWN;
                            }
                            ?? A = l40.a(str8);
                            if (A == 0) {
                                String str9 = (String) linkedHashMap2.get("dur");
                                if (str9 != null) {
                                    Companion.getClass();
                                    Long lA5 = l40.a(str9);
                                    if (lA5 != null) {
                                        A = Long.valueOf(lA5.longValue() + jLongValue6);
                                    } else {
                                        A = list;
                                    }
                                } else {
                                    A = list;
                                }
                                if (A != 0) {
                                    jLongValue2 = A.longValue();
                                } else {
                                    jLongValue2 = jLongValue6;
                                }
                            } else {
                                jLongValue2 = A.longValue();
                            }
                            String strB = l40.b(wv6.I0((String) ((d14) f14Var3.a()).get(1)).toString());
                            if (strB.length() != 0) {
                                arrayList4.add(strB);
                                long j2 = jLongValue2 - jLongValue6;
                                arrayList3.add(new zv3(jLongValue6, j2 < j ? j : j2, strB, false, 24));
                            }
                            i2 = 1;
                        } else {
                            i2 = 1;
                        }
                        c = '>';
                    }
                    uk2 uk2Var6 = uk2Var;
                    int i4 = i2;
                    if (arrayList3.isEmpty()) {
                        String strB2 = l40.b(wv6.I0(i.g(str6, VideoStream.RESOLUTION_UNKNOWN)).toString());
                        if (strB2.length() != 0) {
                            long j3 = jLongValue - jLongValue5;
                            arrayList2.add(new yv3(jLongValue5, j3 < j ? j : j3, strB2, (List) null, 56));
                        }
                    } else {
                        long j4 = jLongValue - jLongValue5;
                        if (j4 < j) {
                            j4 = j;
                        }
                        arrayList2.add(new yv3(jLongValue5, j4, on0.s0(arrayList4, Stream.ID_UNKNOWN, null, null, null, 62), arrayList3, 48));
                    }
                    i3 = 2;
                    i2 = i4;
                    uk2Var = uk2Var6;
                }
            }
            listH2 = on0.L0(arrayList2, new sa2((byte) 14));
        }
        if (listH2.isEmpty()) {
            listH2 = list;
        }
        return listH2 != null ? listH2 : list;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0097 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r13 == r11) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.dy0 r13, java.lang.Integer r14, java.lang.String r15, java.lang.String r16, java.lang.String r17) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.n40
            if (r0 == 0) goto L14
            r0 = r13
            n40 r0 = (defpackage.n40) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.r = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            n40 r0 = new n40
            r0.<init>(r12, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r7.p
            int r0 = r7.r
            r8 = 3
            r9 = 2
            r1 = 1
            r10 = 0
            vz0 r11 = defpackage.vz0.i
            if (r0 == 0) goto L57
            if (r0 == r1) goto L47
            if (r0 == r9) goto L37
            if (r0 != r8) goto L31
            defpackage.mt.R(r13)
            goto Lac
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r12)
            return r10
        L37:
            java.lang.String r14 = r7.o
            java.lang.Integer r0 = r7.n
            java.lang.String r1 = r7.m
            java.lang.String r2 = r7.i
            defpackage.mt.R(r13)
            r6 = r14
            r5 = r0
            r4 = r1
            r3 = r2
            goto L93
        L47:
            java.lang.String r14 = r7.o
            java.lang.Integer r0 = r7.n
            java.lang.String r1 = r7.m
            java.lang.String r2 = r7.i
            defpackage.mt.R(r13)
            r6 = r14
            r5 = r0
            r4 = r1
            r3 = r2
            goto L7a
        L57:
            defpackage.mt.R(r13)
            r7.i = r15
            r4 = r16
            r7.m = r4
            r7.n = r14
            r6 = r17
            r7.o = r6
            r7.r = r1
            java.lang.String r2 = "https://lyrics-api.boidu.dev/getLyrics"
            r1 = r12
            r5 = r14
            r3 = r15
            java.lang.Object r13 = r1.b(r2, r3, r4, r5, r6, r7)
            if (r13 != r11) goto L74
            goto Lab
        L74:
            r5 = r14
            r3 = r15
            r4 = r16
            r6 = r17
        L7a:
            java.util.List r13 = (java.util.List) r13
            if (r13 == 0) goto L7f
            return r13
        L7f:
            r7.i = r3
            r7.m = r4
            r7.n = r5
            r7.o = r6
            r7.r = r9
            java.lang.String r2 = "https://lyrics-api.boidu.dev/ttml/getLyrics"
            r1 = r12
            java.lang.Object r13 = r1.b(r2, r3, r4, r5, r6, r7)
            if (r13 != r11) goto L93
            goto Lab
        L93:
            java.util.List r13 = (java.util.List) r13
            if (r13 == 0) goto L98
            return r13
        L98:
            r7.i = r10
            r7.m = r10
            r7.n = r10
            r7.o = r10
            r7.r = r8
            java.lang.String r2 = "https://lyrics-api.boidu.dev/qq/getLyrics"
            r1 = r12
            java.lang.Object r13 = r1.b(r2, r3, r4, r5, r6, r7)
            if (r13 != r11) goto Lac
        Lab:
            return r11
        Lac:
            java.util.List r13 = (java.util.List) r13
            if (r13 == 0) goto Lb1
            return r13
        Lb1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o40.d(dy0, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String):java.lang.Object");
    }
}
