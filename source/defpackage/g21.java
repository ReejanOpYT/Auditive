package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g21 {
    public static String A(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static int B(int i, int i2, int i3, int i4) {
        return ((i / i2) * i3) + i4;
    }

    public static /* synthetic */ byte a(int i) {
        switch (i) {
            case 1:
                return (byte) 0;
            case 2:
                return (byte) 1;
            case 3:
                return (byte) 2;
            case 4:
                return (byte) 3;
            case 5:
                return (byte) 4;
            case 6:
                return (byte) 5;
            case 7:
                return (byte) 6;
            case 8:
                return (byte) 7;
            case 9:
                return (byte) 8;
            case 10:
                return (byte) 9;
            case 11:
                return (byte) 10;
            case 12:
                return (byte) 11;
            case 13:
                return (byte) 12;
            case 14:
                return (byte) 13;
            default:
                throw null;
        }
    }

    public static int b(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int c(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return ln0.f(i) + i2 + i3 + i4;
    }

    public static dq0 e(String str) {
        f43.b(str);
        return new dq0();
    }

    public static m71 f(ky2 ky2Var, rx2 rx2Var, ky2 ky2Var2, nw2 nw2Var) {
        ky2Var.c(rx2Var);
        return new m71(ky2Var2, nw2Var);
    }

    public static cj3 g(je4 je4Var, float f, dh2 dh2Var, float f2, boolean z) {
        ej6.c(dh2Var, kn6.q(je4Var, f));
        return new cj3(f2, z);
    }

    public static um5 h(x21 x21Var, int i) {
        return qh1.b(new w21(x21Var, i, (byte) 0));
    }

    public static ClassCastException i(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static Object j(Number number, wn2 wn2Var, fu6 fu6Var) {
        wn2Var.setScaleX(number.floatValue());
        return fu6Var.getValue();
    }

    public static Object k(String str, String str2, LinkedHashMap linkedHashMap) {
        JsonPrimitive jsonPrimitiveC = kd3.c(str);
        jsonPrimitiveC.getClass();
        return linkedHashMap.put(str2, jsonPrimitiveC);
    }

    public static String l(long j, String str) {
        return str + j;
    }

    public static String m(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String n(td3 td3Var, String str, String str2, String str3, String str4) {
        return td3Var.e(str).e(str2).g(str3, str4);
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String q(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder r(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder s(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3, long j) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(j);
        return sb;
    }

    public static StringBuilder u(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void v(int i, int i2, int i3, int i4, int i5) {
        zc1.c(i);
        zc1.c(i2);
        zc1.c(i3);
        zc1.c(i4);
        zc1.c(i5);
    }

    public static void w(ll0 ll0Var, nh7 nh7Var, ky2 ky2Var) {
        ky2Var.a(new jh7(ll0Var, nh7Var));
    }

    public static void x(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static int y(int i, int i2, int i3) {
        return kn0.m(i) + i2 + i3;
    }

    public static int z(int i, int i2, int i3, int i4) {
        return kn0.n(i) + i2 + i3 + i4;
    }
}
