package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x28 extends uj7 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x28(Unsafe unsafe, byte b) {
        super(unsafe, (byte) 2);
        this.c = b;
    }

    @Override // defpackage.uj7
    public final void k(long j, Object obj, byte b) {
        switch (this.c) {
            case 0:
                if (!y28.g) {
                    y28.d(j, obj, b);
                } else {
                    y28.c(j, obj, b);
                }
                break;
            default:
                if (!y28.g) {
                    y28.d(j, obj, b);
                } else {
                    y28.c(j, obj, b);
                }
                break;
        }
    }

    @Override // defpackage.uj7
    public final boolean l(long j, Object obj) {
        switch (this.c) {
            case 0:
                return y28.g ? y28.k(j, obj) : y28.l(j, obj);
            default:
                return y28.g ? y28.k(j, obj) : y28.l(j, obj);
        }
    }

    @Override // defpackage.uj7
    public final void m(Object obj, long j, boolean z) {
        switch (this.c) {
            case 0:
                if (!y28.g) {
                    y28.d(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    y28.c(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!y28.g) {
                    y28.d(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    y28.c(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.uj7
    public final float n(long j, Object obj) {
        byte b = this.c;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // defpackage.uj7
    public final void o(Object obj, long j, float f) {
        byte b = this.c;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.uj7
    public final double p(long j, Object obj) {
        byte b = this.c;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // defpackage.uj7
    public final void q(Object obj, long j, double d) {
        switch (this.c) {
            case 0:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.b.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }
}
