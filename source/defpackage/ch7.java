package defpackage;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ch7 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public o47 r;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(ch7 ch7Var) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ch7Var != null) {
            if (!this.c && ch7Var.c) {
                this.b = ch7Var.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = ch7Var.h;
            }
            if (this.i == -1) {
                this.i = ch7Var.i;
            }
            if (this.a == null && (str = ch7Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = ch7Var.f;
            }
            if (this.g == -1) {
                this.g = ch7Var.g;
            }
            if (this.n == -1) {
                this.n = ch7Var.n;
            }
            if (this.o == null && (alignment2 = ch7Var.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = ch7Var.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = ch7Var.q;
            }
            if (this.j == -1) {
                this.j = ch7Var.j;
                this.k = ch7Var.k;
            }
            if (this.r == null) {
                this.r = ch7Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = ch7Var.s;
            }
            if (!this.e && ch7Var.e) {
                this.d = ch7Var.d;
                this.e = true;
            }
            if (this.m != -1 || (i = ch7Var.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
