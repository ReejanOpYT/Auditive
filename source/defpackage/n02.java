package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n02 {
    public final /* synthetic */ byte a;
    public int b;
    public int c;

    public n02() {
        this.a = (byte) 3;
        this.b = 0;
        this.c = 0;
    }

    public int a() {
        int i = this.c;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public void b(ss5 ss5Var) {
        View view = ss5Var.a;
        this.b = view.getLeft();
        this.c = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public String toString() {
        switch (this.a) {
            case 3:
                StringBuilder sb = new StringBuilder("MutableRange(start=");
                sb.append(this.b);
                sb.append(", end=");
                return oj5.n(sb, this.c, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ n02(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ n02(byte b) {
        this.a = b;
    }
}
