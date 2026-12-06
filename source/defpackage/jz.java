package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jz implements zu4 {
    public static final jz a = new jz();
    public static final u42 b = u42.a("eventTimeMs");
    public static final u42 c = u42.a("eventCode");
    public static final u42 d = u42.a("eventUptimeMs");
    public static final u42 e = u42.a("sourceExtension");
    public static final u42 f = u42.a("sourceExtensionJsonProto3");
    public static final u42 g = u42.a("timezoneOffsetSeconds");
    public static final u42 h = u42.a("networkConnectionInfo");

    @Override // defpackage.zt1
    public final void a(Object obj, Object obj2) {
        bt3 bt3Var = (bt3) obj;
        av4 av4Var = (av4) obj2;
        av4Var.d(b, ((e00) bt3Var).a);
        e00 e00Var = (e00) bt3Var;
        av4Var.a(c, e00Var.b);
        av4Var.d(d, e00Var.c);
        av4Var.a(e, e00Var.d);
        av4Var.a(f, e00Var.e);
        av4Var.d(g, e00Var.f);
        av4Var.a(h, e00Var.g);
    }
}
