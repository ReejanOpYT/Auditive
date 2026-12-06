package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a65 implements Iterator, se3 {
    public final bg7[] i;
    public int m;
    public boolean n = true;

    public a65(ag7 ag7Var, bg7[] bg7VarArr) {
        this.i = bg7VarArr;
        bg7VarArr[0].a(ag7Var.d, Integer.bitCount(ag7Var.a) * 2, 0);
        this.m = 0;
        a();
    }

    public final void a() {
        int i = this.m;
        bg7[] bg7VarArr = this.i;
        bg7 bg7Var = bg7VarArr[i];
        if (bg7Var.n < bg7Var.m) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                bg7 bg7Var2 = bg7VarArr[i];
                int i2 = bg7Var2.n;
                Object[] objArr = bg7Var2.i;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    bg7Var2.n = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.m = iB;
                return;
            }
            if (i > 0) {
                bg7 bg7Var3 = bg7VarArr[i - 1];
                int i3 = bg7Var3.n;
                int length2 = bg7Var3.i.length;
                bg7Var3.n = i3 + 1;
            }
            bg7VarArr[i].a(ag7.e.d, 0, 0);
            i--;
        }
        this.n = false;
    }

    public final int b(int i) {
        bg7[] bg7VarArr = this.i;
        bg7 bg7Var = bg7VarArr[i];
        int i2 = bg7Var.n;
        if (i2 < bg7Var.m) {
            return i;
        }
        Object[] objArr = bg7Var.i;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        ag7 ag7Var = (ag7) obj;
        if (i == 6) {
            bg7 bg7Var2 = bg7VarArr[i + 1];
            Object[] objArr2 = ag7Var.d;
            bg7Var2.a(objArr2, objArr2.length, 0);
        } else {
            bg7VarArr[i + 1].a(ag7Var.d, Integer.bitCount(ag7Var.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.n;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.n) {
            hs6.l();
            return null;
        }
        Object next = this.i[this.m].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
