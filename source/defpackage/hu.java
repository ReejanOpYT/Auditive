package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hu extends dy0 {
    public String i;
    public String m;
    public String n;
    public Object o;
    public Object p;
    public cn4 q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ lu t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu(lu luVar, dy0 dy0Var) {
        super(dy0Var);
        this.t = luVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Integer.MIN_VALUE;
        return this.t.m(null, null, null, this);
    }
}
