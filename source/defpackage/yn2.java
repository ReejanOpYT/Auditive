package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yn2 {
    public int A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public xu5 F;
    public int G;
    public final ff0 a;
    public final ef0 b;
    public final RenderNode c;
    public long d;
    public Paint e;
    public Matrix f;
    public boolean g;
    public float h;
    public int i;
    public zn0 j;
    public long k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public int x;
    public int y;
    public int z;

    public yn2() {
        ff0 ff0Var = new ff0();
        ef0 ef0Var = new ef0();
        this.a = ff0Var;
        this.b = ef0Var;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.c = renderNode;
        this.d = 0L;
        renderNode.setClipToBounds(false);
        b(renderNode, 0);
        this.h = 1.0f;
        this.i = 3;
        this.k = 9205357640488583168L;
        this.l = 1.0f;
        this.m = 1.0f;
        long j = vn0.b;
        this.q = j;
        this.r = j;
        this.v = 8.0f;
        this.G = 0;
    }

    public final void a() {
        boolean z = this.w;
        boolean z2 = false;
        boolean z3 = z && !this.g;
        if (z && this.g) {
            z2 = true;
        }
        boolean z4 = this.B;
        RenderNode renderNode = this.c;
        if (z3 != z4) {
            this.B = z3;
            renderNode.setClipToBounds(z3);
        }
        if (z2 != this.C) {
            this.C = z2;
            renderNode.setClipToOutline(z2);
        }
    }

    public final void b(RenderNode renderNode, int i) {
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, this.e);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        Paint paint = this.e;
        if (i == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void c() {
        int i = this.G;
        RenderNode renderNode = this.c;
        if (i != 1 && this.i == 3 && this.j == null && this.F == null) {
            b(renderNode, i);
        } else {
            b(renderNode, 1);
        }
    }

    public final void d() {
        long j = this.k;
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.c;
        if (j2 == 9205357640488583168L) {
            renderNode.setPivotX((Float.intBitsToFloat((int) (this.d >> 32)) / 2.0f) + this.x);
            renderNode.setPivotY((Float.intBitsToFloat((int) (this.d & 4294967295L)) / 2.0f) + this.y);
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)) + this.x);
            renderNode.setPivotY(Float.intBitsToFloat((int) (this.k & 4294967295L)) + this.y);
        }
    }

    public final void e() {
        int i = this.D;
        this.c.setPosition(i - this.x, this.E - this.y, i + ((int) Float.intBitsToFloat((int) (this.d >> 32))) + this.z, this.E + ((int) Float.intBitsToFloat((int) (this.d & 4294967295L))) + this.A);
    }
}
