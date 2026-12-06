package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iv1 extends bh5 {
    public final ra6 l;
    public final lz6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv1(String str, int i) {
        super(str, null, i);
        str.getClass();
        this.l = ra6.e;
        this.m = new lz6(new tu0(i, str, this));
    }

    @Override // defpackage.bh5, kotlinx.serialization.descriptors.SerialDescriptor
    public final pd1 e() {
        return this.l;
    }

    @Override // defpackage.bh5
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        return serialDescriptor.e() == ra6.e && ua3.m(this.a, serialDescriptor.a()) && ua3.m(ta3.r(this), ta3.r(serialDescriptor));
    }

    @Override // defpackage.bh5
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        f1 f1Var = new f1(this);
        int iHashCode2 = 1;
        while (f1Var.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) f1Var.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.bh5, kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor i(int i) {
        return ((SerialDescriptor[]) this.m.getValue())[i];
    }

    @Override // defpackage.bh5
    public final String toString() {
        return on0.s0(new rr(this, (byte) 3), ", ", this.a + '(', ")", null, 56);
    }
}
