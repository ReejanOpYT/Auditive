package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vs {
    public static final gt5 a;
    public static final gt5 b;
    public static final gt5 c;
    public static final gt5 d;

    static {
        ht5 ht5Var = ht5.IGNORE_CASE;
        a = new gt5("(?:\\s*,\\s*|\\s*&\\s*|\\s*;\\s*|\\s*\\/\\s*|\\s*\\+\\s*|\\s+(?:ft\\.?|feat\\.?|featuring|with|and|x|X)\\s+)", ht5Var);
        b = new gt5("^[\\d.,\\s]+(?:(?:mln|mil|mn|ml)|[kKmMbBtT])?\\s*(?:monthly\\s+)?(?:plays?|views?|streams?|listens?|listeners?|scrobbles?|tracks?|songs?|subscribers?|followers?|fans?)$", ht5Var);
        c = new gt5("^[\\d.,\\s]+(?:(?:mln|mil|mn|ml)|[kKmMbBtT])?$");
        d = new gt5("^(?:side\\s+[a-z\\d]+\\s*[\\u2022\\u00B7\\-–]?\\s*)?(?:track|song|part|no\\.?|n\\u00B0|#)\\s*\\d+\\s*$", ht5Var);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dc  */
    public static boolean a(String str) {
        Pattern patternCompile;
        Pattern patternCompile2;
        if (str != null && !wv6.f0(str)) {
            String strReplace = dw6.G(wv6.I0(str).toString(), (char) 160, ' ').replace((char) 8239, ' ');
            strReplace.getClass();
            String strReplace2 = strReplace.replace((char) 8201, ' ');
            strReplace2.getClass();
            Pattern patternCompile3 = Pattern.compile("\\s+");
            patternCompile3.getClass();
            String strReplaceAll = patternCompile3.matcher(strReplace2).replaceAll(Stream.ID_UNKNOWN);
            strReplaceAll.getClass();
            String string = wv6.I0(wv6.J0(wv6.I0(strReplaceAll).toString(), 8226, 183, '-', 8211, 8212, ',')).toString();
            if (!wv6.f0(string)) {
                if (!b.e(string) && !d.e(string)) {
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (!wv6.P(lowerCase, "play", false) && !wv6.P(lowerCase, "view", false) && !wv6.P(lowerCase, "stream", false) && !wv6.P(lowerCase, "listen", false) && !wv6.P(lowerCase, "scrobbl", false) && !wv6.P(lowerCase, "subscrib", false) && !wv6.P(lowerCase, "follow", false) && !wv6.P(lowerCase, "monthly", false) && !wv6.P(lowerCase, " fan", false) && !lowerCase.equals("fans") && !dw6.B(lowerCase, " fans", false) && !dw6.B(lowerCase, " songs", false) && !dw6.B(lowerCase, " song", false) && !dw6.B(lowerCase, " tracks", false) && !dw6.B(lowerCase, " track", false)) {
                        patternCompile = Pattern.compile("^\\d{1,3}:\\d{2}(?::\\d{2})?$");
                        patternCompile.getClass();
                        if (!patternCompile.matcher(string).matches()) {
                            patternCompile2 = Pattern.compile("^(19|20)\\d{2}$");
                            patternCompile2.getClass();
                            if (patternCompile2.matcher(string).matches()) {
                            }
                        }
                    } else if (!Character.isDigit(wv6.W(string))) {
                        String string2 = wv6.I0(wv6.o0(wv6.I0(wv6.E0(string, ' ')).toString(), "ly")).toString();
                        if (!wv6.f0(string2)) {
                            if (dw6.B(lowerCase, "listeners", false) || dw6.B(lowerCase, "listener", false) || dw6.B(lowerCase, "listens", false) || dw6.B(lowerCase, "listen", false)) {
                                string2 = wv6.I0(wv6.o0(wv6.o0(wv6.o0(string2, "monthly"), "Monthly"), "MONTHLY")).toString();
                            }
                            if (!c.e(string2)) {
                                Character chX = wv6.X(string2);
                                if (chX == null || !Character.isDigit(chX.charValue())) {
                                    patternCompile = Pattern.compile("^\\d{1,3}:\\d{2}(?::\\d{2})?$");
                                    patternCompile.getClass();
                                    if (!patternCompile.matcher(string).matches()) {
                                        patternCompile2 = Pattern.compile("^(19|20)\\d{2}$");
                                        patternCompile2.getClass();
                                        if (patternCompile2.matcher(string).matches()) {
                                        }
                                    }
                                } else {
                                    List<String> listT0 = wv6.t0(string2, new char[]{' ', 160}, 6);
                                    if (listT0.isEmpty()) {
                                        patternCompile = Pattern.compile("^\\d{1,3}:\\d{2}(?::\\d{2})?$");
                                        patternCompile.getClass();
                                        if (!patternCompile.matcher(string).matches()) {
                                            patternCompile2 = Pattern.compile("^(19|20)\\d{2}$");
                                            patternCompile2.getClass();
                                            if (patternCompile2.matcher(string).matches()) {
                                            }
                                        }
                                    } else {
                                        for (String str2 : listT0) {
                                            Pattern patternCompile4 = Pattern.compile("(?i)^\\d.*");
                                            patternCompile4.getClass();
                                            str2.getClass();
                                            if (patternCompile4.matcher(str2).matches()) {
                                            }
                                        }
                                        patternCompile = Pattern.compile("^\\d{1,3}:\\d{2}(?::\\d{2})?$");
                                        patternCompile.getClass();
                                        if (!patternCompile.matcher(string).matches()) {
                                            patternCompile2 = Pattern.compile("^(19|20)\\d{2}$");
                                            patternCompile2.getClass();
                                            if (patternCompile2.matcher(string).matches()) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!wv6.P(lowerCase, "monthly", false) && !wv6.P(lowerCase, "listen", false) && !wv6.P(lowerCase, "subscrib", false) && !wv6.P(lowerCase, "follow", false)) {
                            patternCompile = Pattern.compile("^\\d{1,3}:\\d{2}(?::\\d{2})?$");
                            patternCompile.getClass();
                            if (!patternCompile.matcher(string).matches()) {
                                patternCompile2 = Pattern.compile("^(19|20)\\d{2}$");
                                patternCompile2.getClass();
                                if (patternCompile2.matcher(string).matches()) {
                                }
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static String b(String str) {
        if (str == null || wv6.f0(str) || a(str)) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        String str2 = (String) on0.m0(c(str));
        return str2 == null ? str : str2;
    }

    public static List c(String str) {
        if (str == null || wv6.f0(str) || a(str)) {
            return pt1.i;
        }
        String string = wv6.I0(str).toString();
        List listH = a.h(0, string);
        ArrayList arrayList = new ArrayList(pn0.S(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(wv6.I0(wv6.J0(wv6.I0((String) it.next()).toString(), ',', '&', '/', ';')).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            if (!wv6.f0(str2) && !a(str2)) {
                arrayList2.add(obj);
            }
        }
        List listS0 = on0.S0(on0.V0(arrayList2));
        return !listS0.isEmpty() ? listS0 : o90.D(string);
    }
}
