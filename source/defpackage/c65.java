package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class c65 extends a65 {
    public final b65 o;
    public Object p;
    public boolean q;
    public int r;

    public c65(b65 b65Var, bg7[] bg7VarArr) {
        super(b65Var.n, bg7VarArr);
        this.o = b65Var;
        this.r = b65Var.p;
    }

    public final void c(int i, ag7 ag7Var, Object obj, int i2) {
        int i3 = i2 * 5;
        bg7[] bg7VarArr = this.i;
        if (i3 <= 30) {
            int iG = 1 << pk6.g(i, i3);
            if (ag7Var.h(iG)) {
                bg7VarArr[i2].a(ag7Var.d, Integer.bitCount(ag7Var.a) * 2, ag7Var.f(iG));
                this.m = i2;
                return;
            } else {
                int iT = ag7Var.t(iG);
                ag7 ag7VarS = ag7Var.s(iT);
                bg7VarArr[i2].a(ag7Var.d, Integer.bitCount(ag7Var.a) * 2, iT);
                c(i, ag7VarS, obj, i2 + 1);
                return;
            }
        }
        bg7 bg7Var = bg7VarArr[i2];
        Object[] objArr = ag7Var.d;
        bg7Var.a(objArr, objArr.length, 0);
        while (true) {
            bg7 bg7Var2 = bg7VarArr[i2];
            if (ua3.m(bg7Var2.i[bg7Var2.n], obj)) {
                this.m = i2;
                return;
            } else {
                bg7VarArr[i2].n += 2;
            }
        }
    }

    @Override // defpackage.a65, java.util.Iterator
    public final Object next() {
        if (this.o.p != this.r) {
            ed0.i();
            return null;
        }
        if (!this.n) {
            hs6.l();
            return null;
        }
        bg7 bg7Var = this.i[this.m];
        this.p = bg7Var.i[bg7Var.n];
        this.q = true;
        return super.next();
    }

    @Override // defpackage.a65, java.util.Iterator
    public final void remove() {
        if (!this.q) {
            lo0.i();
            return;
        }
        boolean z = this.n;
        b65 b65Var = this.o;
        if (!z) {
            kh7.e(b65Var).remove(this.p);
        } else {
            if (!z) {
                hs6.l();
                return;
            }
            bg7 bg7Var = this.i[this.m];
            Object obj = bg7Var.i[bg7Var.n];
            kh7.e(b65Var).remove(this.p);
            c(obj != null ? obj.hashCode() : 0, b65Var.n, obj, 0);
        }
        this.p = null;
        this.q = false;
        this.r = b65Var.p;
    }
}
