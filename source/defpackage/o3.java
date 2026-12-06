package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o3 extends l3 {
    public static o3 c;

    @Override // defpackage.l3
    public final int[] e(int i) {
        int length = i().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && i().charAt(i) == '\n' && (i().charAt(i) == '\n' || (i != 0 && i().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !m(i2)) {
            i2++;
        }
        return h(i, i2);
    }

    @Override // defpackage.l3
    public final int[] k(int i) {
        int length = i().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && i().charAt(i - 1) == '\n' && !m(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && (i().charAt(i2) == '\n' || (i2 != 0 && i().charAt(i2 - 1) != '\n'))) {
            i2--;
        }
        return h(i2, i);
    }

    public final boolean m(int i) {
        if (i <= 0 || i().charAt(i - 1) == '\n') {
            return false;
        }
        return i == i().length() || i().charAt(i) == '\n';
    }
}
