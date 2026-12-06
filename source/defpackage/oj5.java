package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class oj5 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32};

    public static void A(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void B(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static /* synthetic */ int C(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] D(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static dq0 b(Object obj) {
        mt.R(obj);
        return new dq0();
    }

    public static dq0 c(String str) {
        c43.c(str);
        return new dq0();
    }

    public static o11 d(float f, float f2) {
        o11 o11Var = new o11((byte) 6);
        o11Var.u(f, f2);
        return o11Var;
    }

    public static rl4 e(dh2 dh2Var) {
        rl4 rl4Var = new rl4();
        dh2Var.l0(rl4Var);
        return rl4Var;
    }

    public static Object f(ArrayList arrayList, int i) {
        return arrayList.get(arrayList.size() - i);
    }

    public static String g(int i, String str) {
        return i + str;
    }

    public static String h(dh2 dh2Var, int i, int i2, dh2 dh2Var2, boolean z) {
        dh2Var.b0(i);
        String strQ = ej6.q(i2, dh2Var2);
        dh2Var.p(z);
        return strQ;
    }

    public static String i(je4 je4Var, float f, dh2 dh2Var, int i, dh2 dh2Var2) {
        ej6.c(dh2Var, kn6.q(je4Var, f));
        return ej6.q(i, dh2Var2);
    }

    public static String j(Object obj, String str) {
        return str + obj;
    }

    public static String k(String str, int i, String str2, int i2) {
        return str + i + str2 + i2;
    }

    public static String l(String str, String str2) {
        return str + str2;
    }

    public static String m(String str, boolean z, StringBuilder sb) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static String n(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String q(Locale locale, String str, Locale locale2) {
        locale.getClass();
        String lowerCase = str.toLowerCase(locale2);
        lowerCase.getClass();
        return lowerCase;
    }

    public static StringBuilder r(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder s(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void t(int i, dh2 dh2Var, int i2, ds0 ds0Var) {
        dh2Var.l0(Integer.valueOf(i));
        dh2Var.b(Integer.valueOf(i2), ds0Var);
    }

    public static void u(int i, dh2 dh2Var, ds0 ds0Var, dh2 dh2Var2) {
        ek6.u(dh2Var, ds0Var, Integer.valueOf(i));
        ek6.s(dh2Var2);
    }

    public static void v(int i, HashMap map, String str, int i2, String str2) {
        map.put(Integer.valueOf(i), str);
        map.put(Integer.valueOf(i2), str2);
    }

    public static void w(long j, String str, StringBuilder sb) {
        sb.append((Object) vn0.i(j));
        sb.append(str);
    }

    public static void x(dm0 dm0Var, long j) {
        dm0Var.K().p();
        dm0Var.t0(j);
    }

    public static void y(dh2 dh2Var, boolean z, je4 je4Var, float f, dh2 dh2Var2) {
        dh2Var.p(z);
        ej6.c(dh2Var2, kn6.h(je4Var, f));
    }

    public static /* synthetic */ void z(Object obj) {
        if (obj == null) {
            return;
        }
        cr4.a();
    }
}
