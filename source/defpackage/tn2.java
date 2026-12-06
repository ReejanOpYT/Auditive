package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tn2 {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public RectF B;
    public final yn2 a;
    public Outline f;
    public float j;
    public a05 k;
    public n45 l;
    public wg m;
    public boolean n;
    public ef0 o;
    public pg p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;
    public jc1 b = f18.p;
    public th3 c = th3.i;
    public sf2 d = h5.C;
    public final zj e = new zj((Object) this, (byte) 7);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final sc0 r = new sc0();

    static {
        ua3.m(Build.FINGERPRINT, "robolectric");
    }

    public tn2(yn2 yn2Var) {
        this.a = yn2Var;
        yn2Var.w = false;
        yn2Var.a();
        this.t = 0L;
        this.u = 0L;
        this.z = 9205357640488583168L;
    }

    public final void a() {
        yn2 yn2Var = this.a;
        RenderNode renderNode = yn2Var.c;
        if (this.g) {
            boolean z = this.A;
            if (z || yn2Var.p > 0.0f) {
                n45 n45Var = this.l;
                if (n45Var != null) {
                    RectF rectF = this.B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.B = rectF;
                    }
                    boolean z2 = n45Var instanceof wg;
                    if (!z2) {
                        ed0.h("Unable to obtain android.graphics.Path");
                        return;
                    }
                    Path path = ((wg) n45Var).a;
                    path.computeBounds(rectF, false);
                    Outline outline = this.f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f = outline;
                    }
                    if (Build.VERSION.SDK_INT >= 30) {
                        r3.o(outline, n45Var);
                    } else {
                        if (!z2) {
                            ed0.h("Unable to obtain android.graphics.Path");
                            return;
                        }
                        outline.setConvexPath(path);
                    }
                    outline.offset(this.v, this.w);
                    this.n = !outline.canClip();
                    this.l = n45Var;
                    outline.setAlpha(yn2Var.h);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    yn2Var.g = true;
                    yn2Var.a();
                    if (this.n && this.A) {
                        yn2Var.w = false;
                        yn2Var.a();
                        renderNode.discardDisplayList();
                    } else {
                        yn2Var.w = this.A;
                        yn2Var.a();
                    }
                } else {
                    yn2Var.w = z;
                    yn2Var.a();
                    Outline outline2 = this.f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f = outline2;
                    }
                    Outline outline3 = outline2;
                    long jP0 = ec1.p0(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        jP0 = j2;
                    }
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    int i3 = (int) (jP0 >> 32);
                    int i4 = (int) (jP0 & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), this.j);
                    outline3.setAlpha(yn2Var.h);
                    Math.round(Float.intBitsToFloat(i3));
                    Math.round(Float.intBitsToFloat(i4));
                    renderNode.setOutline(outline3);
                    yn2Var.g = true;
                    yn2Var.a();
                }
            } else {
                yn2Var.w = false;
                yn2Var.a();
                renderNode.setOutline(null);
                yn2Var.g = false;
                yn2Var.a();
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            sc0 sc0Var = this.r;
            tn2 tn2Var = (tn2) sc0Var.m;
            if (tn2Var != null) {
                tn2Var.q--;
                tn2Var.b();
                sc0Var.m = null;
            }
            km4 km4Var = (km4) sc0Var.o;
            if (km4Var != null) {
                Object[] objArr = km4Var.b;
                long[] jArr = km4Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    tn2 tn2Var2 = (tn2) objArr[(i << 3) + i3];
                                    tn2Var2.q--;
                                    tn2Var2.b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                km4Var.b();
            }
            this.a.c.discardDisplayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void c(ep1 ep1Var) {
        sc0 sc0Var = this.r;
        sc0Var.n = (tn2) sc0Var.m;
        km4 km4Var = (km4) sc0Var.o;
        if (km4Var != null && km4Var.h()) {
            km4 km4Var2 = (km4) sc0Var.p;
            if (km4Var2 == null) {
                km4 km4Var3 = q26.a;
                km4Var2 = new km4();
                sc0Var.p = km4Var2;
            }
            km4Var2.j(km4Var);
            km4Var.b();
        }
        sc0Var.i = true;
        this.d.invoke(ep1Var);
        sc0Var.i = false;
        tn2 tn2Var = (tn2) sc0Var.n;
        if (tn2Var != null) {
            tn2Var.q--;
            tn2Var.b();
        }
        km4 km4Var4 = (km4) sc0Var.p;
        if (km4Var4 == null || !km4Var4.h()) {
            return;
        }
        Object[] objArr = km4Var4.b;
        long[] jArr = km4Var4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            tn2 tn2Var2 = (tn2) objArr[(i << 3) + i3];
                            tn2Var2.q--;
                            tn2Var2.b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        km4Var4.b();
    }

    public final a05 d() {
        a05 yz4Var;
        a05 a05Var = this.k;
        n45 n45Var = this.l;
        if (a05Var != null) {
            return a05Var;
        }
        if (n45Var != null) {
            xz4 xz4Var = new xz4(n45Var);
            this.k = xz4Var;
            return xz4Var;
        }
        long jP0 = ec1.p0(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jP0 = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jP0 >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jP0 & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            yz4Var = new zz4(ob1.g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f)))));
        } else {
            yz4Var = new yz4(new tr5(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = yz4Var;
        return yz4Var;
    }

    public final void e(jc1 jc1Var, th3 th3Var, long j, sf2 sf2Var) {
        if (!j83.a(this.u, j)) {
            this.u = j;
            k(this.t, j);
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = jc1Var;
        this.c = th3Var;
        this.d = sf2Var;
        f();
    }

    public final void f() {
        jc1 jc1Var = this.b;
        th3 th3Var = this.c;
        yn2 yn2Var = this.a;
        ef0 ef0Var = yn2Var.b;
        RenderNode renderNode = yn2Var.c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        float f = yn2Var.x;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(yn2Var.y)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        try {
            ff0 ff0Var = yn2Var.a;
            cd cdVar = ff0Var.a;
            Canvas canvas = cdVar.a;
            cdVar.a = recordingCanvasBeginRecording;
            dm0 dm0Var = ef0Var.m;
            dm0Var.r0(jc1Var);
            dm0Var.s0(th3Var);
            dm0Var.n = this;
            dm0Var.t0(yn2Var.d);
            dm0Var.q0(cdVar);
            float f2 = yn2Var.x;
            zj zjVar = this.e;
            if (f2 > 0.0f || yn2Var.y > 0.0f) {
                int i = (int) (jFloatToRawIntBits >> 32);
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                cdVar.o(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                zjVar.invoke(ef0Var);
                cdVar.o(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            } else {
                zjVar.invoke(ef0Var);
            }
            ff0Var.a.a = canvas;
        } finally {
            renderNode.endRecording();
        }
    }

    public final void g(float f) {
        yn2 yn2Var = this.a;
        if (yn2Var.h == f) {
            return;
        }
        yn2Var.h = f;
        yn2Var.c.setAlpha(f);
    }

    public final void h(int i) {
        yn2 yn2Var = this.a;
        if (yn2Var.i == i) {
            return;
        }
        yn2Var.i = i;
        Paint paint = yn2Var.e;
        if (paint == null) {
            paint = new Paint();
            yn2Var.e = paint;
        }
        paint.setBlendMode(j90.Y(i));
        yn2Var.c();
    }

    public final void i(int i) {
        yn2 yn2Var = this.a;
        if (yn2Var.G == i) {
            return;
        }
        yn2Var.G = i;
        yn2Var.c();
    }

    public final void j(long j) {
        if (pv4.b(this.z, j)) {
            return;
        }
        this.z = j;
        yn2 yn2Var = this.a;
        yn2Var.k = j;
        yn2Var.d();
    }

    public final void k(long j, long j2) {
        yn2 yn2Var = this.a;
        RenderNode renderNode = yn2Var.c;
        yn2Var.D = (int) (j >> 32);
        yn2Var.E = (int) (j & 4294967295L);
        boolean zA = en6.a(yn2Var.d, ec1.p0(j2));
        yn2Var.d = ec1.p0(j2);
        yn2Var.e();
        if (zA || !pv4.b(yn2Var.k, 9205357640488583168L)) {
            return;
        }
        renderNode.setPivotX((((int) (j2 >> 32)) / 2.0f) + yn2Var.x);
        renderNode.setPivotY((((int) (j2 & 4294967295L)) / 2.0f) + yn2Var.y);
    }

    public final void l(xu5 xu5Var) {
        yn2 yn2Var = this.a;
        if (ua3.m(yn2Var.F, xu5Var)) {
            return;
        }
        yn2Var.F = xu5Var;
        if (Build.VERSION.SDK_INT >= 31) {
            se.w(yn2Var.c, xu5Var);
        }
    }

    public final void m(float f, long j, long j2) {
        float f2 = this.v;
        long jE = pv4.e(j, (((long) Float.floatToRawIntBits(this.w)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
        if (pv4.b(this.h, jE) && en6.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = jE;
        this.i = j2;
        this.j = f;
        a();
    }
}
