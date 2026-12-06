package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class va1 {
    public static final oz4 j = new pp0(new ph((byte) 4));
    public static final oz4 k = new pp0(new ph((byte) 5));
    public vy1 a;
    public n61 b;
    public final Object c;
    public final Context d;
    public final g98 e;
    public final boolean f;
    public na1 g;
    public final qa1 h;
    public tw i;

    public va1(Context context) {
        g98 g98Var = new g98((byte) 4);
        int i = na1.d0;
        na1 na1Var = new na1(new ma1(context));
        this.c = new Object();
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = g98Var;
        this.g = na1Var;
        this.i = tw.r;
        boolean z = context != null && nl7.H(context);
        this.f = z;
        if (!z && context != null && nl7.a >= 32) {
            this.h = qa1.f(context);
        }
        if (this.g.W && context == null) {
            dr7.F("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(qd7 qd7Var, ge7 ge7Var, HashMap map) {
        for (int i = 0; i < qd7Var.i; i++) {
        }
    }

    public static int b(pc2 pc2Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(pc2Var.n)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(pc2Var.n);
        if (strF2 == null || strF == null) {
            return (z && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        int i = nl7.a;
        return strF2.split("-", 2)[0].equals(strF.split("-", 2)[0]) ? 2 : 0;
    }

    public static boolean d(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean g(na1 na1Var, int i, pc2 pc2Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        ee7 ee7Var = na1Var.D;
        if (ee7Var.n && (i & 2048) == 0) {
            return false;
        }
        if (ee7Var.m) {
            boolean z = (pc2Var.M == 0 && pc2Var.N == 0) ? false : true;
            boolean z2 = (i & 1024) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static Pair h(int i, p04 p04Var, int[][][] iArr, sa1 sa1Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccessP;
        p04 p04Var2 = p04Var;
        ArrayList arrayList = new ArrayList();
        int i3 = p04Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == p04Var2.b[i4]) {
                qd7 qd7Var = p04Var2.c[i4];
                for (int i5 = 0; i5 < qd7Var.i; i5++) {
                    pd7 pd7VarA = qd7Var.a(i5);
                    rt5 rt5VarA = sa1Var.a(i4, pd7VarA, iArr[i4][i5]);
                    int i6 = pd7VarA.i;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        ta1 ta1Var = (ta1) rt5VarA.get(i7);
                        int iA = ta1Var.a();
                        if (zArr[i7] || iA == 0) {
                            i2 = i3;
                        } else {
                            if (iA == 1) {
                                randomAccessP = m23.p(ta1Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(ta1Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    ta1 ta1Var2 = (ta1) rt5VarA.get(i8);
                                    int i9 = i3;
                                    if (ta1Var2.a() == 2 && ta1Var.b(ta1Var2)) {
                                        arrayList2.add(ta1Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccessP = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccessP);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            p04Var2 = p04Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((ta1) list.get(i10)).n;
        }
        ta1 ta1Var3 = (ta1) list.get(0);
        return Pair.create(new wy1(0, ta1Var3.m, iArr2), Integer.valueOf(ta1Var3.i));
    }

    public final na1 c() {
        na1 na1Var;
        synchronized (this.c) {
            na1Var = this.g;
        }
        return na1Var;
    }

    public final void e() {
        boolean z;
        vy1 vy1Var;
        qa1 qa1Var;
        synchronized (this.c) {
            try {
                z = this.g.W && !this.f && nl7.a >= 32 && (qa1Var = this.h) != null && qa1Var.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (vy1Var = this.a) == null) {
            return;
        }
        vy1Var.s.d(10);
    }

    public final void i(tw twVar) {
        boolean zEquals;
        synchronized (this.c) {
            zEquals = this.i.equals(twVar);
            this.i = twVar;
        }
        if (zEquals) {
            return;
        }
        e();
    }

    public final void j(na1 na1Var) {
        boolean zEquals;
        synchronized (this.c) {
            zEquals = this.g.equals(na1Var);
            this.g = na1Var;
        }
        if (zEquals) {
            return;
        }
        if (na1Var.W && this.d == null) {
            dr7.F("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        vy1 vy1Var = this.a;
        if (vy1Var != null) {
            vy1Var.s.d(10);
        }
    }
}
