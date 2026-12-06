package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nx0 {
    public static final nx0 e = new nx0("*", "*", pt1.i);
    public final String a;
    public final List b;
    public final String c;
    public final String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nx0(String str, String str2, List list) {
        this(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.c = str;
        this.d = str2;
    }

    public final String a(String str) {
        str.getClass();
        List list = this.b;
        int iB = o90.B(list);
        if (iB < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            rp2 rp2Var = (rp2) list.get(i);
            if (dw6.C(rp2Var.a, str, true)) {
                return rp2Var.b;
            }
            if (i == iB) {
                return null;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nx0)) {
            return false;
        }
        nx0 nx0Var = (nx0) obj;
        return dw6.C(this.c, nx0Var.c, true) && dw6.C(this.d, nx0Var.d, true) && ua3.m(this.b, nx0Var.b);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.c.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.d.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (this.b.hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0111 A[LOOP:4: B:38:0x00ae->B:59:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb;
        int length;
        int i;
        char cCharAt;
        int length2;
        int i2;
        List<rp2> list = this.b;
        boolean zIsEmpty = list.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        int length3 = str.length();
        int length4 = 0;
        for (rp2 rp2Var : list) {
            length4 += rp2Var.b.length() + rp2Var.a.length() + 3;
        }
        StringBuilder sb2 = new StringBuilder(length3 + length4);
        sb2.append(str);
        int size = list.size() - 1;
        if (size >= 0) {
            int i3 = 0;
            while (true) {
                rp2 rp2Var2 = (rp2) list.get(i3);
                sb2.append("; ");
                sb2.append(rp2Var2.a);
                sb2.append("=");
                String str2 = rp2Var2.b;
                Set set = sp2.a;
                if (str2.length() != 0) {
                    if (str2.length() >= 2 && wv6.W(str2) == '\"' && wv6.g0(str2) == '\"') {
                        int i4 = 1;
                        while (true) {
                            int iC0 = wv6.c0(str2, '\"', i4, 4);
                            if (iC0 != str2.length() - 1) {
                                int i5 = 0;
                                for (int i6 = iC0 - 1; str2.charAt(i6) == '\\'; i6--) {
                                    i5++;
                                }
                                if (i5 % 2 == 0) {
                                    length2 = str2.length();
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < length2) {
                                            if (sp2.a.contains(Character.valueOf(str2.charAt(i2)))) {
                                                sb = new StringBuilder("\"");
                                                length = str2.length();
                                                for (i = 0; i < length; i++) {
                                                    cCharAt = str2.charAt(i);
                                                    if (cCharAt == '\t') {
                                                        sb.append("\\t");
                                                    } else if (cCharAt == '\n') {
                                                        sb.append("\\n");
                                                    } else if (cCharAt == '\r') {
                                                        sb.append("\\r");
                                                    } else if (cCharAt == '\"') {
                                                        sb.append("\\\"");
                                                    } else if (cCharAt != '\\') {
                                                        sb.append(cCharAt);
                                                    } else {
                                                        sb.append("\\\\");
                                                    }
                                                }
                                                sb.append("\"");
                                                sb2.append(sb.toString());
                                            } else {
                                                i2++;
                                            }
                                        }
                                    }
                                } else {
                                    i4 = iC0 + 1;
                                    if (i4 >= str2.length()) {
                                    }
                                }
                            }
                        }
                    } else {
                        length2 = str2.length();
                        i2 = 0;
                        while (true) {
                            if (i2 < length2) {
                                if (sp2.a.contains(Character.valueOf(str2.charAt(i2)))) {
                                    sb = new StringBuilder("\"");
                                    length = str2.length();
                                    while (i < length) {
                                        cCharAt = str2.charAt(i);
                                        if (cCharAt == '\t') {
                                            sb.append("\\t");
                                        } else if (cCharAt == '\n') {
                                            sb.append("\\n");
                                        } else if (cCharAt == '\r') {
                                            sb.append("\\r");
                                        } else if (cCharAt == '\"') {
                                            sb.append("\\\"");
                                        } else if (cCharAt != '\\') {
                                            sb.append(cCharAt);
                                        } else {
                                            sb.append("\\\\");
                                        }
                                    }
                                    sb.append("\"");
                                    sb2.append(sb.toString());
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    sb2.append(str2);
                } else {
                    sb = new StringBuilder("\"");
                    length = str2.length();
                    while (i < length) {
                        cCharAt = str2.charAt(i);
                        if (cCharAt == '\t') {
                            sb.append("\\t");
                        } else if (cCharAt == '\n') {
                            sb.append("\\n");
                        } else if (cCharAt == '\r') {
                            sb.append("\\r");
                        } else if (cCharAt == '\"') {
                            sb.append("\\\"");
                        } else if (cCharAt != '\\') {
                            sb.append(cCharAt);
                        } else {
                            sb.append("\\\\");
                        }
                    }
                    sb.append("\"");
                    sb2.append(sb.toString());
                }
                if (i3 == size) {
                    break;
                }
                i3++;
            }
        }
        return sb2.toString();
    }

    public nx0(String str, List list) {
        list.getClass();
        this.a = str;
        this.b = list;
    }

    public nx0(String str, String str2, String str3, ArrayList arrayList) {
        this(str3, arrayList);
        this.c = str;
        this.d = str2;
    }
}
