package defpackage;

import android.media.AudioMixerAttributes;
import android.os.Bundle;
import com.metrolist.innertubex.sabr.SabrFailureKind;
import com.metrolist.innertubex.sabr.SabrProtocolException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hs6 implements m90, yp7 {
    public final /* synthetic */ byte i;

    public /* synthetic */ hs6(byte b) {
        this.i = b;
    }

    public static /* bridge */ /* synthetic */ AudioMixerAttributes b(Object obj) {
        return (AudioMixerAttributes) obj;
    }

    public static /* synthetic */ void e() {
        throw new AssertionError();
    }

    public static /* synthetic */ void f(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    public static /* synthetic */ void h(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void i(String str, SabrFailureKind sabrFailureKind, Integer num, int i) {
        throw new SabrProtocolException(str, sabrFailureKind, num, i, null);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void k(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void l() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void m(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void n(String str) throws ParsingException {
        throw new ParsingException(str);
    }

    @Override // defpackage.yp7
    public ye7 a(ul ulVar) {
        return new ye7(ulVar, rv4.a);
    }

    @Override // defpackage.m90
    public n90 c(Bundle bundle) {
        rt5 rt5VarV;
        switch (this.i) {
            case 3:
                l5.f(bundle.getInt(yo5.i, -1) == 2);
                int i = bundle.getInt(vt6.p, 5);
                float f = bundle.getFloat(vt6.q, -1.0f);
                return f == -1.0f ? new vt6(i) : new vt6(i, f);
            case 4:
            case 5:
            case 6:
            case 8:
            default:
                hs6 hs6Var = pd7.s;
                Bundle bundle2 = bundle.getBundle(ne7.q);
                bundle2.getClass();
                pd7 pd7Var = (pd7) hs6Var.c(bundle2);
                int[] intArray = bundle.getIntArray(ne7.r);
                int i2 = pd7Var.i;
                int[] iArr = new int[i2];
                if (intArray == null) {
                    intArray = iArr;
                }
                boolean[] booleanArray = bundle.getBooleanArray(ne7.s);
                boolean[] zArr = new boolean[i2];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new ne7(pd7Var, bundle.getBoolean(ne7.t, false), intArray, booleanArray);
            case 7:
                l5.f(bundle.getInt(yo5.i, -1) == 3);
                return bundle.getBoolean(h97.p, false) ? new h97(bundle.getBoolean(h97.q, false)) : new h97();
            case 9:
                int i3 = bundle.getInt(s97.s, 0);
                long j = bundle.getLong(s97.t, -9223372036854775807L);
                long j2 = bundle.getLong(s97.u, 0L);
                boolean z = bundle.getBoolean(s97.v, false);
                Bundle bundle3 = bundle.getBundle(s97.w);
                m6 m6Var = bundle3 != null ? (m6) m6.w.c(bundle3) : m6.q;
                s97 s97Var = new s97();
                s97Var.i(null, null, i3, j, j2, m6Var, z);
                return s97Var;
            case 10:
                Bundle bundle4 = bundle.getBundle(t97.F);
                e54 e54Var = bundle4 != null ? (e54) e54.y.c(bundle4) : e54.r;
                long j3 = bundle.getLong(t97.G, -9223372036854775807L);
                long j4 = bundle.getLong(t97.H, -9223372036854775807L);
                long j5 = bundle.getLong(t97.I, -9223372036854775807L);
                boolean z2 = bundle.getBoolean(t97.J, false);
                boolean z3 = bundle.getBoolean(t97.K, false);
                Bundle bundle5 = bundle.getBundle(t97.L);
                x44 x44Var = bundle5 != null ? (x44) x44.w.c(bundle5) : null;
                boolean z4 = bundle.getBoolean(t97.M, false);
                long j6 = bundle.getLong(t97.N, 0L);
                long j7 = bundle.getLong(t97.O, -9223372036854775807L);
                int i4 = bundle.getInt(t97.P, 0);
                int i5 = bundle.getInt(t97.Q, 0);
                long j8 = bundle.getLong(t97.R, 0L);
                t97 t97Var = new t97();
                t97Var.b(t97.D, e54Var, null, j3, j4, j5, z2, z3, x44Var, j6, j7, i4, i5, j8);
                t97Var.w = z4;
                return t97Var;
            case 11:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(pd7.q);
                if (parcelableArrayList == null) {
                    j23 j23Var = m23.m;
                    rt5VarV = rt5.p;
                } else {
                    rt5VarV = o90.v(pc2.B0, parcelableArrayList);
                }
                return new pd7(bundle.getString(pd7.r, VideoStream.RESOLUTION_UNKNOWN), (pc2[]) rt5VarV.toArray(new pc2[0]));
            case 12:
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(qd7.p);
                return parcelableArrayList2 == null ? new qd7(new pd7[0]) : new qd7((pd7[]) o90.v(pd7.s, parcelableArrayList2).toArray(new pd7[0]));
        }
    }
}
