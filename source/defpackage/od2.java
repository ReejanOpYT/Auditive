package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.auditive.app.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.mozilla.javascript.Token;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class od2 {
    public r5 A;
    public r5 B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public sd2 L;
    public final xd M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public dx4 g;
    public final hd2 h;
    public final m71 l;
    public final CopyOnWriteArrayList m;
    public final fd2 n;
    public final fd2 o;
    public final fd2 p;
    public final fd2 q;
    public final id2 r;
    public int s;
    public cd2 t;
    public y81 u;
    public ad2 v;
    public ad2 w;
    public final jd2 x;
    public final i98 y;
    public r5 z;
    public final ArrayList a = new ArrayList();
    public final je7 c = new je7((byte) 7);
    public final ed2 f = new ed2(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [fd2] */
    /* JADX WARN: Type inference failed for: r0v13, types: [fd2] */
    /* JADX WARN: Type inference failed for: r0v14, types: [fd2] */
    /* JADX WARN: Type inference failed for: r0v15, types: [fd2] */
    public od2() {
        final byte b = 0;
        this.h = new hd2(this, b);
        Collections.synchronizedMap(new HashMap());
        this.l = new m71(this);
        this.m = new CopyOnWriteArrayList();
        this.n = new lw0(this) { // from class: fd2
            public final /* synthetic */ od2 b;

            {
                this.b = this;
            }

            @Override // defpackage.lw0
            public final void accept(Object obj) {
                byte b2 = b;
                od2 od2Var = this.b;
                switch (b2) {
                    case 0:
                        od2Var.h((Configuration) obj);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            od2Var.l();
                        }
                        break;
                    case 2:
                        boolean z = ((eh4) obj).a;
                        od2Var.m();
                        break;
                    default:
                        boolean z2 = ((r65) obj).a;
                        od2Var.r();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.o = new lw0(this) { // from class: fd2
            public final /* synthetic */ od2 b;

            {
                this.b = this;
            }

            @Override // defpackage.lw0
            public final void accept(Object obj) {
                byte b3 = b2;
                od2 od2Var = this.b;
                switch (b3) {
                    case 0:
                        od2Var.h((Configuration) obj);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            od2Var.l();
                        }
                        break;
                    case 2:
                        boolean z = ((eh4) obj).a;
                        od2Var.m();
                        break;
                    default:
                        boolean z2 = ((r65) obj).a;
                        od2Var.r();
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.p = new lw0(this) { // from class: fd2
            public final /* synthetic */ od2 b;

            {
                this.b = this;
            }

            @Override // defpackage.lw0
            public final void accept(Object obj) {
                byte b4 = b3;
                od2 od2Var = this.b;
                switch (b4) {
                    case 0:
                        od2Var.h((Configuration) obj);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            od2Var.l();
                        }
                        break;
                    case 2:
                        boolean z = ((eh4) obj).a;
                        od2Var.m();
                        break;
                    default:
                        boolean z2 = ((r65) obj).a;
                        od2Var.r();
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.q = new lw0(this) { // from class: fd2
            public final /* synthetic */ od2 b;

            {
                this.b = this;
            }

            @Override // defpackage.lw0
            public final void accept(Object obj) {
                byte b5 = b4;
                od2 od2Var = this.b;
                switch (b5) {
                    case 0:
                        od2Var.h((Configuration) obj);
                        break;
                    case 1:
                        if (((Integer) obj).intValue() == 80) {
                            od2Var.l();
                        }
                        break;
                    case 2:
                        boolean z = ((eh4) obj).a;
                        od2Var.m();
                        break;
                    default:
                        boolean z2 = ((r65) obj).a;
                        od2Var.r();
                        break;
                }
            }
        };
        this.r = new id2(this);
        this.s = -1;
        this.x = new jd2(this);
        this.y = new i98((byte) 15);
        this.C = new ArrayDeque();
        this.M = new xd((Object) this, (byte) 8);
    }

    public static boolean G(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean H(ad2 ad2Var) {
        boolean zH = false;
        for (ad2 ad2Var2 : ad2Var.E.c.O()) {
            if (ad2Var2 != null) {
                zH = H(ad2Var2);
            }
            if (zH) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(ad2 ad2Var) {
        if (ad2Var == null) {
            return true;
        }
        if (ad2Var.M) {
            return ad2Var.C == null || I(ad2Var.F);
        }
        return false;
    }

    public static boolean J(ad2 ad2Var) {
        if (ad2Var == null) {
            return true;
        }
        od2 od2Var = ad2Var.C;
        return ad2Var == od2Var.w && J(od2Var.v);
    }

    public static void X(ad2 ad2Var) {
        if (G(2)) {
            Log.v("FragmentManager", "show: " + ad2Var);
        }
        if (ad2Var.J) {
            ad2Var.J = false;
            ad2Var.S = !ad2Var.S;
        }
    }

    public final ad2 A(int i) {
        je7 je7Var = this.c;
        ArrayList arrayList = (ArrayList) je7Var.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ad2 ad2Var = (ad2) arrayList.get(size);
            if (ad2Var != null && ad2Var.G == i) {
                return ad2Var;
            }
        }
        for (wd2 wd2Var : ((HashMap) je7Var.m).values()) {
            if (wd2Var != null) {
                ad2 ad2Var2 = wd2Var.c;
                if (ad2Var2.G == i) {
                    return ad2Var2;
                }
            }
        }
        return null;
    }

    public final ad2 B(String str) {
        je7 je7Var = this.c;
        ArrayList arrayList = (ArrayList) je7Var.i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ad2 ad2Var = (ad2) arrayList.get(size);
            if (ad2Var != null && str.equals(ad2Var.I)) {
                return ad2Var;
            }
        }
        for (wd2 wd2Var : ((HashMap) je7Var.m).values()) {
            if (wd2Var != null) {
                ad2 ad2Var2 = wd2Var.c;
                if (str.equals(ad2Var2.I)) {
                    return ad2Var2;
                }
            }
        }
        return null;
    }

    public final ViewGroup C(ad2 ad2Var) {
        ViewGroup viewGroup = ad2Var.O;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (ad2Var.H <= 0 || !this.u.P()) {
            return null;
        }
        View viewO = this.u.O(ad2Var.H);
        if (viewO instanceof ViewGroup) {
            return (ViewGroup) viewO;
        }
        return null;
    }

    public final jd2 D() {
        ad2 ad2Var = this.v;
        return ad2Var != null ? ad2Var.C.D() : this.x;
    }

    public final i98 E() {
        ad2 ad2Var = this.v;
        return ad2Var != null ? ad2Var.C.E() : this.y;
    }

    public final void F(ad2 ad2Var) {
        if (G(2)) {
            Log.v("FragmentManager", "hide: " + ad2Var);
        }
        if (ad2Var.J) {
            return;
        }
        ad2Var.J = true;
        ad2Var.S = true ^ ad2Var.S;
        W(ad2Var);
    }

    public final void K(int i, boolean z) {
        cd2 cd2Var;
        if (this.t == null && i != -1) {
            ed0.l("No activity");
            return;
        }
        if (z || i != this.s) {
            this.s = i;
            je7 je7Var = this.c;
            HashMap map = (HashMap) je7Var.m;
            Iterator it = ((ArrayList) je7Var.i).iterator();
            while (it.hasNext()) {
                wd2 wd2Var = (wd2) map.get(((ad2) it.next()).p);
                if (wd2Var != null) {
                    wd2Var.j();
                }
            }
            for (wd2 wd2Var2 : map.values()) {
                if (wd2Var2 != null) {
                    wd2Var2.j();
                    ad2 ad2Var = wd2Var2.c;
                    if (ad2Var.w && !ad2Var.p()) {
                        je7Var.U(wd2Var2);
                    }
                }
            }
            Y();
            if (this.D && (cd2Var = this.t) != null && this.s == 7) {
                cd2Var.w.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void L() {
        if (this.t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.g = false;
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null) {
                ad2Var.E.L();
            }
        }
    }

    public final boolean M() {
        y(false);
        x(true);
        ad2 ad2Var = this.w;
        if (ad2Var != null && ad2Var.i().M()) {
            return true;
        }
        boolean zN = N(this.I, this.J, -1, 0);
        if (zN) {
            this.b = true;
            try {
                P(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        Z();
        u();
        ((HashMap) this.c.m).values().removeAll(Collections.singleton(null));
        return zN;
    }

    public final boolean N(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    l10 l10Var = (l10) this.d.get(size2);
                    if (i >= 0 && i == l10Var.r) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        l10 l10Var2 = (l10) this.d.get(size - 1);
                        if (i < 0 || i != l10Var2.r) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((l10) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void O(ad2 ad2Var) {
        if (G(2)) {
            Log.v("FragmentManager", "remove: " + ad2Var + " nesting=" + ad2Var.B);
        }
        boolean zP = ad2Var.p();
        if (ad2Var.K && zP) {
            return;
        }
        je7 je7Var = this.c;
        synchronized (((ArrayList) je7Var.i)) {
            ((ArrayList) je7Var.i).remove(ad2Var);
        }
        ad2Var.v = false;
        if (H(ad2Var)) {
            this.D = true;
        }
        ad2Var.w = true;
        W(ad2Var);
    }

    public final void P(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            ed0.l("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((l10) arrayList.get(i)).o) {
                if (i2 != i) {
                    z(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((l10) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                z(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            z(arrayList, arrayList2, i2, size);
        }
    }

    public final void Q(Parcelable parcelable) {
        m71 m71Var;
        int i;
        boolean z;
        int i2;
        wd2 wd2Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.t.t.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList<vd2> arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.t.t.getClassLoader());
                arrayList.add((vd2) bundle.getParcelable("state"));
            }
        }
        je7 je7Var = this.c;
        HashMap map = (HashMap) je7Var.n;
        HashMap map2 = (HashMap) je7Var.m;
        map.clear();
        for (vd2 vd2Var : arrayList) {
            map.put(vd2Var.m, vd2Var);
        }
        qd2 qd2Var = (qd2) bundle3.getParcelable("state");
        if (qd2Var == null) {
            return;
        }
        map2.clear();
        Iterator it = qd2Var.i.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            m71Var = this.l;
            i = 2;
            if (!zHasNext) {
                break;
            }
            vd2 vd2Var2 = (vd2) ((HashMap) je7Var.n).remove((String) it.next());
            if (vd2Var2 != null) {
                ad2 ad2Var = (ad2) this.L.b.get(vd2Var2.m);
                if (ad2Var != null) {
                    if (G(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + ad2Var);
                    }
                    wd2Var = new wd2(m71Var, je7Var, ad2Var, vd2Var2);
                } else {
                    wd2Var = new wd2(this.l, this.c, this.t.t.getClassLoader(), D(), vd2Var2);
                }
                ad2 ad2Var2 = wd2Var.c;
                ad2Var2.C = this;
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + ad2Var2.p + "): " + ad2Var2);
                }
                wd2Var.l(this.t.t.getClassLoader());
                je7Var.T(wd2Var);
                wd2Var.e = this.s;
            }
        }
        sd2 sd2Var = this.L;
        sd2Var.getClass();
        Iterator it2 = new ArrayList(sd2Var.b.values()).iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            ad2 ad2Var3 = (ad2) it2.next();
            if (map2.get(ad2Var3.p) == null) {
                if (G(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + ad2Var3 + " that was not found in the set of active Fragments " + qd2Var.i);
                }
                this.L.g(ad2Var3);
                ad2Var3.C = this;
                wd2 wd2Var2 = new wd2(m71Var, je7Var, ad2Var3);
                wd2Var2.e = 1;
                wd2Var2.j();
                ad2Var3.w = true;
                wd2Var2.j();
            }
        }
        ArrayList<String> arrayList2 = qd2Var.m;
        ((ArrayList) je7Var.i).clear();
        if (arrayList2 != null) {
            for (String str3 : arrayList2) {
                ad2 ad2VarK = je7Var.K(str3);
                if (ad2VarK == null) {
                    ed0.l(g21.o("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + ad2VarK);
                }
                je7Var.B(ad2VarK);
            }
        }
        if (qd2Var.n != null) {
            this.d = new ArrayList(qd2Var.n.length);
            int i3 = 0;
            while (true) {
                m10[] m10VarArr = qd2Var.n;
                if (i3 >= m10VarArr.length) {
                    break;
                }
                m10 m10Var = m10VarArr[i3];
                ArrayList arrayList3 = m10Var.m;
                l10 l10Var = new l10(this);
                int[] iArr = m10Var.i;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArr.length) {
                    zd2 zd2Var = new zd2();
                    int i6 = i4 + 1;
                    int i7 = i;
                    zd2Var.a = iArr[i4];
                    if (G(i7)) {
                        Log.v("FragmentManager", "Instantiate " + l10Var + " op #" + i5 + " base fragment #" + iArr[i6]);
                    }
                    zd2Var.h = pm3.values()[m10Var.n[i5]];
                    zd2Var.i = pm3.values()[m10Var.o[i5]];
                    int i8 = i4 + 2;
                    zd2Var.c = iArr[i6] != 0 ? z : false;
                    int i9 = iArr[i8];
                    zd2Var.d = i9;
                    int i10 = iArr[i4 + 3];
                    zd2Var.e = i10;
                    int i11 = i4 + 5;
                    int i12 = iArr[i4 + 4];
                    zd2Var.f = i12;
                    i4 += 6;
                    int[] iArr2 = iArr;
                    int i13 = iArr2[i11];
                    zd2Var.g = i13;
                    l10Var.b = i9;
                    l10Var.c = i10;
                    l10Var.d = i12;
                    l10Var.e = i13;
                    l10Var.b(zd2Var);
                    i5++;
                    i = i7;
                    iArr = iArr2;
                    z = true;
                }
                int i14 = i;
                l10Var.f = m10Var.p;
                l10Var.h = m10Var.q;
                l10Var.g = true;
                l10Var.i = m10Var.s;
                l10Var.j = m10Var.t;
                l10Var.k = m10Var.u;
                l10Var.l = m10Var.v;
                l10Var.m = m10Var.w;
                l10Var.n = m10Var.x;
                l10Var.o = m10Var.y;
                l10Var.r = m10Var.r;
                for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                    String str4 = (String) arrayList3.get(i15);
                    if (str4 != null) {
                        ((zd2) l10Var.a.get(i15)).b = je7Var.K(str4);
                    }
                }
                l10Var.c(1);
                if (G(i14)) {
                    StringBuilder sbS = gn4.s(i3, "restoreAllState: back stack #", " (index ");
                    sbS.append(l10Var.r);
                    sbS.append("): ");
                    sbS.append(l10Var);
                    Log.v("FragmentManager", sbS.toString());
                    PrintWriter printWriter = new PrintWriter(new ot3());
                    l10Var.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(l10Var);
                i3++;
                i = i14;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = null;
        }
        this.i.set(qd2Var.o);
        String str5 = qd2Var.p;
        if (str5 != null) {
            ad2 ad2VarK2 = je7Var.K(str5);
            this.w = ad2VarK2;
            q(ad2VarK2);
        }
        ArrayList arrayList4 = qd2Var.q;
        if (arrayList4 != null) {
            for (int i16 = i2; i16 < arrayList4.size(); i16++) {
                this.j.put((String) arrayList4.get(i16), (n10) qd2Var.r.get(i16));
            }
        }
        this.C = new ArrayDeque(qd2Var.s);
    }

    public final Bundle R() {
        int i;
        ArrayList arrayList;
        m10[] m10VarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            aa1 aa1Var = (aa1) it.next();
            if (aa1Var.e) {
                if (G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                aa1Var.e = false;
                aa1Var.b();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((aa1) it2.next()).c();
        }
        y(true);
        this.E = true;
        this.L.g = true;
        je7 je7Var = this.c;
        je7Var.getClass();
        HashMap map = (HashMap) je7Var.m;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            wd2 wd2Var = (wd2) it3.next();
            if (wd2Var != null) {
                ad2 ad2Var = wd2Var.c;
                vd2 vd2Var = new vd2(ad2Var);
                if (ad2Var.i <= -1 || vd2Var.x != null) {
                    vd2Var.x = ad2Var.m;
                } else {
                    Bundle bundle2 = new Bundle();
                    ad2Var.w(bundle2);
                    ad2Var.Z.K(bundle2);
                    bundle2.putParcelable("android:support:fragments", ad2Var.E.R());
                    wd2Var.a.R(false);
                    Bundle bundle3 = bundle2.isEmpty() ? null : bundle2;
                    if (ad2Var.n != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putSparseParcelableArray("android:view_state", ad2Var.n);
                    }
                    if (ad2Var.o != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBundle("android:view_registry_state", ad2Var.o);
                    }
                    if (!ad2Var.Q) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBoolean("android:user_visible_hint", ad2Var.Q);
                    }
                    vd2Var.x = bundle3;
                    if (ad2Var.s != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                            vd2Var.x = bundle3;
                        }
                        bundle3.putString("android:target_state", ad2Var.s);
                        int i2 = ad2Var.t;
                        if (i2 != 0) {
                            vd2Var.x.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(ad2Var.p);
                if (G(2)) {
                    Log.v("FragmentManager", "Saved state of " + ad2Var + ": " + ad2Var.m);
                }
            }
        }
        je7 je7Var2 = this.c;
        je7Var2.getClass();
        ArrayList<vd2> arrayList3 = new ArrayList(((HashMap) je7Var2.n).values());
        if (!arrayList3.isEmpty()) {
            je7 je7Var3 = this.c;
            synchronized (((ArrayList) je7Var3.i)) {
                try {
                    if (((ArrayList) je7Var3.i).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) je7Var3.i).size());
                        for (ad2 ad2Var2 : (ArrayList) je7Var3.i) {
                            arrayList.add(ad2Var2.p);
                            if (G(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + ad2Var2.p + "): " + ad2Var2);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList4 = this.d;
            if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
                m10VarArr = null;
            } else {
                m10VarArr = new m10[size];
                for (i = 0; i < size; i++) {
                    m10VarArr[i] = new m10((l10) this.d.get(i));
                    if (G(2)) {
                        StringBuilder sbS = gn4.s(i, "saveAllState: adding back stack #", ": ");
                        sbS.append(this.d.get(i));
                        Log.v("FragmentManager", sbS.toString());
                    }
                }
            }
            qd2 qd2Var = new qd2();
            qd2Var.p = null;
            ArrayList arrayList5 = new ArrayList();
            qd2Var.q = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            qd2Var.r = arrayList6;
            qd2Var.i = arrayList2;
            qd2Var.m = arrayList;
            qd2Var.n = m10VarArr;
            qd2Var.o = this.i.get();
            ad2 ad2Var3 = this.w;
            if (ad2Var3 != null) {
                qd2Var.p = ad2Var3.p;
            }
            arrayList5.addAll(this.j.keySet());
            arrayList6.addAll(this.j.values());
            qd2Var.s = new ArrayList(this.C);
            bundle.putParcelable("state", qd2Var);
            for (String str : this.k.keySet()) {
                bundle.putBundle(gn4.p("result_", str), (Bundle) this.k.get(str));
            }
            for (vd2 vd2Var2 : arrayList3) {
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("state", vd2Var2);
                bundle.putBundle("fragment_" + vd2Var2.m, bundle4);
            }
        } else if (G(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void S() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.t.u.removeCallbacks(this.M);
                    this.t.u.post(this.M);
                    Z();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void T(ad2 ad2Var, boolean z) {
        ViewGroup viewGroupC = C(ad2Var);
        if (viewGroupC == null || !(viewGroupC instanceof dd2)) {
            return;
        }
        ((dd2) viewGroupC).setDrawDisappearingViewsLast(!z);
    }

    public final void U(ad2 ad2Var, pm3 pm3Var) {
        if (ad2Var == this.c.K(ad2Var.p) && (ad2Var.D == null || ad2Var.C == this)) {
            ad2Var.V = pm3Var;
        } else {
            hs6.j("Fragment ", ad2Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void V(ad2 ad2Var) {
        if (ad2Var != null) {
            if (ad2Var != this.c.K(ad2Var.p) || (ad2Var.D != null && ad2Var.C != this)) {
                hs6.j("Fragment ", ad2Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        ad2 ad2Var2 = this.w;
        this.w = ad2Var;
        q(ad2Var2);
        q(this.w);
    }

    public final void W(ad2 ad2Var) {
        ViewGroup viewGroupC = C(ad2Var);
        if (viewGroupC != null) {
            zc2 zc2Var = ad2Var.R;
            if ((zc2Var == null ? 0 : zc2Var.e) + (zc2Var == null ? 0 : zc2Var.d) + (zc2Var == null ? 0 : zc2Var.c) + (zc2Var == null ? 0 : zc2Var.b) > 0) {
                if (viewGroupC.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupC.setTag(R.id.visible_removing_fragment_view_tag, ad2Var);
                }
                ad2 ad2Var2 = (ad2) viewGroupC.getTag(R.id.visible_removing_fragment_view_tag);
                zc2 zc2Var2 = ad2Var.R;
                boolean z = zc2Var2 != null ? zc2Var2.a : false;
                if (ad2Var2.R == null) {
                    return;
                }
                ad2Var2.e().a = z;
            }
        }
    }

    public final void Y() {
        for (wd2 wd2Var : this.c.N()) {
            ad2 ad2Var = wd2Var.c;
            if (ad2Var.P) {
                if (this.b) {
                    this.H = true;
                } else {
                    ad2Var.P = false;
                    wd2Var.j();
                }
            }
        }
    }

    public final void Z() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    hd2 hd2Var = this.h;
                    hd2Var.a = true;
                    qf2 qf2Var = hd2Var.c;
                    if (qf2Var != null) {
                        qf2Var.b();
                    }
                    return;
                }
                hd2 hd2Var2 = this.h;
                ArrayList arrayList = this.d;
                hd2Var2.a = (arrayList != null ? arrayList.size() : 0) > 0 && J(this.v);
                qf2 qf2Var2 = hd2Var2.c;
                if (qf2Var2 != null) {
                    qf2Var2.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final wd2 a(ad2 ad2Var) {
        String str = ad2Var.U;
        if (str != null) {
            yd2.c(ad2Var, str);
        }
        if (G(2)) {
            Log.v("FragmentManager", "add: " + ad2Var);
        }
        wd2 wd2VarF = f(ad2Var);
        ad2Var.C = this;
        je7 je7Var = this.c;
        je7Var.T(wd2VarF);
        if (!ad2Var.K) {
            je7Var.B(ad2Var);
            ad2Var.w = false;
            ad2Var.S = false;
            if (H(ad2Var)) {
                this.D = true;
            }
        }
        return wd2VarF;
    }

    public final void b(cd2 cd2Var, y81 y81Var, ad2 ad2Var) {
        sd2 sd2Var;
        if (this.t != null) {
            ed0.l("Already attached");
            return;
        }
        this.t = cd2Var;
        this.u = y81Var;
        this.v = ad2Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (ad2Var != null) {
            copyOnWriteArrayList.add(new kd2(ad2Var));
        } else if (cd2Var != null) {
            copyOnWriteArrayList.add(cd2Var);
        }
        if (this.v != null) {
            Z();
        }
        if (cd2Var != null) {
            dx4 dx4VarB = cd2Var.w.b();
            this.g = dx4VarB;
            dx4VarB.a(ad2Var != null ? ad2Var : cd2Var, this.h);
        }
        byte b = 0;
        if (ad2Var != null) {
            sd2 sd2Var2 = ad2Var.C.L;
            HashMap map = sd2Var2.c;
            sd2Var = (sd2) map.get(ad2Var.p);
            if (sd2Var == null) {
                sd2Var = new sd2(sd2Var2.e);
                map.put(ad2Var.p, sd2Var);
            }
            this.L = sd2Var;
        } else if (cd2Var != null) {
            jp7 jp7VarF = cd2Var.w.f();
            i01 i01Var = i01.b;
            i01Var.getClass();
            je7 je7Var = new je7(jp7VarF, sd2.h, i01Var);
            ll0 ll0VarA = dt5.a(sd2.class);
            String strA = ll0VarA.a();
            if (strA == null) {
                ed0.j("Local and anonymous classes can not be ViewModels");
                return;
            } else {
                sd2Var = (sd2) je7Var.R(ll0VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA));
                this.L = sd2Var;
            }
        } else {
            sd2Var = new sd2(false);
            this.L = sd2Var;
        }
        sd2 sd2Var3 = sd2Var;
        byte b2 = 1;
        sd2Var.g = this.E || this.F;
        this.c.o = sd2Var3;
        cd2 cd2Var2 = this.t;
        if (cd2Var2 != null && ad2Var == null) {
            pb4 pb4VarG = cd2Var2.g();
            pb4VarG.M("android:support:fragments", new hh1(this, b2));
            Bundle bundleU = pb4VarG.u("android:support:fragments");
            if (bundleU != null) {
                Q(bundleU);
            }
        }
        cd2 cd2Var3 = this.t;
        if (cd2Var3 != null) {
            qq0 qq0Var = cd2Var3.w.t;
            String strConcat = "FragmentManager:".concat(ad2Var != null ? oj5.o(new StringBuilder(), ad2Var.p, ":") : VideoStream.RESOLUTION_UNKNOWN);
            this.z = qq0Var.c(strConcat.concat("StartActivityForResult"), new l5((byte) 5), new gd2(this, b2));
            this.A = qq0Var.c(strConcat.concat("StartIntentSenderForResult"), new l5((byte) 6), new gd2(this, (byte) 2));
            this.B = qq0Var.c(strConcat.concat("RequestPermissions"), new l5((byte) 3), new gd2(this, b));
        }
        cd2 cd2Var4 = this.t;
        if (cd2Var4 != null) {
            rq2 rq2Var = cd2Var4.w;
            fd2 fd2Var = this.n;
            fd2Var.getClass();
            rq2Var.u.add(fd2Var);
        }
        cd2 cd2Var5 = this.t;
        if (cd2Var5 != null) {
            rq2 rq2Var2 = cd2Var5.w;
            fd2 fd2Var2 = this.o;
            fd2Var2.getClass();
            rq2Var2.v.add(fd2Var2);
        }
        cd2 cd2Var6 = this.t;
        if (cd2Var6 != null) {
            rq2 rq2Var3 = cd2Var6.w;
            fd2 fd2Var3 = this.p;
            fd2Var3.getClass();
            rq2Var3.x.add(fd2Var3);
        }
        cd2 cd2Var7 = this.t;
        if (cd2Var7 != null) {
            rq2 rq2Var4 = cd2Var7.w;
            fd2 fd2Var4 = this.q;
            fd2Var4.getClass();
            rq2Var4.y.add(fd2Var4);
        }
        cd2 cd2Var8 = this.t;
        if (cd2Var8 == null || ad2Var != null) {
            return;
        }
        rq2 rq2Var5 = cd2Var8.w;
        id2 id2Var = this.r;
        id2Var.getClass();
        q84 q84Var = rq2Var5.n;
        ((CopyOnWriteArrayList) q84Var.n).add(id2Var);
        ((Runnable) q84Var.m).run();
    }

    public final void c(ad2 ad2Var) {
        if (G(2)) {
            Log.v("FragmentManager", "attach: " + ad2Var);
        }
        if (ad2Var.K) {
            ad2Var.K = false;
            if (ad2Var.v) {
                return;
            }
            this.c.B(ad2Var);
            if (G(2)) {
                Log.v("FragmentManager", "add from attach: " + ad2Var);
            }
            if (H(ad2Var)) {
                this.D = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.N().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((wd2) it.next()).c.O;
            if (viewGroup != null) {
                hashSet.add(aa1.d(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final wd2 f(ad2 ad2Var) {
        String str = ad2Var.p;
        je7 je7Var = this.c;
        wd2 wd2Var = (wd2) ((HashMap) je7Var.m).get(str);
        if (wd2Var != null) {
            return wd2Var;
        }
        wd2 wd2Var2 = new wd2(this.l, je7Var, ad2Var);
        wd2Var2.l(this.t.t.getClassLoader());
        wd2Var2.e = this.s;
        return wd2Var2;
    }

    public final void g(ad2 ad2Var) {
        if (G(2)) {
            Log.v("FragmentManager", "detach: " + ad2Var);
        }
        if (ad2Var.K) {
            return;
        }
        ad2Var.K = true;
        if (ad2Var.v) {
            if (G(2)) {
                Log.v("FragmentManager", "remove from detach: " + ad2Var);
            }
            je7 je7Var = this.c;
            synchronized (((ArrayList) je7Var.i)) {
                ((ArrayList) je7Var.i).remove(ad2Var);
            }
            ad2Var.v = false;
            if (H(ad2Var)) {
                this.D = true;
            }
            W(ad2Var);
        }
    }

    public final void h(Configuration configuration) {
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null) {
                ad2Var.onConfigurationChanged(configuration);
                ad2Var.E.h(configuration);
            }
        }
    }

    public final boolean i() {
        if (this.s >= 1) {
            for (ad2 ad2Var : this.c.P()) {
                if (ad2Var != null) {
                    if (!ad2Var.J ? ad2Var.E.i() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null && I(ad2Var)) {
                if (!ad2Var.J ? ad2Var.E.j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(ad2Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                ad2 ad2Var2 = (ad2) this.e.get(i);
                if (arrayList == null || !arrayList.contains(ad2Var2)) {
                    ad2Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void k() {
        this.G = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((aa1) it.next()).c();
        }
        cd2 cd2Var = this.t;
        je7 je7Var = this.c;
        if (cd2Var != null ? ((sd2) je7Var.o).f : true ^ cd2Var.t.isChangingConfigurations()) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                for (String str : ((n10) it2.next()).i) {
                    sd2 sd2Var = (sd2) je7Var.o;
                    sd2Var.getClass();
                    if (G(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    sd2Var.f(str);
                }
            }
        }
        t(-1);
        cd2 cd2Var2 = this.t;
        if (cd2Var2 != null) {
            rq2 rq2Var = cd2Var2.w;
            fd2 fd2Var = this.o;
            fd2Var.getClass();
            rq2Var.v.remove(fd2Var);
        }
        cd2 cd2Var3 = this.t;
        if (cd2Var3 != null) {
            rq2 rq2Var2 = cd2Var3.w;
            fd2 fd2Var2 = this.n;
            fd2Var2.getClass();
            rq2Var2.u.remove(fd2Var2);
        }
        cd2 cd2Var4 = this.t;
        if (cd2Var4 != null) {
            rq2 rq2Var3 = cd2Var4.w;
            fd2 fd2Var3 = this.p;
            fd2Var3.getClass();
            rq2Var3.x.remove(fd2Var3);
        }
        cd2 cd2Var5 = this.t;
        if (cd2Var5 != null) {
            rq2 rq2Var4 = cd2Var5.w;
            fd2 fd2Var4 = this.q;
            fd2Var4.getClass();
            rq2Var4.y.remove(fd2Var4);
        }
        cd2 cd2Var6 = this.t;
        if (cd2Var6 != null) {
            rq2 rq2Var5 = cd2Var6.w;
            id2 id2Var = this.r;
            id2Var.getClass();
            q84 q84Var = rq2Var5.n;
            ((CopyOnWriteArrayList) q84Var.n).remove(id2Var);
            if (((HashMap) q84Var.o).remove(id2Var) == null) {
                ((Runnable) q84Var.m).run();
            } else {
                cr4.a();
            }
        }
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.g != null) {
            this.h.e();
            this.g = null;
        }
        r5 r5Var = this.z;
        if (r5Var != null) {
            r5Var.O();
            this.A.O();
            this.B.O();
        }
    }

    public final void l() {
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null) {
                ad2Var.N = true;
                ad2Var.E.l();
            }
        }
    }

    public final void m() {
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null) {
                ad2Var.E.m();
            }
        }
    }

    public final void n() {
        for (ad2 ad2Var : this.c.O()) {
            if (ad2Var != null) {
                ad2Var.o();
                ad2Var.E.n();
            }
        }
    }

    public final boolean o() {
        if (this.s >= 1) {
            for (ad2 ad2Var : this.c.P()) {
                if (ad2Var != null) {
                    if (!ad2Var.J ? ad2Var.E.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.s < 1) {
            return;
        }
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null && !ad2Var.J) {
                ad2Var.E.p();
            }
        }
    }

    public final void q(ad2 ad2Var) {
        if (ad2Var != null) {
            if (ad2Var != this.c.K(ad2Var.p)) {
                return;
            }
            ad2Var.C.getClass();
            boolean zJ = J(ad2Var);
            Boolean bool = ad2Var.u;
            if (bool == null || bool.booleanValue() != zJ) {
                ad2Var.u = Boolean.valueOf(zJ);
                pd2 pd2Var = ad2Var.E;
                pd2Var.Z();
                pd2Var.q(pd2Var.w);
            }
        }
    }

    public final void r() {
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null) {
                ad2Var.E.r();
            }
        }
    }

    public final boolean s() {
        if (this.s < 1) {
            return false;
        }
        boolean z = false;
        for (ad2 ad2Var : this.c.P()) {
            if (ad2Var != null && I(ad2Var)) {
                if (!ad2Var.J ? ad2Var.E.s() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (wd2 wd2Var : ((HashMap) this.c.m).values()) {
                if (wd2Var != null) {
                    wd2Var.e = i;
                }
            }
            K(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((aa1) it.next()).c();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(Token.CASE);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ad2 ad2Var = this.v;
        if (ad2Var != null) {
            sb.append(ad2Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.v)));
            sb.append("}");
        } else {
            cd2 cd2Var = this.t;
            if (cd2Var != null) {
                sb.append(cd2Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u() {
        if (this.H) {
            this.H = false;
            Y();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strL = oj5.l(str, "    ");
        je7 je7Var = this.c;
        ArrayList arrayList = (ArrayList) je7Var.i;
        String strL2 = oj5.l(str, "    ");
        HashMap map = (HashMap) je7Var.m;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (wd2 wd2Var : map.values()) {
                printWriter.print(str);
                if (wd2Var != null) {
                    ad2 ad2Var = wd2Var.c;
                    printWriter.println(ad2Var);
                    printWriter.print(strL2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(ad2Var.G));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(ad2Var.H));
                    printWriter.print(" mTag=");
                    printWriter.println(ad2Var.I);
                    printWriter.print(strL2);
                    printWriter.print("mState=");
                    printWriter.print(ad2Var.i);
                    printWriter.print(" mWho=");
                    printWriter.print(ad2Var.p);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(ad2Var.B);
                    printWriter.print(strL2);
                    printWriter.print("mAdded=");
                    printWriter.print(ad2Var.v);
                    printWriter.print(" mRemoving=");
                    printWriter.print(ad2Var.w);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(ad2Var.x);
                    printWriter.print(" mInLayout=");
                    printWriter.println(ad2Var.y);
                    printWriter.print(strL2);
                    printWriter.print("mHidden=");
                    printWriter.print(ad2Var.J);
                    printWriter.print(" mDetached=");
                    printWriter.print(ad2Var.K);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(ad2Var.M);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(strL2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(ad2Var.L);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(ad2Var.Q);
                    if (ad2Var.C != null) {
                        printWriter.print(strL2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(ad2Var.C);
                    }
                    if (ad2Var.D != null) {
                        printWriter.print(strL2);
                        printWriter.print("mHost=");
                        printWriter.println(ad2Var.D);
                    }
                    if (ad2Var.F != null) {
                        printWriter.print(strL2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(ad2Var.F);
                    }
                    if (ad2Var.q != null) {
                        printWriter.print(strL2);
                        printWriter.print("mArguments=");
                        printWriter.println(ad2Var.q);
                    }
                    if (ad2Var.m != null) {
                        printWriter.print(strL2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(ad2Var.m);
                    }
                    if (ad2Var.n != null) {
                        printWriter.print(strL2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(ad2Var.n);
                    }
                    if (ad2Var.o != null) {
                        printWriter.print(strL2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(ad2Var.o);
                    }
                    Object objK = ad2Var.r;
                    if (objK == null) {
                        od2 od2Var = ad2Var.C;
                        objK = (od2Var == null || (str2 = ad2Var.s) == null) ? null : od2Var.c.K(str2);
                    }
                    if (objK != null) {
                        printWriter.print(strL2);
                        printWriter.print("mTarget=");
                        printWriter.print(objK);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(ad2Var.t);
                    }
                    printWriter.print(strL2);
                    printWriter.print("mPopDirection=");
                    zc2 zc2Var = ad2Var.R;
                    printWriter.println(zc2Var == null ? false : zc2Var.a);
                    zc2 zc2Var2 = ad2Var.R;
                    if ((zc2Var2 == null ? 0 : zc2Var2.b) != 0) {
                        printWriter.print(strL2);
                        printWriter.print("getEnterAnim=");
                        zc2 zc2Var3 = ad2Var.R;
                        printWriter.println(zc2Var3 == null ? 0 : zc2Var3.b);
                    }
                    zc2 zc2Var4 = ad2Var.R;
                    if ((zc2Var4 == null ? 0 : zc2Var4.c) != 0) {
                        printWriter.print(strL2);
                        printWriter.print("getExitAnim=");
                        zc2 zc2Var5 = ad2Var.R;
                        printWriter.println(zc2Var5 == null ? 0 : zc2Var5.c);
                    }
                    zc2 zc2Var6 = ad2Var.R;
                    if ((zc2Var6 == null ? 0 : zc2Var6.d) != 0) {
                        printWriter.print(strL2);
                        printWriter.print("getPopEnterAnim=");
                        zc2 zc2Var7 = ad2Var.R;
                        printWriter.println(zc2Var7 == null ? 0 : zc2Var7.d);
                    }
                    zc2 zc2Var8 = ad2Var.R;
                    if ((zc2Var8 == null ? 0 : zc2Var8.e) != 0) {
                        printWriter.print(strL2);
                        printWriter.print("getPopExitAnim=");
                        zc2 zc2Var9 = ad2Var.R;
                        printWriter.println(zc2Var9 == null ? 0 : zc2Var9.e);
                    }
                    if (ad2Var.O != null) {
                        printWriter.print(strL2);
                        printWriter.print("mContainer=");
                        printWriter.println(ad2Var.O);
                    }
                    if (ad2Var.j() != null) {
                        jp7 jp7VarF = ad2Var.f();
                        rd2 rd2Var = zq3.c;
                        jp7VarF.getClass();
                        i01 i01Var = i01.b;
                        i01Var.getClass();
                        je7 je7Var2 = new je7(jp7VarF, rd2Var, i01Var);
                        ll0 ll0VarA = dt5.a(zq3.class);
                        String strA = ll0VarA.a();
                        if (strA != null) {
                            es6 es6Var = ((zq3) je7Var2.R(ll0VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA))).b;
                            if (es6Var.d() > 0) {
                                printWriter.print(strL2);
                                printWriter.println("Loaders:");
                                if (es6Var.d() > 0) {
                                    if (es6Var.e(0) == null) {
                                        printWriter.print(strL2);
                                        printWriter.print("  #");
                                        printWriter.print(es6Var.b(0));
                                        printWriter.print(": ");
                                        throw null;
                                    }
                                    cr4.a();
                                }
                            }
                        } else {
                            ed0.j("Local and anonymous classes can not be ViewModels");
                        }
                    }
                    printWriter.print(strL2);
                    printWriter.println("Child " + ad2Var.E + ":");
                    ad2Var.E.v(strL2.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                ad2 ad2Var2 = (ad2) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(ad2Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                ad2 ad2Var3 = (ad2) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(ad2Var3.toString());
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                l10 l10Var = (l10) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(l10Var.toString());
                l10Var.f(strL, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (md2) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void w(md2 md2Var, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (this.G) {
                    ed0.l("FragmentManager has been destroyed");
                    return;
                } else {
                    ed0.l("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (this.E || this.F) {
                ed0.l("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.t == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(md2Var);
                    S();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            ed0.l("FragmentManager is already executing transactions");
            return;
        }
        if (this.t == null) {
            if (this.G) {
                ed0.l("FragmentManager has been destroyed");
                return;
            } else {
                ed0.l("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.t.u.getLooper()) {
            ed0.l("Must be called from main thread of fragment host");
            return;
        }
        if (!z && (this.E || this.F)) {
            ed0.l("Can not perform this action after onSaveInstanceState");
        } else if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        boolean zA;
        ArrayList arrayList;
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.I;
            ArrayList arrayList3 = this.J;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            zA |= ((md2) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                            throw th;
                        }
                        arrayList.clear();
                        this.t.u.removeCallbacks(this.M);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.t.u.removeCallbacks(this.M);
                        throw th;
                    }
                }
            }
            if (!zA) {
                Z();
                u();
                ((HashMap) this.c.m).values().removeAll(Collections.singleton(null));
                return z2;
            }
            z2 = true;
            this.b = true;
            try {
                P(this.I, this.J);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x022a A[PHI: r14
      0x022a: PHI (r14v19 char) = (r14v18 char), (r14v20 char) binds: [B:104:0x021a, B:109:0x0226] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x017d  */
    public final void z(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        ViewGroup viewGroup;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        int i6;
        je7 je7Var = this.c;
        boolean z5 = ((l10) arrayList.get(i)).o;
        ArrayList arrayList3 = this.K;
        if (arrayList3 == null) {
            this.K = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.K.addAll(je7Var.P());
        ad2 ad2Var = this.w;
        int i7 = i;
        boolean z6 = false;
        while (true) {
            int i8 = 1;
            if (i7 >= i2) {
                boolean z7 = z5;
                this.K.clear();
                if (!z7 && this.s >= 1) {
                    for (int i9 = i; i9 < i2; i9++) {
                        Iterator it = ((l10) arrayList.get(i9)).a.iterator();
                        while (it.hasNext()) {
                            ad2 ad2Var2 = ((zd2) it.next()).b;
                            if (ad2Var2 != null && ad2Var2.C != null) {
                                je7Var.T(f(ad2Var2));
                            }
                        }
                    }
                }
                for (int i10 = i; i10 < i2; i10++) {
                    l10 l10Var = (l10) arrayList.get(i10);
                    if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                        l10Var.c(-1);
                        od2 od2Var = l10Var.p;
                        ArrayList arrayList4 = l10Var.a;
                        boolean z8 = true;
                        for (int size = arrayList4.size() - 1; size >= 0; size--) {
                            zd2 zd2Var = (zd2) arrayList4.get(size);
                            ad2 ad2Var3 = zd2Var.b;
                            if (ad2Var3 != null) {
                                if (ad2Var3.R != null) {
                                    ad2Var3.e().a = z8;
                                }
                                int i11 = l10Var.f;
                                char c = 8194;
                                char c2 = 4097;
                                if (i11 != 4097) {
                                    if (i11 != 8194) {
                                        c = 4100;
                                        c2 = 8197;
                                        if (i11 != 8197) {
                                            if (i11 == 4099) {
                                                c = 4099;
                                            } else if (i11 != 4100) {
                                                c = 0;
                                            } else {
                                                c = c2;
                                            }
                                        }
                                    } else {
                                        c = c2;
                                    }
                                }
                                if (ad2Var3.R != null || c != 0) {
                                    ad2Var3.e();
                                    ad2Var3.R.getClass();
                                }
                                ad2Var3.e();
                                ad2Var3.R.getClass();
                            }
                            switch (zd2Var.a) {
                                case 1:
                                    ad2Var3.B(zd2Var.d, zd2Var.e, zd2Var.f, zd2Var.g);
                                    z8 = true;
                                    od2Var.T(ad2Var3, true);
                                    od2Var.O(ad2Var3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + zd2Var.a);
                                case 3:
                                    ad2Var3.B(zd2Var.d, zd2Var.e, zd2Var.f, zd2Var.g);
                                    od2Var.a(ad2Var3);
                                    z8 = true;
                                    break;
                                case 4:
                                    ad2Var3.B(zd2Var.d, zd2Var.e, zd2Var.f, zd2Var.g);
                                    X(ad2Var3);
                                    z8 = true;
                                    break;
                                case 5:
                                    ad2Var3.B(zd2Var.d, zd2Var.e, zd2Var.f, zd2Var.g);
                                    od2Var.T(ad2Var3, true);
                                    od2Var.F(ad2Var3);
                                    z8 = true;
                                    break;
                                case 6:
                                    ad2Var3.B(zd2Var.d, zd2Var.e, zd2Var.f, zd2Var.g);
                                    od2Var.c(ad2Var3);
                                    z8 = true;
                                    break;
                                case 7:
                                    ad2Var3.B(zd2Var.d, zd2Var.e, zd2Var.f, zd2Var.g);
                                    od2Var.T(ad2Var3, true);
                                    od2Var.g(ad2Var3);
                                    z8 = true;
                                    break;
                                case 8:
                                    od2Var.V(null);
                                    z8 = true;
                                    break;
                                case 9:
                                    od2Var.V(ad2Var3);
                                    z8 = true;
                                    break;
                                case 10:
                                    od2Var.U(ad2Var3, zd2Var.h);
                                    z8 = true;
                                    break;
                            }
                        }
                    } else {
                        l10Var.c(1);
                        od2 od2Var2 = l10Var.p;
                        ArrayList arrayList5 = l10Var.a;
                        int size2 = arrayList5.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            zd2 zd2Var2 = (zd2) arrayList5.get(i12);
                            ad2 ad2Var4 = zd2Var2.b;
                            if (ad2Var4 != null) {
                                if (ad2Var4.R != null) {
                                    ad2Var4.e().a = false;
                                }
                                int i13 = l10Var.f;
                                if (ad2Var4.R != null || i13 != 0) {
                                    ad2Var4.e();
                                    ad2Var4.R.getClass();
                                }
                                ad2Var4.e();
                                ad2Var4.R.getClass();
                            }
                            switch (zd2Var2.a) {
                                case 1:
                                    ad2Var4.B(zd2Var2.d, zd2Var2.e, zd2Var2.f, zd2Var2.g);
                                    od2Var2.T(ad2Var4, false);
                                    od2Var2.a(ad2Var4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + zd2Var2.a);
                                case 3:
                                    ad2Var4.B(zd2Var2.d, zd2Var2.e, zd2Var2.f, zd2Var2.g);
                                    od2Var2.O(ad2Var4);
                                    break;
                                case 4:
                                    ad2Var4.B(zd2Var2.d, zd2Var2.e, zd2Var2.f, zd2Var2.g);
                                    od2Var2.F(ad2Var4);
                                    break;
                                case 5:
                                    ad2Var4.B(zd2Var2.d, zd2Var2.e, zd2Var2.f, zd2Var2.g);
                                    od2Var2.T(ad2Var4, false);
                                    X(ad2Var4);
                                    break;
                                case 6:
                                    ad2Var4.B(zd2Var2.d, zd2Var2.e, zd2Var2.f, zd2Var2.g);
                                    od2Var2.g(ad2Var4);
                                    break;
                                case 7:
                                    ad2Var4.B(zd2Var2.d, zd2Var2.e, zd2Var2.f, zd2Var2.g);
                                    od2Var2.T(ad2Var4, false);
                                    od2Var2.c(ad2Var4);
                                    break;
                                case 8:
                                    od2Var2.V(ad2Var4);
                                    break;
                                case 9:
                                    od2Var2.V(null);
                                    break;
                                case 10:
                                    od2Var2.U(ad2Var4, zd2Var2.i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                for (int i14 = i; i14 < i2; i14++) {
                    l10 l10Var2 = (l10) arrayList.get(i14);
                    if (zBooleanValue) {
                        for (int size3 = l10Var2.a.size() - 1; size3 >= 0; size3--) {
                            ad2 ad2Var5 = ((zd2) l10Var2.a.get(size3)).b;
                            if (ad2Var5 != null) {
                                f(ad2Var5).j();
                            }
                        }
                    } else {
                        Iterator it2 = l10Var2.a.iterator();
                        while (it2.hasNext()) {
                            ad2 ad2Var6 = ((zd2) it2.next()).b;
                            if (ad2Var6 != null) {
                                f(ad2Var6).j();
                            }
                        }
                    }
                }
                K(this.s, true);
                HashSet<aa1> hashSet = new HashSet();
                for (int i15 = i; i15 < i2; i15++) {
                    Iterator it3 = ((l10) arrayList.get(i15)).a.iterator();
                    while (it3.hasNext()) {
                        ad2 ad2Var7 = ((zd2) it3.next()).b;
                        if (ad2Var7 != null && (viewGroup = ad2Var7.O) != null) {
                            hashSet.add(aa1.d(viewGroup, E()));
                        }
                    }
                }
                for (aa1 aa1Var : hashSet) {
                    aa1Var.d = zBooleanValue;
                    synchronized (aa1Var.b) {
                        aa1Var.e();
                        aa1Var.e = false;
                        int size4 = aa1Var.b.size() - 1;
                        if (size4 >= 0) {
                            ((gs6) aa1Var.b.get(size4)).getClass();
                            throw null;
                        }
                    }
                    aa1Var.b();
                }
                for (int i16 = i; i16 < i2; i16++) {
                    l10 l10Var3 = (l10) arrayList.get(i16);
                    if (((Boolean) arrayList2.get(i16)).booleanValue() && l10Var3.r >= 0) {
                        l10Var3.r = -1;
                    }
                    l10Var3.getClass();
                }
                return;
            }
            l10 l10Var4 = (l10) arrayList.get(i7);
            boolean zBooleanValue2 = ((Boolean) arrayList2.get(i7)).booleanValue();
            ArrayList arrayList6 = this.K;
            if (zBooleanValue2) {
                z = z5;
                i3 = i7;
                z2 = z6;
                int i17 = 1;
                ArrayList arrayList7 = l10Var4.a;
                int size5 = arrayList7.size() - 1;
                while (size5 >= 0) {
                    zd2 zd2Var3 = (zd2) arrayList7.get(size5);
                    int i18 = zd2Var3.a;
                    if (i18 == i17) {
                        arrayList6.remove(zd2Var3.b);
                    } else if (i18 != 3) {
                        switch (i18) {
                            case 6:
                                arrayList6.add(zd2Var3.b);
                                break;
                            case 7:
                                arrayList6.remove(zd2Var3.b);
                                break;
                            case 8:
                                ad2Var = null;
                                break;
                            case 9:
                                ad2Var = zd2Var3.b;
                                break;
                            case 10:
                                zd2Var3.i = zd2Var3.h;
                                break;
                        }
                    } else {
                        arrayList6.add(zd2Var3.b);
                    }
                    size5--;
                    i17 = 1;
                }
            } else {
                ArrayList arrayList8 = l10Var4.a;
                int i19 = 0;
                while (i19 < arrayList8.size()) {
                    zd2 zd2Var4 = (zd2) arrayList8.get(i19);
                    int i20 = zd2Var4.a;
                    if (i20 != i8) {
                        z3 = z5;
                        if (i20 != 2) {
                            if (i20 == 3 || i20 == 6) {
                                arrayList6.remove(zd2Var4.b);
                                ad2 ad2Var8 = zd2Var4.b;
                                if (ad2Var8 == ad2Var) {
                                    arrayList8.add(i19, new zd2(9, ad2Var8));
                                    i19++;
                                    i5 = i7;
                                    z4 = z6;
                                    i4 = 1;
                                    ad2Var = null;
                                }
                            } else if (i20 == 7) {
                                i4 = 1;
                            } else if (i20 == 8) {
                                arrayList8.add(i19, new zd2(9, ad2Var, 0));
                                zd2Var4.c = true;
                                i19++;
                                ad2Var = zd2Var4.b;
                            }
                            i5 = i7;
                            z4 = z6;
                            i4 = 1;
                        } else {
                            ad2 ad2Var9 = zd2Var4.b;
                            int i21 = ad2Var9.H;
                            int size6 = arrayList6.size() - 1;
                            boolean z9 = false;
                            while (size6 >= 0) {
                                int i22 = size6;
                                ad2 ad2Var10 = (ad2) arrayList6.get(size6);
                                int i23 = i7;
                                if (ad2Var10.H != i21) {
                                    z6 = z6;
                                } else if (ad2Var10 == ad2Var9) {
                                    z6 = z6;
                                    z9 = true;
                                } else {
                                    if (ad2Var10 == ad2Var) {
                                        i6 = 0;
                                        arrayList8.add(i19, new zd2(9, ad2Var10, 0));
                                        i19++;
                                        ad2Var = null;
                                    } else {
                                        i6 = 0;
                                    }
                                    zd2 zd2Var5 = new zd2(3, ad2Var10, i6);
                                    zd2Var5.d = zd2Var4.d;
                                    zd2Var5.f = zd2Var4.f;
                                    zd2Var5.e = zd2Var4.e;
                                    zd2Var5.g = zd2Var4.g;
                                    arrayList8.add(i19, zd2Var5);
                                    arrayList6.remove(ad2Var10);
                                    i19++;
                                    ad2Var = ad2Var;
                                }
                                size6 = i22 - 1;
                                z6 = z6;
                                i7 = i23;
                            }
                            i5 = i7;
                            z4 = z6;
                            i4 = 1;
                            if (z9) {
                                arrayList8.remove(i19);
                                i19--;
                            } else {
                                zd2Var4.a = 1;
                                zd2Var4.c = true;
                                arrayList6.add(ad2Var9);
                            }
                        }
                        i19 += i4;
                        i8 = i4;
                        z5 = z3;
                        z6 = z4;
                        i7 = i5;
                    } else {
                        z3 = z5;
                        i4 = i8;
                    }
                    i5 = i7;
                    z4 = z6;
                    arrayList6.add(zd2Var4.b);
                    i19 += i4;
                    i8 = i4;
                    z5 = z3;
                    z6 = z4;
                    i7 = i5;
                }
                z = z5;
                i3 = i7;
                z2 = z6;
            }
            z6 = z2 || l10Var4.g;
            i7 = i3 + 1;
            z5 = z;
        }
    }
}
