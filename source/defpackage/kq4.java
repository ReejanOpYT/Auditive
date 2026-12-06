package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kq4 extends qq4 {
    public final /* synthetic */ byte k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kq4(byte b, boolean z) {
        super(z);
        this.k = b;
    }

    public static int[] f(String str) {
        return new int[]{((Number) qq4.a.c(str)).intValue()};
    }

    public static long[] g(String str) {
        return new long[]{((Number) qq4.c.c(str)).longValue()};
    }

    public static boolean[] h(String str) {
        return new boolean[]{((Boolean) qq4.g.c(str)).booleanValue()};
    }

    @Override // defpackage.qq4
    public final Object a(String str, Bundle bundle) {
        switch (this.k) {
            case 0:
                bundle.getClass();
                str.getClass();
                return (boolean[]) bundle.get(str);
            case 1:
                bundle.getClass();
                str.getClass();
                return (Boolean) bundle.get(str);
            case 2:
                bundle.getClass();
                str.getClass();
                return (float[]) bundle.get(str);
            case 3:
                bundle.getClass();
                str.getClass();
                Object obj = bundle.get(str);
                obj.getClass();
                return (Float) obj;
            case 4:
                bundle.getClass();
                str.getClass();
                return (int[]) bundle.get(str);
            case 5:
                bundle.getClass();
                str.getClass();
                Object obj2 = bundle.get(str);
                obj2.getClass();
                return (Integer) obj2;
            case 6:
                bundle.getClass();
                str.getClass();
                return (long[]) bundle.get(str);
            case 7:
                bundle.getClass();
                str.getClass();
                Object obj3 = bundle.get(str);
                obj3.getClass();
                return (Long) obj3;
            case 8:
                bundle.getClass();
                str.getClass();
                return (String[]) bundle.get(str);
            default:
                bundle.getClass();
                str.getClass();
                return (String) bundle.get(str);
        }
    }

    @Override // defpackage.qq4
    public final String b() {
        switch (this.k) {
            case 0:
                return "boolean[]";
            case 1:
                return "boolean";
            case 2:
                return "float[]";
            case 3:
                return "float";
            case 4:
                return "integer[]";
            case 5:
                return "integer";
            case 6:
                return "long[]";
            case 7:
                return "long";
            case 8:
                return "string[]";
            default:
                return "string";
        }
    }

    @Override // defpackage.qq4
    public final Object c(String str) {
        int i;
        long j;
        boolean z = true;
        switch (this.k) {
            case 0:
                return h(str);
            case 1:
                if (!str.equals("true")) {
                    if (!str.equals("false")) {
                        ed0.j("A boolean NavType only accepts \"true\" or \"false\" values.");
                        return null;
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return new float[]{Float.parseFloat(str)};
            case 3:
                return Float.valueOf(Float.parseFloat(str));
            case 4:
                return f(str);
            case 5:
                if (dw6.K(str, "0x", false)) {
                    String strSubstring = str.substring(2);
                    kh7.k(16);
                    i = Integer.parseInt(strSubstring, 16);
                } else {
                    i = Integer.parseInt(str);
                }
                return Integer.valueOf(i);
            case 6:
                return g(str);
            case 7:
                String strSubstring2 = dw6.B(str, "L", false) ? str.substring(0, str.length() - 1) : str;
                if (dw6.K(str, "0x", false)) {
                    String strSubstring3 = strSubstring2.substring(2);
                    kh7.k(16);
                    j = Long.parseLong(strSubstring3, 16);
                } else {
                    j = Long.parseLong(strSubstring2);
                }
                return Long.valueOf(j);
            case 8:
                return new String[]{str};
            default:
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // defpackage.qq4
    public Object d(String str, Object obj) {
        switch (this.k) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return h(str);
                }
                boolean[] zArrH = h(str);
                int length = zArr.length;
                boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(zArrH, 0, zArrCopyOf, length, 1);
                return zArrCopyOf;
            case 1:
            case 3:
            case 5:
            case 7:
            default:
                return super.d(str, obj);
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return new float[]{Float.parseFloat(str)};
                }
                float[] fArr2 = {Float.parseFloat(str)};
                int length2 = fArr.length;
                float[] fArrCopyOf = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(fArr2, 0, fArrCopyOf, length2, 1);
                return fArrCopyOf;
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return f(str);
                }
                int[] iArrF = f(str);
                int length3 = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(iArrF, 0, iArrCopyOf, length3, 1);
                return iArrCopyOf;
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return g(str);
                }
                long[] jArrG = g(str);
                int length4 = jArr.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(jArrG, 0, jArrCopyOf, length4, 1);
                return jArrCopyOf;
            case 8:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{str};
                }
                String[] strArr2 = {str};
                int length5 = strArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(strArr, length5 + 1);
                System.arraycopy(strArr2, 0, objArrCopyOf, length5, 1);
                return (String[]) objArrCopyOf;
        }
    }

    @Override // defpackage.qq4
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.k) {
            case 0:
                str.getClass();
                bundle.putBooleanArray(str, (boolean[]) obj);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                str.getClass();
                bundle.putBoolean(str, zBooleanValue);
                break;
            case 2:
                str.getClass();
                bundle.putFloatArray(str, (float[]) obj);
                break;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                str.getClass();
                bundle.putFloat(str, fFloatValue);
                break;
            case 4:
                str.getClass();
                bundle.putIntArray(str, (int[]) obj);
                break;
            case 5:
                int iIntValue = ((Number) obj).intValue();
                str.getClass();
                bundle.putInt(str, iIntValue);
                break;
            case 6:
                str.getClass();
                bundle.putLongArray(str, (long[]) obj);
                break;
            case 7:
                long jLongValue = ((Number) obj).longValue();
                str.getClass();
                bundle.putLong(str, jLongValue);
                break;
            case 8:
                str.getClass();
                bundle.putStringArray(str, (String[]) obj);
                break;
            default:
                str.getClass();
                bundle.putString(str, (String) obj);
                break;
        }
    }
}
