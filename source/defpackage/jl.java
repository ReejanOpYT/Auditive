package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jl implements fu6 {
    public final fh7 i;
    public final r35 m;
    public ol n;
    public long o;
    public long p;
    public boolean q;

    public jl(fh7 fh7Var, Object obj, ol olVar, long j, long j2, boolean z) {
        ol olVarQ;
        this.i = fh7Var;
        this.m = jm6.k(obj);
        if (olVar != null) {
            olVarQ = o90.q(olVar);
        } else {
            olVarQ = (ol) fh7Var.a.invoke(obj);
            olVarQ.d();
        }
        this.n = olVarQ;
        this.o = j;
        this.p = j2;
        this.q = z;
    }

    public final Object a() {
        return this.i.b.invoke(this.n);
    }

    @Override // defpackage.fu6
    public final Object getValue() {
        return this.m.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.m.getValue() + ", velocity=" + a() + ", isRunning=" + this.q + ", lastFrameTimeNanos=" + this.o + ", finishedTimeNanos=" + this.p + ")";
    }

    public /* synthetic */ jl(fh7 fh7Var, Object obj, ol olVar, int i) {
        this(fh7Var, obj, (i & 4) != 0 ? null : olVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
