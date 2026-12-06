package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zz3 {
    public int i;
    public int m;
    public int n;
    public Object o;

    public zz3() {
        if (a17.i == null) {
            a17.i = new a17();
        }
    }

    public int a(int i) {
        if (i < this.n) {
            return ((ByteBuffer) this.o).getShort(this.m + i);
        }
        return 0;
    }

    public void b() {
        if (((a04) this.o).s == this.n) {
            return;
        }
        ed0.i();
    }

    public void c() {
        while (true) {
            int i = this.i;
            a04 a04Var = (a04) this.o;
            if (i >= a04Var.q || a04Var.n[i] >= 0) {
                return;
            } else {
                this.i = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.i < ((a04) this.o).q;
    }

    public void remove() {
        a04 a04Var = (a04) this.o;
        b();
        if (this.m == -1) {
            ed0.l("Call next() before removing element from the iterator.");
            return;
        }
        a04Var.c();
        a04Var.k(this.m);
        this.m = -1;
        this.n = a04Var.s;
    }
}
