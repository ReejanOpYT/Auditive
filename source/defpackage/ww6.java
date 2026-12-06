package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ww6 extends uk6 implements gu6 {
    @Override // defpackage.gu6
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.s;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.t + ((long) ((int) ((p() + ((long) this.v)) - this.t)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i) {
        synchronized (this) {
            Object[] objArr = this.s;
            objArr.getClass();
            f(Integer.valueOf(((Number) objArr[((int) ((this.t + ((long) ((int) ((p() + ((long) this.v)) - this.t)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
