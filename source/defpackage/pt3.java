package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pt3 implements zm7 {
    public static pt3 m;
    public final byte i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pt3(int i) {
        this.i = i;
    }

    public static synchronized pt3 e() {
        pt3 pt3Var;
        pt3Var = m;
        if (pt3Var == null) {
            pt3Var = new pt3(3);
            m = pt3Var;
        }
        return pt3Var;
    }

    public static String g(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public void b(String str, String str2, Throwable... thArr) {
        if (this.i <= 3) {
            if (thArr.length >= 1) {
                Log.d(str, str2, thArr[0]);
            } else {
                Log.d(str, str2);
            }
        }
    }

    public void d(String str, String str2, Throwable... thArr) {
        if (this.i <= 6) {
            if (thArr.length >= 1) {
                Log.e(str, str2, thArr[0]);
            } else {
                Log.e(str, str2);
            }
        }
    }

    public void f(String str, String str2, Throwable... thArr) {
        if (this.i <= 4) {
            if (thArr.length >= 1) {
                Log.i(str, str2, thArr[0]);
            } else {
                Log.i(str, str2);
            }
        }
    }

    public void h(String str, String str2, Throwable... thArr) {
        if (this.i <= 5) {
            if (thArr.length >= 1) {
                Log.w(str, str2, thArr[0]);
            } else {
                Log.w(str, str2);
            }
        }
    }

    @Override // defpackage.xm7
    public ol i(long j, ol olVar, ol olVar2, ol olVar3) {
        return olVar3;
    }

    @Override // defpackage.zm7
    public int r() {
        return this.i;
    }

    @Override // defpackage.zm7
    public int y() {
        return 0;
    }

    @Override // defpackage.xm7
    public ol z(long j, ol olVar, ol olVar2, ol olVar3) {
        return j < ((long) this.i) * 1000000 ? olVar : olVar2;
    }
}
