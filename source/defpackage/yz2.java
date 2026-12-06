package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yz2 {
    public final /* synthetic */ byte a;
    public int b;
    public final ArrayList c;
    public Object d;
    public Object e;
    public Serializable f;
    public Serializable g;
    public Serializable h;
    public Object i;

    public yz2(int i, u27 u27Var, Set set) {
        this.a = (byte) 1;
        u27Var.getClass();
        set.getClass();
        this.b = i;
        this.d = u27Var;
        this.e = set;
        this.f = new LinkedHashMap();
        this.g = new LinkedHashSet();
        this.h = new LinkedHashSet();
        this.c = new ArrayList();
        this.i = new Object();
    }

    public void a(List list, int i, String str, boolean z) {
        list.getClass();
        synchronized (this.i) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    nk2 nk2Var = (nk2) it.next();
                    if (!wv6.f0(nk2Var.a) && !wv6.f0(nk2Var.b)) {
                        String strB = nk2Var.b();
                        if (!((Set) this.e).contains(strB)) {
                            qe0 qe0Var = (qe0) ((LinkedHashMap) this.f).get(strB);
                            if (qe0Var != null) {
                                if (i > qe0Var.b) {
                                    qe0Var.b = i;
                                }
                                qe0Var.c.add(str);
                            } else {
                                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f;
                                LinkedHashSet linkedHashSet = new LinkedHashSet(r04.J(1));
                                qr.i0(new String[]{str}, linkedHashSet);
                                linkedHashMap.put(strB, new qe0(nk2Var, i, linkedHashSet, z));
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(String str, String str2) {
        str.getClass();
        ArrayList arrayList = (ArrayList) this.i;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.i = arrayList;
        }
        arrayList.add(j98.f(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~"));
        ArrayList arrayList2 = (ArrayList) this.i;
        arrayList2.getClass();
        arrayList2.add(str2 != null ? j98.f(0, 0, 219, str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~") : null);
    }

    public zz2 c() {
        ArrayList arrayList;
        String str = (String) this.d;
        if (str == null) {
            ed0.l("scheme == null");
            return null;
        }
        String strU = j98.u((String) this.e, 0, 0, 7);
        String strU2 = j98.u((String) this.f, 0, 0, 7);
        String str2 = (String) this.g;
        if (str2 == null) {
            ed0.l("host == null");
            return null;
        }
        int iD = d();
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = new ArrayList(pn0.S(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(j98.u((String) it.next(), 0, 0, 7));
        }
        ArrayList<String> arrayList4 = (ArrayList) this.i;
        if (arrayList4 != null) {
            arrayList = new ArrayList(pn0.S(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? j98.u(str3, 0, 0, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = (String) this.h;
        return new zz2(str, strU, strU2, str2, iD, arrayList3, arrayList, str4 != null ? j98.u(str4, 0, 0, 7) : null, toString());
    }

    public int d() {
        int i = this.b;
        if (i != -1) {
            return i;
        }
        String str = (String) this.d;
        str.getClass();
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0026  */
    public void e(zz2 zz2Var, String str) {
        int i;
        int i2;
        int iG;
        int i3;
        int i4;
        char cCharAt;
        str.getClass();
        byte[] bArr = ml7.a;
        int iM = ml7.m(0, str.length(), str);
        int iN = ml7.n(iM, str.length(), str);
        byte b = -1;
        if (iN - iM >= 2) {
            char cCharAt2 = str.charAt(iM);
            if ((ua3.x(cCharAt2, 97) >= 0 && ua3.x(cCharAt2, Token.FUNCTION) <= 0) || (ua3.x(cCharAt2, 65) >= 0 && ua3.x(cCharAt2, 90) <= 0)) {
                i = iM + 1;
                while (true) {
                    if (i < iN) {
                        char cCharAt3 = str.charAt(i);
                        if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                            if (cCharAt3 == ':') {
                                break;
                            } else {
                                break;
                            }
                        }
                        i++;
                    }
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
        } else {
            i = -1;
            break;
        }
        int i5 = 1;
        if (i != -1) {
            if (dw6.J(iM, str, "https:", true)) {
                this.d = "https";
                iM += 6;
            } else {
                if (!dw6.J(iM, str, "http:", true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i) + '\'');
                }
                this.d = "http";
                iM += 5;
            }
        } else {
            if (zz2Var == null) {
                ed0.j("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str.length() > 6 ? wv6.H0(6, str).concat("...") : str));
                return;
            }
            this.d = zz2Var.a;
        }
        int i6 = iM;
        int i7 = 0;
        while (true) {
            i2 = i5;
            if (i6 >= iN || !((cCharAt = str.charAt(i6)) == '\\' || cCharAt == '/')) {
                break;
            }
            i7++;
            i6++;
            i5 = i2;
        }
        ArrayList arrayList = this.c;
        byte b2 = 35;
        if (i7 >= 2 || zz2Var == null || !ua3.m(zz2Var.a, (String) this.d)) {
            int i8 = iM + i7;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                iG = ml7.g(str, i8, "@/\\?#", iN);
                byte bCharAt = iG != iN ? str.charAt(iG) : b;
                if (bCharAt == b || bCharAt == b2 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (i9 == 0) {
                        int iF = ml7.f(':', i8, iG, str);
                        String strF = j98.f(i8, iF, 240, str, " \"':;<=>@[]^`{}|/\\?#");
                        if (i10 != 0) {
                            strF = oj5.o(new StringBuilder((String) this.e), "%40", strF);
                        }
                        this.e = strF;
                        if (iF != iG) {
                            this.f = j98.f(iF + 1, iG, 240, str, " \"':;<=>@[]^`{}|/\\?#");
                            i9 = i2;
                        }
                        i10 = i2;
                    } else {
                        this.f = ((String) this.f) + "%40" + j98.f(i8, iG, 240, str, " \"':;<=>@[]^`{}|/\\?#");
                    }
                    i8 = iG + 1;
                    b = -1;
                    b2 = 35;
                }
            }
            int i11 = i8;
            while (true) {
                if (i11 >= iG) {
                    i11 = iG;
                    break;
                }
                char cCharAt4 = str.charAt(i11);
                if (cCharAt4 == '[') {
                    do {
                        i11++;
                        if (i11 >= iG) {
                            break;
                        }
                    } while (str.charAt(i11) != ']');
                } else if (cCharAt4 == ':') {
                    break;
                }
                i11++;
            }
            int i12 = i11 + 1;
            if (i12 < iG) {
                this.g = fd1.Q(j98.u(str, i8, i11, 4));
                try {
                    i4 = Integer.parseInt(j98.f(i12, iG, 248, str, VideoStream.RESOLUTION_UNKNOWN));
                    if (i2 > i4 || i4 >= 65536) {
                        i4 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.b = i4;
                if (i4 == -1) {
                    throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i12, iG) + '\"').toString());
                }
            } else {
                this.g = fd1.Q(j98.u(str, i8, i11, 4));
                String str2 = (String) this.d;
                str2.getClass();
                if (str2.equals("http")) {
                    i3 = 80;
                } else {
                    i3 = str2.equals("https") ? 443 : -1;
                }
                this.b = i3;
            }
            if (((String) this.g) == null) {
                throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i8, i11) + '\"').toString());
            }
            iM = iG;
        } else {
            this.e = zz2Var.e();
            this.f = zz2Var.a();
            this.g = zz2Var.d;
            this.b = zz2Var.e;
            arrayList.clear();
            arrayList.addAll(zz2Var.c());
            if (iM == iN || str.charAt(iM) == '#') {
                String strD = zz2Var.d();
                this.i = strD != null ? j98.w(j98.f(0, 0, 211, strD, " \"'<>#")) : null;
            }
        }
        int iG2 = ml7.g(str, iM, "?#", iN);
        if (iM != iG2) {
            char cCharAt5 = str.charAt(iM);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList.clear();
                arrayList.add(VideoStream.RESOLUTION_UNKNOWN);
                iM++;
            } else {
                arrayList.set(arrayList.size() - 1, VideoStream.RESOLUTION_UNKNOWN);
            }
            while (iM < iG2) {
                int iG3 = ml7.g(str, iM, "/\\", iG2);
                boolean z = iG3 < iG2;
                String strF2 = j98.f(iM, iG3, 240, str, " \"<>^`{}|/\\?#");
                if (!strF2.equals(".") && !strF2.equalsIgnoreCase("%2e")) {
                    if (!strF2.equals("..") && !strF2.equalsIgnoreCase("%2e.") && !strF2.equalsIgnoreCase(".%2e") && !strF2.equalsIgnoreCase("%2e%2e")) {
                        if (((CharSequence) oj5.f(arrayList, 1)).length() == 0) {
                            arrayList.set(arrayList.size() - 1, strF2);
                        } else {
                            arrayList.add(strF2);
                        }
                        if (z) {
                            arrayList.add(VideoStream.RESOLUTION_UNKNOWN);
                        }
                    } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                        arrayList.add(VideoStream.RESOLUTION_UNKNOWN);
                    } else {
                        arrayList.set(arrayList.size() - 1, VideoStream.RESOLUTION_UNKNOWN);
                    }
                }
                iM = z ? iG3 + 1 : iG3;
            }
        }
        if (iG2 < iN && str.charAt(iG2) == '?') {
            int iF2 = ml7.f('#', iG2, iN, str);
            this.i = j98.w(j98.f(iG2 + 1, iF2, 208, str, " \"'<>#"));
            iG2 = iF2;
        }
        if (iG2 >= iN || str.charAt(iG2) != '#') {
            return;
        }
        this.h = j98.f(iG2 + 1, iN, Token.GENEXPR, str, VideoStream.RESOLUTION_UNKNOWN);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x005e A[LOOP:0: B:7:0x0024->B:13:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:17:0x0061 A[EDGE_INSN: B:17:0x0061->B:14:0x0061 BREAK  A[LOOP:0: B:7:0x0024->B:13:0x005e], SYNTHETIC] */
    public void f(String str, String str2) {
        if (((ArrayList) this.i) != null) {
            String strF = j98.f(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~");
            ArrayList arrayList = (ArrayList) this.i;
            arrayList.getClass();
            int size = arrayList.size() - 2;
            int iQ = ad1.q(size, 0, -2);
            if (iQ <= size) {
                while (true) {
                    ArrayList arrayList2 = (ArrayList) this.i;
                    arrayList2.getClass();
                    if (!strF.equals(arrayList2.get(size))) {
                        if (size != iQ) {
                            break;
                            break;
                        }
                        size -= 2;
                    } else {
                        ArrayList arrayList3 = (ArrayList) this.i;
                        arrayList3.getClass();
                        arrayList3.remove(size + 1);
                        ArrayList arrayList4 = (ArrayList) this.i;
                        arrayList4.getClass();
                        arrayList4.remove(size);
                        ArrayList arrayList5 = (ArrayList) this.i;
                        arrayList5.getClass();
                        if (!arrayList5.isEmpty()) {
                            if (size != iQ) {
                                break;
                            } else {
                                size -= 2;
                            }
                        } else {
                            this.i = null;
                            break;
                        }
                    }
                }
            }
        }
        b(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                String str = (String) this.d;
                if (str != null) {
                    sb.append(str);
                    sb.append("://");
                } else {
                    sb.append("//");
                }
                if (((String) this.e).length() > 0 || ((String) this.f).length() > 0) {
                    sb.append((String) this.e);
                    if (((String) this.f).length() > 0) {
                        sb.append(':');
                        sb.append((String) this.f);
                    }
                    sb.append('@');
                }
                String str2 = (String) this.g;
                if (str2 != null) {
                    if (wv6.Q(str2, ':')) {
                        sb.append('[');
                        sb.append((String) this.g);
                        sb.append(']');
                    } else {
                        sb.append((String) this.g);
                    }
                }
                int i = -1;
                if (this.b != -1 || ((String) this.d) != null) {
                    int iD = d();
                    String str3 = (String) this.d;
                    if (str3 == null) {
                        sb.append(':');
                        sb.append(iD);
                    } else {
                        if (str3.equals("http")) {
                            i = 80;
                        } else if (str3.equals("https")) {
                            i = 443;
                        }
                        if (iD != i) {
                            sb.append(':');
                            sb.append(iD);
                        }
                    }
                }
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sb.append('/');
                    sb.append((String) arrayList.get(i2));
                }
                if (((ArrayList) this.i) != null) {
                    sb.append('?');
                    ArrayList arrayList2 = (ArrayList) this.i;
                    arrayList2.getClass();
                    j98.x(arrayList2, sb);
                }
                if (((String) this.h) != null) {
                    sb.append('#');
                    sb.append((String) this.h);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public yz2() {
        this.a = (byte) 0;
        this.e = VideoStream.RESOLUTION_UNKNOWN;
        this.f = VideoStream.RESOLUTION_UNKNOWN;
        this.b = -1;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(VideoStream.RESOLUTION_UNKNOWN);
    }
}
