package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w87 {
    public static final /* synthetic */ long b = ur.a.objectFieldOffset(w87.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public fw1[] a;

    public final void a(fw1 fw1Var) {
        fw1Var.c((gw1) this);
        fw1[] fw1VarArr = this.a;
        if (fw1VarArr == null) {
            fw1VarArr = new fw1[4];
            this.a = fw1VarArr;
        } else if (b() >= fw1VarArr.length) {
            fw1VarArr = (fw1[]) Arrays.copyOf(fw1VarArr, b() * 2);
            this.a = fw1VarArr;
        }
        int iB = b();
        ur.a.putIntVolatile(this, b, iB + 1);
        fw1VarArr[iB] = fw1Var;
        fw1Var.m = iB;
        d(iB);
    }

    public final int b() {
        return ur.a.getIntVolatile(this, b);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[LOOP:0: B:9:0x003c->B:21:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[EDGE_INSN: B:24:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007c A[EDGE_INSN: B:25:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final fw1 c(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        ur.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            e(i, b());
            int i5 = (i - 1) / 2;
            if (i > 0) {
                fw1 fw1Var = objArr2[i];
                fw1Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (fw1Var.compareTo(obj2) < 0) {
                    e(i, i5);
                    d(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= b()) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < b()) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        e(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= b()) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < b()) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    e(i, i4);
                    i = i4;
                }
            }
        }
        fw1 fw1Var2 = objArr2[b()];
        fw1Var2.getClass();
        fw1Var2.c(null);
        fw1Var2.m = -1;
        objArr2[b()] = null;
        return fw1Var2;
    }

    public final void d(int i) {
        while (i > 0) {
            fw1[] fw1VarArr = this.a;
            fw1VarArr.getClass();
            int i2 = (i - 1) / 2;
            fw1 fw1Var = fw1VarArr[i2];
            fw1Var.getClass();
            fw1 fw1Var2 = fw1VarArr[i];
            fw1Var2.getClass();
            if (fw1Var.compareTo(fw1Var2) <= 0) {
                return;
            }
            e(i, i2);
            i = i2;
        }
    }

    public final void e(int i, int i2) {
        fw1[] fw1VarArr = this.a;
        fw1VarArr.getClass();
        fw1 fw1Var = fw1VarArr[i2];
        fw1Var.getClass();
        fw1 fw1Var2 = fw1VarArr[i];
        fw1Var2.getClass();
        fw1VarArr[i] = fw1Var;
        fw1VarArr[i2] = fw1Var2;
        fw1Var.m = i;
        fw1Var2.m = i2;
    }
}
