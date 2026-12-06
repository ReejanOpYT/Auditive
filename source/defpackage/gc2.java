package defpackage;

import android.app.ApplicationExitInfo;
import android.net.Uri;
import android.os.Bundle;
import com.auditive.app.MainActivity;
import com.metrolist.innertubex.InnerTubeLogEvent;
import com.metrolist.innertubex.InnerTubeLogger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.schabi.newpipe.extractor.exceptions.ParsingException;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gc2 implements m90, cg2, g13, InnerTubeLogger, hl6, k5, w34, a44 {
    public final /* synthetic */ byte i;

    public static /* bridge */ /* synthetic */ ApplicationExitInfo g(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void h(Object obj, Object obj2) {
        throw new nx6("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void i(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void k(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void l(String str, Throwable th) throws ParsingException {
        throw new ParsingException(str, th);
    }

    public static /* synthetic */ void m(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void n(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void o(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    @Override // defpackage.k5
    public void a(Object obj) {
        ((Boolean) obj).getClass();
        int i = MainActivity.T;
    }

    @Override // defpackage.cg2
    public Object apply(Object obj) {
        return (qb7) obj;
    }

    @Override // defpackage.hl6
    public boolean b() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v56 */
    @Override // defpackage.m90
    public n90 c(Bundle bundle) {
        wt5 wt5VarA;
        rt5 rt5VarJ;
        rt5 rt5VarV;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.i) {
            case 1:
                pc2 pc2Var = pc2.U;
                oc2 oc2Var = new oc2();
                if (bundle != null) {
                    ClassLoader classLoader = o90.class.getClassLoader();
                    int i2 = nl7.a;
                    bundle.setClassLoader(classLoader);
                }
                String string = bundle.getString(pc2.V);
                String str = pc2Var.i;
                if (string == null) {
                    string = str;
                }
                oc2Var.a = string;
                String string2 = bundle.getString(pc2.W);
                String str2 = pc2Var.m;
                if (string2 == null) {
                    string2 = str2;
                }
                oc2Var.b = string2;
                String string3 = bundle.getString(pc2.X);
                String str3 = pc2Var.n;
                if (string3 == null) {
                    string3 = str3;
                }
                oc2Var.c = string3;
                oc2Var.d = bundle.getInt(pc2.Y, pc2Var.o);
                oc2Var.e = bundle.getInt(pc2.Z, pc2Var.p);
                oc2Var.f = bundle.getInt(pc2.a0, pc2Var.q);
                oc2Var.g = bundle.getInt(pc2.b0, pc2Var.r);
                String string4 = bundle.getString(pc2.c0);
                String str4 = pc2Var.t;
                if (string4 == null) {
                    string4 = str4;
                }
                oc2Var.h = string4;
                ob4 ob4Var = (ob4) bundle.getParcelable(pc2.d0);
                ob4 ob4Var2 = pc2Var.u;
                if (ob4Var == null) {
                    ob4Var = ob4Var2;
                }
                oc2Var.i = ob4Var;
                String string5 = bundle.getString(pc2.e0);
                String str5 = pc2Var.v;
                if (string5 == null) {
                    string5 = str5;
                }
                oc2Var.j = string5;
                String string6 = bundle.getString(pc2.f0);
                String str6 = pc2Var.w;
                if (string6 == null) {
                    string6 = str6;
                }
                oc2Var.k = string6;
                oc2Var.l = bundle.getInt(pc2.g0, pc2Var.x);
                ArrayList arrayList = new ArrayList();
                while (true) {
                    byte[] byteArray = bundle.getByteArray(pc2.h0 + "_" + Integer.toString(i, 36));
                    if (byteArray == null) {
                        oc2Var.m = arrayList;
                        oc2Var.n = (sp1) bundle.getParcelable(pc2.i0);
                        oc2Var.o = bundle.getLong(pc2.j0, pc2Var.A);
                        oc2Var.p = bundle.getInt(pc2.k0, pc2Var.B);
                        oc2Var.q = bundle.getInt(pc2.l0, pc2Var.C);
                        oc2Var.r = bundle.getFloat(pc2.m0, pc2Var.D);
                        oc2Var.s = bundle.getInt(pc2.n0, pc2Var.E);
                        oc2Var.t = bundle.getFloat(pc2.o0, pc2Var.F);
                        oc2Var.u = bundle.getByteArray(pc2.p0);
                        oc2Var.v = bundle.getInt(pc2.q0, pc2Var.H);
                        Bundle bundle2 = bundle.getBundle(pc2.r0);
                        if (bundle2 != null) {
                            oc2Var.w = (ao0) ao0.z.c(bundle2);
                        }
                        oc2Var.x = bundle.getInt(pc2.s0, pc2Var.J);
                        oc2Var.y = bundle.getInt(pc2.t0, pc2Var.K);
                        oc2Var.z = bundle.getInt(pc2.u0, pc2Var.L);
                        oc2Var.A = bundle.getInt(pc2.v0, pc2Var.M);
                        oc2Var.B = bundle.getInt(pc2.w0, pc2Var.N);
                        oc2Var.C = bundle.getInt(pc2.x0, pc2Var.O);
                        oc2Var.E = bundle.getInt(pc2.z0, pc2Var.Q);
                        oc2Var.F = bundle.getInt(pc2.A0, pc2Var.R);
                        oc2Var.G = bundle.getInt(pc2.y0, pc2Var.S);
                        return new pc2(oc2Var);
                    }
                    arrayList.add(byteArray);
                    i++;
                }
                break;
            case 8:
                l5.f(bundle.getInt(yo5.i, -1) == 0);
                return bundle.getBoolean(bq2.p, false) ? new bq2(bundle.getBoolean(bq2.q, false)) : new bq2();
            case 23:
                String string7 = bundle.getString(e54.s, VideoStream.RESOLUTION_UNKNOWN);
                string7.getClass();
                Bundle bundle3 = bundle.getBundle(e54.t);
                x44 x44Var = bundle3 == null ? x44.q : (x44) x44.w.c(bundle3);
                Bundle bundle4 = bundle.getBundle(e54.u);
                l54 l54Var = bundle4 == null ? l54.T : (l54) l54.B0.c(bundle4);
                Bundle bundle5 = bundle.getBundle(e54.v);
                t44 t44Var = bundle5 == null ? t44.x : (t44) s44.w.c(bundle5);
                Bundle bundle6 = bundle.getBundle(e54.w);
                z44 z44Var = bundle6 == null ? z44.n : (z44) z44.r.c(bundle6);
                Bundle bundle7 = bundle.getBundle(e54.x);
                return new e54(string7, t44Var, bundle7 != null ? (y44) y44.C.c(bundle7) : null, x44Var, l54Var, z44Var);
            case 24:
                Uri uri = (Uri) bundle.getParcelable(q44.m);
                uri.getClass();
                p44 p44Var = new p44((byte) (z3 ? 1 : 0), z2 ? 1 : 0);
                p44Var.m = uri;
                return new q44(p44Var);
            case 25:
                r44 r44Var = new r44();
                String str7 = s44.r;
                t44 t44Var2 = s44.q;
                long j = bundle.getLong(str7, t44Var2.i);
                l5.f(j >= 0);
                r44Var.a = j;
                long j2 = bundle.getLong(s44.s, t44Var2.m);
                if (j2 != Long.MIN_VALUE && j2 < 0) {
                    z = false;
                }
                l5.f(z);
                r44Var.b = j2;
                r44Var.c = bundle.getBoolean(s44.t, t44Var2.n);
                r44Var.d = bundle.getBoolean(s44.u, t44Var2.o);
                r44Var.e = bundle.getBoolean(s44.v, t44Var2.p);
                return new t44(r44Var);
            case 26:
                String string8 = bundle.getString(v44.t);
                string8.getClass();
                UUID uuidFromString = UUID.fromString(string8);
                Uri uri2 = (Uri) bundle.getParcelable(v44.u);
                String str8 = v44.v;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle.getBundle(str8);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    wt5VarA = wt5.r;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str9 : bundle9.keySet()) {
                            String string9 = bundle9.getString(str9);
                            if (string9 != null) {
                                map.put(str9, string9);
                            }
                        }
                    }
                    wt5VarA = wt5.a(map);
                }
                boolean z5 = bundle.getBoolean(v44.w, false);
                boolean z6 = bundle.getBoolean(v44.x, false);
                boolean z7 = bundle.getBoolean(v44.y, false);
                String str10 = v44.z;
                ArrayList<Integer> arrayList2 = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str10);
                if (integerArrayList != null) {
                    arrayList2 = integerArrayList;
                }
                m23 m23VarK = m23.k(arrayList2);
                byte[] byteArray2 = bundle.getByteArray(v44.A);
                u44 u44Var = new u44(uuidFromString);
                u44Var.e = uri2;
                u44Var.f = wt5.a(wt5VarA);
                u44Var.a = z5;
                u44Var.c = z7;
                u44Var.b = z6;
                u44Var.g = m23.k(m23VarK);
                u44Var.h = byteArray2 != null ? Arrays.copyOf(byteArray2, byteArray2.length) : 0;
                return new v44(u44Var);
            case 27:
                return new x44(bundle.getLong(x44.r, -9223372036854775807L), bundle.getLong(x44.s, -9223372036854775807L), bundle.getLong(x44.t, -9223372036854775807L), bundle.getFloat(x44.u, -3.4028235E38f), bundle.getFloat(x44.v, -3.4028235E38f));
            case 28:
                Bundle bundle10 = bundle.getBundle(y44.w);
                v44 v44Var = bundle10 == null ? null : (v44) v44.B.c(bundle10);
                Bundle bundle11 = bundle.getBundle(y44.x);
                q44 q44Var = bundle11 != null ? (q44) q44.n.c(bundle11) : null;
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(y44.y);
                if (parcelableArrayList == null) {
                    j23 j23Var = m23.m;
                    rt5VarJ = rt5.p;
                } else {
                    j23 j23Var2 = m23.m;
                    b70.g(4, "initialCapacity");
                    Object[] objArrCopyOf = new Object[4];
                    int i3 = 0;
                    int i4 = 0;
                    boolean z8 = false;
                    while (i3 < parcelableArrayList.size()) {
                        Bundle bundle12 = (Bundle) parcelableArrayList.get(i3);
                        bundle12.getClass();
                        fv6 fv6Var = new fv6(bundle12.getInt(fv6.o, 0), bundle12.getInt(fv6.p, 0), bundle12.getInt(fv6.q, 0));
                        int i5 = i4 + 1;
                        if (objArrCopyOf.length < i5) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, f23.e(objArrCopyOf.length, i5));
                        } else {
                            if (z8) {
                                objArrCopyOf = (Object[]) objArrCopyOf.clone();
                            }
                            objArrCopyOf[i4] = fv6Var;
                            i3++;
                            i4++;
                            z8 = z8;
                        }
                        z8 = false;
                        objArrCopyOf[i4] = fv6Var;
                        i3++;
                        i4++;
                        z8 = z8;
                    }
                    rt5VarJ = m23.j(i4, objArrCopyOf);
                }
                rt5 rt5Var = rt5VarJ;
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(y44.A);
                if (parcelableArrayList2 == null) {
                    j23 j23Var3 = m23.m;
                    rt5VarV = rt5.p;
                } else {
                    rt5VarV = o90.v(d54.z, parcelableArrayList2);
                }
                rt5 rt5Var2 = rt5VarV;
                long j3 = bundle.getLong(y44.B, -9223372036854775807L);
                Uri uri3 = (Uri) bundle.getParcelable(y44.u);
                uri3.getClass();
                return new y44(uri3, bundle.getString(y44.v), v44Var, q44Var, rt5Var, bundle.getString(y44.z), rt5Var2, null, j3);
            default:
                dm0 dm0Var = new dm0((byte) 14, z4 ? 1 : 0);
                dm0Var.m = (Uri) bundle.getParcelable(z44.o);
                dm0Var.n = bundle.getString(z44.p);
                dm0Var.o = bundle.getBundle(z44.q);
                return new z44(dm0Var);
        }
    }

    @Override // defpackage.a44
    public int d(Object obj) {
        r34 r34Var = (r34) obj;
        switch (this.i) {
            case 21:
                String str = r34Var.a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (nl7.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return r34Var.a.startsWith("OMX.google") ? 1 : 0;
        }
    }

    @Override // defpackage.g13
    public boolean e(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    @Override // defpackage.w34
    public List f(String str, boolean z, boolean z2) {
        return b44.e(str, z, z2);
    }

    @Override // com.metrolist.innertubex.InnerTubeLogger
    public void log(InnerTubeLogEvent innerTubeLogEvent) {
        innerTubeLogEvent.getClass();
    }

    public /* synthetic */ gc2(byte b) {
        this.i = b;
    }
}
