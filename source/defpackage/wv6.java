package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class wv6 extends dw6 {
    public static String A0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iH0 = h0(str, c, 0, 6);
        return iH0 == -1 ? str2 : str.substring(iH0 + 1, str.length());
    }

    public static String B0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iI0 = i0(str2, str, 6);
        return iI0 == -1 ? str : str.substring(str2.length() + iI0, str.length());
    }

    public static String C0(String str, char c) {
        str.getClass();
        str.getClass();
        int iC0 = c0(str, c, 0, 6);
        return iC0 == -1 ? str : str.substring(0, iC0);
    }

    public static String D0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iD0 = d0(str, str2, 0, false, 6);
        return iD0 == -1 ? str : str.substring(0, iD0);
    }

    public static String E0(String str, char c) {
        str.getClass();
        str.getClass();
        int iH0 = h0(str, c, 0, 6);
        return iH0 == -1 ? str : str.substring(0, iH0);
    }

    public static String F0(String str, String str2) {
        int iI0 = i0(str2, str, 6);
        return iI0 == -1 ? str : str.substring(0, iI0);
    }

    public static CharSequence G0(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            ed0.d(gn4.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static String H0(int i, String str) {
        str.getClass();
        if (i < 0) {
            ed0.d(gn4.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence I0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = kh7.C(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String J0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zJ = qr.J(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zJ) {
                    break;
                }
                length--;
            } else if (zJ) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static CharSequence K0(String str) {
        int length = str.length() - 1;
        if (length < 0) {
            return VideoStream.RESOLUTION_UNKNOWN;
        }
        while (true) {
            int i = length - 1;
            if (!kh7.C(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i < 0) {
                return VideoStream.RESOLUTION_UNKNOWN;
            }
            length = i;
        }
    }

    public static String L0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = VideoStream.RESOLUTION_UNKNOWN;
            break;
        }
        while (true) {
            int i = length - 1;
            if (!qr.J(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = VideoStream.RESOLUTION_UNKNOWN;
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence M0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!kh7.C(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return VideoStream.RESOLUTION_UNKNOWN;
    }

    public static String N0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!qr.J(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = VideoStream.RESOLUTION_UNKNOWN;
        return charSequenceSubSequence.toString();
    }

    public static boolean P(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (d0(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (b0(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean Q(CharSequence charSequence, char c) {
        charSequence.getClass();
        return c0(charSequence, c, 0, 2) >= 0;
    }

    public static String S(int i, String str) {
        str.getClass();
        if (i < 0) {
            ed0.d(gn4.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String T(int i, String str) {
        if (i < 0) {
            ed0.d(gn4.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return H0(length, str);
    }

    public static boolean U(CharSequence charSequence, String str) {
        return charSequence instanceof String ? dw6.B((String) charSequence, str, false) : m0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean V(String str, char c) {
        return str.length() > 0 && kh7.r(str.charAt(str.length() - 1), c, false);
    }

    public static char W(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        hs6.h("Char sequence is empty.");
        return (char) 0;
    }

    public static Character X(String str) {
        str.getClass();
        if (str.length() == 0) {
            return null;
        }
        return Character.valueOf(str.charAt(0));
    }

    public static int Y(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static Character Z(int i, String str) {
        if (i < 0 || i >= str.length()) {
            return null;
        }
        return Character.valueOf(str.charAt(i));
    }

    public static int a0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? b0(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int b0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        d83 d83Var;
        CharSequence charSequence3 = charSequence2;
        int i3 = i;
        int i4 = i2;
        if (z2) {
            int iY = Y(charSequence);
            if (i3 > iY) {
                i3 = iY;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            d83Var = new d83(i3, i4, -1);
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = charSequence.length();
            if (i4 > length) {
                i4 = length;
            }
            d83Var = new f83(i3, i4, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i5 = d83Var.n;
        int i6 = d83Var.m;
        int i7 = d83Var.i;
        if (z3 && (charSequence3 instanceof String)) {
            if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
                int i8 = i7;
                while (true) {
                    String str = (String) charSequence3;
                    if (dw6.E(str, 0, (String) charSequence, i8, str.length(), z)) {
                        return i8;
                    }
                    if (i8 != i6) {
                        i8 += i5;
                    }
                }
            }
        } else if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
            int i9 = i7;
            while (!m0(charSequence3, 0, charSequence, i9, charSequence3.length(), z)) {
                if (i9 != i6) {
                    i9 += i5;
                    charSequence3 = charSequence2;
                }
            }
            return i9;
        }
        return -1;
    }

    public static int c0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? e0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int d0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return a0(charSequence, str, i, z);
    }

    public static final int e0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(qr.f0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (kh7.r(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static boolean f0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!kh7.C(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char g0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        hs6.h("Char sequence is empty.");
        return (char) 0;
    }

    public static int h0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = Y(charSequence);
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(qr.f0(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            if (kh7.r(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static int i0(String str, CharSequence charSequence, int i) {
        int iY = (i & 2) != 0 ? Y(charSequence) : 0;
        charSequence.getClass();
        str.getClass();
        return !(charSequence instanceof String) ? b0(charSequence, str, iY, 0, false, true) : ((String) charSequence).lastIndexOf(str, iY);
    }

    public static List j0(CharSequence charSequence) {
        io3 io3Var = new io3(charSequence);
        if (!io3Var.hasNext()) {
            return pt1.i;
        }
        Object next = io3Var.next();
        if (!io3Var.hasNext()) {
            return o90.D(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (io3Var.hasNext()) {
            arrayList.add(io3Var.next());
        }
        return arrayList;
    }

    public static String k0(String str, int i, char c) {
        CharSequence charSequenceSubSequence;
        if (i < 0) {
            ed0.j(gn4.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String l0(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            ed0.j(gn4.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean m0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!kh7.r(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String n0(CharSequence charSequence, String str) {
        str.getClass();
        charSequence.getClass();
        return v0(str, charSequence, false) ? str.substring(charSequence.length()) : str;
    }

    public static String o0(String str, String str2) {
        str.getClass();
        return U(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String p0(String str) {
        str.getClass();
        return (str.length() >= 2 && v0(str, "\"", false) && U(str, "\"")) ? str.substring(1, str.length() - 1) : str;
    }

    public static StringBuilder q0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < i) {
            ed0.k(gn4.k(i2, i, "End index (", ") is less than start index (", ")."));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void r0(int i) {
        if (i >= 0) {
            return;
        }
        ed0.d(gn4.l(i, "Limit must be non-negative, but was "));
    }

    public static final List s0(String str, CharSequence charSequence, int i) {
        r0(i);
        int iA0 = a0(charSequence, str, 0, false);
        if (iA0 == -1 || i == 1) {
            return o90.D(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iA0).toString());
            length = str.length() + iA0;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iA0 = a0(charSequence, str, length, false);
        } while (iA0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List t0(CharSequence charSequence, char[] cArr, int i) {
        byte b = 2;
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (cArr.length == 1) {
            return s0(String.valueOf(cArr[0]), charSequence, i2);
        }
        r0(i2);
        rr rrVar = new rr(new hc1(charSequence, i2, new yg4(cArr, (byte) 14)), b);
        ArrayList arrayList = new ArrayList(pn0.S(rrVar, 10));
        Iterator it = rrVar.iterator();
        while (true) {
            gc1 gc1Var = (gc1) it;
            if (!gc1Var.hasNext()) {
                return arrayList;
            }
            f83 f83Var = (f83) gc1Var.next();
            f83Var.getClass();
            arrayList.add(charSequence.subSequence(f83Var.i, f83Var.m + 1).toString());
        }
    }

    public static List u0(CharSequence charSequence, String[] strArr, int i) {
        byte b = 2;
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return s0(str, charSequence, i2);
            }
        }
        r0(i2);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        rr rrVar = new rr(new hc1(charSequence, i2, new zh3(listAsList, (byte) 3)), b);
        ArrayList arrayList = new ArrayList(pn0.S(rrVar, 10));
        Iterator it = rrVar.iterator();
        while (true) {
            gc1 gc1Var = (gc1) it;
            if (!gc1Var.hasNext()) {
                return arrayList;
            }
            f83 f83Var = (f83) gc1Var.next();
            f83Var.getClass();
            arrayList.add(charSequence.subSequence(f83Var.i, f83Var.m + 1).toString());
        }
    }

    public static boolean v0(String str, CharSequence charSequence, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? m0(str, 0, charSequence, 0, charSequence.length(), z) : dw6.K(str, (String) charSequence, false);
    }

    public static boolean w0(String str, char c) {
        str.getClass();
        return str.length() > 0 && kh7.r(str.charAt(0), c, false);
    }

    public static String x0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iC0 = c0(str, c, 0, 6);
        return iC0 == -1 ? str2 : str.substring(iC0 + 1, str.length());
    }

    public static String y0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iD0 = d0(str, str2, 0, false, 6);
        return iD0 == -1 ? str3 : str.substring(str2.length() + iD0, str.length());
    }
}
