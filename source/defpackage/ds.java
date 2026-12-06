package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ds {
    public final uk6 a;
    public final uk6 b;
    public long c;
    public cs d;

    public ds() {
        uk6 uk6VarE = m35.e(1, 5, null);
        this.a = uk6VarE;
        this.b = uk6VarE;
    }

    public final void a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        String string = wv6.I0(str).toString();
        if (wv6.f0(string)) {
            return;
        }
        String string2 = wv6.I0(str2).toString();
        if (str3 == null || wv6.f0(str3)) {
            str3 = null;
        }
        as asVar = new as(string, string2, str3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!asVar.equals(this.d) || jCurrentTimeMillis - this.c >= 600) {
            this.c = jCurrentTimeMillis;
            this.d = asVar;
            this.a.f(asVar);
        }
    }

    public final void b(String str, String str2) {
        str.getClass();
        String string = wv6.I0(str).toString();
        if (wv6.f0(string)) {
            return;
        }
        if (str2 == null || wv6.f0(str2)) {
            str2 = null;
        }
        bs bsVar = new bs(string, str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!bsVar.equals(this.d) || jCurrentTimeMillis - this.c >= 600) {
            this.c = jCurrentTimeMillis;
            this.d = bsVar;
            this.a.f(bsVar);
        }
    }
}
