package defpackage;

import android.app.UiModeManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nl7 {
    public static final int a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final byte[] f;
    public static final Pattern g;
    public static final Pattern h;
    public static final Pattern i;
    public static final Pattern j;
    public static HashMap k;
    public static final String[] l;
    public static final String[] m;
    public static final int[] n;
    public static final int[] o;

    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2;
        String str = Build.DEVICE;
        b = str;
        String str2 = Build.MANUFACTURER;
        c = str2;
        String str3 = Build.MODEL;
        d = str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str2);
        e = ph7.e(i2, ", ", sb);
        f = new byte[0];
        g = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        h = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        i = Pattern.compile("%([A-Fa-f0-9]{2})");
        j = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        l = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        m = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        n = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        o = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, Token.ASSIGN_MOD, Token.INC, Token.ELSE, Token.DOT, Token.ASSIGN_ADD, Token.ASSIGN_URSH, 98, Token.ASSIGN_LOGICAL_OR, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, Token.LABEL, Token.TYPEOFNAME, Token.COLONCOLON, Token.SETPROP_OP, 140, Token.VOID, 130, Token.BREAK, Token.CONST, Token.COMMENT, Token.SET, Token.XMLATTR, 180, Token.YIELD_STAR, Token.QUESTION_DOT, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, Token.TAGGED_TEMPLATE_LITERAL, Token.GENEXPR, Token.NULLISH_COALESCING, 190, Token.ARRAYCOMP, Token.LETEXPR, Token.GET, Token.XMLEND, Token.BLOCK, Token.WITH, Token.DEFAULT, Token.CONTINUE, Token.EXPR_VOID, Token.EXPR_RESULT, Token.DOTDOT, Token.SETELEM_OP, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, Token.ASSIGN_DIV, Token.ASSIGN_LOGICAL_AND, 97, Token.ASSIGN_BITXOR, Token.HOOK, Token.COLON, Token.IF, Token.FUNCTION, Token.CATCH, Token.COMPUTED_PROPERTY, Token.VAR, Token.CASE, Token.JSR, Token.LOOP, Token.LOCAL_BLOCK, Token.SET_REF_OP, Token.METHOD, Token.TEMPLATE_LITERAL_SUBST, 191, Token.DOTDOTDOT, Token.WITHEXPR, 170, Token.TO_OBJECT, Token.TO_DOUBLE, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, Context.VERSION_ES6, 221, 218, 211, 212, Token.ASSIGN_LSH, 110, Token.ASSIGN_BITAND, 96, Token.OR, 114, Token.EXPORT, Token.IMPORT, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, Token.AND, Token.ASSIGN_EXP, 120, Token.SWITCH, Token.ASSIGN_RSH, Token.ASSIGN_SUB, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, Token.DEBUGGER, Token.SETCONST, 160, Token.LET, Token.ARROW, Token.TEMPLATE_CHARS, 188, Token.LAST_TOKEN, 150, Token.TARGET, Token.USE_STACK, Token.XML, Token.FINALLY, Token.EMPTY, Token.FOR, Token.DO, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, Context.VERSION_ECMASCRIPT, 253, 244, 243};
    }

    public static int A(int i2, int i3) {
        if (i2 != 2) {
            if (i2 == 3) {
                return i3;
            }
            if (i2 != 4) {
                if (i2 != 268435456) {
                    if (i2 != 536870912) {
                        if (i2 != 805306368) {
                            if (i2 != 1342177280) {
                                if (i2 != 1610612736) {
                                    cr4.m();
                                    return 0;
                                }
                            }
                        }
                    }
                    return i3 * 3;
                }
            }
            return i3 * 4;
        }
        return i3 * 2;
    }

    public static long B(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 / ((double) f2));
    }

    public static String C(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            dr7.m("Util", "Failed to read system property ".concat(str), e2);
            return null;
        }
    }

    public static String D(int i2) {
        switch (i2) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                return i2 >= 10000 ? gn4.m(i2, "custom (", ")") : "?";
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00d9 A[RETURN] */
    public static int E(Uri uri, String str) {
        int i2;
        if (str != null) {
            switch (str) {
                case "application/x-mpegURL":
                    return 2;
                case "application/vnd.ms-sstr+xml":
                    return 1;
                case "application/dash+xml":
                    return 0;
                case "application/x-rtsp":
                    return 3;
                default:
                    return 4;
            }
        }
        String scheme = uri.getScheme();
        if (scheme == null || !f18.m("rtsp", scheme)) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                if (iLastIndexOf >= 0) {
                    String strI = f18.I(lastPathSegment.substring(iLastIndexOf + 1));
                    strI.getClass();
                    switch (strI.hashCode()) {
                        case 104579:
                            if (strI.equals("ism")) {
                            }
                            break;
                        case 108321:
                            if (strI.equals("mpd")) {
                            }
                            break;
                        case 3242057:
                            if (strI.equals("isml")) {
                            }
                            break;
                        case 3299913:
                            if (strI.equals("m3u8")) {
                            }
                            break;
                    }
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Switch insn not found in header
                        	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        */
                    /*
                        Method dump skipped, instruction units count: 278
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.nl7.E(android.net.Uri, java.lang.String):int");
                }

                public static boolean F(int i2) {
                    return i2 == 3 || i2 == 2 || i2 == 268435456 || i2 == 536870912 || i2 == 1342177280 || i2 == 805306368 || i2 == 1610612736 || i2 == 4;
                }

                public static boolean G(int i2) {
                    return i2 == 10 || i2 == 13;
                }

                public static boolean H(android.content.Context context) {
                    UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
                    return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
                }

                public static void I(List list, int i2, int i3, int i4) {
                    ArrayDeque arrayDeque = new ArrayDeque();
                    for (int i5 = (i3 - i2) - 1; i5 >= 0; i5--) {
                        arrayDeque.addFirst(list.remove(i2 + i5));
                    }
                    list.addAll(Math.min(i4, list.size()), arrayDeque);
                }

                public static long J(long j2) {
                    return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
                }

                public static String K(String str) {
                    if (str == null) {
                        return null;
                    }
                    String strReplace = str.replace('_', '-');
                    if (!strReplace.isEmpty() && !strReplace.equals("und")) {
                        str = strReplace;
                    }
                    String strI = f18.I(str);
                    int i2 = 0;
                    String str2 = strI.split("-", 2)[0];
                    HashMap map = k;
                    if (map == null) {
                        String[] iSOLanguages = Locale.getISOLanguages();
                        int length = iSOLanguages.length;
                        String[] strArr = l;
                        HashMap map2 = new HashMap(length + strArr.length);
                        for (String str3 : iSOLanguages) {
                            try {
                                String iSO3Language = new Locale(str3).getISO3Language();
                                if (!TextUtils.isEmpty(iSO3Language)) {
                                    map2.put(iSO3Language, str3);
                                }
                            } catch (MissingResourceException unused) {
                            }
                        }
                        for (int i3 = 0; i3 < strArr.length; i3 += 2) {
                            map2.put(strArr[i3], strArr[i3 + 1]);
                        }
                        k = map2;
                        map = map2;
                    }
                    String str4 = (String) map.get(str2);
                    if (str4 != null) {
                        strI = str4.concat(strI.substring(str2.length()));
                        str2 = str4;
                    }
                    if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
                        return strI;
                    }
                    while (true) {
                        String[] strArr2 = m;
                        if (i2 >= strArr2.length) {
                            return strI;
                        }
                        if (strI.startsWith(strArr2[i2])) {
                            return strArr2[i2 + 1] + strI.substring(strArr2[i2].length());
                        }
                        i2 += 2;
                    }
                }

                public static Object[] L(int i2, Object[] objArr) {
                    l5.f(i2 <= objArr.length);
                    return Arrays.copyOf(objArr, i2);
                }

                public static long M(String str) throws c45 {
                    Matcher matcher = g.matcher(str);
                    if (!matcher.matches()) {
                        throw c45.a(null, "Invalid date/time format: " + str);
                    }
                    int i2 = 0;
                    if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
                        i2 = Integer.parseInt(matcher.group(13)) + (Integer.parseInt(matcher.group(12)) * 60);
                        if ("-".equals(matcher.group(11))) {
                            i2 *= -1;
                        }
                    }
                    GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                    gregorianCalendar.clear();
                    gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                    if (!TextUtils.isEmpty(matcher.group(8))) {
                        gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
                    }
                    long timeInMillis = gregorianCalendar.getTimeInMillis();
                    return i2 != 0 ? timeInMillis - (((long) i2) * 60000) : timeInMillis;
                }

                public static void N(Handler handler, Runnable runnable) {
                    if (handler.getLooper().getThread().isAlive()) {
                        if (handler.getLooper() == Looper.myLooper()) {
                            runnable.run();
                        } else {
                            handler.post(runnable);
                        }
                    }
                }

                public static void O(ArrayList arrayList, int i2, int i3) {
                    if (i2 < 0 || i3 > arrayList.size() || i2 > i3) {
                        cr4.m();
                    } else if (i2 != i3) {
                        arrayList.subList(i2, i3).clear();
                    }
                }

                public static long P(int i2, long j2) {
                    return R(j2, 1000000L, i2, RoundingMode.FLOOR);
                }

                public static void Q(long[] jArr, long j2) {
                    long j3;
                    RoundingMode roundingMode = RoundingMode.FLOOR;
                    int i2 = 0;
                    if (j2 >= 1000000 && j2 % 1000000 == 0) {
                        long jV = zc1.v(j2, 1000000L, RoundingMode.UNNECESSARY);
                        while (i2 < jArr.length) {
                            jArr[i2] = zc1.v(jArr[i2], jV, roundingMode);
                            i2++;
                        }
                        return;
                    }
                    if (j2 < 1000000 && 1000000 % j2 == 0) {
                        long jV2 = zc1.v(1000000L, j2, RoundingMode.UNNECESSARY);
                        while (i2 < jArr.length) {
                            jArr[i2] = zc1.O(jArr[i2], jV2);
                            i2++;
                        }
                        return;
                    }
                    int i3 = 0;
                    while (i3 < jArr.length) {
                        long j4 = jArr[i3];
                        if (j4 != 0) {
                            if (j2 >= j4 && j2 % j4 == 0) {
                                jArr[i3] = zc1.v(1000000L, zc1.v(j2, j4, RoundingMode.UNNECESSARY), roundingMode);
                            } else if (j2 >= j4 || j4 % j2 != 0) {
                                j3 = j2;
                                jArr[i3] = S(j4, 1000000L, j3, roundingMode);
                            } else {
                                jArr[i3] = zc1.O(1000000L, zc1.v(j4, j2, RoundingMode.UNNECESSARY));
                            }
                            j3 = j2;
                        } else {
                            j3 = j2;
                        }
                        i3++;
                        j2 = j3;
                    }
                }

                public static long R(long j2, long j3, long j4, RoundingMode roundingMode) {
                    if (j2 == 0 || j3 == 0) {
                        return 0L;
                    }
                    if (j4 >= j3 && j4 % j3 == 0) {
                        return zc1.v(j2, zc1.v(j4, j3, RoundingMode.UNNECESSARY), roundingMode);
                    }
                    if (j4 < j3 && j3 % j4 == 0) {
                        return zc1.O(j2, zc1.v(j3, j4, RoundingMode.UNNECESSARY));
                    }
                    if (j4 < j2 || j4 % j2 != 0) {
                        return (j4 >= j2 || j2 % j4 != 0) ? S(j2, j3, j4, roundingMode) : zc1.O(j3, zc1.v(j2, j4, RoundingMode.UNNECESSARY));
                    }
                    return zc1.v(j3, zc1.v(j4, j2, RoundingMode.UNNECESSARY), roundingMode);
                }

                /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
                /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
                /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
                /* JADX WARN: Code duplicated, block: B:68:0x00fe  */
                /* JADX WARN: Code duplicated, block: B:70:0x0100  */
                public static long S(long j2, long j3, long j4, RoundingMode roundingMode) {
                    double dRint;
                    long j5;
                    boolean z;
                    long jO = zc1.O(j2, j3);
                    if (jO != Long.MAX_VALUE && jO != Long.MIN_VALUE) {
                        return zc1.v(jO, j4, roundingMode);
                    }
                    long jY = zc1.y(Math.abs(j3), Math.abs(j4));
                    RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
                    long jV = zc1.v(j3, jY, roundingMode2);
                    long jV2 = zc1.v(j4, jY, roundingMode2);
                    long jY2 = zc1.y(Math.abs(j2), Math.abs(jV2));
                    long jV3 = zc1.v(j2, jY2, roundingMode2);
                    long jV4 = zc1.v(jV2, jY2, roundingMode2);
                    long jO2 = zc1.O(jV3, jV);
                    if (jO2 != Long.MAX_VALUE && jO2 != Long.MIN_VALUE) {
                        return zc1.v(jO2, jV4, roundingMode);
                    }
                    double d2 = jV3 * (jV / jV4);
                    if (d2 > 9.223372036854776E18d) {
                        return Long.MAX_VALUE;
                    }
                    if (d2 < -9.223372036854776E18d) {
                        return Long.MIN_VALUE;
                    }
                    int i2 = uh1.a;
                    if (Math.getExponent(d2) > 1023) {
                        throw new ArithmeticException("input is infinite or NaN");
                    }
                    switch (th1.a[roundingMode.ordinal()]) {
                        case 1:
                            if (!uh1.a(d2)) {
                                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                            }
                            dRint = d2;
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf = String.valueOf(roundingMode);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 83);
                            sb.append("rounded value is out of range for input ");
                            sb.append(d2);
                            sb.append(" and rounding mode ");
                            sb.append(strValueOf);
                            throw new ArithmeticException(sb.toString());
                        case 2:
                            if (d2 >= 0.0d || uh1.a(d2)) {
                                dRint = d2;
                            } else {
                                j5 = ((long) d2) - 1;
                                dRint = j5;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf2 = String.valueOf(roundingMode);
                            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 83);
                            sb2.append("rounded value is out of range for input ");
                            sb2.append(d2);
                            sb2.append(" and rounding mode ");
                            sb2.append(strValueOf2);
                            throw new ArithmeticException(sb2.toString());
                        case 3:
                            if (d2 <= 0.0d || uh1.a(d2)) {
                                dRint = d2;
                            } else {
                                j5 = ((long) d2) + 1;
                                dRint = j5;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf3 = String.valueOf(roundingMode);
                            StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 83);
                            sb3.append("rounded value is out of range for input ");
                            sb3.append(d2);
                            sb3.append(" and rounding mode ");
                            sb3.append(strValueOf3);
                            throw new ArithmeticException(sb3.toString());
                        case 4:
                            dRint = d2;
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf4 = String.valueOf(roundingMode);
                            StringBuilder sb4 = new StringBuilder(strValueOf4.length() + 83);
                            sb4.append("rounded value is out of range for input ");
                            sb4.append(d2);
                            sb4.append(" and rounding mode ");
                            sb4.append(strValueOf4);
                            throw new ArithmeticException(sb4.toString());
                        case 5:
                            if (uh1.a(d2)) {
                                dRint = d2;
                            } else {
                                dRint = ((long) d2) + ((long) (d2 > 0.0d ? 1 : -1));
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf5 = String.valueOf(roundingMode);
                            StringBuilder sb5 = new StringBuilder(strValueOf5.length() + 83);
                            sb5.append("rounded value is out of range for input ");
                            sb5.append(d2);
                            sb5.append(" and rounding mode ");
                            sb5.append(strValueOf5);
                            throw new ArithmeticException(sb5.toString());
                        case 6:
                            dRint = Math.rint(d2);
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf6 = String.valueOf(roundingMode);
                            StringBuilder sb6 = new StringBuilder(strValueOf6.length() + 83);
                            sb6.append("rounded value is out of range for input ");
                            sb6.append(d2);
                            sb6.append(" and rounding mode ");
                            sb6.append(strValueOf6);
                            throw new ArithmeticException(sb6.toString());
                        case 7:
                            dRint = Math.rint(d2);
                            if (Math.abs(d2 - dRint) == 0.5d) {
                                dRint = Math.copySign(0.5d, d2) + d2;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf7 = String.valueOf(roundingMode);
                            StringBuilder sb7 = new StringBuilder(strValueOf7.length() + 83);
                            sb7.append("rounded value is out of range for input ");
                            sb7.append(d2);
                            sb7.append(" and rounding mode ");
                            sb7.append(strValueOf7);
                            throw new ArithmeticException(sb7.toString());
                        case 8:
                            dRint = Math.rint(d2);
                            if (Math.abs(d2 - dRint) == 0.5d) {
                                dRint = d2;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            String strValueOf8 = String.valueOf(roundingMode);
                            StringBuilder sb8 = new StringBuilder(strValueOf8.length() + 83);
                            sb8.append("rounded value is out of range for input ");
                            sb8.append(d2);
                            sb8.append(" and rounding mode ");
                            sb8.append(strValueOf8);
                            throw new ArithmeticException(sb8.toString());
                        default:
                            hs6.e();
                            return 0L;
                    }
                }

                public static String[] T(String str) {
                    return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
                }

                public static long U(long j2) {
                    return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
                }

                public static boolean a(Object obj, Object obj2) {
                    if (obj == null) {
                        return obj2 == null;
                    }
                    return obj.equals(obj2);
                }

                public static int b(long[] jArr, long j2, boolean z) {
                    int i2;
                    int iBinarySearch = Arrays.binarySearch(jArr, j2);
                    if (iBinarySearch < 0) {
                        return ~iBinarySearch;
                    }
                    while (true) {
                        i2 = iBinarySearch + 1;
                        if (i2 >= jArr.length || jArr[i2] != j2) {
                            break;
                        }
                        iBinarySearch = i2;
                    }
                    return z ? iBinarySearch : i2;
                }

                public static int c(wt3 wt3Var, long j2) {
                    int i2 = wt3Var.b - 1;
                    int i3 = 0;
                    while (i3 <= i2) {
                        int i4 = (i3 + i2) >>> 1;
                        if (wt3Var.c(i4) < j2) {
                            i3 = i4 + 1;
                        } else {
                            i2 = i4 - 1;
                        }
                    }
                    int i5 = i2 + 1;
                    if (i5 < wt3Var.b && wt3Var.c(i5) == j2) {
                        return i5;
                    }
                    if (i2 == -1) {
                        return 0;
                    }
                    return i2;
                }

                public static int d(List list, Long l2, boolean z) {
                    int i2;
                    int iBinarySearch = Collections.binarySearch(list, l2);
                    if (iBinarySearch < 0) {
                        i2 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            int i3 = iBinarySearch - 1;
                            if (i3 < 0 || ((Comparable) list.get(i3)).compareTo(l2) != 0) {
                                break;
                            }
                            iBinarySearch = i3;
                        }
                        i2 = iBinarySearch;
                    }
                    return z ? Math.max(0, i2) : i2;
                }

                public static int e(int[] iArr, int i2, boolean z, boolean z2) {
                    int i3;
                    int i4;
                    int iBinarySearch = Arrays.binarySearch(iArr, i2);
                    if (iBinarySearch < 0) {
                        i4 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            i3 = iBinarySearch - 1;
                            if (i3 < 0 || iArr[i3] != i2) {
                                break;
                            }
                            iBinarySearch = i3;
                        }
                        i4 = z ? iBinarySearch : i3;
                    }
                    return z2 ? Math.max(0, i4) : i4;
                }

                public static int f(long[] jArr, long j2, boolean z) {
                    int i2;
                    int iBinarySearch = Arrays.binarySearch(jArr, j2);
                    if (iBinarySearch < 0) {
                        i2 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            int i3 = iBinarySearch - 1;
                            if (i3 < 0 || jArr[i3] != j2) {
                                break;
                            }
                            iBinarySearch = i3;
                        }
                        i2 = iBinarySearch;
                    }
                    return z ? Math.max(0, i2) : i2;
                }

                public static int g(int i2, int i3) {
                    return ((i2 + i3) - 1) / i3;
                }

                public static void h(Closeable closeable) {
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (IOException unused) {
                        }
                    }
                }

                public static float i(float f2, float f3, float f4) {
                    return Math.max(f3, Math.min(f2, f4));
                }

                public static int j(int i2, int i3, int i4) {
                    return Math.max(i3, Math.min(i2, i4));
                }

                public static long k(long j2, long j3, long j4) {
                    return Math.max(j3, Math.min(j2, j4));
                }

                public static boolean l(Object[] objArr, Comparable comparable) {
                    for (Object obj : objArr) {
                        if (a(obj, comparable)) {
                            return true;
                        }
                    }
                    return false;
                }

                public static int m(int i2, int i3, int i4, byte[] bArr) {
                    while (i2 < i3) {
                        i4 = n[((i4 >>> 24) ^ (bArr[i2] & 255)) & 255] ^ (i4 << 8);
                        i2++;
                    }
                    return i4;
                }

                public static Handler n(Handler.Callback callback) {
                    Looper looperMyLooper = Looper.myLooper();
                    l5.k(looperMyLooper);
                    return new Handler(looperMyLooper, callback);
                }

                public static String o(byte[] bArr) {
                    return new String(bArr, dj0.c);
                }

                public static int p(int i2) {
                    if (i2 == 20) {
                        return 30;
                    }
                    if (i2 == 30) {
                        return 34;
                    }
                    if (i2 == 805306368) {
                        return 31;
                    }
                    switch (i2) {
                        case 2:
                        case 3:
                            return 3;
                        case 4:
                        case 5:
                        case 6:
                            return 21;
                        case 7:
                        case 8:
                            return 23;
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            return 28;
                        default:
                            switch (i2) {
                                case 14:
                                    return 25;
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                    return 28;
                                default:
                                    return ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
                            }
                    }
                }

                public static AudioFormat q(int i2, int i3, int i4) {
                    return new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
                public static int r(int i2) {
                    switch (i2) {
                        case 1:
                            return 4;
                        case 2:
                            return 12;
                        case 3:
                            return 28;
                        case 4:
                            return 204;
                        case 5:
                            return 220;
                        case 6:
                            return 252;
                        case 7:
                            return 1276;
                        case 8:
                            return 6396;
                        case 9:
                        case 11:
                        default:
                            return 0;
                        case 10:
                            if (a >= 32) {
                                return 737532;
                            }
                            return 6396;
                        case 12:
                            return 743676;
                    }
                }

                public static int s(int i2, String str) {
                    int i3 = 0;
                    for (String str2 : T(str)) {
                        if (i2 == zb4.g(zb4.c(str2))) {
                            i3++;
                        }
                    }
                    return i3;
                }

                public static String t(int i2, String str) {
                    String[] strArrT = T(str);
                    if (strArrT.length == 0) {
                        return null;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (String str2 : strArrT) {
                        if (i2 == zb4.g(zb4.c(str2))) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            sb.append(str2);
                        }
                    }
                    if (sb.length() > 0) {
                        return sb.toString();
                    }
                    return null;
                }

                public static int u(int i2) {
                    if (i2 == 2 || i2 == 4) {
                        return 6005;
                    }
                    if (i2 == 10) {
                        return 6004;
                    }
                    if (i2 == 7) {
                        return 6005;
                    }
                    if (i2 == 8) {
                        return 6003;
                    }
                    switch (i2) {
                        case 15:
                            return 6003;
                        case 16:
                        case 18:
                            return 6005;
                        case 17:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            return 6004;
                        default:
                            switch (i2) {
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                    return 6002;
                                default:
                                    return 6006;
                            }
                    }
                }

                public static int v(String str) {
                    String[] strArrSplit;
                    int length;
                    int i2 = 0;
                    if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
                        return 0;
                    }
                    String str2 = strArrSplit[length - 1];
                    boolean z = length >= 3 && "neg".equals(strArrSplit[length - 2]);
                    try {
                        str2.getClass();
                        i2 = Integer.parseInt(str2);
                        if (z) {
                            return -i2;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    return i2;
                }

                public static long w(long j2, float f2) {
                    return f2 == 1.0f ? j2 : Math.round(j2 * ((double) f2));
                }

                public static long x(long j2) {
                    return j2 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j2;
                }

                public static int y(int i2) {
                    if (i2 == 8) {
                        return 3;
                    }
                    if (i2 == 16) {
                        return 2;
                    }
                    if (i2 != 24) {
                        return i2 != 32 ? 0 : 805306368;
                    }
                    return 536870912;
                }

                public static pc2 z(int i2, int i3, int i4) {
                    oc2 oc2Var = new oc2();
                    oc2Var.k = "audio/raw";
                    oc2Var.x = i3;
                    oc2Var.y = i4;
                    oc2Var.z = i2;
                    return new pc2(oc2Var);
                }
            }
