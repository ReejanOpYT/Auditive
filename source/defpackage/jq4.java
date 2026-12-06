package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jq4 {
    public final j a;
    public boolean b;
    public int c;
    public String d;
    public boolean e;
    public boolean f;

    public jq4() {
        j jVar = new j();
        jVar.b = -1;
        jVar.c = -1;
        this.a = jVar;
        this.c = -1;
    }

    public final void a(int i) {
        this.c = i;
        this.e = false;
    }

    public final void b(String str) {
        if (wv6.f0(str)) {
            ed0.j("Cannot pop up to an empty route");
        } else {
            this.d = str;
            this.e = false;
        }
    }
}
