package defpackage;

import android.media.MediaRoute2Info;
import android.net.Uri;
import android.os.Bundle;
import java.util.List;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.typedarrays.NativeArrayBuffer;
import org.mozilla.javascript.typedarrays.NativeFloat32Array;
import org.mozilla.javascript.typedarrays.NativeFloat64Array;
import org.mozilla.javascript.typedarrays.NativeInt16Array;
import org.mozilla.javascript.typedarrays.NativeInt32Array;
import org.mozilla.javascript.typedarrays.NativeInt8Array;
import org.mozilla.javascript.typedarrays.NativeTypedArrayView;
import org.mozilla.javascript.typedarrays.NativeUint16Array;
import org.mozilla.javascript.typedarrays.NativeUint32Array;
import org.mozilla.javascript.typedarrays.NativeUint8Array;
import org.mozilla.javascript.typedarrays.NativeUint8ClampedArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b54 implements m90, cg2, g13, w34, NativeTypedArrayView.TypedArrayConstructable, NativeTypedArrayView.RealThis {
    public final /* synthetic */ byte i;

    public /* synthetic */ b54(byte b) {
        this.i = b;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info a(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* synthetic */ void b(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + obj);
    }

    public static /* synthetic */ void d(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // defpackage.cg2
    public Object apply(Object obj) {
        switch (this.i) {
            case 3:
                return Long.valueOf(((y11) obj).b);
            case 4:
                return Long.valueOf(((y11) obj).c);
            default:
                return (qb7) obj;
        }
    }

    @Override // defpackage.m90
    public n90 c(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        switch (this.i) {
            case 0:
                Uri uri = (Uri) bundle.getParcelable(d54.s);
                uri.getClass();
                String string = bundle.getString(d54.t);
                String string2 = bundle.getString(d54.u);
                int i = bundle.getInt(d54.v, 0);
                int i2 = bundle.getInt(d54.w, 0);
                String string3 = bundle.getString(d54.x);
                String string4 = bundle.getString(d54.y);
                c54 c54Var = new c54();
                c54Var.a = uri;
                c54Var.b = string;
                c54Var.c = string2;
                c54Var.d = i;
                c54Var.e = i2;
                c54Var.f = string3;
                c54Var.g = string4;
                return new d54(c54Var);
            default:
                j54 j54Var = new j54();
                j54Var.a = bundle.getCharSequence(l54.U);
                j54Var.b = bundle.getCharSequence(l54.V);
                j54Var.c = bundle.getCharSequence(l54.W);
                j54Var.d = bundle.getCharSequence(l54.X);
                j54Var.e = bundle.getCharSequence(l54.Y);
                j54Var.f = bundle.getCharSequence(l54.Z);
                j54Var.g = bundle.getCharSequence(l54.a0);
                byte[] byteArray = bundle.getByteArray(l54.d0);
                String str = l54.w0;
                Integer numValueOf = bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null;
                j54Var.j = byteArray != null ? (byte[]) byteArray.clone() : null;
                j54Var.k = numValueOf;
                j54Var.l = (Uri) bundle.getParcelable(l54.e0);
                j54Var.x = bundle.getCharSequence(l54.p0);
                j54Var.y = bundle.getCharSequence(l54.q0);
                j54Var.z = bundle.getCharSequence(l54.r0);
                j54Var.C = bundle.getCharSequence(l54.u0);
                j54Var.D = bundle.getCharSequence(l54.v0);
                j54Var.E = bundle.getCharSequence(l54.x0);
                j54Var.G = bundle.getBundle(l54.A0);
                String str2 = l54.b0;
                if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
                    j54Var.h = (yo5) yo5.m.c(bundle3);
                }
                String str3 = l54.c0;
                if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
                    j54Var.i = (yo5) yo5.m.c(bundle2);
                }
                String str4 = l54.f0;
                if (bundle.containsKey(str4)) {
                    j54Var.m = Integer.valueOf(bundle.getInt(str4));
                }
                String str5 = l54.g0;
                if (bundle.containsKey(str5)) {
                    j54Var.n = Integer.valueOf(bundle.getInt(str5));
                }
                String str6 = l54.h0;
                if (bundle.containsKey(str6)) {
                    j54Var.o = Integer.valueOf(bundle.getInt(str6));
                }
                String str7 = l54.z0;
                if (bundle.containsKey(str7)) {
                    j54Var.p = Boolean.valueOf(bundle.getBoolean(str7));
                }
                String str8 = l54.i0;
                if (bundle.containsKey(str8)) {
                    j54Var.q = Boolean.valueOf(bundle.getBoolean(str8));
                }
                String str9 = l54.j0;
                if (bundle.containsKey(str9)) {
                    j54Var.r = Integer.valueOf(bundle.getInt(str9));
                }
                String str10 = l54.k0;
                if (bundle.containsKey(str10)) {
                    j54Var.s = Integer.valueOf(bundle.getInt(str10));
                }
                String str11 = l54.l0;
                if (bundle.containsKey(str11)) {
                    j54Var.t = Integer.valueOf(bundle.getInt(str11));
                }
                String str12 = l54.m0;
                if (bundle.containsKey(str12)) {
                    j54Var.u = Integer.valueOf(bundle.getInt(str12));
                }
                String str13 = l54.n0;
                if (bundle.containsKey(str13)) {
                    j54Var.v = Integer.valueOf(bundle.getInt(str13));
                }
                String str14 = l54.o0;
                if (bundle.containsKey(str14)) {
                    j54Var.w = Integer.valueOf(bundle.getInt(str14));
                }
                String str15 = l54.s0;
                if (bundle.containsKey(str15)) {
                    j54Var.A = Integer.valueOf(bundle.getInt(str15));
                }
                String str16 = l54.t0;
                if (bundle.containsKey(str16)) {
                    j54Var.B = Integer.valueOf(bundle.getInt(str16));
                }
                String str17 = l54.y0;
                if (bundle.containsKey(str17)) {
                    j54Var.F = Integer.valueOf(bundle.getInt(str17));
                }
                return new l54(j54Var);
        }
    }

    @Override // org.mozilla.javascript.typedarrays.NativeTypedArrayView.TypedArrayConstructable
    public NativeTypedArrayView construct(NativeArrayBuffer nativeArrayBuffer, int i, int i2) {
        switch (this.i) {
            case 10:
                return new NativeFloat32Array(nativeArrayBuffer, i, i2);
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 20:
            case 22:
            default:
                return new NativeUint8ClampedArray(nativeArrayBuffer, i, i2);
            case 12:
                return new NativeFloat64Array(nativeArrayBuffer, i, i2);
            case 14:
                return new NativeInt16Array(nativeArrayBuffer, i, i2);
            case 16:
                return new NativeInt32Array(nativeArrayBuffer, i, i2);
            case 19:
                return new NativeInt8Array(nativeArrayBuffer, i, i2);
            case 21:
                return new NativeUint16Array(nativeArrayBuffer, i, i2);
            case 23:
                return new NativeUint32Array(nativeArrayBuffer, i, i2);
            case 24:
                return new NativeUint8Array(nativeArrayBuffer, i, i2);
        }
    }

    @Override // defpackage.g13
    public boolean e(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // defpackage.w34
    public List f(String str, boolean z, boolean z2) {
        Object dx5Var;
        str.getClass();
        try {
            dx5Var = b44.e(str, z, z2);
        } catch (Throwable th) {
            dx5Var = new dx5(th);
        }
        boolean z3 = dx5Var instanceof dx5;
        pt1 pt1Var = pt1.i;
        if (z3) {
            dx5Var = pt1Var;
        }
        List list = (List) dx5Var;
        return list.isEmpty() ? pt1Var : on0.L0(list, new ay2((byte) 24));
    }

    @Override // org.mozilla.javascript.typedarrays.NativeTypedArrayView.RealThis
    public NativeTypedArrayView realThis(Scriptable scriptable) {
        switch (this.i) {
            case 11:
                return NativeFloat32Array.realThis(scriptable);
            case 12:
            case 14:
            case 16:
            case 19:
            case 21:
            case 23:
            case 24:
            default:
                return NativeUint8ClampedArray.realThis(scriptable);
            case 13:
                return NativeFloat64Array.realThis(scriptable);
            case 15:
                return NativeInt16Array.realThis(scriptable);
            case 17:
                return NativeInt32Array.realThis(scriptable);
            case 18:
                return NativeInt8Array.realThis(scriptable);
            case 20:
                return NativeUint16Array.realThis(scriptable);
            case 22:
                return NativeUint32Array.realThis(scriptable);
            case 25:
                return NativeUint8Array.realThis(scriptable);
        }
    }
}
