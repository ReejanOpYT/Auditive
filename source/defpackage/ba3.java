package defpackage;

import com.auditive.app.playback.InternalDirectStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ba3 {
    public static int a(int i) {
        if (i == 0) {
            return 2;
        }
        if (i != 1) {
            return (i == 2 || i == 3) ? 4 : 0;
        }
        return 3;
    }

    public static String b(int i) {
        if (i == 0) {
            return "16-bit";
        }
        if (i == 1) {
            return "24-bit";
        }
        if (i != 2) {
            return i != 3 ? "?" : "32-bit float";
        }
        return "32-bit int";
    }

    public static da3 c() {
        Object dx5Var;
        if (InternalDirectStream.m) {
            try {
                dx5Var = InternalDirectStream.nativeProbe(2);
            } catch (Throwable th) {
                dx5Var = new dx5(th);
            }
            if (dx5Var instanceof dx5) {
                dx5Var = null;
            }
            int[] iArr = (int[]) dx5Var;
            if (iArr != null && iArr.length >= 9) {
                return new da3(iArr[0], iArr[1] == 1, iArr[2] == 1, iArr[3], iArr[4], iArr[5], iArr[6], iArr[7], iArr[8]);
            }
        }
        return null;
    }
}
