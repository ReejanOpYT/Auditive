package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xz3 extends zz3 implements Iterator, se3 {
    public final /* synthetic */ byte p;

    public xz3(a04 a04Var, byte b) {
        this.p = b;
        this.o = a04Var;
        this.m = -1;
        this.n = a04Var.s;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.p) {
            case 0:
                b();
                int i = this.i;
                a04 a04Var = (a04) this.o;
                if (i >= a04Var.q) {
                    hs6.l();
                    return null;
                }
                this.i = i + 1;
                this.m = i;
                yz3 yz3Var = new yz3(a04Var, i);
                c();
                return yz3Var;
            case 1:
                b();
                int i2 = this.i;
                a04 a04Var2 = (a04) this.o;
                if (i2 >= a04Var2.q) {
                    hs6.l();
                    return null;
                }
                this.i = i2 + 1;
                this.m = i2;
                Object obj = a04Var2.i[i2];
                c();
                return obj;
            default:
                b();
                int i3 = this.i;
                a04 a04Var3 = (a04) this.o;
                if (i3 >= a04Var3.q) {
                    hs6.l();
                    return null;
                }
                this.i = i3 + 1;
                this.m = i3;
                Object[] objArr = a04Var3.m;
                objArr.getClass();
                Object obj2 = objArr[this.m];
                c();
                return obj2;
        }
    }
}
