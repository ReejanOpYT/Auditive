package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import java.io.FileNotFoundException;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lo0 implements sh1, m90, cg2, hq3, iq3, aq1, mr1 {
    public final /* synthetic */ byte i;

    public static /* synthetic */ void i() {
        throw new IllegalStateException();
    }

    public static void j(int i) {
        throw new gj7(gn4.l(i, "An unknown field for index "));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(int i, int i2, String str) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    public static /* synthetic */ void l(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void n() {
        throw new dq0();
    }

    public static /* synthetic */ void o(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    @Override // defpackage.aq1
    public void a() {
    }

    @Override // defpackage.cg2
    public Object apply(Object obj) {
        switch (this.i) {
            case 9:
                long j = ((y11) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            default:
                return new a61((qz6) obj);
        }
    }

    @Override // defpackage.mr1
    public float b(float f) {
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    @Override // defpackage.m90
    public n90 c(Bundle bundle) {
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        boolean z;
        CharSequence charSequence = bundle.getCharSequence(v11.C);
        CharSequence charSequence2 = charSequence != null ? charSequence : null;
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(v11.D);
        Layout.Alignment alignment2 = alignment != null ? alignment : null;
        Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(v11.E);
        Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
        Bitmap bitmap = (Bitmap) bundle.getParcelable(v11.F);
        Bitmap bitmap2 = bitmap != null ? bitmap : null;
        String str = v11.G;
        if (bundle.containsKey(str)) {
            String str2 = v11.H;
            if (bundle.containsKey(str2)) {
                f = bundle.getFloat(str);
                i = bundle.getInt(str2);
            } else {
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
            }
        } else {
            f = -3.4028235E38f;
            i = Integer.MIN_VALUE;
        }
        String str3 = v11.I;
        int i4 = bundle.containsKey(str3) ? bundle.getInt(str3) : Integer.MIN_VALUE;
        String str4 = v11.J;
        float f3 = bundle.containsKey(str4) ? bundle.getFloat(str4) : -3.4028235E38f;
        String str5 = v11.K;
        int i5 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
        String str6 = v11.M;
        if (bundle.containsKey(str6)) {
            String str7 = v11.L;
            if (bundle.containsKey(str7)) {
                float f4 = bundle.getFloat(str6);
                i2 = bundle.getInt(str7);
                f2 = f4;
            } else {
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
            }
        } else {
            f2 = -3.4028235E38f;
            i2 = Integer.MIN_VALUE;
        }
        String str8 = v11.N;
        float f5 = bundle.containsKey(str8) ? bundle.getFloat(str8) : -3.4028235E38f;
        String str9 = v11.O;
        float f6 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
        String str10 = v11.P;
        if (bundle.containsKey(str10)) {
            i3 = bundle.getInt(str10);
            z = true;
        } else {
            i3 = -16777216;
            z = false;
        }
        int i6 = i3;
        boolean z2 = !bundle.getBoolean(v11.Q, false) ? false : z;
        String str11 = v11.R;
        int i7 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
        String str12 = v11.S;
        return new v11(charSequence2, alignment2, alignment4, bitmap2, f, i, i4, f3, i5, i2, f2, f5, f6, z2, i6, i7, bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f);
    }

    @Override // defpackage.iq3
    public void d(Object obj, c72 c72Var) {
    }

    @Override // defpackage.sh1
    public double e(double d) {
        switch (this.i) {
            case 0:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.04045d ? Math.pow((0.9478672985781991d * d2) + 0.05213270142180095d, 2.4d) : d2 * 0.07739938080495357d, d);
            case 1:
                float[] fArr = mo0.a;
                return mo0.b(mo0.c, d);
            case 2:
                float[] fArr2 = mo0.a;
                return mo0.a(mo0.c, d);
            case 3:
                float[] fArr3 = mo0.a;
                return mo0.d(mo0.d, d);
            default:
                float[] fArr4 = mo0.a;
                return mo0.c(mo0.d, d);
        }
    }

    public Constructor f() {
        switch (this.i) {
            case 13:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(j02.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(j02.class).getConstructor(null);
        }
    }

    @Override // defpackage.hq3
    public void invoke(Object obj) {
        switch (this.i) {
            case 10:
                break;
            case 11:
                break;
            case 24:
                ((y85) obj).b(new zx1(2, new dq0("Player release timed out."), 1003));
                break;
            default:
                break;
        }
    }

    public /* synthetic */ lo0(byte b) {
        this.i = b;
    }
}
