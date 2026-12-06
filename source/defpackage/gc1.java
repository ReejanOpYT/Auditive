package defpackage;

import java.util.Iterator;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gc1 implements Iterator, se3 {
    public int i = -1;
    public int m;
    public int n;
    public f83 o;
    public int p;
    public final /* synthetic */ hc1 q;

    public gc1(hc1 hc1Var) {
        this.q = hc1Var;
        int iM = zc1.m(0, 0, ((CharSequence) hc1Var.c).length());
        this.m = iM;
        this.n = iM;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0024 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    public final void a() {
        Pair pair;
        hc1 hc1Var = this.q;
        CharSequence charSequence = (CharSequence) hc1Var.c;
        int i = this.n;
        if (i < 0) {
            this.i = 0;
            this.o = null;
            return;
        }
        int i2 = hc1Var.b;
        if (i2 > 0) {
            int i3 = this.p + 1;
            this.p = i3;
            if (i3 >= i2) {
                this.o = new f83(this.m, wv6.Y(charSequence), 1);
                this.n = -1;
            } else if (i > charSequence.length() && (pair = (Pair) ((gg2) hc1Var.d).invoke(charSequence, Integer.valueOf(this.n))) != null) {
                int iIntValue = ((Number) pair.i).intValue();
                int iIntValue2 = ((Number) pair.m).intValue();
                this.o = zc1.S(this.m, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.m = i4;
                this.n = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.o = new f83(this.m, wv6.Y(charSequence), 1);
                this.n = -1;
            }
        } else if (i > charSequence.length()) {
            this.o = new f83(this.m, wv6.Y(charSequence), 1);
            this.n = -1;
        } else {
            int iIntValue3 = ((Number) pair.i).intValue();
            int iIntValue4 = ((Number) pair.m).intValue();
            this.o = zc1.S(this.m, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.m = i5;
            this.n = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.i = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.i == -1) {
            a();
        }
        return this.i == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.i == -1) {
            a();
        }
        if (this.i == 0) {
            hs6.l();
            return null;
        }
        f83 f83Var = this.o;
        f83Var.getClass();
        this.o = null;
        this.i = -1;
        return f83Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
