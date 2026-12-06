package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class op0 extends AbstractMap implements Serializable {
    public static final Object u = new Object();
    public transient Object i;
    public transient int[] m;
    public transient Object[] n;
    public transient Object[] o;
    public transient int p;
    public transient int q;
    public transient mp0 r;
    public transient mp0 s;
    public transient b2 t;

    public static op0 a(int i) {
        op0 op0Var = new op0();
        if (i >= 0) {
            op0Var.p = ad1.g(i, 1);
            return op0Var;
        }
        ed0.j("Expected size must be >= 0");
        return null;
    }

    public final Map b() {
        Object obj = this.i;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int c() {
        return (1 << (this.p & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.p += 32;
        Map mapB = b();
        if (mapB != null) {
            this.p = ad1.g(size(), 3);
            mapB.clear();
            this.i = null;
            this.q = 0;
            return;
        }
        Arrays.fill(i(), 0, this.q, (Object) null);
        Arrays.fill(j(), 0, this.q, (Object) null);
        Object obj = this.i;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(h(), 0, this.q, 0);
        this.q = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return d(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i = 0; i < this.q; i++) {
            if (be1.T(obj, j()[i])) {
                return true;
            }
        }
        return false;
    }

    public final int d(Object obj) {
        if (f()) {
            return -1;
        }
        int iH0 = pd1.h0(obj);
        int iC = c();
        Object obj2 = this.i;
        Objects.requireNonNull(obj2);
        int iH = m35.H(iH0 & iC, obj2);
        if (iH == 0) {
            return -1;
        }
        int i = ~iC;
        int i2 = iH0 & i;
        do {
            int i3 = iH - 1;
            int i4 = h()[i3];
            if ((i4 & i) == i2 && be1.T(obj, i()[i3])) {
                return i3;
            }
            iH = i4 & iC;
        } while (iH != 0);
        return -1;
    }

    public final void e(int i, int i2) {
        Object obj = this.i;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        Object[] objArrI = i();
        Object[] objArrJ = j();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrI[i] = null;
            objArrJ[i] = null;
            iArrH[i] = 0;
            return;
        }
        Object obj2 = objArrI[i3];
        objArrI[i] = obj2;
        objArrJ[i] = objArrJ[i3];
        objArrI[i3] = null;
        objArrJ[i3] = null;
        iArrH[i] = iArrH[i3];
        iArrH[i3] = 0;
        int iH0 = pd1.h0(obj2) & i2;
        int iH = m35.H(iH0, obj);
        if (iH == size) {
            m35.I(obj, iH0, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrH[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrH[i4] = m35.x(i5, i + 1, i2);
                return;
            }
            iH = i6;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        mp0 mp0Var = this.s;
        if (mp0Var != null) {
            return mp0Var;
        }
        mp0 mp0Var2 = new mp0(this, (byte) 0);
        this.s = mp0Var2;
        return mp0Var2;
    }

    public final boolean f() {
        return this.i == null;
    }

    public final Object g(Object obj) {
        if (!f()) {
            int iC = c();
            Object obj2 = this.i;
            Objects.requireNonNull(obj2);
            int iE = m35.E(obj, null, iC, obj2, h(), i(), null);
            if (iE != -1) {
                Object obj3 = j()[iE];
                e(iE, iC);
                this.q--;
                this.p += 32;
                return obj3;
            }
        }
        return u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int iD = d(obj);
        if (iD == -1) {
            return null;
        }
        return j()[iD];
    }

    public final int[] h() {
        int[] iArr = this.m;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] i() {
        Object[] objArr = this.n;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.o;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int k(int i, int i2, int i3, int i4) {
        Object objN = m35.n(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            m35.I(objN, i3 & i5, i4 + 1);
        }
        Object obj = this.i;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = m35.H(i6, obj);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrH[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iH2 = m35.H(i10, objN);
                m35.I(objN, i10, iH);
                iArrH[i7] = m35.x(i9, iH2, i5);
                iH = i8 & i;
            }
        }
        this.i = objN;
        this.p = m35.x(this.p, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        mp0 mp0Var = this.r;
        if (mp0Var != null) {
            return mp0Var;
        }
        mp0 mp0Var2 = new mp0(this, (byte) 1);
        this.r = mp0Var2;
        return mp0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102 A[LOOP:1: B:43:0x00eb->B:46:0x0102, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6 A[EDGE_INSN: B:67:0x00e6->B:41:0x00e6 BREAK  A[LOOP:1: B:43:0x00eb->B:46:0x0102], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0100 -> B:41:0x00e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r22, java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op0.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        Object objG = g(obj);
        if (objG == u) {
            return null;
        }
        return objG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapB = b();
        return mapB != null ? mapB.size() : this.q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        b2 b2Var = this.t;
        if (b2Var != null) {
            return b2Var;
        }
        b2 b2Var2 = new b2(this, (byte) 1);
        this.t = b2Var2;
        return b2Var2;
    }
}
