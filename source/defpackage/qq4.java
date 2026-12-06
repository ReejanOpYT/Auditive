package defpackage;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qq4 {
    public static final kq4 a;
    public static final kq4 b;
    public static final kq4 c;
    public static final kq4 d;
    public static final kq4 e;
    public static final kq4 f;
    public static final kq4 g;
    public static final kq4 h;
    public static final kq4 i;
    public static final kq4 j;

    static {
        boolean z = false;
        a = new kq4((byte) 5, z);
        boolean z2 = true;
        b = new kq4((byte) 4, z2);
        c = new kq4((byte) 7, z);
        d = new kq4((byte) 6, z2);
        e = new kq4((byte) 3, z);
        f = new kq4((byte) 2, z2);
        g = new kq4((byte) 1, z);
        h = new kq4((byte) 0, z2);
        i = new kq4((byte) 9, z2);
        j = new kq4((byte) 8, z2);
    }

    public qq4(boolean z) {
    }

    public Object a(String str, Bundle bundle) {
        bundle.getClass();
        str.getClass();
        return (Parcelable[]) bundle.get(str);
    }

    public abstract String b();

    public Object c(String str) {
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    public Object d(String str, Object obj) {
        return c(str);
    }

    public abstract void e(Bundle bundle, String str, Object obj);

    public final String toString() {
        return b();
    }
}
