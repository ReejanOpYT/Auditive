package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.al0;
import defpackage.bj3;
import defpackage.ed0;
import defpackage.es5;
import defpackage.fs5;
import defpackage.gs5;
import defpackage.ho6;
import defpackage.ls5;
import defpackage.lt6;
import defpackage.mt6;
import defpackage.nc1;
import defpackage.nt6;
import defpackage.oj5;
import defpackage.ot6;
import defpackage.pb4;
import defpackage.ps5;
import defpackage.rz4;
import defpackage.t3;
import defpackage.u3;
import defpackage.vo7;
import defpackage.xd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends fs5 {
    public final pb4 A;
    public final byte B;
    public boolean C;
    public boolean D;
    public ot6 E;
    public final Rect F;
    public final lt6 G;
    public final boolean H;
    public int[] I;
    public final xd J;
    public final int o;
    public final ho6[] p;
    public final rz4 q;
    public final rz4 r;
    public final int s;
    public int t;
    public final bj3 u;
    public boolean v;
    public final BitSet x;
    public boolean w = false;
    public int y = -1;
    public int z = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.o = -1;
        this.v = false;
        pb4 pb4Var = new pb4((byte) 22, false);
        this.A = pb4Var;
        this.B = (byte) 2;
        this.F = new Rect();
        this.G = new lt6(this);
        this.H = true;
        this.J = new xd((Object) this, (byte) 17);
        es5 es5VarH = fs5.H(context, attributeSet, i, i2);
        int i3 = es5VarH.a;
        if (i3 != 0 && i3 != 1) {
            ed0.j("invalid orientation.");
            throw null;
        }
        b(null);
        if (i3 != this.s) {
            this.s = i3;
            rz4 rz4Var = this.q;
            this.q = this.r;
            this.r = rz4Var;
            k0();
        }
        int i4 = es5VarH.b;
        b(null);
        if (i4 != this.o) {
            int[] iArr = (int[]) pb4Var.m;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            pb4Var.n = null;
            k0();
            this.o = i4;
            this.x = new BitSet(this.o);
            this.p = new ho6[this.o];
            for (int i5 = 0; i5 < this.o; i5++) {
                this.p[i5] = new ho6(this, i5);
            }
            k0();
        }
        boolean z = es5VarH.c;
        b(null);
        ot6 ot6Var = this.E;
        if (ot6Var != null && ot6Var.s != z) {
            ot6Var.s = z;
        }
        this.v = z;
        k0();
        bj3 bj3Var = new bj3();
        bj3Var.a = true;
        bj3Var.f = 0;
        bj3Var.g = 0;
        this.u = bj3Var;
        this.q = rz4.b(this, this.s);
        this.r = rz4.b(this, 1 - this.s);
    }

    public static int W0(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final View A0(boolean z) {
        rz4 rz4Var = this.q;
        int iM = rz4Var.m();
        int i = rz4Var.i();
        int iU = u();
        View view = null;
        for (int i2 = 0; i2 < iU; i2++) {
            View viewT = t(i2);
            int iG = rz4Var.g(viewT);
            if (rz4Var.d(viewT) > iM && iG < i) {
                if (iG >= iM || !z) {
                    return viewT;
                }
                if (view == null) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    public final void B0(ls5 ls5Var, ps5 ps5Var, boolean z) {
        int i;
        int iF0 = F0(Integer.MIN_VALUE);
        if (iF0 != Integer.MIN_VALUE && (i = this.q.i() - iF0) > 0) {
            int i2 = i - (-S0(-i, ls5Var, ps5Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.q.q(i2);
        }
    }

    public final void C0(ls5 ls5Var, ps5 ps5Var, boolean z) {
        int iM;
        int iG0 = G0(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
        if (iG0 != Integer.MAX_VALUE && (iM = iG0 - this.q.m()) > 0) {
            int iS0 = iM - S0(iM, ls5Var, ps5Var);
            if (!z || iS0 <= 0) {
                return;
            }
            this.q.q(-iS0);
        }
    }

    public final int D0() {
        if (u() == 0) {
            return 0;
        }
        return fs5.G(t(0));
    }

    public final int E0() {
        int iU = u();
        if (iU == 0) {
            return 0;
        }
        return fs5.G(t(iU - 1));
    }

    public final int F0(int i) {
        int i2 = this.p[0].i(i);
        for (int i3 = 1; i3 < this.o; i3++) {
            int i4 = this.p[i3].i(i);
            if (i4 > i2) {
                i2 = i4;
            }
        }
        return i2;
    }

    public final int G0(int i) {
        int iL = this.p[0].l(i);
        for (int i2 = 1; i2 < this.o; i2++) {
            int iL2 = this.p[i2].l(i);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:24:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d A[LOOP:0: B:23:0x003c->B:27:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[LOOP:1: B:32:0x0063->B:36:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:56:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0051 A[EDGE_INSN: B:62:0x0051->B:29:0x0051 BREAK  A[LOOP:0: B:23:0x003c->B:27:0x004d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0078 A[EDGE_INSN: B:64:0x0078->B:38:0x0078 BREAK  A[LOOP:1: B:32:0x0063->B:36:0x0074], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public final void H0(int i, int i2, int i3) {
        int i4;
        int i5;
        pb4 pb4Var;
        int[] iArr;
        int iE0;
        ArrayList arrayList;
        int size;
        nt6 nt6Var;
        int size2;
        int i6;
        int i7;
        int[] iArr2;
        int iE1 = this.w ? E0() : D0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            pb4Var = this.A;
            iArr = (int[]) pb4Var.m;
            if (iArr != null && i5 < iArr.length) {
                arrayList = (ArrayList) pb4Var.n;
                if (arrayList == null) {
                    i7 = -1;
                } else {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            nt6Var = null;
                            break;
                        }
                        nt6Var = (nt6) ((ArrayList) pb4Var.n).get(size);
                        if (nt6Var.i == i5) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (nt6Var != null) {
                        ((ArrayList) pb4Var.n).remove(nt6Var);
                    }
                    size2 = ((ArrayList) pb4Var.n).size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            i6 = -1;
                            break;
                        } else if (((nt6) ((ArrayList) pb4Var.n).get(i6)).i >= i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        nt6 nt6Var2 = (nt6) ((ArrayList) pb4Var.n).get(i6);
                        ((ArrayList) pb4Var.n).remove(i6);
                        i7 = nt6Var2.i;
                    } else {
                        i7 = -1;
                    }
                }
                iArr2 = (int[]) pb4Var.m;
                if (i7 == -1) {
                    Arrays.fill(iArr2, i5, iArr2.length, -1);
                    int length = ((int[]) pb4Var.m).length;
                } else {
                    Arrays.fill(iArr2, i5, i7 + 1, -1);
                }
            }
            if (i3 != 1) {
                pb4Var.H(i, i2);
            } else if (i3 != 2) {
                pb4Var.I(i, i2);
            } else if (i3 == 8) {
                pb4Var.I(i, 1);
                pb4Var.H(i2, 1);
            }
            if (i4 <= iE1) {
                return;
            }
            if (this.w) {
                iE0 = D0();
            } else {
                iE0 = E0();
            }
            if (i5 <= iE0) {
                k0();
            }
        }
        i4 = i + i2;
        i5 = i;
        pb4Var = this.A;
        iArr = (int[]) pb4Var.m;
        if (iArr != null) {
            arrayList = (ArrayList) pb4Var.n;
            if (arrayList == null) {
                i7 = -1;
            } else {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        nt6Var = null;
                        break;
                    }
                    nt6Var = (nt6) ((ArrayList) pb4Var.n).get(size);
                    if (nt6Var.i == i5) {
                        break;
                        break;
                    }
                    size--;
                }
                if (nt6Var != null) {
                    ((ArrayList) pb4Var.n).remove(nt6Var);
                }
                size2 = ((ArrayList) pb4Var.n).size();
                i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        i6 = -1;
                        break;
                    } else {
                        if (((nt6) ((ArrayList) pb4Var.n).get(i6)).i >= i5) {
                            break;
                            break;
                        }
                        i6++;
                    }
                }
                if (i6 != -1) {
                    nt6 nt6Var3 = (nt6) ((ArrayList) pb4Var.n).get(i6);
                    ((ArrayList) pb4Var.n).remove(i6);
                    i7 = nt6Var3.i;
                } else {
                    i7 = -1;
                }
            }
            iArr2 = (int[]) pb4Var.m;
            if (i7 == -1) {
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                int length2 = ((int[]) pb4Var.m).length;
            } else {
                Arrays.fill(iArr2, i5, i7 + 1, -1);
            }
        }
        if (i3 != 1) {
            pb4Var.H(i, i2);
        } else if (i3 != 2) {
            pb4Var.I(i, i2);
        } else if (i3 == 8) {
            pb4Var.I(i, 1);
            pb4Var.H(i2, 1);
        }
        if (i4 <= iE1) {
            return;
        }
        if (this.w) {
            iE0 = D0();
        } else {
            iE0 = E0();
        }
        if (i5 <= iE0) {
            k0();
        }
    }

    @Override // defpackage.fs5
    public final int I(ls5 ls5Var, ps5 ps5Var) {
        return this.s == 0 ? this.o : super.I(ls5Var, ps5Var);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002a A[SYNTHETIC] */
    public final View I0() {
        boolean z;
        boolean z2;
        int iU = u();
        int i = iU - 1;
        int i2 = this.o;
        BitSet bitSet = new BitSet(i2);
        bitSet.set(0, i2, true);
        byte b = (this.s == 1 && J0()) ? (byte) 1 : (byte) -1;
        if (this.w) {
            iU = -1;
        } else {
            i = 0;
        }
        int i3 = i < iU ? 1 : -1;
        while (i != iU) {
            View viewT = t(i);
            mt6 mt6Var = (mt6) viewT.getLayoutParams();
            boolean z3 = bitSet.get(mt6Var.e.e);
            rz4 rz4Var = this.q;
            if (z3) {
                ho6 ho6Var = mt6Var.e;
                if (this.w) {
                    int i4 = ho6Var.c;
                    if (i4 == Integer.MIN_VALUE) {
                        ho6Var.b();
                        i4 = ho6Var.c;
                    }
                    if (i4 < rz4Var.i()) {
                        ((mt6) ((View) oj5.f((ArrayList) ho6Var.f, 1)).getLayoutParams()).getClass();
                        return viewT;
                    }
                } else {
                    int i5 = ho6Var.b;
                    ArrayList arrayList = (ArrayList) ho6Var.f;
                    if (i5 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        mt6 mt6Var2 = (mt6) view.getLayoutParams();
                        ho6Var.b = ((StaggeredGridLayoutManager) ho6Var.g).q.g(view);
                        mt6Var2.getClass();
                        i5 = ho6Var.b;
                    }
                    if (i5 > rz4Var.m()) {
                        ((mt6) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewT;
                    }
                }
                bitSet.clear(mt6Var.e.e);
            }
            i += i3;
            if (i != iU) {
                View viewT2 = t(i);
                if (this.w) {
                    int iD = rz4Var.d(viewT);
                    int iD2 = rz4Var.d(viewT2);
                    if (iD >= iD2) {
                        if (iD == iD2) {
                            if (mt6Var.e.e - ((mt6) viewT2.getLayoutParams()).e.e < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewT;
                }
                int iG = rz4Var.g(viewT);
                int iG2 = rz4Var.g(viewT2);
                if (iG <= iG2) {
                    if (iG == iG2) {
                        if (mt6Var.e.e - ((mt6) viewT2.getLayoutParams()).e.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewT;
            }
        }
        return null;
    }

    public final boolean J0() {
        return B() == 1;
    }

    @Override // defpackage.fs5
    public final boolean K() {
        return this.B != 0;
    }

    public final void K0(View view, int i, int i2) {
        RecyclerView recyclerView = this.b;
        Rect rect = this.F;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.F(view));
        }
        mt6 mt6Var = (mt6) view.getLayoutParams();
        int iW0 = W0(i, ((ViewGroup.MarginLayoutParams) mt6Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) mt6Var).rightMargin + rect.right);
        int iW1 = W0(i2, ((ViewGroup.MarginLayoutParams) mt6Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) mt6Var).bottomMargin + rect.bottom);
        if (s0(view, iW0, iW1, mt6Var)) {
            view.measure(iW0, iW1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0189  */
    /* JADX WARN: Code duplicated, block: B:108:0x018b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:257:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:268:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x01de A[SYNTHETIC] */
    public final void L0(ls5 ls5Var, ps5 ps5Var, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        ot6 ot6Var;
        int iU;
        int i2;
        int iG;
        int iG2;
        int iU2;
        boolean z4;
        int i3;
        boolean z5;
        ot6 ot6Var2 = this.E;
        lt6 lt6Var = this.G;
        if (!(ot6Var2 == null && this.y == -1) && ps5Var.b() == 0) {
            f0(ls5Var);
            lt6Var.a();
            return;
        }
        boolean z6 = lt6Var.e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = lt6Var.g;
        boolean z7 = (z6 && this.y == -1 && this.E == null) ? false : true;
        ho6[] ho6VarArr = this.p;
        int i4 = this.o;
        pb4 pb4Var = this.A;
        if (z7) {
            lt6Var.a();
            ot6 ot6Var3 = this.E;
            rz4 rz4Var = this.q;
            if (ot6Var3 != null) {
                int i5 = ot6Var3.n;
                if (i5 > 0) {
                    if (i5 == i4) {
                        for (int i6 = 0; i6 < i4; i6++) {
                            ho6VarArr[i6].c();
                            ot6 ot6Var4 = this.E;
                            int i7 = ot6Var4.o[i6];
                            if (i7 != Integer.MIN_VALUE) {
                                i7 += ot6Var4.t ? rz4Var.i() : rz4Var.m();
                            }
                            ho6 ho6Var = ho6VarArr[i6];
                            ho6Var.b = i7;
                            ho6Var.c = i7;
                        }
                    } else {
                        ot6Var3.o = null;
                        ot6Var3.n = 0;
                        ot6Var3.p = 0;
                        ot6Var3.q = null;
                        ot6Var3.r = null;
                        ot6Var3.i = ot6Var3.m;
                    }
                }
                ot6 ot6Var5 = this.E;
                this.D = ot6Var5.u;
                boolean z8 = ot6Var5.s;
                b(null);
                ot6 ot6Var6 = this.E;
                if (ot6Var6 != null && ot6Var6.s != z8) {
                    ot6Var6.s = z8;
                }
                this.v = z8;
                k0();
                R0();
                ot6 ot6Var7 = this.E;
                int i8 = ot6Var7.i;
                if (i8 != -1) {
                    this.y = i8;
                    lt6Var.c = ot6Var7.t;
                } else {
                    lt6Var.c = this.w;
                }
                if (ot6Var7.p > 1) {
                    pb4Var.m = ot6Var7.q;
                    pb4Var.n = ot6Var7.r;
                }
            } else {
                R0();
                lt6Var.c = this.w;
            }
            if (ps5Var.f || (i3 = this.y) == -1) {
                if (this.C) {
                    int iB = ps5Var.b();
                    iU2 = u() - 1;
                    while (true) {
                        if (iU2 < 0) {
                            iG2 = 0;
                            break;
                        }
                        iG2 = fs5.G(t(iU2));
                        if (iG2 < 0 && iG2 < iB) {
                            break;
                        } else {
                            iU2--;
                        }
                    }
                } else {
                    int iB2 = ps5Var.b();
                    iU = u();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iU) {
                            iG2 = 0;
                            break;
                        }
                        iG = fs5.G(t(i2));
                        if (iG < 0 && iG < iB2) {
                            iG2 = iG;
                            break;
                        }
                        i2++;
                    }
                }
                lt6Var.a = iG2;
                lt6Var.b = Integer.MIN_VALUE;
                z4 = true;
            } else if (i3 < 0 || i3 >= ps5Var.b()) {
                this.y = -1;
                this.z = Integer.MIN_VALUE;
                if (this.C) {
                    int iB3 = ps5Var.b();
                    iU2 = u() - 1;
                    while (true) {
                        if (iU2 < 0) {
                            iG2 = 0;
                            break;
                        } else {
                            iG2 = fs5.G(t(iU2));
                            if (iG2 < 0) {
                            }
                            iU2--;
                        }
                    }
                } else {
                    int iB4 = ps5Var.b();
                    iU = u();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iU) {
                            iG2 = 0;
                            break;
                        } else {
                            iG = fs5.G(t(i2));
                            if (iG < 0) {
                            }
                            i2++;
                        }
                    }
                }
                lt6Var.a = iG2;
                lt6Var.b = Integer.MIN_VALUE;
                z4 = true;
            } else {
                ot6 ot6Var8 = this.E;
                if (ot6Var8 == null || ot6Var8.i == -1 || ot6Var8.n < 1) {
                    View viewP = p(this.y);
                    if (viewP != null) {
                        lt6Var.a = this.w ? E0() : D0();
                        if (this.z != Integer.MIN_VALUE) {
                            if (lt6Var.c) {
                                lt6Var.b = (rz4Var.i() - this.z) - rz4Var.d(viewP);
                            } else {
                                lt6Var.b = (rz4Var.m() + this.z) - rz4Var.g(viewP);
                            }
                        } else if (rz4Var.e(viewP) > rz4Var.n()) {
                            lt6Var.b = lt6Var.c ? rz4Var.i() : rz4Var.m();
                        } else {
                            int iG3 = rz4Var.g(viewP) - rz4Var.m();
                            if (iG3 < 0) {
                                lt6Var.b = -iG3;
                            } else {
                                int i9 = rz4Var.i() - rz4Var.d(viewP);
                                if (i9 < 0) {
                                    lt6Var.b = i9;
                                } else {
                                    lt6Var.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i10 = this.y;
                        lt6Var.a = i10;
                        int i11 = this.z;
                        if (i11 == Integer.MIN_VALUE) {
                            if (u() != 0) {
                                if ((i10 < D0()) != this.w) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                            } else if (this.w) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            lt6Var.c = z5;
                            rz4 rz4Var2 = staggeredGridLayoutManager.q;
                            lt6Var.b = z5 ? rz4Var2.i() : rz4Var2.m();
                        } else {
                            boolean z9 = lt6Var.c;
                            rz4 rz4Var3 = staggeredGridLayoutManager.q;
                            if (z9) {
                                lt6Var.b = rz4Var3.i() - i11;
                            } else {
                                lt6Var.b = rz4Var3.m() + i11;
                            }
                        }
                        z4 = true;
                        lt6Var.d = true;
                    }
                } else {
                    lt6Var.b = Integer.MIN_VALUE;
                    lt6Var.a = this.y;
                }
                z4 = true;
            }
            lt6Var.e = z4;
        }
        if (this.E == null && this.y == -1 && !(lt6Var.c == this.C && J0() == this.D)) {
            int[] iArr = (int[]) pb4Var.m;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            pb4Var.n = null;
            i = 1;
            lt6Var.d = true;
        } else {
            i = 1;
        }
        if (u() > 0 && ((ot6Var = this.E) == null || ot6Var.n < i)) {
            if (lt6Var.d) {
                for (int i12 = 0; i12 < i4; i12++) {
                    ho6VarArr[i12].c();
                    int i13 = lt6Var.b;
                    if (i13 != Integer.MIN_VALUE) {
                        ho6 ho6Var2 = ho6VarArr[i12];
                        ho6Var2.b = i13;
                        ho6Var2.c = i13;
                    }
                }
            } else if (z7 || lt6Var.f == null) {
                for (int i14 = 0; i14 < i4; i14++) {
                    ho6 ho6Var3 = ho6VarArr[i14];
                    boolean z10 = this.w;
                    int i15 = lt6Var.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) ho6Var3.g;
                    int i16 = z10 ? ho6Var3.i(Integer.MIN_VALUE) : ho6Var3.l(Integer.MIN_VALUE);
                    ho6Var3.c();
                    if (i16 != Integer.MIN_VALUE && ((!z10 || i16 >= staggeredGridLayoutManager2.q.i()) && (z10 || i16 <= staggeredGridLayoutManager2.q.m()))) {
                        if (i15 != Integer.MIN_VALUE) {
                            i16 += i15;
                        }
                        ho6Var3.c = i16;
                        ho6Var3.b = i16;
                    }
                }
                int length = ho6VarArr.length;
                int[] iArr2 = lt6Var.f;
                if (iArr2 == null || iArr2.length < length) {
                    lt6Var.f = new int[staggeredGridLayoutManager.p.length];
                }
                for (int i17 = 0; i17 < length; i17++) {
                    lt6Var.f[i17] = ho6VarArr[i17].l(Integer.MIN_VALUE);
                }
            } else {
                for (int i18 = 0; i18 < i4; i18++) {
                    ho6 ho6Var4 = ho6VarArr[i18];
                    ho6Var4.c();
                    int i19 = lt6Var.f[i18];
                    ho6Var4.b = i19;
                    ho6Var4.c = i19;
                }
            }
        }
        o(ls5Var);
        bj3 bj3Var = this.u;
        bj3Var.a = false;
        rz4 rz4Var4 = this.r;
        int iN = rz4Var4.n();
        this.t = iN / i4;
        View.MeasureSpec.makeMeasureSpec(iN, rz4Var4.k());
        U0(lt6Var.a);
        if (lt6Var.c) {
            T0(-1);
            y0(ls5Var, bj3Var, ps5Var);
            T0(1);
            bj3Var.c = lt6Var.a + bj3Var.d;
            y0(ls5Var, bj3Var, ps5Var);
        } else {
            T0(1);
            y0(ls5Var, bj3Var, ps5Var);
            T0(-1);
            bj3Var.c = lt6Var.a + bj3Var.d;
            y0(ls5Var, bj3Var, ps5Var);
        }
        if (rz4Var4.k() != 1073741824) {
            int iU3 = u();
            float fMax = 0.0f;
            for (int i20 = 0; i20 < iU3; i20++) {
                View viewT = t(i20);
                float fE = rz4Var4.e(viewT);
                if (fE >= fMax) {
                    ((mt6) viewT.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fE);
                }
            }
            int i21 = this.t;
            int iRound = Math.round(fMax * i4);
            if (rz4Var4.k() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, rz4Var4.n());
            }
            this.t = iRound / i4;
            View.MeasureSpec.makeMeasureSpec(iRound, rz4Var4.k());
            if (this.t != i21) {
                for (int i22 = 0; i22 < iU3; i22++) {
                    View viewT2 = t(i22);
                    mt6 mt6Var = (mt6) viewT2.getLayoutParams();
                    mt6Var.getClass();
                    boolean zJ0 = J0();
                    int i23 = this.s;
                    if (zJ0 && i23 == 1) {
                        int i24 = -((i4 - 1) - mt6Var.e.e);
                        viewT2.offsetLeftAndRight((this.t * i24) - (i24 * i21));
                    } else {
                        int i25 = mt6Var.e.e;
                        int i26 = this.t * i25;
                        int i27 = i25 * i21;
                        if (i23 == 1) {
                            viewT2.offsetLeftAndRight(i26 - i27);
                        } else {
                            viewT2.offsetTopAndBottom(i26 - i27);
                        }
                    }
                }
            }
        }
        if (u() <= 0) {
            z2 = true;
        } else if (this.w) {
            z2 = true;
            B0(ls5Var, ps5Var, true);
            C0(ls5Var, ps5Var, false);
        } else {
            z2 = true;
            C0(ls5Var, ps5Var, true);
            B0(ls5Var, ps5Var, false);
        }
        if (!z || ps5Var.f || this.B == 0 || u() <= 0 || I0() == null) {
            z3 = false;
        } else {
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.J);
            }
            if (w0()) {
                z3 = z2;
            } else {
                z3 = false;
            }
        }
        if (ps5Var.f) {
            lt6Var.a();
        }
        this.C = lt6Var.c;
        this.D = J0();
        if (z3) {
            lt6Var.a();
            L0(ls5Var, ps5Var, false);
        }
    }

    public final boolean M0(int i) {
        if (this.s == 0) {
            return (i == -1) != this.w;
        }
        return ((i == -1) == this.w) == J0();
    }

    @Override // defpackage.fs5
    public final void N(int i) {
        super.N(i);
        for (int i2 = 0; i2 < this.o; i2++) {
            ho6 ho6Var = this.p[i2];
            int i3 = ho6Var.b;
            if (i3 != Integer.MIN_VALUE) {
                ho6Var.b = i3 + i;
            }
            int i4 = ho6Var.c;
            if (i4 != Integer.MIN_VALUE) {
                ho6Var.c = i4 + i;
            }
        }
    }

    public final void N0(int i) {
        int iD0;
        int i2;
        if (i > 0) {
            iD0 = E0();
            i2 = 1;
        } else {
            iD0 = D0();
            i2 = -1;
        }
        bj3 bj3Var = this.u;
        bj3Var.a = true;
        U0(iD0);
        T0(i2);
        bj3Var.c = iD0 + bj3Var.d;
        bj3Var.b = Math.abs(i);
    }

    @Override // defpackage.fs5
    public final void O(int i) {
        super.O(i);
        for (int i2 = 0; i2 < this.o; i2++) {
            ho6 ho6Var = this.p[i2];
            int i3 = ho6Var.b;
            if (i3 != Integer.MIN_VALUE) {
                ho6Var.b = i3 + i;
            }
            int i4 = ho6Var.c;
            if (i4 != Integer.MIN_VALUE) {
                ho6Var.c = i4 + i;
            }
        }
    }

    public final void O0(ls5 ls5Var, bj3 bj3Var) {
        if (!bj3Var.a || bj3Var.i) {
            return;
        }
        int i = bj3Var.b;
        int i2 = bj3Var.e;
        if (i == 0) {
            if (i2 == -1) {
                P0(ls5Var, bj3Var.g);
                return;
            } else {
                Q0(ls5Var, bj3Var.f);
                return;
            }
        }
        int i3 = this.o;
        ho6[] ho6VarArr = this.p;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = bj3Var.f;
            int iL = ho6VarArr[0].l(i5);
            while (i4 < i3) {
                int iL2 = ho6VarArr[i4].l(i5);
                if (iL2 > iL) {
                    iL = iL2;
                }
                i4++;
            }
            int i6 = i5 - iL;
            int iMin = bj3Var.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, bj3Var.b);
            }
            P0(ls5Var, iMin);
            return;
        }
        int i7 = bj3Var.g;
        int i8 = ho6VarArr[0].i(i7);
        while (i4 < i3) {
            int i9 = ho6VarArr[i4].i(i7);
            if (i9 < i8) {
                i8 = i9;
            }
            i4++;
        }
        int i10 = i8 - bj3Var.g;
        int iMin2 = bj3Var.f;
        if (i10 >= 0) {
            iMin2 += Math.min(i10, bj3Var.b);
        }
        Q0(ls5Var, iMin2);
    }

    public final void P0(ls5 ls5Var, int i) {
        for (int iU = u() - 1; iU >= 0; iU--) {
            View viewT = t(iU);
            rz4 rz4Var = this.q;
            if (rz4Var.g(viewT) < i || rz4Var.p(viewT) < i) {
                return;
            }
            mt6 mt6Var = (mt6) viewT.getLayoutParams();
            mt6Var.getClass();
            if (((ArrayList) mt6Var.e.f).size() == 1) {
                return;
            }
            ho6 ho6Var = mt6Var.e;
            ArrayList arrayList = (ArrayList) ho6Var.f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            mt6 mt6Var2 = (mt6) view.getLayoutParams();
            mt6Var2.e = null;
            if (mt6Var2.a.g() || mt6Var2.a.j()) {
                ho6Var.d -= ((StaggeredGridLayoutManager) ho6Var.g).q.e(view);
            }
            if (size == 1) {
                ho6Var.b = Integer.MIN_VALUE;
            }
            ho6Var.c = Integer.MIN_VALUE;
            h0(viewT, ls5Var);
        }
    }

    @Override // defpackage.fs5
    public final void Q(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.J);
        }
        for (int i = 0; i < this.o; i++) {
            this.p[i].c();
        }
        recyclerView.requestLayout();
    }

    public final void Q0(ls5 ls5Var, int i) {
        while (u() > 0) {
            View viewT = t(0);
            rz4 rz4Var = this.q;
            if (rz4Var.d(viewT) > i || rz4Var.o(viewT) > i) {
                return;
            }
            mt6 mt6Var = (mt6) viewT.getLayoutParams();
            mt6Var.getClass();
            if (((ArrayList) mt6Var.e.f).size() == 1) {
                return;
            }
            ho6 ho6Var = mt6Var.e;
            ArrayList arrayList = (ArrayList) ho6Var.f;
            View view = (View) arrayList.remove(0);
            mt6 mt6Var2 = (mt6) view.getLayoutParams();
            mt6Var2.e = null;
            if (arrayList.size() == 0) {
                ho6Var.c = Integer.MIN_VALUE;
            }
            if (mt6Var2.a.g() || mt6Var2.a.j()) {
                ho6Var.d -= ((StaggeredGridLayoutManager) ho6Var.g).q.e(view);
            }
            ho6Var.b = Integer.MIN_VALUE;
            h0(viewT, ls5Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    /* JADX WARN: Code duplicated, block: B:34:0x004f  */
    @Override // defpackage.fs5
    public final View R(View view, int i, ls5 ls5Var, ps5 ps5Var) {
        View viewX;
        int i2;
        if (u() != 0) {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null || (viewX = recyclerView.x(view)) == null || ((ArrayList) this.a.o).contains(viewX)) {
                viewX = null;
            }
            if (viewX != null) {
                R0();
                int i3 = this.s;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i == 66 ? i3 == 0 : !(i != 130 || i3 != 1)) {
                                    i2 = 1;
                                }
                            } else if (i3 == 1) {
                                i2 = -1;
                            }
                            i2 = Integer.MIN_VALUE;
                        } else if (i3 == 0) {
                            i2 = -1;
                        } else {
                            i2 = Integer.MIN_VALUE;
                        }
                    } else if (i3 != 1 && J0()) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                } else if (i3 != 1 && J0()) {
                    i2 = 1;
                } else {
                    i2 = -1;
                }
                if (i2 != Integer.MIN_VALUE) {
                    mt6 mt6Var = (mt6) viewX.getLayoutParams();
                    mt6Var.getClass();
                    ho6 ho6Var = mt6Var.e;
                    int iE0 = i2 == 1 ? E0() : D0();
                    U0(iE0);
                    T0(i2);
                    bj3 bj3Var = this.u;
                    bj3Var.c = bj3Var.d + iE0;
                    bj3Var.b = (int) (this.q.n() * 0.33333334f);
                    bj3Var.h = true;
                    bj3Var.a = false;
                    y0(ls5Var, bj3Var, ps5Var);
                    this.C = this.w;
                    View viewJ = ho6Var.j(iE0, i2);
                    if (viewJ != null && viewJ != viewX) {
                        return viewJ;
                    }
                    boolean zM0 = M0(i2);
                    ho6[] ho6VarArr = this.p;
                    int i4 = this.o;
                    if (zM0) {
                        for (int i5 = i4 - 1; i5 >= 0; i5--) {
                            View viewJ2 = ho6VarArr[i5].j(iE0, i2);
                            if (viewJ2 != null && viewJ2 != viewX) {
                                return viewJ2;
                            }
                        }
                    } else {
                        for (int i6 = 0; i6 < i4; i6++) {
                            View viewJ3 = ho6VarArr[i6].j(iE0, i2);
                            if (viewJ3 != null && viewJ3 != viewX) {
                                return viewJ3;
                            }
                        }
                    }
                    boolean z = (this.v ^ true) == (i2 == -1);
                    View viewP = p(z ? ho6Var.e() : ho6Var.f());
                    if (viewP != null && viewP != viewX) {
                        return viewP;
                    }
                    if (M0(i2)) {
                        for (int i7 = i4 - 1; i7 >= 0; i7--) {
                            if (i7 != ho6Var.e) {
                                View viewP2 = p(z ? ho6VarArr[i7].e() : ho6VarArr[i7].f());
                                if (viewP2 != null && viewP2 != viewX) {
                                    return viewP2;
                                }
                            }
                        }
                    } else {
                        for (int i8 = 0; i8 < i4; i8++) {
                            View viewP3 = p(z ? ho6VarArr[i8].e() : ho6VarArr[i8].f());
                            if (viewP3 != null && viewP3 != viewX) {
                                return viewP3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void R0() {
        if (this.s == 1 || !J0()) {
            this.w = this.v;
        } else {
            this.w = !this.v;
        }
    }

    @Override // defpackage.fs5
    public final void S(AccessibilityEvent accessibilityEvent) {
        super.S(accessibilityEvent);
        if (u() > 0) {
            View viewA0 = A0(false);
            View viewZ0 = z0(false);
            if (viewA0 == null || viewZ0 == null) {
                return;
            }
            int iG = fs5.G(viewA0);
            int iG2 = fs5.G(viewZ0);
            if (iG < iG2) {
                accessibilityEvent.setFromIndex(iG);
                accessibilityEvent.setToIndex(iG2);
            } else {
                accessibilityEvent.setFromIndex(iG2);
                accessibilityEvent.setToIndex(iG);
            }
        }
    }

    public final int S0(int i, ls5 ls5Var, ps5 ps5Var) {
        if (u() == 0 || i == 0) {
            return 0;
        }
        N0(i);
        bj3 bj3Var = this.u;
        int iY0 = y0(ls5Var, bj3Var, ps5Var);
        if (bj3Var.b >= iY0) {
            i = i < 0 ? -iY0 : iY0;
        }
        this.q.q(-i);
        this.C = this.w;
        bj3Var.b = 0;
        O0(ls5Var, bj3Var);
        return i;
    }

    @Override // defpackage.fs5
    public final void T(ls5 ls5Var, ps5 ps5Var, View view, u3 u3Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof mt6)) {
            U(view, u3Var);
            return;
        }
        ho6 ho6Var = ((mt6) layoutParams).e;
        if (this.s == 0) {
            u3Var.h(t3.a(false, ho6Var == null ? -1 : ho6Var.e, 1, -1, -1));
        } else {
            u3Var.h(t3.a(false, -1, -1, ho6Var == null ? -1 : ho6Var.e, 1));
        }
    }

    public final void T0(int i) {
        bj3 bj3Var = this.u;
        bj3Var.e = i;
        bj3Var.d = this.w != (i == -1) ? -1 : 1;
    }

    public final void U0(int i) {
        bj3 bj3Var = this.u;
        boolean z = false;
        bj3Var.b = 0;
        bj3Var.c = i;
        RecyclerView recyclerView = this.b;
        rz4 rz4Var = this.q;
        if (recyclerView == null || !recyclerView.r) {
            bj3Var.g = rz4Var.h();
            bj3Var.f = 0;
        } else {
            bj3Var.f = rz4Var.m();
            bj3Var.g = rz4Var.i();
        }
        bj3Var.h = false;
        bj3Var.a = true;
        if (rz4Var.k() == 0 && rz4Var.h() == 0) {
            z = true;
        }
        bj3Var.i = z;
    }

    @Override // defpackage.fs5
    public final void V(int i, int i2) {
        H0(i, i2, 1);
    }

    public final void V0(ho6 ho6Var, int i, int i2) {
        int i3 = ho6Var.d;
        int i4 = ho6Var.e;
        BitSet bitSet = this.x;
        if (i != -1) {
            int i5 = ho6Var.c;
            if (i5 == Integer.MIN_VALUE) {
                ho6Var.b();
                i5 = ho6Var.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = ho6Var.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) ho6Var.f).get(0);
            mt6 mt6Var = (mt6) view.getLayoutParams();
            ho6Var.b = ((StaggeredGridLayoutManager) ho6Var.g).q.g(view);
            mt6Var.getClass();
            i6 = ho6Var.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // defpackage.fs5
    public final void W() {
        pb4 pb4Var = this.A;
        int[] iArr = (int[]) pb4Var.m;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        pb4Var.n = null;
        k0();
    }

    @Override // defpackage.fs5
    public final void X(int i, int i2) {
        H0(i, i2, 8);
    }

    @Override // defpackage.fs5
    public final void Y(int i, int i2) {
        H0(i, i2, 2);
    }

    @Override // defpackage.fs5
    public final void Z(int i, int i2) {
        H0(i, i2, 4);
    }

    @Override // defpackage.fs5
    public final void a0(ls5 ls5Var, ps5 ps5Var) {
        L0(ls5Var, ps5Var, true);
    }

    @Override // defpackage.fs5
    public final void b(String str) {
        if (this.E == null) {
            super.b(str);
        }
    }

    @Override // defpackage.fs5
    public final void b0(ps5 ps5Var) {
        this.y = -1;
        this.z = Integer.MIN_VALUE;
        this.E = null;
        this.G.a();
    }

    @Override // defpackage.fs5
    public final boolean c() {
        return this.s == 0;
    }

    @Override // defpackage.fs5
    public final void c0(Parcelable parcelable) {
        if (parcelable instanceof ot6) {
            this.E = (ot6) parcelable;
            k0();
        }
    }

    @Override // defpackage.fs5
    public final boolean d() {
        return this.s == 1;
    }

    @Override // defpackage.fs5
    public final Parcelable d0() {
        int iL;
        int iM;
        int[] iArr;
        ot6 ot6Var = this.E;
        if (ot6Var != null) {
            ot6 ot6Var2 = new ot6();
            ot6Var2.n = ot6Var.n;
            ot6Var2.i = ot6Var.i;
            ot6Var2.m = ot6Var.m;
            ot6Var2.o = ot6Var.o;
            ot6Var2.p = ot6Var.p;
            ot6Var2.q = ot6Var.q;
            ot6Var2.s = ot6Var.s;
            ot6Var2.t = ot6Var.t;
            ot6Var2.u = ot6Var.u;
            ot6Var2.r = ot6Var.r;
            return ot6Var2;
        }
        ot6 ot6Var3 = new ot6();
        ot6Var3.s = this.v;
        ot6Var3.t = this.C;
        ot6Var3.u = this.D;
        pb4 pb4Var = this.A;
        if (pb4Var == null || (iArr = (int[]) pb4Var.m) == null) {
            ot6Var3.p = 0;
        } else {
            ot6Var3.q = iArr;
            ot6Var3.p = iArr.length;
            ot6Var3.r = (ArrayList) pb4Var.n;
        }
        if (u() <= 0) {
            ot6Var3.i = -1;
            ot6Var3.m = -1;
            ot6Var3.n = 0;
            return ot6Var3;
        }
        ot6Var3.i = this.C ? E0() : D0();
        View viewZ0 = this.w ? z0(true) : A0(true);
        ot6Var3.m = viewZ0 != null ? fs5.G(viewZ0) : -1;
        int i = this.o;
        ot6Var3.n = i;
        ot6Var3.o = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.C;
            rz4 rz4Var = this.q;
            ho6[] ho6VarArr = this.p;
            if (z) {
                iL = ho6VarArr[i2].i(Integer.MIN_VALUE);
                if (iL != Integer.MIN_VALUE) {
                    iM = rz4Var.i();
                    iL -= iM;
                }
            } else {
                iL = ho6VarArr[i2].l(Integer.MIN_VALUE);
                if (iL != Integer.MIN_VALUE) {
                    iM = rz4Var.m();
                    iL -= iM;
                }
            }
            ot6Var3.o[i2] = iL;
        }
        return ot6Var3;
    }

    @Override // defpackage.fs5
    public final boolean e(gs5 gs5Var) {
        return gs5Var instanceof mt6;
    }

    @Override // defpackage.fs5
    public final void e0(int i) {
        if (i == 0) {
            w0();
        }
    }

    @Override // defpackage.fs5
    public final void g(int i, int i2, ps5 ps5Var, al0 al0Var) {
        bj3 bj3Var;
        int i3;
        if (this.s != 0) {
            i = i2;
        }
        if (u() == 0 || i == 0) {
            return;
        }
        N0(i);
        int[] iArr = this.I;
        int i4 = this.o;
        if (iArr == null || iArr.length < i4) {
            this.I = new int[i4];
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            bj3Var = this.u;
            if (i5 >= i4) {
                break;
            }
            int i7 = bj3Var.d;
            ho6[] ho6VarArr = this.p;
            if (i7 == -1) {
                int i8 = bj3Var.f;
                i3 = i8 - ho6VarArr[i5].l(i8);
            } else {
                i3 = ho6VarArr[i5].i(bj3Var.g) - bj3Var.g;
            }
            if (i3 >= 0) {
                this.I[i6] = i3;
                i6++;
            }
            i5++;
        }
        Arrays.sort(this.I, 0, i6);
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = bj3Var.c;
            if (i10 < 0 || i10 >= ps5Var.b()) {
                return;
            }
            al0Var.b(bj3Var.c, this.I[i9]);
            bj3Var.c += bj3Var.d;
        }
    }

    @Override // defpackage.fs5
    public final int i(ps5 ps5Var) {
        if (u() == 0) {
            return 0;
        }
        boolean z = !this.H;
        return nc1.l(ps5Var, this.q, A0(z), z0(z), this, this.H);
    }

    @Override // defpackage.fs5
    public final int j(ps5 ps5Var) {
        return x0(ps5Var);
    }

    @Override // defpackage.fs5
    public final int k(ps5 ps5Var) {
        if (u() == 0) {
            return 0;
        }
        boolean z = !this.H;
        return nc1.n(ps5Var, this.q, A0(z), z0(z), this, this.H);
    }

    @Override // defpackage.fs5
    public final int l(ps5 ps5Var) {
        if (u() == 0) {
            return 0;
        }
        boolean z = !this.H;
        return nc1.l(ps5Var, this.q, A0(z), z0(z), this, this.H);
    }

    @Override // defpackage.fs5
    public final int l0(int i, ls5 ls5Var, ps5 ps5Var) {
        return S0(i, ls5Var, ps5Var);
    }

    @Override // defpackage.fs5
    public final int m(ps5 ps5Var) {
        return x0(ps5Var);
    }

    @Override // defpackage.fs5
    public final int m0(int i, ls5 ls5Var, ps5 ps5Var) {
        return S0(i, ls5Var, ps5Var);
    }

    @Override // defpackage.fs5
    public final int n(ps5 ps5Var) {
        if (u() == 0) {
            return 0;
        }
        boolean z = !this.H;
        return nc1.n(ps5Var, this.q, A0(z), z0(z), this, this.H);
    }

    @Override // defpackage.fs5
    public final void p0(Rect rect, int i, int i2) {
        int iF;
        int iF2;
        int iE = E() + D();
        int iC = C() + F();
        int i3 = this.s;
        int i4 = this.o;
        if (i3 == 1) {
            int iHeight = rect.height() + iC;
            RecyclerView recyclerView = this.b;
            WeakHashMap weakHashMap = vo7.a;
            iF2 = fs5.f(i2, iHeight, recyclerView.getMinimumHeight());
            iF = fs5.f(i, (this.t * i4) + iE, this.b.getMinimumWidth());
        } else {
            int iWidth = rect.width() + iE;
            RecyclerView recyclerView2 = this.b;
            WeakHashMap weakHashMap2 = vo7.a;
            iF = fs5.f(i, iWidth, recyclerView2.getMinimumWidth());
            iF2 = fs5.f(i2, (this.t * i4) + iC, this.b.getMinimumHeight());
        }
        this.b.setMeasuredDimension(iF, iF2);
    }

    @Override // defpackage.fs5
    public final gs5 q() {
        return this.s == 0 ? new mt6(-2, -1) : new mt6(-1, -2);
    }

    @Override // defpackage.fs5
    public final gs5 r(Context context, AttributeSet attributeSet) {
        return new mt6(context, attributeSet);
    }

    @Override // defpackage.fs5
    public final gs5 s(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new mt6((ViewGroup.MarginLayoutParams) layoutParams) : new mt6(layoutParams);
    }

    @Override // defpackage.fs5
    public final boolean v0() {
        return this.E == null;
    }

    @Override // defpackage.fs5
    public final int w(ls5 ls5Var, ps5 ps5Var) {
        return this.s == 1 ? this.o : super.w(ls5Var, ps5Var);
    }

    public final boolean w0() {
        int iD0;
        if (u() != 0 && this.B != 0 && this.f) {
            if (this.w) {
                iD0 = E0();
                D0();
            } else {
                iD0 = D0();
                E0();
            }
            if (iD0 == 0 && I0() != null) {
                pb4 pb4Var = this.A;
                int[] iArr = (int[]) pb4Var.m;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                pb4Var.n = null;
                this.e = true;
                k0();
                return true;
            }
        }
        return false;
    }

    public final int x0(ps5 ps5Var) {
        if (u() == 0) {
            return 0;
        }
        boolean z = !this.H;
        return nc1.m(ps5Var, this.q, A0(z), z0(z), this, this.H, this.w);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int y0(ls5 ls5Var, bj3 bj3Var, ps5 ps5Var) {
        int i;
        int i2;
        ho6[] ho6VarArr;
        int iF0;
        BitSet bitSet;
        ho6[] ho6VarArr2;
        ho6 ho6Var;
        ?? r5;
        int iL;
        int iE;
        int iE2;
        int i3;
        BitSet bitSet2;
        int i4;
        int i5;
        ls5 ls5Var2 = ls5Var;
        BitSet bitSet3 = this.x;
        int i6 = this.o;
        bitSet3.set(0, i6, true);
        bj3 bj3Var2 = this.u;
        if (bj3Var2.i) {
            i = bj3Var.e;
            i2 = i == 1 ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : Integer.MIN_VALUE;
        } else {
            i = bj3Var.e;
            i2 = i == 1 ? bj3Var.g + bj3Var.b : bj3Var.f - bj3Var.b;
        }
        int i7 = 0;
        while (true) {
            ho6VarArr = this.p;
            if (i7 >= i6) {
                break;
            }
            if (!((ArrayList) ho6VarArr[i7].f).isEmpty()) {
                V0(ho6VarArr[i7], i, i2);
            }
            i7++;
        }
        boolean z = this.w;
        rz4 rz4Var = this.q;
        int i8 = z ? rz4Var.i() : rz4Var.m();
        boolean z2 = false;
        while (true) {
            int i9 = bj3Var.c;
            if (i9 < 0 || i9 >= ps5Var.b() || (!bj3Var2.i && bitSet3.isEmpty())) {
                break;
            }
            View view = ls5Var2.i(bj3Var.c, Long.MAX_VALUE).a;
            bj3Var.c += bj3Var.d;
            mt6 mt6Var = (mt6) view.getLayoutParams();
            int iB = mt6Var.a.b();
            pb4 pb4Var = this.A;
            int[] iArr = (int[]) pb4Var.m;
            int i10 = (iArr == null || iB >= iArr.length) ? -1 : iArr[iB];
            if (i10 == -1) {
                if (M0(bj3Var.e)) {
                    i5 = i6 - 1;
                    i6 = -1;
                    i4 = -1;
                } else {
                    i4 = 1;
                    i5 = 0;
                }
                ho6 ho6Var2 = null;
                int i11 = i4;
                if (bj3Var.e == 1) {
                    int iM = rz4Var.m();
                    ho6VarArr2 = ho6VarArr;
                    int i12 = i5;
                    int i13 = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
                    while (i12 != i6) {
                        int i14 = i12;
                        ho6 ho6Var3 = ho6VarArr2[i14];
                        BitSet bitSet4 = bitSet3;
                        int i15 = ho6Var3.i(iM);
                        if (i15 < i13) {
                            i13 = i15;
                            ho6Var2 = ho6Var3;
                        }
                        i12 = i14 + i11;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    ho6VarArr2 = ho6VarArr;
                    int i16 = rz4Var.i();
                    int i17 = i5;
                    int i18 = Integer.MIN_VALUE;
                    while (i17 != i6) {
                        ho6 ho6Var4 = ho6VarArr2[i17];
                        int i19 = i6;
                        int iL2 = ho6Var4.l(i16);
                        if (iL2 > i18) {
                            i18 = iL2;
                            ho6Var2 = ho6Var4;
                        }
                        i17 += i11;
                        i6 = i19;
                    }
                }
                ho6Var = ho6Var2;
                pb4Var.z(iB);
                ((int[]) pb4Var.m)[iB] = ho6Var.e;
            } else {
                bitSet = bitSet3;
                i6 = i6;
                ho6VarArr2 = ho6VarArr;
                ho6Var = ho6VarArr2[i10];
            }
            mt6Var.e = ho6Var;
            if (bj3Var.e == 1) {
                r5 = 0;
                a(view, -1, false);
            } else {
                r5 = 0;
                a(view, 0, false);
            }
            int i20 = this.s;
            if (i20 == 1) {
                K0(view, fs5.v(r5, this.t, this.k, r5, ((ViewGroup.MarginLayoutParams) mt6Var).width), fs5.v(true, this.n, this.l, C() + F(), ((ViewGroup.MarginLayoutParams) mt6Var).height));
            } else {
                K0(view, fs5.v(true, this.m, this.k, E() + D(), ((ViewGroup.MarginLayoutParams) mt6Var).width), fs5.v(false, this.t, this.l, 0, ((ViewGroup.MarginLayoutParams) mt6Var).height));
            }
            if (bj3Var.e == 1) {
                iE = ho6Var.i(i8);
                iL = rz4Var.e(view) + iE;
            } else {
                iL = ho6Var.l(i8);
                iE = iL - rz4Var.e(view);
            }
            int i21 = bj3Var.e;
            ho6 ho6Var5 = mt6Var.e;
            if (i21 == 1) {
                ho6Var5.getClass();
                mt6 mt6Var2 = (mt6) view.getLayoutParams();
                mt6Var2.e = ho6Var5;
                ArrayList arrayList = (ArrayList) ho6Var5.f;
                arrayList.add(view);
                ho6Var5.c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    ho6Var5.b = Integer.MIN_VALUE;
                }
                if (mt6Var2.a.g() || mt6Var2.a.j()) {
                    ho6Var5.d = ((StaggeredGridLayoutManager) ho6Var5.g).q.e(view) + ho6Var5.d;
                }
            } else {
                ho6Var5.getClass();
                mt6 mt6Var3 = (mt6) view.getLayoutParams();
                mt6Var3.e = ho6Var5;
                ArrayList arrayList2 = (ArrayList) ho6Var5.f;
                arrayList2.add(0, view);
                ho6Var5.b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    ho6Var5.c = Integer.MIN_VALUE;
                }
                if (mt6Var3.a.g() || mt6Var3.a.j()) {
                    ho6Var5.d = ((StaggeredGridLayoutManager) ho6Var5.g).q.e(view) + ho6Var5.d;
                }
            }
            boolean zJ0 = J0();
            rz4 rz4Var2 = this.r;
            if (zJ0 && i20 == 1) {
                i3 = rz4Var2.i() - (((i6 - 1) - ho6Var.e) * this.t);
                iE2 = i3 - rz4Var2.e(view);
            } else {
                int iM2 = (ho6Var.e * this.t) + rz4Var2.m();
                int iE3 = rz4Var2.e(view) + iM2;
                iE2 = iM2;
                i3 = iE3;
            }
            z2 = true;
            if (i20 == 1) {
                fs5.M(view, iE2, iE, i3, iL);
            } else {
                fs5.M(view, iE, iE2, iL, i3);
            }
            V0(ho6Var, bj3Var2.e, i2);
            ls5Var2 = ls5Var;
            O0(ls5Var2, bj3Var2);
            if (bj3Var2.h && view.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(ho6Var.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i6 = i6;
            ho6VarArr = ho6VarArr2;
        }
        if (!z2) {
            O0(ls5Var2, bj3Var2);
        }
        if (bj3Var2.e == -1) {
            iF0 = rz4Var.m() - G0(rz4Var.m());
        } else {
            iF0 = F0(rz4Var.i()) - rz4Var.i();
        }
        if (iF0 > 0) {
            return Math.min(bj3Var.b, iF0);
        }
        return 0;
    }

    public final View z0(boolean z) {
        rz4 rz4Var = this.q;
        int iM = rz4Var.m();
        int i = rz4Var.i();
        View view = null;
        for (int iU = u() - 1; iU >= 0; iU--) {
            View viewT = t(iU);
            int iG = rz4Var.g(viewT);
            int iD = rz4Var.d(viewT);
            if (iD > iM && iG < i) {
                if (iD <= i || !z) {
                    return viewT;
                }
                if (view == null) {
                    view = viewT;
                }
            }
        }
        return view;
    }
}
