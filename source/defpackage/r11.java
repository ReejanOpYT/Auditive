package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.channel.tabs.ChannelTabs;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;
import org.schabi.newpipe.extractor.utils.Utils;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class r11 {
    private static final h11 Companion = new h11();
    public static final gt5 b;
    public static final gt5 c;
    public static final gt5 d;
    public static final gt5 e;
    public static final gt5 f;
    public static final List g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final LinkedHashSet l;
    public static final Set m;
    public static final Set n;
    public static final LinkedHashSet o;
    public static final Set p;
    public static final Set q;
    public final o63 a;

    static {
        Set set = o63.s;
        b = new gt5("[A-Za-z0-9_-]{11}");
        c = new gt5("(?i)\\s*[\\[(](?:official\\s+)?(?:music\\s+video|lyric\\s+video|audio\\s+video|visualizer|audio|video|track|hd|hq|4k)\\b[^\\])]*[\\])]");
        d = new gt5("(?i)\\s*[\\[(](?:official|full\\s+audio|audio\\s+track|official\\s+track)[\\])]");
        e = new gt5("(?i)\\s*[\\[(](?:feat\\.?|ft\\.?|featuring|with)\\s+[^\\])]*[\\])]");
        f = new gt5("\\s*[\\[(](?:official\\s*(?:music\\s*video|lyric\\s*video|audio|video)|music\\s*video|lyric\\s*video|visualizer|audio|video|hd|hq|4k|remaster(?:ed)?|live|deluxe|explicit)\\b[^\\])]*[\\])]\\s*$", ht5.IGNORE_CASE);
        g = o90.E(',', ';', '\t', '|');
        h = qr.m0(new String[]{"unknown", "unknown artist"});
        i = qr.m0(new String[]{"index", "#", "no", "no.", "number", "num", "track number", "track no", "track num", "track count", "track index", "track id", "position", "pos", "order", "disc", "disc number", "disc no", "disc num", "disc count", "side", "duration", "duration ms", "duration_ms", "time", "length", "bpm", "year", "date", "genre", "genres", "isrc", "key", "popularity", "bitrate", "added at", "added by"});
        Set setM0 = qr.m0(new String[]{"track name", "trackname", "song title", "songtitle", "track title", "tracktitle", "song name", "songname", "title", "titles", "video title", "item name", "audio title", "titre", "titres", "titulo", "titulos", "cancion", "canciones", "lied", "lieder", "titel"});
        j = setM0;
        Set setM1 = qr.m0(new String[]{"song", "songs", "name", "music", "item", "headline"});
        k = setM1;
        l = ic6.u(ic6.u(setM0, setM1), qr.m0(new String[]{"track", "tracks"}));
        Set setM2 = qr.m0(new String[]{"artist name s", "artist names", "artist name", "artistname", "track artist", "track artists", "lead artist", "primary artist", "main artist", "channel title", "channel name", "track artist name", "artiste", "artistes", "artista", "artistas", "interpret", "interpreten", "kuenstler", "künstler"});
        m = setM2;
        Set setM3 = qr.m0(new String[]{"artist s", "artist", "artists", "channel", "uploader", "author", "creator", "performer", "performers", "singer", "singers", "band", "by"});
        n = setM3;
        o = ic6.u(setM2, setM3);
        p = qr.m0(new String[]{"album name", "albumname", "album", ChannelTabs.ALBUMS, "release", "collection", "record", "album title", "album name s", "record title", "album_name", "album_title"});
        q = qr.m0(new String[]{"url", "uri", "track url", "track uri", "youtube url", "video id", "videoid", "link", "track link", "spotify uri", "spotify url", "youtube link", "video url", "spotify id", "spotify track id", "id", "yt url", "youtube", "soundcloud url"});
    }

    public r11(o63 o63Var) {
        o63Var.getClass();
        this.a = o63Var;
    }

    public static List a(String str, char c2) {
        List list = (List) on0.m0(g(str, c2));
        return list == null ? o90.D(wv6.I0(str).toString()) : list;
    }

    public static String b(String str) {
        String strG = f.g(e.g(d.g(c.g(str, VideoStream.RESOLUTION_UNKNOWN), VideoStream.RESOLUTION_UNKNOWN), VideoStream.RESOLUTION_UNKNOWN), VideoStream.RESOLUTION_UNKNOWN);
        Pattern patternCompile = Pattern.compile("(?i)\\s*[\\[(]\\s*(?:\\d{4}\\s+)?(?:remaster(?:ed)?|remix|live|bonus|deluxe|edition|anniversary|version|mix|edit|audio|visualizer|explicit|clean|mono|stereo|original)\\b[^\\])]*[\\])]");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strG).replaceAll(VideoStream.RESOLUTION_UNKNOWN);
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("(?i)\\s*-\\s*(?:(?:\\d{4}\\s+)?remaster(?:ed)?|radio\\s*edit|single\\s*version|bonus\\s*track|deluxe\\s*edition|live|album\\s*version|acoustic).*$");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(VideoStream.RESOLUTION_UNKNOWN);
        strReplaceAll2.getClass();
        return wv6.I0(strReplaceAll2).toString();
    }

    public static boolean d(String str) {
        return wv6.f0(str) || h.contains(f(str));
    }

    public static String f(String str) {
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFKC);
        strNormalize.getClass();
        Locale locale = Locale.ROOT;
        String strQ = oj5.q(locale, strNormalize, locale);
        Pattern patternCompile = Pattern.compile("['’\"“”]");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strQ).replaceAll(VideoStream.RESOLUTION_UNKNOWN);
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("[^\\p{L}\\p{M}\\p{N}]+");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(Stream.ID_UNKNOWN);
        strReplaceAll2.getClass();
        return wv6.I0(strReplaceAll2).toString();
    }

    public static ArrayList g(String str, char c2) {
        int i2;
        Character chZ;
        int i3;
        Character chZ2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        boolean z = false;
        while (i4 < str.length()) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\"' && z && (chZ2 = wv6.Z((i3 = i4 + 1), str)) != null && chZ2.charValue() == '\"') {
                sb.append('\"');
                i4 = i3;
            } else if (cCharAt == '\"' && (z || wv6.f0(sb))) {
                z = !z;
            } else if (cCharAt == c2 && !z) {
                arrayList2.add(wv6.I0(sb.toString()).toString());
                sb.setLength(0);
            } else if ((cCharAt == '\n' || cCharAt == '\r') && !z) {
                h(arrayList2, arrayList, sb);
                if (cCharAt == '\r' && (chZ = wv6.Z((i2 = i4 + 1), str)) != null && chZ.charValue() == '\n') {
                    i4 = i2;
                }
            } else {
                sb.append(cCharAt);
            }
            i4++;
        }
        if (!z && sb.length() <= 0 && arrayList2.isEmpty()) {
            return arrayList;
        }
        h(arrayList2, arrayList, sb);
        return arrayList;
    }

    public static final void h(ArrayList arrayList, ArrayList arrayList2, StringBuilder sb) {
        arrayList.add(wv6.I0(sb.toString()).toString());
        sb.setLength(0);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!wv6.f0((String) it.next())) {
                    arrayList2.add(on0.S0(arrayList));
                    break;
                }
            }
        }
        arrayList.clear();
    }

    public static s11 i(String str) {
        String string = wv6.I0(str).toString();
        boolean zF0 = wv6.f0(string);
        int i2 = 12;
        String str2 = null;
        String str3 = VideoStream.RESOLUTION_UNKNOWN;
        if (zF0) {
            return new s11(i2, str3, str3, str2);
        }
        String strR = r(string);
        if (strR != null) {
            return new s11(4, str3, str3, strR);
        }
        Pattern patternCompile = Pattern.compile("^\\s*(?:\\[?\\d+[.)\\]]|\\d+\\s*[-–—])\\s*");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(string).replaceAll(VideoStream.RESOLUTION_UNKNOWN);
        strReplaceAll.getClass();
        String string2 = wv6.I0(strReplaceAll).toString();
        if (wv6.f0(string2)) {
            return new s11(i2, str3, str3, str2);
        }
        Pattern patternCompile2 = Pattern.compile("(?i)\\s+by\\s+");
        patternCompile2.getClass();
        Matcher matcher = patternCompile2.matcher(string2);
        matcher.getClass();
        f14 f14VarQ = ob1.q(matcher, 0, string2);
        if (f14VarQ != null) {
            String string3 = wv6.I0(string2.substring(0, f14VarQ.b().i)).toString();
            String string4 = wv6.I0(string2.substring(f14VarQ.b().m + 1)).toString();
            if (!wv6.f0(string3)) {
                return new s11(i2, string3, string4, str2);
            }
        }
        Pattern patternCompile3 = Pattern.compile("\\s+[-–—|:]\\s+");
        patternCompile3.getClass();
        Matcher matcher2 = patternCompile3.matcher(string2);
        matcher2.getClass();
        f14 f14VarQ2 = ob1.q(matcher2, 0, string2);
        return f14VarQ2 == null ? new s11(i2, string2, str3, str2) : new s11(i2, wv6.I0(string2.substring(f14VarQ2.b().m + 1)).toString(), wv6.I0(string2.substring(0, f14VarQ2.b().i)).toString(), str2);
    }

    public static final boolean j(int i2, List list) {
        int i3;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) on0.n0(i2, (List) it.next());
                String string = str != null ? wv6.I0(str).toString() : null;
                if (string != null) {
                    arrayList.add(string);
                }
            }
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                if (arrayList2.isEmpty()) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    for (String str2 : arrayList2) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= str2.length()) {
                                i3++;
                                if (i3 >= 0) {
                                    break;
                                }
                                o90.N();
                                throw null;
                            }
                            if (!Character.isDigit(str2.charAt(i4))) {
                                break;
                            }
                            i4++;
                        }
                    }
                }
                if (((double) i3) / ((double) arrayList2.size()) >= 0.7d) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean l(String str, String str2, boolean z) {
        gt5 gt5Var = d;
        gt5 gt5Var2 = c;
        if (z) {
            str = wv6.I0(gt5Var.g(gt5Var2.g(str, VideoStream.RESOLUTION_UNKNOWN), VideoStream.RESOLUTION_UNKNOWN)).toString();
        }
        if (z) {
            str2 = wv6.I0(gt5Var.g(gt5Var2.g(str2, VideoStream.RESOLUTION_UNKNOWN), VideoStream.RESOLUTION_UNKNOWN)).toString();
        }
        String strF = f(str);
        return !wv6.f0(strF) && strF.equals(f(str2));
    }

    public static ArrayList n(String str) {
        List listH = new gt5("(?i)\\s*(?:,|&|/|;|feat\\.?|ft\\.?|featuring|with|x)\\s*").h(0, wv6.o0(str, " - Topic"));
        ArrayList arrayList = new ArrayList(pn0.S(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(wv6.I0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!wv6.f0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static String o(String str, String str2) {
        if (!wv6.f0(str2)) {
            String string = wv6.I0(wv6.o0(str2, " - Topic")).toString();
            if (!wv6.f0(string)) {
                String strQuote = Pattern.quote(string);
                strQuote.getClass();
                Pattern patternCompile = Pattern.compile("^(?i)\\s*" + strQuote + "\\s*[-–—:]\\s*");
                patternCompile.getClass();
                str.getClass();
                String strReplaceAll = patternCompile.matcher(str).replaceAll(VideoStream.RESOLUTION_UNKNOWN);
                strReplaceAll.getClass();
                return wv6.I0(strReplaceAll).toString();
            }
        }
        return str;
    }

    public static nk2 p(s11 s11Var, kw7 kw7Var) {
        String strO;
        String str = s11Var.a;
        if (wv6.f0(str)) {
            str = kw7Var.b;
        }
        String str2 = str;
        String str3 = s11Var.b;
        if (d(str3)) {
            str3 = null;
        }
        if (str3 == null) {
            str3 = VideoStream.RESOLUTION_UNKNOWN;
        }
        if (wv6.f0(str3)) {
            str3 = kw7Var.c;
        }
        String str4 = s11Var.c;
        if (str4 == null) {
            str4 = kw7Var.d;
        }
        String str5 = str4;
        String str6 = kw7Var.e;
        String str7 = kw7Var.a;
        if (str6 == null) {
            String str8 = b.e(str7) ? str7 : null;
            strO = str8 != null ? g21.o("https://i.ytimg.com/vi/", str8, "/hqdefault.jpg") : null;
        } else {
            strO = str6;
        }
        return new nk2(str2, str3, strO, gn4.p("https://music.youtube.com/watch?v=", str7), str5, Token.ASSIGN_MOD);
    }

    public static String r(String str) {
        if (b.e(str) || dw6.K(str, Utils.HTTPS, true) || dw6.K(str, Utils.HTTP, true)) {
            return qk2.h(new nk2(VideoStream.RESOLUTION_UNKNOWN, VideoStream.RESOLUTION_UNKNOWN, null, str, null, 240));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
    
        if (r13 == r5) goto L31;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:32:0x0091). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r12, defpackage.dy0 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.i11
            if (r0 == 0) goto L13
            r0 = r13
            i11 r0 = (defpackage.i11) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            i11 r0 = new i11
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.p
            int r1 = r0.r
            r2 = 2
            r3 = 1
            r4 = 0
            vz0 r5 = defpackage.vz0.i
            if (r1 == 0) goto L47
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L35
            int r12 = r0.n
            int r1 = r0.m
            java.lang.String r6 = r0.i
            defpackage.mt.R(r13)     // Catch: java.lang.Throwable -> L32
            goto L91
        L32:
            r13 = move-exception
            goto L94
        L35:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r11)
            return r4
        L3b:
            int r12 = r0.o
            int r1 = r0.n
            int r6 = r0.m
            java.lang.String r7 = r0.i
            defpackage.mt.R(r13)
            goto L6a
        L47:
            defpackage.mt.R(r13)
            r13 = 3
            r1 = 0
            r6 = r13
            r13 = r12
            r12 = r1
        L4f:
            if (r12 >= r6) goto Lb0
            if (r12 <= 0) goto L6f
            r7 = 400(0x190, double:1.976E-321)
            long r9 = (long) r12
            long r9 = r9 * r7
            r0.i = r13
            r0.m = r6
            r0.n = r12
            r0.o = r12
            r0.r = r3
            java.lang.Object r1 = defpackage.jb1.r(r9, r0)
            if (r1 != r5) goto L68
            goto L90
        L68:
            r1 = r12
            r7 = r13
        L6a:
            r13 = r12
            r12 = r1
            r1 = r6
            r6 = r7
            goto L72
        L6f:
            r1 = r6
            r6 = r13
            r13 = r12
        L72:
            o63 r7 = r11.a     // Catch: java.lang.Throwable -> L32
            r0.i = r6     // Catch: java.lang.Throwable -> L32
            r0.m = r1     // Catch: java.lang.Throwable -> L32
            r0.n = r12     // Catch: java.lang.Throwable -> L32
            r0.o = r13     // Catch: java.lang.Throwable -> L32
            r0.r = r2     // Catch: java.lang.Throwable -> L32
            r7.getClass()     // Catch: java.lang.Throwable -> L32
            n91 r13 = defpackage.wg1.a     // Catch: java.lang.Throwable -> L32
            e81 r13 = defpackage.e81.n     // Catch: java.lang.Throwable -> L32
            h53 r8 = new h53     // Catch: java.lang.Throwable -> L32
            r8.<init>(r6, r7, r4)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r13 = defpackage.ua3.x0(r13, r8, r0)     // Catch: java.lang.Throwable -> L32
            if (r13 != r5) goto L91
        L90:
            return r5
        L91:
            kw7 r13 = (defpackage.kw7) r13     // Catch: java.lang.Throwable -> L32
            goto L9a
        L94:
            dx5 r7 = new dx5
            r7.<init>(r13)
            r13 = r7
        L9a:
            boolean r7 = r13 instanceof defpackage.dx5
            if (r7 == 0) goto L9f
            r13 = r4
        L9f:
            kw7 r13 = (defpackage.kw7) r13
            if (r13 == 0) goto Lac
            java.lang.String r7 = r13.a
            boolean r7 = defpackage.ua3.m(r7, r6)
            if (r7 == 0) goto Lac
            return r13
        Lac:
            int r12 = r12 + r3
            r13 = r6
            r6 = r1
            goto L4f
        Lb0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.c(java.lang.String, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:69:0x0130  */
    /* JADX WARN: Code duplicated, block: B:72:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r14 == r5) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.s11 r13, defpackage.dy0 r14) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.e(s11, dy0):java.lang.Object");
    }

    public final boolean k(String str, String str2) {
        String strO0 = wv6.o0(str2, " - Topic");
        Pattern patternCompile = Pattern.compile("(?i)\\b(?:vevo|official|music|records|topic)\\b");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strO0).replaceAll(VideoStream.RESOLUTION_UNKNOWN);
        strReplaceAll.getClass();
        String string = wv6.I0(strReplaceAll).toString();
        if (l(str, string, false)) {
            return true;
        }
        ArrayList<String> arrayListN = n(str);
        ArrayList arrayListN2 = n(string);
        String str3 = (String) on0.m0(arrayListN);
        if (str3 != null) {
            str = str3;
        }
        String str4 = (String) on0.m0(arrayListN2);
        if (str4 != null) {
            string = str4;
        }
        if (l(str, string, false)) {
            return true;
        }
        if (!arrayListN.isEmpty()) {
            for (String str5 : arrayListN) {
                if (!arrayListN2.isEmpty()) {
                    Iterator it = arrayListN2.iterator();
                    while (it.hasNext()) {
                        if (l(str5, (String) it.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        String string2 = wv6.I0(wv6.n0("the ", f(str))).toString();
        return !wv6.f0(string2) && string2.equals(wv6.I0(wv6.n0("the ", f(string))).toString());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009a -> B:36:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.s11 r14, defpackage.dy0 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.p11
            if (r0 == 0) goto L13
            r0 = r15
            p11 r0 = (defpackage.p11) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            p11 r0 = new p11
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.q
            int r1 = r0.s
            r2 = 0
            r3 = 2
            r4 = 1
            vz0 r5 = defpackage.vz0.i
            if (r1 == 0) goto L4b
            if (r1 == r4) goto L3d
            if (r1 != r3) goto L37
            int r14 = r0.o
            int r1 = r0.n
            java.lang.String r6 = r0.m
            s11 r7 = r0.i
            defpackage.mt.R(r15)
            r12 = r6
            r6 = r1
            r1 = r12
            goto L9e
        L37:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r13)
            return r2
        L3d:
            int r14 = r0.p
            int r1 = r0.o
            int r6 = r0.n
            java.lang.String r7 = r0.m
            s11 r8 = r0.i
            defpackage.mt.R(r15)
            goto L7f
        L4b:
            defpackage.mt.R(r15)
            java.lang.String r15 = r14.b
            boolean r1 = d(r15)
            if (r1 != 0) goto L57
            goto L58
        L57:
            r15 = r2
        L58:
            if (r15 != 0) goto L5c
            java.lang.String r15 = ""
        L5c:
            r1 = 3
            r6 = 0
            r7 = r15
            r15 = r14
            r14 = r6
            r6 = r1
        L62:
            if (r14 >= r6) goto La7
            if (r14 <= 0) goto L84
            r8 = 400(0x190, double:1.976E-321)
            long r10 = (long) r14
            long r10 = r10 * r8
            r0.i = r15
            r0.m = r7
            r0.n = r6
            r0.o = r14
            r0.p = r14
            r0.s = r4
            java.lang.Object r1 = defpackage.jb1.r(r10, r0)
            if (r1 != r5) goto L7d
            goto L99
        L7d:
            r1 = r14
            r8 = r15
        L7f:
            r15 = r14
            r14 = r1
        L81:
            r1 = r6
            r6 = r7
            goto L87
        L84:
            r8 = r15
            r15 = r14
            goto L81
        L87:
            r0.i = r8
            r0.m = r6
            r0.n = r1
            r0.o = r14
            r0.p = r15
            r0.s = r3
            java.lang.Object r15 = r13.q(r8, r6, r0)
            if (r15 != r5) goto L9a
        L99:
            return r5
        L9a:
            r7 = r6
            r6 = r1
            r1 = r7
            r7 = r8
        L9e:
            kw7 r15 = (defpackage.kw7) r15
            if (r15 == 0) goto La3
            return r15
        La3:
            int r14 = r14 + r4
            r15 = r7
            r7 = r1
            goto L62
        La7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.m(s11, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:175:0x022f A[EDGE_INSN: B:175:0x022f->B:108:0x022f BREAK  A[LOOP:0: B:49:0x014b->B:106:0x0222], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0153  */
    /* JADX WARN: Code duplicated, block: B:53:0x0166  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0176  */
    /* JADX WARN: Code duplicated, block: B:59:0x017e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0188  */
    /* JADX WARN: Code duplicated, block: B:64:0x0195  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x01f8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x013a -> B:12:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:82:0x01e5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q(defpackage.s11 r20, java.lang.String r21, defpackage.dy0 r22) {
        /*
            Method dump skipped, instruction units count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.q(s11, java.lang.String, dy0):java.lang.Object");
    }
}
