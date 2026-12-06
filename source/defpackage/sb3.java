package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sb3 extends mj7 {
    public int m;
    public Object n;
    public final /* synthetic */ byte o;
    public final Iterator p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sb3(ec6 ec6Var) {
        this();
        this.o = (byte) 1;
        this.q = ec6Var;
        this.p = ec6Var.i.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        int i = this.m;
        if (i == 4) {
            lo0.i();
            return false;
        }
        int iC = oj5.C(i);
        if (iC == 0) {
            return true;
        }
        if (iC != 2) {
            this.m = 4;
            byte b = this.o;
            Object obj = null;
            Object obj2 = this.q;
            Iterator it = this.p;
            switch (b) {
                case 0:
                    while (true) {
                        if (!it.hasNext()) {
                            this.m = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((xi5) obj2).apply(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
                default:
                    while (true) {
                        if (!it.hasNext()) {
                            this.m = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((ec6) obj2).m.contains(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
            }
            this.n = obj;
            if (this.m != 3) {
                this.m = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        this.m = 2;
        Object obj = this.n;
        this.n = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sb3(Iterator it, xi5 xi5Var) {
        this();
        this.o = (byte) 0;
        this.p = it;
        this.q = xi5Var;
    }

    public sb3() {
        super((byte) 0);
        this.m = 2;
    }
}
