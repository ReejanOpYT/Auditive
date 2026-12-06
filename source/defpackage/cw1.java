package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cw1 extends nz0 {
    public static final /* synthetic */ int q = 0;
    public long n;
    public boolean o;
    public hr p;

    @Override // defpackage.nz0
    public final nz0 h0(int i) {
        zc1.g(1);
        return this;
    }

    public final void i0(boolean z) {
        long j = this.n - (z ? 4294967296L : 1L);
        this.n = j;
        if (j <= 0 && this.o) {
            shutdown();
        }
    }

    public final void j0(rg1 rg1Var) {
        hr hrVar = this.p;
        if (hrVar == null) {
            hrVar = new hr();
            this.p = hrVar;
        }
        hrVar.addLast(rg1Var);
    }

    public final void k0(boolean z) {
        this.n = (z ? 4294967296L : 1L) + this.n;
        if (z) {
            return;
        }
        this.o = true;
    }

    public abstract long l0();

    public final boolean m0() {
        hr hrVar = this.p;
        if (hrVar == null) {
            return false;
        }
        rg1 rg1Var = (rg1) (hrVar.isEmpty() ? null : hrVar.removeFirst());
        if (rg1Var == null) {
            return false;
        }
        rg1Var.run();
        return true;
    }

    public abstract void shutdown();
}
