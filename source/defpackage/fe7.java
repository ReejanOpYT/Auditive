package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class fe7 {
    public HashSet A;
    public int e;
    public int f;
    public int g;
    public int h;
    public m23 l;
    public int m;
    public m23 n;
    public int o;
    public int p;
    public int q;
    public m23 r;
    public ee7 s;
    public m23 t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public HashMap z;
    public int a = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    public int b = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    public int c = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    public int d = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    public int i = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    public int j = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
    public boolean k = true;

    public fe7() {
        j23 j23Var = m23.m;
        rt5 rt5Var = rt5.p;
        this.l = rt5Var;
        this.m = 0;
        this.n = rt5Var;
        this.o = 0;
        this.p = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        this.q = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        this.r = rt5Var;
        this.s = ee7.o;
        this.t = rt5Var;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = new HashMap();
        this.A = new HashSet();
    }

    public final void a(ge7 ge7Var) {
        this.a = ge7Var.i;
        this.b = ge7Var.m;
        this.c = ge7Var.n;
        this.d = ge7Var.o;
        this.e = ge7Var.p;
        this.f = ge7Var.q;
        this.g = ge7Var.r;
        this.h = ge7Var.s;
        this.i = ge7Var.t;
        this.j = ge7Var.u;
        this.k = ge7Var.v;
        this.l = ge7Var.w;
        this.m = ge7Var.x;
        this.n = ge7Var.y;
        this.o = ge7Var.z;
        this.p = ge7Var.A;
        this.q = ge7Var.B;
        this.r = ge7Var.C;
        this.s = ge7Var.D;
        this.t = ge7Var.E;
        this.u = ge7Var.F;
        this.v = ge7Var.G;
        this.w = ge7Var.H;
        this.x = ge7Var.I;
        this.y = ge7Var.J;
        this.A = new HashSet(ge7Var.L);
        this.z = new HashMap(ge7Var.K);
    }

    public fe7 b(int i, int i2) {
        this.i = i;
        this.j = i2;
        this.k = true;
        return this;
    }
}
