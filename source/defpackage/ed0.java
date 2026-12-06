package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ed0 implements m90, ne0, sh1 {
    public static final ed0 m = new ed0(0);
    public final /* synthetic */ byte i;

    public /* synthetic */ ed0(byte b) {
        this.i = b;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher a(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* synthetic */ void b() {
        throw new dq0();
    }

    public static /* synthetic */ void d(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void i() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void j(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void k(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void l(String str) {
        throw new IllegalStateException(str);
    }

    @Override // defpackage.m90
    public n90 c(Bundle bundle) {
        l6[] l6VarArr;
        switch (this.i) {
            case 8:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(m6.s);
                if (parcelableArrayList == null) {
                    l6VarArr = new l6[0];
                } else {
                    l6[] l6VarArr2 = new l6[parcelableArrayList.size()];
                    for (int i = 0; i < parcelableArrayList.size(); i++) {
                        l6VarArr2[i] = (l6) l6.B.c((Bundle) parcelableArrayList.get(i));
                    }
                    l6VarArr = l6VarArr2;
                }
                return new m6(l6VarArr, bundle.getLong(m6.t, 0L), bundle.getLong(m6.u, -9223372036854775807L), bundle.getInt(m6.v, 0));
            case 9:
                long j = bundle.getLong(l6.t);
                int i2 = bundle.getInt(l6.u);
                int i3 = bundle.getInt(l6.A);
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(l6.v);
                int[] intArray = bundle.getIntArray(l6.w);
                long[] longArray = bundle.getLongArray(l6.x);
                long j2 = bundle.getLong(l6.y);
                boolean z = bundle.getBoolean(l6.z);
                int[] iArr = intArray;
                if (iArr == null) {
                    iArr = new int[0];
                }
                Uri[] uriArr = parcelableArrayList2 == null ? new Uri[0] : (Uri[]) parcelableArrayList2.toArray(new Uri[0]);
                if (longArray == null) {
                    longArray = new long[0];
                }
                return new l6(j, i2, i3, iArr, uriArr, longArray, j2, z);
            default:
                return new ao0(bundle.getInt(ao0.t, -1), bundle.getInt(ao0.u, -1), bundle.getInt(ao0.v, -1), bundle.getInt(ao0.x, -1), bundle.getInt(ao0.y, -1), bundle.getByteArray(ao0.w));
        }
    }

    @Override // defpackage.ne0
    public void cancel() {
    }

    @Override // defpackage.sh1
    public double e(double d) {
        double d2;
        double dPow = d < 0.0d ? -d : d;
        if (dPow >= 0.0031308049535603718d) {
            dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
            d2 = 0.9478672985781991d;
        } else {
            d2 = 0.07739938080495357d;
        }
        return Math.copySign(dPow / d2, d);
    }
}
