package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kz implements zu4 {
    public static final kz a = new kz();
    public static final u42 b = u42.a("requestTimeMs");
    public static final u42 c = u42.a("requestUptimeMs");
    public static final u42 d = u42.a("clientInfo");
    public static final u42 e = u42.a("logSource");
    public static final u42 f = u42.a("logSourceName");
    public static final u42 g = u42.a("logEvent");
    public static final u42 h = u42.a("qosTier");

    @Override // defpackage.zt1
    public final void a(Object obj, Object obj2) {
        it3 it3Var = (it3) obj;
        av4 av4Var = (av4) obj2;
        av4Var.d(b, ((f00) it3Var).a);
        f00 f00Var = (f00) it3Var;
        av4Var.d(c, f00Var.b);
        av4Var.a(d, f00Var.c);
        av4Var.a(e, f00Var.d);
        av4Var.a(f, f00Var.e);
        av4Var.a(g, f00Var.f);
        av4Var.a(h, tn5.i);
    }
}
