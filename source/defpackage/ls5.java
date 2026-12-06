package defpackage;

import android.os.Trace;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ls5 {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public ks5 g;
    public final /* synthetic */ RecyclerView h;

    public ls5(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(ss5 ss5Var, boolean z) {
        RecyclerView.g(ss5Var);
        View view = ss5Var.a;
        RecyclerView recyclerView = this.h;
        us5 us5Var = recyclerView.t0;
        if (us5Var != null) {
            ts5 ts5Var = us5Var.p;
            vo7.e(view, ts5Var != null ? (j3) ts5Var.p.remove(view) : null);
        }
        if (z) {
            yr5 yr5Var = recyclerView.v;
            if (yr5Var != null) {
                yr5Var.e(ss5Var);
            }
            if (recyclerView.m0 != null) {
                recyclerView.q.m(ss5Var);
            }
        }
        ss5Var.q = null;
        ks5 ks5VarC = c();
        ks5VarC.getClass();
        int i = ss5Var.e;
        ArrayList arrayList = ks5VarC.a(i).a;
        ((js5) ks5VarC.a.get(i)).getClass();
        if (5 <= arrayList.size()) {
            return;
        }
        ss5Var.l();
        arrayList.add(ss5Var);
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        ps5 ps5Var = recyclerView.m0;
        if (i >= 0 && i < ps5Var.b()) {
            return !ps5Var.f ? i : recyclerView.o.s(i, 0);
        }
        StringBuilder sbS = gn4.s(i, "invalid position ", ". State item count is ");
        sbS.append(ps5Var.b());
        sbS.append(recyclerView.v());
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public final ks5 c() {
        ks5 ks5Var = this.g;
        if (ks5Var != null) {
            return ks5Var;
        }
        ks5 ks5Var2 = new ks5();
        ks5Var2.a = new SparseArray();
        ks5Var2.b = 0;
        this.g = ks5Var2;
        return ks5Var2;
    }

    public final void d() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.C0;
        al0 al0Var = this.h.l0;
        int[] iArr2 = al0Var.c;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        al0Var.d = 0;
    }

    public final void e(int i) {
        ArrayList arrayList = this.c;
        a((ss5) arrayList.get(i), true);
        arrayList.remove(i);
    }

    public final void f(View view) {
        ss5 ss5VarE = RecyclerView.E(view);
        boolean zI = ss5VarE.i();
        RecyclerView recyclerView = this.h;
        if (zI) {
            recyclerView.removeDetachedView(view, false);
        }
        if (ss5VarE.h()) {
            ss5VarE.m.j(ss5VarE);
        } else if (ss5VarE.o()) {
            ss5VarE.i &= -33;
        }
        g(ss5VarE);
        if (recyclerView.S == null || ss5VarE.f()) {
            return;
        }
        recyclerView.S.d(ss5VarE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090 A[LOOP:2: B:43:0x0085->B:47:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0093 A[EDGE_INSN: B:74:0x0093->B:48:0x0093 BREAK  A[LOOP:1: B:39:0x0072->B:46:0x008d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0093 A[EDGE_INSN: B:75:0x0093->B:48:0x0093 BREAK  A[LOOP:1: B:39:0x0072->B:46:0x008d, LOOP_LABEL: LOOP:1: B:39:0x0072->B:46:0x008d], SYNTHETIC] */
    public final void g(ss5 ss5Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.h;
        al0 al0Var = recyclerView.l0;
        boolean zH = ss5Var.h();
        View view = ss5Var.a;
        boolean z3 = false;
        boolean z4 = true;
        if (zH || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(ss5Var.h());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(recyclerView.v());
            throw new IllegalArgumentException(sb.toString());
        }
        if (ss5Var.i()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + ss5Var + recyclerView.v());
        }
        if (ss5Var.n()) {
            ed0.j("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.v()));
            return;
        }
        if ((ss5Var.i & 16) == 0) {
            WeakHashMap weakHashMap = vo7.a;
            if (view.hasTransientState()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (ss5Var.f()) {
            if (this.f <= 0 || (ss5Var.i & 526) != 0) {
                z2 = false;
            } else {
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                if (size >= this.f && size > 0) {
                    e(0);
                    size--;
                }
                int[] iArr = RecyclerView.C0;
                if (size > 0) {
                    int i5 = ss5Var.c;
                    if (al0Var.c != null) {
                        int i6 = al0Var.d * 2;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                i = size - 1;
                                loop1: while (i >= 0) {
                                    i2 = ((ss5) arrayList.get(i)).c;
                                    if (al0Var.c != null) {
                                        break;
                                    }
                                    i3 = al0Var.d * 2;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            break loop1;
                                        } else if (al0Var.c[i4] == i2) {
                                            break;
                                        } else {
                                            i4 += 2;
                                        }
                                    }
                                    i--;
                                }
                                size = i + 1;
                            } else if (al0Var.c[i7] != i5) {
                                i7 += 2;
                            }
                        }
                    } else {
                        i = size - 1;
                        loop1: while (i >= 0) {
                            i2 = ((ss5) arrayList.get(i)).c;
                            if (al0Var.c != null) {
                                break;
                                break;
                            }
                            i3 = al0Var.d * 2;
                            i4 = 0;
                            while (true) {
                                if (i4 < i3) {
                                    break loop1;
                                    break loop1;
                                } else if (al0Var.c[i4] == i2) {
                                    break;
                                } else {
                                    i4 += 2;
                                }
                            }
                            i--;
                        }
                        size = i + 1;
                    }
                }
                arrayList.add(size, ss5Var);
                z2 = true;
            }
            if (z2) {
                z4 = false;
            } else {
                a(ss5Var, true);
            }
            z3 = z2;
        } else {
            z4 = false;
        }
        recyclerView.q.m(ss5Var);
        if (z3 || z4 || !z) {
            return;
        }
        ss5Var.q = null;
    }

    public final void h(View view) {
        cs5 cs5Var;
        ss5 ss5VarE = RecyclerView.E(view);
        int i = ss5VarE.i & 12;
        RecyclerView recyclerView = this.h;
        if (i == 0 && ss5VarE.j() && (cs5Var = recyclerView.S) != null) {
            l81 l81Var = (l81) cs5Var;
            if (ss5VarE.c().isEmpty() && l81Var.g && !ss5VarE.e()) {
                ArrayList arrayList = this.b;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.b = arrayList;
                }
                ss5VarE.m = this;
                ss5VarE.n = true;
                arrayList.add(ss5VarE);
                return;
            }
        }
        if (ss5VarE.e() && !ss5VarE.g()) {
            recyclerView.v.getClass();
            ed0.j("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.v()));
        } else {
            ss5VarE.m = this;
            ss5VarE.n = false;
            this.a.add(ss5VarE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:132:0x0252 A[PHI: r6
      0x0252: PHI (r6v37 ss5) = (r6v1 ss5), (r6v1 ss5), (r6v39 ss5) binds: [B:121:0x0218, B:123:0x0220, B:272:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:165:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:168:0x0305  */
    /* JADX WARN: Code duplicated, block: B:172:0x030f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0317  */
    /* JADX WARN: Code duplicated, block: B:177:0x0332  */
    /* JADX WARN: Code duplicated, block: B:180:0x033b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0341  */
    /* JADX WARN: Code duplicated, block: B:189:0x0352  */
    /* JADX WARN: Code duplicated, block: B:191:0x0364  */
    /* JADX WARN: Code duplicated, block: B:193:0x0370  */
    /* JADX WARN: Code duplicated, block: B:197:0x0392  */
    /* JADX WARN: Code duplicated, block: B:200:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:204:0x03be  */
    /* JADX WARN: Code duplicated, block: B:207:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:211:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:215:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:219:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:222:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:223:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x040d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0416  */
    /* JADX WARN: Code duplicated, block: B:235:0x0420  */
    /* JADX WARN: Code duplicated, block: B:237:0x0426  */
    /* JADX WARN: Code duplicated, block: B:238:0x0430  */
    /* JADX WARN: Code duplicated, block: B:241:0x0436 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:243:0x0439  */
    /* JADX WARN: Code duplicated, block: B:255:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9 A[EDGE_INSN: B:66:0x00f9->B:87:0x0172 BREAK  A[LOOP:1: B:29:0x0057->B:41:0x0081]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0146  */
    /* JADX WARN: Code duplicated, block: B:88:0x0174  */
    /* JADX WARN: Code duplicated, block: B:90:0x017a  */
    /* JADX WARN: Code duplicated, block: B:91:0x017d  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0108, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0123, please report this as an issue */
    public final ss5 i(int i, long j) {
        ss5 ss5Var;
        boolean z;
        ss5 ss5Var2;
        long j2;
        long j3;
        View view;
        int i2;
        ArrayList arrayList;
        ViewGroup.LayoutParams layoutParams;
        long nanoTime;
        long j4;
        AccessibilityManager accessibilityManager;
        boolean z2;
        us5 us5Var;
        ts5 ts5Var;
        View.AccessibilityDelegate accessibilityDelegateA;
        Object j3Var;
        long j5;
        ViewGroup.LayoutParams layoutParams2;
        gs5 gs5Var;
        int i3;
        int iS;
        ArrayList arrayList2;
        int size;
        int i4;
        ArrayList arrayList3;
        int size2;
        int i5;
        View view2;
        ArrayList arrayList4;
        int size3;
        int i6;
        ss5 ss5Var3;
        ss5 ss5VarE;
        q84 q84Var;
        pj0 pj0Var;
        int iIndexOfChild;
        pj0 pj0Var2;
        int iIndexOfChild2;
        int iB;
        ss5 ss5VarE2;
        int i7;
        boolean z3;
        ss5 ss5Var4;
        int size4;
        RecyclerView recyclerView = this.h;
        ps5 ps5Var = recyclerView.m0;
        if (i < 0 || i >= ps5Var.b()) {
            StringBuilder sbR = g21.r(i, i, "Invalid item position ", "(", "). Item count:");
            sbR.append(ps5Var.b());
            sbR.append(recyclerView.v());
            throw new IndexOutOfBoundsException(sbR.toString());
        }
        ss5 ss5Var5 = null;
        if (ps5Var.f) {
            ArrayList arrayList5 = this.b;
            if (arrayList5 != null && (size4 = arrayList5.size()) != 0) {
                int i8 = 0;
                while (true) {
                    if (i8 >= size4) {
                        recyclerView.v.getClass();
                        ss5Var = null;
                        break;
                    }
                    ss5Var = (ss5) this.b.get(i8);
                    if (!ss5Var.o() && ss5Var.b() == i) {
                        ss5Var.a(32);
                        break;
                    }
                    i8++;
                }
            } else {
                ss5Var = null;
                break;
            }
            if (ss5Var != null) {
                z = true;
            }
            if (ss5Var == null) {
                arrayList2 = this.a;
                size = arrayList2.size();
                i4 = 0;
                while (true) {
                    if (i4 < size) {
                        arrayList3 = (ArrayList) recyclerView.p.o;
                        size2 = arrayList3.size();
                        i5 = 0;
                        while (true) {
                            if (i5 < size2) {
                                view2 = null;
                                break;
                            }
                            view2 = (View) arrayList3.get(i5);
                            ss5VarE2 = RecyclerView.E(view2);
                            if (ss5VarE2.b() != i && !ss5VarE2.e() && !ss5VarE2.g()) {
                                break;
                            }
                            i5++;
                        }
                        if (view2 != null) {
                            arrayList4 = this.c;
                            size3 = arrayList4.size();
                            i6 = 0;
                            while (true) {
                                if (i6 < size3) {
                                    ss5Var = null;
                                    break;
                                }
                                ss5Var3 = (ss5) arrayList4.get(i6);
                                if (ss5Var3.e() && ss5Var3.b() == i) {
                                    View view3 = ss5Var3.a;
                                    if (view3.getParent() == null || view3.getParent() == ss5Var3.q) {
                                        arrayList4.remove(i6);
                                        ss5Var = ss5Var3;
                                        break;
                                    }
                                }
                                i6++;
                            }
                        } else {
                            ss5VarE = RecyclerView.E(view2);
                            q84Var = recyclerView.p;
                            pj0Var = (pj0) q84Var.n;
                            iIndexOfChild = ((xr5) q84Var.m).a.indexOfChild(view2);
                            if (iIndexOfChild >= 0) {
                                cr4.n(view2, "view is not a child, cannot hide ");
                                return null;
                            }
                            if (pj0Var.E(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                            pj0Var.A(iIndexOfChild);
                            q84Var.Q(view2);
                            q84 q84Var2 = recyclerView.p;
                            pj0Var2 = (pj0) q84Var2.n;
                            iIndexOfChild2 = ((xr5) q84Var2.m).a.indexOfChild(view2);
                            if (iIndexOfChild2 == -1 && !pj0Var2.E(iIndexOfChild2)) {
                                iB = iIndexOfChild2 - pj0Var2.B(iIndexOfChild2);
                            } else {
                                iB = -1;
                            }
                            if (iB != -1) {
                                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + ss5VarE + recyclerView.v());
                            }
                            recyclerView.p.u(iB);
                            h(view2);
                            ss5VarE.a(8224);
                            ss5Var = ss5VarE;
                            break;
                        }
                    } else {
                        ss5Var4 = (ss5) arrayList2.get(i4);
                        if (ss5Var4.o() && ss5Var4.b() == i && !ss5Var4.e() && (ps5Var.f || !ss5Var4.g())) {
                            ss5Var4.a(32);
                            ss5Var = ss5Var4;
                            break;
                        }
                        i4++;
                    }
                }
                if (ss5Var != null) {
                    if (!ss5Var.g()) {
                        z3 = ps5Var.f;
                    } else {
                        i7 = ss5Var.c;
                        if (i7 >= 0 || i7 >= recyclerView.v.a()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ss5Var + recyclerView.v());
                        }
                        if (ps5Var.f || recyclerView.v.b(ss5Var.c) == ss5Var.e) {
                            recyclerView.v.getClass();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                    if (z3) {
                        z = true;
                    } else {
                        ss5Var.a(4);
                        if (ss5Var.h()) {
                            recyclerView.removeDetachedView(ss5Var.a, false);
                            ss5Var.m.j(ss5Var);
                        } else if (ss5Var.o()) {
                            ss5Var.i &= -33;
                        }
                        g(ss5Var);
                        ss5Var = null;
                    }
                }
            }
            if (ss5Var == null) {
                iS = recyclerView.o.s(i, 0);
                if (iS >= 0 || iS >= recyclerView.v.a()) {
                    StringBuilder sbR2 = g21.r(i, iS, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                    sbR2.append(ps5Var.b());
                    sbR2.append(recyclerView.v());
                    throw new IndexOutOfBoundsException(sbR2.toString());
                }
                int iB2 = recyclerView.v.b(iS);
                recyclerView.v.getClass();
                if (ss5Var == null) {
                    js5 js5Var = (js5) c().a.get(iB2);
                    if (js5Var != null) {
                        ArrayList arrayList6 = js5Var.a;
                        if (arrayList6.isEmpty()) {
                            ss5Var2 = ss5Var5;
                            j2 = 3;
                            ss5Var = ss5Var2;
                        } else {
                            int size5 = arrayList6.size() - 1;
                            while (true) {
                                if (size5 >= 0) {
                                    ss5Var2 = ss5Var5;
                                    ss5 ss5Var6 = (ss5) arrayList6.get(size5);
                                    j2 = 3;
                                    View view4 = ss5Var6.a;
                                    if (view4.getParent() == null || view4.getParent() == ss5Var6.q) {
                                        ss5Var = (ss5) arrayList6.remove(size5);
                                    } else {
                                        size5--;
                                        ss5Var5 = ss5Var2;
                                    }
                                } else {
                                    ss5Var2 = ss5Var5;
                                    j2 = 3;
                                    ss5Var = ss5Var2;
                                }
                            }
                        }
                    } else {
                        ss5Var2 = ss5Var5;
                        j2 = 3;
                        ss5Var = ss5Var2;
                    }
                    if (ss5Var != null) {
                        ss5Var.l();
                        int[] iArr = RecyclerView.C0;
                    }
                } else {
                    ss5Var2 = null;
                    j2 = 3;
                }
                if (ss5Var == null) {
                    long nanoTime2 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        long j6 = this.g.a(iB2).b;
                        if (j6 != 0 && j6 + nanoTime2 >= j) {
                            return ss5Var2;
                        }
                    }
                    yr5 yr5Var = recyclerView.v;
                    yr5Var.getClass();
                    try {
                        Trace.beginSection("RV CreateView");
                        ss5 ss5VarD = yr5Var.d(recyclerView, iB2);
                        View view5 = ss5VarD.a;
                        if (view5.getParent() != null) {
                            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                        }
                        ss5VarD.e = iB2;
                        Trace.endSection();
                        int[] iArr2 = RecyclerView.C0;
                        RecyclerView recyclerViewA = RecyclerView.A(view5);
                        if (recyclerViewA != null) {
                            ss5VarD.b = new WeakReference(recyclerViewA);
                        }
                        j3 = 4;
                        long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                        js5 js5VarA = this.g.a(iB2);
                        long j7 = js5VarA.b;
                        if (j7 != 0) {
                            nanoTime3 = (nanoTime3 / 4) + ((j7 / 4) * j2);
                        }
                        js5VarA.b = nanoTime3;
                        ss5Var = ss5VarD;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                view = ss5Var.a;
                if (z && !ps5Var.f) {
                    i3 = ss5Var.i;
                    if ((i3 & SharedConstants.DefaultBufferSize) != 0) {
                        ss5Var.i = i3 & (-8193);
                        if (ps5Var.i) {
                            cs5.b(ss5Var);
                            cs5 cs5Var = recyclerView.S;
                            ss5Var.c();
                            cs5Var.getClass();
                            n02 n02Var = new n02((byte) 5);
                            n02Var.b(ss5Var);
                            recyclerView.P(ss5Var, n02Var);
                        }
                    }
                }
                if (ps5Var.f || !ss5Var.d()) {
                    if (ss5Var.d() || (ss5Var.i & 2) != 0 || ss5Var.e()) {
                        int iS2 = recyclerView.o.s(i, 0);
                        ss5Var.q = recyclerView;
                        i2 = ss5Var.e;
                        long nanoTime4 = recyclerView.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            j5 = this.g.a(i2).c;
                            if (j5 != 0 || j5 + nanoTime4 < j) {
                            }
                        }
                        yr5 yr5Var2 = recyclerView.v;
                        yr5Var2.getClass();
                        ss5Var.c = iS2;
                        ss5Var.i = (ss5Var.i & (-520)) | 1;
                        Trace.beginSection("RV OnBindView");
                        ss5Var.c();
                        yr5Var2.c(ss5Var, iS2);
                        arrayList = ss5Var.j;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        ss5Var.i &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof gs5) {
                            ((gs5) layoutParams).c = true;
                        }
                        Trace.endSection();
                        nanoTime = recyclerView.getNanoTime() - nanoTime4;
                        js5 js5VarA2 = this.g.a(ss5Var.e);
                        j4 = js5VarA2.c;
                        if (j4 != 0) {
                            nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                        }
                        js5VarA2.c = nanoTime;
                        accessibilityManager = recyclerView.I;
                        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                            WeakHashMap weakHashMap = vo7.a;
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            us5Var = recyclerView.t0;
                            if (us5Var != null) {
                                ts5Var = us5Var.p;
                                if (ts5Var != null) {
                                    accessibilityDelegateA = so7.a(view);
                                    if (accessibilityDelegateA == null) {
                                        j3Var = ss5Var2;
                                    } else if (accessibilityDelegateA instanceof i3) {
                                        j3Var = ((i3) accessibilityDelegateA).a;
                                    } else {
                                        j3Var = new j3(accessibilityDelegateA);
                                    }
                                    if (j3Var != null && j3Var != ts5Var) {
                                        ts5Var.p.put(view, j3Var);
                                    }
                                }
                                vo7.e(view, ts5Var);
                            }
                        }
                        if (ps5Var.f) {
                            ss5Var.f = i;
                        }
                        z2 = true;
                    }
                    layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 == null) {
                        gs5Var = (gs5) recyclerView.generateDefaultLayoutParams();
                        view.setLayoutParams(gs5Var);
                    } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                        gs5Var = (gs5) layoutParams2;
                    } else {
                        gs5Var = (gs5) recyclerView.generateLayoutParams(layoutParams2);
                        view.setLayoutParams(gs5Var);
                    }
                    gs5Var.a = ss5Var;
                    gs5Var.d = !z && z2;
                    return ss5Var;
                }
                ss5Var.f = i;
                z2 = false;
                layoutParams2 = view.getLayoutParams();
                if (layoutParams2 == null) {
                    gs5Var = (gs5) recyclerView.generateDefaultLayoutParams();
                    view.setLayoutParams(gs5Var);
                } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                    gs5Var = (gs5) recyclerView.generateLayoutParams(layoutParams2);
                    view.setLayoutParams(gs5Var);
                } else {
                    gs5Var = (gs5) layoutParams2;
                }
                gs5Var.a = ss5Var;
                gs5Var.d = !z && z2;
                return ss5Var;
            }
            ss5Var2 = null;
            j2 = 3;
            j3 = 4;
            view = ss5Var.a;
            if (z) {
                i3 = ss5Var.i;
                if ((i3 & SharedConstants.DefaultBufferSize) != 0) {
                    ss5Var.i = i3 & (-8193);
                    if (ps5Var.i) {
                        cs5.b(ss5Var);
                        cs5 cs5Var2 = recyclerView.S;
                        ss5Var.c();
                        cs5Var2.getClass();
                        n02 n02Var2 = new n02((byte) 5);
                        n02Var2.b(ss5Var);
                        recyclerView.P(ss5Var, n02Var2);
                    }
                }
            }
            if (ps5Var.f) {
                if (ss5Var.d()) {
                    int iS3 = recyclerView.o.s(i, 0);
                    ss5Var.q = recyclerView;
                    i2 = ss5Var.e;
                    long nanoTime5 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j5 = this.g.a(i2).c;
                        if (j5 != 0) {
                        }
                    }
                    yr5 yr5Var3 = recyclerView.v;
                    yr5Var3.getClass();
                    ss5Var.c = iS3;
                    ss5Var.i = (ss5Var.i & (-520)) | 1;
                    Trace.beginSection("RV OnBindView");
                    ss5Var.c();
                    yr5Var3.c(ss5Var, iS3);
                    arrayList = ss5Var.j;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ss5Var.i &= -1025;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof gs5) {
                        ((gs5) layoutParams).c = true;
                    }
                    Trace.endSection();
                    nanoTime = recyclerView.getNanoTime() - nanoTime5;
                    js5 js5VarA3 = this.g.a(ss5Var.e);
                    j4 = js5VarA3.c;
                    if (j4 != 0) {
                        nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                    }
                    js5VarA3.c = nanoTime;
                    accessibilityManager = recyclerView.I;
                    if (accessibilityManager != null) {
                        WeakHashMap weakHashMap2 = vo7.a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        us5Var = recyclerView.t0;
                        if (us5Var != null) {
                            ts5Var = us5Var.p;
                            if (ts5Var != null) {
                                accessibilityDelegateA = so7.a(view);
                                if (accessibilityDelegateA == null) {
                                    j3Var = ss5Var2;
                                } else if (accessibilityDelegateA instanceof i3) {
                                    j3Var = ((i3) accessibilityDelegateA).a;
                                } else {
                                    j3Var = new j3(accessibilityDelegateA);
                                }
                                if (j3Var != null) {
                                    ts5Var.p.put(view, j3Var);
                                }
                            }
                            vo7.e(view, ts5Var);
                        }
                    }
                    if (ps5Var.f) {
                        ss5Var.f = i;
                    }
                    z2 = true;
                } else {
                    int iS4 = recyclerView.o.s(i, 0);
                    ss5Var.q = recyclerView;
                    i2 = ss5Var.e;
                    long nanoTime6 = recyclerView.getNanoTime();
                    if (j != Long.MAX_VALUE) {
                        j5 = this.g.a(i2).c;
                        if (j5 != 0) {
                        }
                    }
                    yr5 yr5Var4 = recyclerView.v;
                    yr5Var4.getClass();
                    ss5Var.c = iS4;
                    ss5Var.i = (ss5Var.i & (-520)) | 1;
                    Trace.beginSection("RV OnBindView");
                    ss5Var.c();
                    yr5Var4.c(ss5Var, iS4);
                    arrayList = ss5Var.j;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ss5Var.i &= -1025;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof gs5) {
                        ((gs5) layoutParams).c = true;
                    }
                    Trace.endSection();
                    nanoTime = recyclerView.getNanoTime() - nanoTime6;
                    js5 js5VarA4 = this.g.a(ss5Var.e);
                    j4 = js5VarA4.c;
                    if (j4 != 0) {
                        nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                    }
                    js5VarA4.c = nanoTime;
                    accessibilityManager = recyclerView.I;
                    if (accessibilityManager != null) {
                        WeakHashMap weakHashMap3 = vo7.a;
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        us5Var = recyclerView.t0;
                        if (us5Var != null) {
                            ts5Var = us5Var.p;
                            if (ts5Var != null) {
                                accessibilityDelegateA = so7.a(view);
                                if (accessibilityDelegateA == null) {
                                    j3Var = ss5Var2;
                                } else if (accessibilityDelegateA instanceof i3) {
                                    j3Var = ((i3) accessibilityDelegateA).a;
                                } else {
                                    j3Var = new j3(accessibilityDelegateA);
                                }
                                if (j3Var != null) {
                                    ts5Var.p.put(view, j3Var);
                                }
                            }
                            vo7.e(view, ts5Var);
                        }
                    }
                    if (ps5Var.f) {
                        ss5Var.f = i;
                    }
                    z2 = true;
                }
            } else if (ss5Var.d()) {
                int iS5 = recyclerView.o.s(i, 0);
                ss5Var.q = recyclerView;
                i2 = ss5Var.e;
                long nanoTime7 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(i2).c;
                    if (j5 != 0) {
                    }
                }
                yr5 yr5Var5 = recyclerView.v;
                yr5Var5.getClass();
                ss5Var.c = iS5;
                ss5Var.i = (ss5Var.i & (-520)) | 1;
                Trace.beginSection("RV OnBindView");
                ss5Var.c();
                yr5Var5.c(ss5Var, iS5);
                arrayList = ss5Var.j;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ss5Var.i &= -1025;
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof gs5) {
                    ((gs5) layoutParams).c = true;
                }
                Trace.endSection();
                nanoTime = recyclerView.getNanoTime() - nanoTime7;
                js5 js5VarA5 = this.g.a(ss5Var.e);
                j4 = js5VarA5.c;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                js5VarA5.c = nanoTime;
                accessibilityManager = recyclerView.I;
                if (accessibilityManager != null) {
                    WeakHashMap weakHashMap4 = vo7.a;
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    us5Var = recyclerView.t0;
                    if (us5Var != null) {
                        ts5Var = us5Var.p;
                        if (ts5Var != null) {
                            accessibilityDelegateA = so7.a(view);
                            if (accessibilityDelegateA == null) {
                                j3Var = ss5Var2;
                            } else if (accessibilityDelegateA instanceof i3) {
                                j3Var = ((i3) accessibilityDelegateA).a;
                            } else {
                                j3Var = new j3(accessibilityDelegateA);
                            }
                            if (j3Var != null) {
                                ts5Var.p.put(view, j3Var);
                            }
                        }
                        vo7.e(view, ts5Var);
                    }
                }
                if (ps5Var.f) {
                    ss5Var.f = i;
                }
                z2 = true;
            } else {
                int iS6 = recyclerView.o.s(i, 0);
                ss5Var.q = recyclerView;
                i2 = ss5Var.e;
                long nanoTime8 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(i2).c;
                    if (j5 != 0) {
                    }
                }
                yr5 yr5Var6 = recyclerView.v;
                yr5Var6.getClass();
                ss5Var.c = iS6;
                ss5Var.i = (ss5Var.i & (-520)) | 1;
                Trace.beginSection("RV OnBindView");
                ss5Var.c();
                yr5Var6.c(ss5Var, iS6);
                arrayList = ss5Var.j;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ss5Var.i &= -1025;
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof gs5) {
                    ((gs5) layoutParams).c = true;
                }
                Trace.endSection();
                nanoTime = recyclerView.getNanoTime() - nanoTime8;
                js5 js5VarA6 = this.g.a(ss5Var.e);
                j4 = js5VarA6.c;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                js5VarA6.c = nanoTime;
                accessibilityManager = recyclerView.I;
                if (accessibilityManager != null) {
                    WeakHashMap weakHashMap5 = vo7.a;
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    us5Var = recyclerView.t0;
                    if (us5Var != null) {
                        ts5Var = us5Var.p;
                        if (ts5Var != null) {
                            accessibilityDelegateA = so7.a(view);
                            if (accessibilityDelegateA == null) {
                                j3Var = ss5Var2;
                            } else if (accessibilityDelegateA instanceof i3) {
                                j3Var = ((i3) accessibilityDelegateA).a;
                            } else {
                                j3Var = new j3(accessibilityDelegateA);
                            }
                            if (j3Var != null) {
                                ts5Var.p.put(view, j3Var);
                            }
                        }
                        vo7.e(view, ts5Var);
                    }
                }
                if (ps5Var.f) {
                    ss5Var.f = i;
                }
                z2 = true;
            }
            layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                gs5Var = (gs5) recyclerView.generateDefaultLayoutParams();
                view.setLayoutParams(gs5Var);
            } else if (recyclerView.checkLayoutParams(layoutParams2)) {
                gs5Var = (gs5) recyclerView.generateLayoutParams(layoutParams2);
                view.setLayoutParams(gs5Var);
            } else {
                gs5Var = (gs5) layoutParams2;
            }
            gs5Var.a = ss5Var;
            gs5Var.d = !z && z2;
            return ss5Var;
        }
        ss5Var = null;
        z = false;
        if (ss5Var == null) {
            arrayList2 = this.a;
            size = arrayList2.size();
            i4 = 0;
            while (true) {
                if (i4 < size) {
                    arrayList3 = (ArrayList) recyclerView.p.o;
                    size2 = arrayList3.size();
                    i5 = 0;
                    while (true) {
                        if (i5 < size2) {
                            view2 = null;
                            break;
                        }
                        view2 = (View) arrayList3.get(i5);
                        ss5VarE2 = RecyclerView.E(view2);
                        if (ss5VarE2.b() != i) {
                        }
                        i5++;
                    }
                    if (view2 != null) {
                        arrayList4 = this.c;
                        size3 = arrayList4.size();
                        i6 = 0;
                        while (true) {
                            if (i6 < size3) {
                                ss5Var = null;
                                break;
                            }
                            ss5Var3 = (ss5) arrayList4.get(i6);
                            if (ss5Var3.e()) {
                            }
                            i6++;
                        }
                    } else {
                        ss5VarE = RecyclerView.E(view2);
                        q84Var = recyclerView.p;
                        pj0Var = (pj0) q84Var.n;
                        iIndexOfChild = ((xr5) q84Var.m).a.indexOfChild(view2);
                        if (iIndexOfChild >= 0) {
                            cr4.n(view2, "view is not a child, cannot hide ");
                            return null;
                        }
                        if (pj0Var.E(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                        }
                        pj0Var.A(iIndexOfChild);
                        q84Var.Q(view2);
                        q84 q84Var3 = recyclerView.p;
                        pj0Var2 = (pj0) q84Var3.n;
                        iIndexOfChild2 = ((xr5) q84Var3.m).a.indexOfChild(view2);
                        if (iIndexOfChild2 == -1) {
                            iB = -1;
                        } else {
                            iB = iIndexOfChild2 - pj0Var2.B(iIndexOfChild2);
                        }
                        if (iB != -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + ss5VarE + recyclerView.v());
                        }
                        recyclerView.p.u(iB);
                        h(view2);
                        ss5VarE.a(8224);
                        ss5Var = ss5VarE;
                        break;
                    }
                } else {
                    ss5Var4 = (ss5) arrayList2.get(i4);
                    if (ss5Var4.o()) {
                    }
                    i4++;
                }
            }
            if (ss5Var != null) {
                if (!ss5Var.g()) {
                    i7 = ss5Var.c;
                    if (i7 >= 0) {
                    }
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + ss5Var + recyclerView.v());
                }
                z3 = ps5Var.f;
                if (z3) {
                    ss5Var.a(4);
                    if (ss5Var.h()) {
                        recyclerView.removeDetachedView(ss5Var.a, false);
                        ss5Var.m.j(ss5Var);
                    } else if (ss5Var.o()) {
                        ss5Var.i &= -33;
                    }
                    g(ss5Var);
                    ss5Var = null;
                } else {
                    z = true;
                }
            }
        }
        if (ss5Var == null) {
            iS = recyclerView.o.s(i, 0);
            if (iS >= 0) {
            }
            StringBuilder sbR3 = g21.r(i, iS, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
            sbR3.append(ps5Var.b());
            sbR3.append(recyclerView.v());
            throw new IndexOutOfBoundsException(sbR3.toString());
        }
        ss5Var2 = null;
        j2 = 3;
        j3 = 4;
        view = ss5Var.a;
        if (z) {
            i3 = ss5Var.i;
            if ((i3 & SharedConstants.DefaultBufferSize) != 0) {
                ss5Var.i = i3 & (-8193);
                if (ps5Var.i) {
                    cs5.b(ss5Var);
                    cs5 cs5Var3 = recyclerView.S;
                    ss5Var.c();
                    cs5Var3.getClass();
                    n02 n02Var3 = new n02((byte) 5);
                    n02Var3.b(ss5Var);
                    recyclerView.P(ss5Var, n02Var3);
                }
            }
        }
        if (ps5Var.f) {
            if (ss5Var.d()) {
                int iS7 = recyclerView.o.s(i, 0);
                ss5Var.q = recyclerView;
                i2 = ss5Var.e;
                long nanoTime9 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(i2).c;
                    if (j5 != 0) {
                    }
                }
                yr5 yr5Var7 = recyclerView.v;
                yr5Var7.getClass();
                ss5Var.c = iS7;
                ss5Var.i = (ss5Var.i & (-520)) | 1;
                Trace.beginSection("RV OnBindView");
                ss5Var.c();
                yr5Var7.c(ss5Var, iS7);
                arrayList = ss5Var.j;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ss5Var.i &= -1025;
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof gs5) {
                    ((gs5) layoutParams).c = true;
                }
                Trace.endSection();
                nanoTime = recyclerView.getNanoTime() - nanoTime9;
                js5 js5VarA7 = this.g.a(ss5Var.e);
                j4 = js5VarA7.c;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                js5VarA7.c = nanoTime;
                accessibilityManager = recyclerView.I;
                if (accessibilityManager != null) {
                    WeakHashMap weakHashMap6 = vo7.a;
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    us5Var = recyclerView.t0;
                    if (us5Var != null) {
                        ts5Var = us5Var.p;
                        if (ts5Var != null) {
                            accessibilityDelegateA = so7.a(view);
                            if (accessibilityDelegateA == null) {
                                j3Var = ss5Var2;
                            } else if (accessibilityDelegateA instanceof i3) {
                                j3Var = ((i3) accessibilityDelegateA).a;
                            } else {
                                j3Var = new j3(accessibilityDelegateA);
                            }
                            if (j3Var != null) {
                                ts5Var.p.put(view, j3Var);
                            }
                        }
                        vo7.e(view, ts5Var);
                    }
                }
                if (ps5Var.f) {
                    ss5Var.f = i;
                }
                z2 = true;
            } else {
                int iS8 = recyclerView.o.s(i, 0);
                ss5Var.q = recyclerView;
                i2 = ss5Var.e;
                long nanoTime10 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j5 = this.g.a(i2).c;
                    if (j5 != 0) {
                    }
                }
                yr5 yr5Var8 = recyclerView.v;
                yr5Var8.getClass();
                ss5Var.c = iS8;
                ss5Var.i = (ss5Var.i & (-520)) | 1;
                Trace.beginSection("RV OnBindView");
                ss5Var.c();
                yr5Var8.c(ss5Var, iS8);
                arrayList = ss5Var.j;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ss5Var.i &= -1025;
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof gs5) {
                    ((gs5) layoutParams).c = true;
                }
                Trace.endSection();
                nanoTime = recyclerView.getNanoTime() - nanoTime10;
                js5 js5VarA8 = this.g.a(ss5Var.e);
                j4 = js5VarA8.c;
                if (j4 != 0) {
                    nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
                }
                js5VarA8.c = nanoTime;
                accessibilityManager = recyclerView.I;
                if (accessibilityManager != null) {
                    WeakHashMap weakHashMap7 = vo7.a;
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    us5Var = recyclerView.t0;
                    if (us5Var != null) {
                        ts5Var = us5Var.p;
                        if (ts5Var != null) {
                            accessibilityDelegateA = so7.a(view);
                            if (accessibilityDelegateA == null) {
                                j3Var = ss5Var2;
                            } else if (accessibilityDelegateA instanceof i3) {
                                j3Var = ((i3) accessibilityDelegateA).a;
                            } else {
                                j3Var = new j3(accessibilityDelegateA);
                            }
                            if (j3Var != null) {
                                ts5Var.p.put(view, j3Var);
                            }
                        }
                        vo7.e(view, ts5Var);
                    }
                }
                if (ps5Var.f) {
                    ss5Var.f = i;
                }
                z2 = true;
            }
        } else if (ss5Var.d()) {
            int iS9 = recyclerView.o.s(i, 0);
            ss5Var.q = recyclerView;
            i2 = ss5Var.e;
            long nanoTime11 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j5 = this.g.a(i2).c;
                if (j5 != 0) {
                }
            }
            yr5 yr5Var9 = recyclerView.v;
            yr5Var9.getClass();
            ss5Var.c = iS9;
            ss5Var.i = (ss5Var.i & (-520)) | 1;
            Trace.beginSection("RV OnBindView");
            ss5Var.c();
            yr5Var9.c(ss5Var, iS9);
            arrayList = ss5Var.j;
            if (arrayList != null) {
                arrayList.clear();
            }
            ss5Var.i &= -1025;
            layoutParams = view.getLayoutParams();
            if (layoutParams instanceof gs5) {
                ((gs5) layoutParams).c = true;
            }
            Trace.endSection();
            nanoTime = recyclerView.getNanoTime() - nanoTime11;
            js5 js5VarA9 = this.g.a(ss5Var.e);
            j4 = js5VarA9.c;
            if (j4 != 0) {
                nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
            }
            js5VarA9.c = nanoTime;
            accessibilityManager = recyclerView.I;
            if (accessibilityManager != null) {
                WeakHashMap weakHashMap8 = vo7.a;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                us5Var = recyclerView.t0;
                if (us5Var != null) {
                    ts5Var = us5Var.p;
                    if (ts5Var != null) {
                        accessibilityDelegateA = so7.a(view);
                        if (accessibilityDelegateA == null) {
                            j3Var = ss5Var2;
                        } else if (accessibilityDelegateA instanceof i3) {
                            j3Var = ((i3) accessibilityDelegateA).a;
                        } else {
                            j3Var = new j3(accessibilityDelegateA);
                        }
                        if (j3Var != null) {
                            ts5Var.p.put(view, j3Var);
                        }
                    }
                    vo7.e(view, ts5Var);
                }
            }
            if (ps5Var.f) {
                ss5Var.f = i;
            }
            z2 = true;
        } else {
            int iS10 = recyclerView.o.s(i, 0);
            ss5Var.q = recyclerView;
            i2 = ss5Var.e;
            long nanoTime12 = recyclerView.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j5 = this.g.a(i2).c;
                if (j5 != 0) {
                }
            }
            yr5 yr5Var10 = recyclerView.v;
            yr5Var10.getClass();
            ss5Var.c = iS10;
            ss5Var.i = (ss5Var.i & (-520)) | 1;
            Trace.beginSection("RV OnBindView");
            ss5Var.c();
            yr5Var10.c(ss5Var, iS10);
            arrayList = ss5Var.j;
            if (arrayList != null) {
                arrayList.clear();
            }
            ss5Var.i &= -1025;
            layoutParams = view.getLayoutParams();
            if (layoutParams instanceof gs5) {
                ((gs5) layoutParams).c = true;
            }
            Trace.endSection();
            nanoTime = recyclerView.getNanoTime() - nanoTime12;
            js5 js5VarA10 = this.g.a(ss5Var.e);
            j4 = js5VarA10.c;
            if (j4 != 0) {
                nanoTime = (nanoTime / j3) + ((j4 / j3) * j2);
            }
            js5VarA10.c = nanoTime;
            accessibilityManager = recyclerView.I;
            if (accessibilityManager != null) {
                WeakHashMap weakHashMap9 = vo7.a;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                us5Var = recyclerView.t0;
                if (us5Var != null) {
                    ts5Var = us5Var.p;
                    if (ts5Var != null) {
                        accessibilityDelegateA = so7.a(view);
                        if (accessibilityDelegateA == null) {
                            j3Var = ss5Var2;
                        } else if (accessibilityDelegateA instanceof i3) {
                            j3Var = ((i3) accessibilityDelegateA).a;
                        } else {
                            j3Var = new j3(accessibilityDelegateA);
                        }
                        if (j3Var != null) {
                            ts5Var.p.put(view, j3Var);
                        }
                    }
                    vo7.e(view, ts5Var);
                }
            }
            if (ps5Var.f) {
                ss5Var.f = i;
            }
            z2 = true;
        }
        layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            gs5Var = (gs5) recyclerView.generateDefaultLayoutParams();
            view.setLayoutParams(gs5Var);
        } else if (recyclerView.checkLayoutParams(layoutParams2)) {
            gs5Var = (gs5) recyclerView.generateLayoutParams(layoutParams2);
            view.setLayoutParams(gs5Var);
        } else {
            gs5Var = (gs5) layoutParams2;
        }
        gs5Var.a = ss5Var;
        gs5Var.d = !z && z2;
        return ss5Var;
    }

    public final void j(ss5 ss5Var) {
        if (ss5Var.n) {
            this.b.remove(ss5Var);
        } else {
            this.a.remove(ss5Var);
        }
        ss5Var.m = null;
        ss5Var.n = false;
        ss5Var.i &= -33;
    }

    public final void k() {
        fs5 fs5Var = this.h.w;
        this.f = this.e + (fs5Var != null ? fs5Var.i : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            e(size);
        }
    }
}
