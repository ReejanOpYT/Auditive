package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class v58 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ v58(byte b) {
        this.a = b;
    }

    public static void a(am2 am2Var, Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        int i2 = am2Var.i;
        be1.H0(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = am2Var.m;
        be1.H0(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = am2Var.n;
        be1.H0(parcel, 3, 4);
        parcel.writeInt(i4);
        be1.B0(parcel, 4, am2Var.o);
        be1.w0(parcel, 5, am2Var.p);
        be1.D0(parcel, 6, am2Var.q, i);
        be1.v0(parcel, 7, am2Var.r);
        be1.A0(parcel, 8, am2Var.s, i);
        be1.D0(parcel, 10, am2Var.t, i);
        be1.D0(parcel, 11, am2Var.u, i);
        boolean z = am2Var.v;
        be1.H0(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = am2Var.w;
        be1.H0(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = am2Var.x;
        be1.H0(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        be1.B0(parcel, 15, am2Var.y);
        be1.J0(parcel, iI0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        double dV = 0.0d;
        long jZ = 0;
        ArrayList arrayListD = null;
        String strA = null;
        Bundle bundleW = null;
        ArrayList arrayListD2 = null;
        String strA2 = null;
        String strA3 = null;
        String strA4 = null;
        String strA5 = null;
        String strA6 = null;
        int iX = 0;
        int iX2 = 0;
        int iX3 = 0;
        boolean zT = false;
        int iX4 = 0;
        int iX5 = 0;
        boolean zT2 = false;
        boolean zT3 = false;
        boolean zT4 = false;
        int iX6 = 0;
        int iX7 = 0;
        int iX8 = 0;
        int iX9 = 0;
        int iX10 = 0;
        int iX11 = 0;
        switch (this.a) {
            case 0:
                int iJ0 = pd1.j0(parcel);
                long jZ2 = 0;
                long jZ3 = 0;
                boolean zT5 = false;
                boolean zT6 = false;
                while (parcel.dataPosition() < iJ0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 2) {
                        jZ2 = pd1.Z(parcel, i);
                    } else if (c == 3) {
                        jZ3 = pd1.Z(parcel, i);
                    } else if (c == 4) {
                        zT5 = pd1.T(parcel, i);
                    } else if (c != 5) {
                        pd1.e0(parcel, i);
                    } else {
                        zT6 = pd1.T(parcel, i);
                    }
                }
                pd1.F(parcel, iJ0);
                return new g54(jZ2, jZ3, zT5, zT6);
            case 1:
                int iJ1 = pd1.j0(parcel);
                double dV2 = 0.0d;
                long jZ4 = 0;
                long jZ5 = 0;
                String strA7 = null;
                MediaInfo mediaInfo = null;
                v54 v54Var = null;
                Boolean boolU = null;
                long[] jArrY = null;
                String strA8 = null;
                String strA9 = null;
                String strA10 = null;
                String strA11 = null;
                while (parcel.dataPosition() < iJ1) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 2:
                            mediaInfo = (MediaInfo) pd1.z(parcel, i2, MediaInfo.CREATOR);
                            break;
                        case 3:
                            v54Var = (v54) pd1.z(parcel, i2, v54.CREATOR);
                            break;
                        case 4:
                            boolU = pd1.U(parcel, i2);
                            break;
                        case 5:
                            jZ4 = pd1.Z(parcel, i2);
                            break;
                        case 6:
                            dV2 = pd1.V(parcel, i2);
                            break;
                        case 7:
                            jArrY = pd1.y(parcel, i2);
                            break;
                        case '\b':
                            strA7 = pd1.A(parcel, i2);
                            break;
                        case '\t':
                            strA8 = pd1.A(parcel, i2);
                            break;
                        case '\n':
                            strA9 = pd1.A(parcel, i2);
                            break;
                        case 11:
                            strA10 = pd1.A(parcel, i2);
                            break;
                        case '\f':
                            strA11 = pd1.A(parcel, i2);
                            break;
                        case '\r':
                            jZ5 = pd1.Z(parcel, i2);
                            break;
                        default:
                            pd1.e0(parcel, i2);
                            break;
                    }
                }
                pd1.F(parcel, iJ1);
                Pattern pattern = zg0.a;
                if (strA7 == null) {
                    jSONObject = null;
                } else {
                    try {
                        jSONObject = new JSONObject(strA7);
                    } catch (JSONException unused) {
                        jSONObject = null;
                    }
                }
                return new i54(mediaInfo, v54Var, boolU, jZ4, dV2, jArrY, jSONObject, strA8, strA9, strA10, strA11, jZ5);
            case 2:
                int iJ2 = pd1.j0(parcel);
                Bundle bundleW2 = null;
                while (parcel.dataPosition() < iJ2) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 2) {
                        arrayListD = pd1.D(parcel, i3, zq7.CREATOR);
                    } else if (c2 == 3) {
                        bundleW2 = pd1.w(parcel, i3);
                    } else if (c2 != 4) {
                        pd1.e0(parcel, i3);
                    } else {
                        iX = pd1.X(parcel, i3);
                    }
                }
                pd1.F(parcel, iJ2);
                return new k54(arrayListD, bundleW2, iX);
            case 3:
                int iJ3 = pd1.j0(parcel);
                ArrayList arrayListD3 = null;
                ArrayList arrayListD4 = null;
                while (parcel.dataPosition() < iJ3) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 2) {
                        iX11 = pd1.X(parcel, i4);
                    } else if (c3 == 3) {
                        strA6 = pd1.A(parcel, i4);
                    } else if (c3 == 4) {
                        arrayListD3 = pd1.D(parcel, i4, k54.CREATOR);
                    } else if (c3 == 5) {
                        arrayListD4 = pd1.D(parcel, i4, zq7.CREATOR);
                    } else if (c3 != 6) {
                        pd1.e0(parcel, i4);
                    } else {
                        dV = pd1.V(parcel, i4);
                    }
                }
                pd1.F(parcel, iJ3);
                u54 u54Var = new u54();
                u54Var.i = iX11;
                u54Var.m = strA6;
                u54Var.n = arrayListD3;
                u54Var.o = arrayListD4;
                u54Var.p = dV;
                return u54Var;
            case 4:
                int iJ4 = pd1.j0(parcel);
                String strA12 = null;
                String strA13 = null;
                u54 u54Var2 = null;
                ArrayList arrayListD5 = null;
                int iX12 = 0;
                int iX13 = 0;
                boolean zT7 = false;
                while (parcel.dataPosition() < iJ4) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 2:
                            strA5 = pd1.A(parcel, i5);
                            break;
                        case 3:
                            strA12 = pd1.A(parcel, i5);
                            break;
                        case 4:
                            iX10 = pd1.X(parcel, i5);
                            break;
                        case 5:
                            strA13 = pd1.A(parcel, i5);
                            break;
                        case 6:
                            u54Var2 = (u54) pd1.z(parcel, i5, u54.CREATOR);
                            break;
                        case 7:
                            iX12 = pd1.X(parcel, i5);
                            break;
                        case '\b':
                            arrayListD5 = pd1.D(parcel, i5, w54.CREATOR);
                            break;
                        case '\t':
                            iX13 = pd1.X(parcel, i5);
                            break;
                        case '\n':
                            jZ = pd1.Z(parcel, i5);
                            break;
                        case 11:
                            zT7 = pd1.T(parcel, i5);
                            break;
                        default:
                            pd1.e0(parcel, i5);
                            break;
                    }
                }
                pd1.F(parcel, iJ4);
                v54 v54Var2 = new v54();
                v54Var2.i = strA5;
                v54Var2.m = strA12;
                v54Var2.n = iX10;
                v54Var2.o = strA13;
                v54Var2.p = u54Var2;
                v54Var2.q = iX12;
                v54Var2.r = arrayListD5;
                v54Var2.s = iX13;
                v54Var2.t = jZ;
                v54Var2.u = zT7;
                return v54Var2;
            case 5:
                int iJ5 = pd1.j0(parcel);
                double dV3 = 0.0d;
                double dV4 = 0.0d;
                double dV5 = 0.0d;
                MediaInfo mediaInfo2 = null;
                long[] jArrY2 = null;
                String strA14 = null;
                int iX14 = 0;
                boolean zT8 = false;
                while (parcel.dataPosition() < iJ5) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 2:
                            mediaInfo2 = (MediaInfo) pd1.z(parcel, i6, MediaInfo.CREATOR);
                            break;
                        case 3:
                            iX14 = pd1.X(parcel, i6);
                            break;
                        case 4:
                            zT8 = pd1.T(parcel, i6);
                            break;
                        case 5:
                            dV3 = pd1.V(parcel, i6);
                            break;
                        case 6:
                            dV4 = pd1.V(parcel, i6);
                            break;
                        case 7:
                            dV5 = pd1.V(parcel, i6);
                            break;
                        case '\b':
                            jArrY2 = pd1.y(parcel, i6);
                            break;
                        case '\t':
                            strA14 = pd1.A(parcel, i6);
                            break;
                        default:
                            pd1.e0(parcel, i6);
                            break;
                    }
                }
                pd1.F(parcel, iJ5);
                return new w54(mediaInfo2, iX14, zT8, dV3, dV4, dV5, jArrY2, strA14);
            case 6:
                int iJ6 = pd1.j0(parcel);
                double dV6 = 0.0d;
                double dV7 = 0.0d;
                long jZ6 = 0;
                long jZ7 = 0;
                long jZ8 = 0;
                MediaInfo mediaInfo3 = null;
                long[] jArrY3 = null;
                String strA15 = null;
                ArrayList arrayListD6 = null;
                k6 k6Var = null;
                eo7 eo7Var = null;
                g54 g54Var = null;
                v54 v54Var3 = null;
                int iX15 = 0;
                int iX16 = 0;
                int iX17 = 0;
                boolean zT9 = false;
                int iX18 = 0;
                int iX19 = 0;
                int iX20 = 0;
                boolean zT10 = false;
                while (parcel.dataPosition() < iJ6) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 2:
                            mediaInfo3 = (MediaInfo) pd1.z(parcel, i7, MediaInfo.CREATOR);
                            break;
                        case 3:
                            jZ6 = pd1.Z(parcel, i7);
                            break;
                        case 4:
                            iX15 = pd1.X(parcel, i7);
                            break;
                        case 5:
                            dV6 = pd1.V(parcel, i7);
                            break;
                        case 6:
                            iX16 = pd1.X(parcel, i7);
                            break;
                        case 7:
                            iX17 = pd1.X(parcel, i7);
                            break;
                        case '\b':
                            jZ7 = pd1.Z(parcel, i7);
                            break;
                        case '\t':
                            jZ8 = pd1.Z(parcel, i7);
                            break;
                        case '\n':
                            dV7 = pd1.V(parcel, i7);
                            break;
                        case 11:
                            zT9 = pd1.T(parcel, i7);
                            break;
                        case '\f':
                            jArrY3 = pd1.y(parcel, i7);
                            break;
                        case '\r':
                            iX18 = pd1.X(parcel, i7);
                            break;
                        case 14:
                            iX19 = pd1.X(parcel, i7);
                            break;
                        case 15:
                            strA15 = pd1.A(parcel, i7);
                            break;
                        case 16:
                            iX20 = pd1.X(parcel, i7);
                            break;
                        case 17:
                            arrayListD6 = pd1.D(parcel, i7, w54.CREATOR);
                            break;
                        case 18:
                            zT10 = pd1.T(parcel, i7);
                            break;
                        case 19:
                            k6Var = (k6) pd1.z(parcel, i7, k6.CREATOR);
                            break;
                        case 20:
                            eo7Var = (eo7) pd1.z(parcel, i7, eo7.CREATOR);
                            break;
                        case 21:
                            g54Var = (g54) pd1.z(parcel, i7, g54.CREATOR);
                            break;
                        case 22:
                            v54Var3 = (v54) pd1.z(parcel, i7, v54.CREATOR);
                            break;
                        default:
                            pd1.e0(parcel, i7);
                            break;
                    }
                }
                pd1.F(parcel, iJ6);
                return new h94(mediaInfo3, jZ6, iX15, dV6, iX16, iX17, jZ7, jZ8, dV7, zT9, jArrY3, iX18, iX19, strA15, iX20, arrayListD6, zT10, k6Var, eo7Var, g54Var, v54Var3);
            case 7:
                int iJ7 = pd1.j0(parcel);
                boolean zT11 = true;
                int iX21 = 0;
                int iX22 = 0;
                while (parcel.dataPosition() < iJ7) {
                    int i8 = parcel.readInt();
                    char c4 = (char) i8;
                    if (c4 == 1) {
                        iX9 = pd1.X(parcel, i8);
                    } else if (c4 == 2) {
                        iX21 = pd1.X(parcel, i8);
                    } else if (c4 == 3) {
                        iX22 = pd1.X(parcel, i8);
                    } else if (c4 != 4) {
                        pd1.e0(parcel, i8);
                    } else {
                        zT11 = pd1.T(parcel, i8);
                    }
                }
                pd1.F(parcel, iJ7);
                return new fq0(iX9, iX21, iX22, zT11);
            case 8:
                int iJ8 = pd1.j0(parcel);
                long jZ9 = 0;
                long jZ10 = 0;
                long jZ11 = 0;
                String strA16 = null;
                String strA17 = null;
                while (parcel.dataPosition() < iJ8) {
                    int i9 = parcel.readInt();
                    char c5 = (char) i9;
                    if (c5 == 2) {
                        jZ9 = pd1.Z(parcel, i9);
                    } else if (c5 == 3) {
                        jZ10 = pd1.Z(parcel, i9);
                    } else if (c5 == 4) {
                        strA16 = pd1.A(parcel, i9);
                    } else if (c5 == 5) {
                        strA17 = pd1.A(parcel, i9);
                    } else if (c5 != 6) {
                        pd1.e0(parcel, i9);
                    } else {
                        jZ11 = pd1.Z(parcel, i9);
                    }
                }
                pd1.F(parcel, iJ8);
                return new k6(jZ9, jZ10, strA16, strA17, jZ11);
            case 9:
                int iJ9 = pd1.j0(parcel);
                long jZ12 = 0;
                String strA18 = null;
                String strA19 = null;
                String strA20 = null;
                String strA21 = null;
                String strA22 = null;
                ArrayList arrayListB = null;
                int iX23 = 0;
                int iX24 = 0;
                while (parcel.dataPosition() < iJ9) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 2:
                            jZ12 = pd1.Z(parcel, i10);
                            break;
                        case 3:
                            iX23 = pd1.X(parcel, i10);
                            break;
                        case 4:
                            strA19 = pd1.A(parcel, i10);
                            break;
                        case 5:
                            strA20 = pd1.A(parcel, i10);
                            break;
                        case 6:
                            strA21 = pd1.A(parcel, i10);
                            break;
                        case 7:
                            strA22 = pd1.A(parcel, i10);
                            break;
                        case '\b':
                            iX24 = pd1.X(parcel, i10);
                            break;
                        case '\t':
                            arrayListB = pd1.B(parcel, i10);
                            break;
                        case '\n':
                            strA18 = pd1.A(parcel, i10);
                            break;
                        default:
                            pd1.e0(parcel, i10);
                            break;
                    }
                }
                pd1.F(parcel, iJ9);
                Pattern pattern2 = zg0.a;
                if (strA18 == null) {
                    jSONObject2 = null;
                } else {
                    try {
                        jSONObject2 = new JSONObject(strA18);
                    } catch (JSONException unused2) {
                        jSONObject2 = null;
                    }
                }
                return new MediaTrack(jZ12, iX23, strA19, strA20, strA21, strA22, iX24, arrayListB, jSONObject2);
            case 10:
                int iJ10 = pd1.j0(parcel);
                while (parcel.dataPosition() < iJ10) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 1) {
                        iX8 = pd1.X(parcel, i11);
                    } else if (c6 != 2) {
                        pd1.e0(parcel, i11);
                    } else {
                        strA4 = pd1.A(parcel, i11);
                    }
                }
                pd1.F(parcel, iJ10);
                return new Scope(iX8, strA4);
            case 11:
                int iJ11 = pd1.j0(parcel);
                String strA23 = null;
                String strA24 = null;
                ArrayList arrayListB2 = null;
                String strA25 = null;
                Uri uri = null;
                String strA26 = null;
                String strA27 = null;
                Boolean boolU2 = null;
                Boolean boolU3 = null;
                int iX25 = 0;
                while (parcel.dataPosition() < iJ11) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            strA23 = pd1.A(parcel, i12);
                            break;
                        case 3:
                            strA24 = pd1.A(parcel, i12);
                            break;
                        case 4:
                            pd1.D(parcel, i12, zq7.CREATOR);
                            break;
                        case 5:
                            arrayListB2 = pd1.B(parcel, i12);
                            break;
                        case 6:
                            strA25 = pd1.A(parcel, i12);
                            break;
                        case 7:
                            uri = (Uri) pd1.z(parcel, i12, Uri.CREATOR);
                            break;
                        case '\b':
                            strA26 = pd1.A(parcel, i12);
                            break;
                        case '\t':
                            strA27 = pd1.A(parcel, i12);
                            break;
                        case '\n':
                            boolU2 = pd1.U(parcel, i12);
                            break;
                        case 11:
                            boolU3 = pd1.U(parcel, i12);
                            break;
                        case '\f':
                            iX25 = pd1.X(parcel, i12);
                            break;
                        default:
                            pd1.e0(parcel, i12);
                            break;
                    }
                }
                pd1.F(parcel, iJ11);
                return new sq(strA23, strA24, arrayListB2, strA25, uri, strA26, strA27, boolU2, boolU3, iX25);
            case 12:
                int iJ12 = pd1.j0(parcel);
                float f = 0.0f;
                String strA28 = null;
                String strA29 = null;
                int iX26 = 0;
                int iX27 = 0;
                int iX28 = 0;
                int iX29 = 0;
                int iX30 = 0;
                int iX31 = 0;
                int iX32 = 0;
                int iX33 = 0;
                int iX34 = 0;
                while (parcel.dataPosition() < iJ12) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 2:
                            pd1.k0(parcel, i13, 4);
                            f = parcel.readFloat();
                            break;
                        case 3:
                            iX26 = pd1.X(parcel, i13);
                            break;
                        case 4:
                            iX27 = pd1.X(parcel, i13);
                            break;
                        case 5:
                            iX28 = pd1.X(parcel, i13);
                            break;
                        case 6:
                            iX29 = pd1.X(parcel, i13);
                            break;
                        case 7:
                            iX30 = pd1.X(parcel, i13);
                            break;
                        case '\b':
                            iX31 = pd1.X(parcel, i13);
                            break;
                        case '\t':
                            iX32 = pd1.X(parcel, i13);
                            break;
                        case '\n':
                            strA28 = pd1.A(parcel, i13);
                            break;
                        case 11:
                            iX33 = pd1.X(parcel, i13);
                            break;
                        case '\f':
                            iX34 = pd1.X(parcel, i13);
                            break;
                        case '\r':
                            strA29 = pd1.A(parcel, i13);
                            break;
                        default:
                            pd1.e0(parcel, i13);
                            break;
                    }
                }
                pd1.F(parcel, iJ12);
                return new n77(f, iX26, iX27, iX28, iX29, iX30, iX31, iX32, strA28, iX33, iX34, strA29);
            case 13:
                int iJ13 = pd1.j0(parcel);
                String strA30 = null;
                while (parcel.dataPosition() < iJ13) {
                    int i14 = parcel.readInt();
                    char c7 = (char) i14;
                    if (c7 == 2) {
                        strA3 = pd1.A(parcel, i14);
                    } else if (c7 != 3) {
                        pd1.e0(parcel, i14);
                    } else {
                        strA30 = pd1.A(parcel, i14);
                    }
                }
                pd1.F(parcel, iJ13);
                return new cm7(strA3, strA30);
            case 14:
                int iJ14 = pd1.j0(parcel);
                int iX35 = 0;
                int iX36 = 0;
                while (parcel.dataPosition() < iJ14) {
                    int i15 = parcel.readInt();
                    char c8 = (char) i15;
                    if (c8 == 2) {
                        iX7 = pd1.X(parcel, i15);
                    } else if (c8 == 3) {
                        iX35 = pd1.X(parcel, i15);
                    } else if (c8 != 4) {
                        pd1.e0(parcel, i15);
                    } else {
                        iX36 = pd1.X(parcel, i15);
                    }
                }
                pd1.F(parcel, iJ14);
                return new eo7(iX7, iX35, iX36);
            case 15:
                int iJ15 = pd1.j0(parcel);
                PendingIntent pendingIntent = null;
                dv0 dv0Var = null;
                while (parcel.dataPosition() < iJ15) {
                    int i16 = parcel.readInt();
                    char c9 = (char) i16;
                    if (c9 == 1) {
                        iX6 = pd1.X(parcel, i16);
                    } else if (c9 == 2) {
                        strA2 = pd1.A(parcel, i16);
                    } else if (c9 == 3) {
                        pendingIntent = (PendingIntent) pd1.z(parcel, i16, PendingIntent.CREATOR);
                    } else if (c9 != 4) {
                        pd1.e0(parcel, i16);
                    } else {
                        dv0Var = (dv0) pd1.z(parcel, i16, dv0.CREATOR);
                    }
                }
                pd1.F(parcel, iJ15);
                return new Status(iX6, strA2, pendingIntent, dv0Var);
            case 16:
                int iJ16 = pd1.j0(parcel);
                String strA31 = null;
                byte[] bArr = null;
                ArrayList arrayList = null;
                while (parcel.dataPosition() < iJ16) {
                    int i17 = parcel.readInt();
                    char c10 = (char) i17;
                    if (c10 == 1) {
                        strA31 = pd1.A(parcel, i17);
                    } else if (c10 == 2) {
                        int iA0 = pd1.a0(parcel, i17);
                        int iDataPosition = parcel.dataPosition();
                        if (iA0 == 0) {
                            bArr = null;
                        } else {
                            byte[] bArrCreateByteArray = parcel.createByteArray();
                            parcel.setDataPosition(iDataPosition + iA0);
                            bArr = bArrCreateByteArray;
                        }
                    } else if (c10 != 3) {
                        pd1.e0(parcel, i17);
                    } else {
                        int iA1 = pd1.a0(parcel, i17);
                        int iDataPosition2 = parcel.dataPosition();
                        if (iA1 == 0) {
                            arrayList = null;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            int i18 = parcel.readInt();
                            for (int i19 = 0; i19 < i18; i19++) {
                                arrayList2.add(Integer.valueOf(parcel.readInt()));
                            }
                            parcel.setDataPosition(iDataPosition2 + iA1);
                            arrayList = arrayList2;
                        }
                    }
                }
                pd1.F(parcel, iJ16);
                return new x68(strA31, bArr, arrayList);
            case 17:
                int iJ17 = pd1.j0(parcel);
                boolean zT12 = false;
                while (parcel.dataPosition() < iJ17) {
                    int i20 = parcel.readInt();
                    char c11 = (char) i20;
                    if (c11 == 1) {
                        arrayListD2 = pd1.D(parcel, i20, x68.CREATOR);
                    } else if (c11 == 2) {
                        zT4 = pd1.T(parcel, i20);
                    } else if (c11 != 3) {
                        pd1.e0(parcel, i20);
                    } else {
                        zT12 = pd1.T(parcel, i20);
                    }
                }
                pd1.F(parcel, iJ17);
                return new y68(arrayListD2, zT4, zT12);
            case 18:
                int iJ18 = pd1.j0(parcel);
                int iX37 = 0;
                while (parcel.dataPosition() < iJ18) {
                    int i21 = parcel.readInt();
                    char c12 = (char) i21;
                    if (c12 == 2) {
                        zT3 = pd1.T(parcel, i21);
                    } else if (c12 != 3) {
                        pd1.e0(parcel, i21);
                    } else {
                        iX37 = pd1.X(parcel, i21);
                    }
                }
                pd1.F(parcel, iJ18);
                return new z68(iX37, zT3);
            case 19:
                int iJ19 = pd1.j0(parcel);
                boolean zT13 = false;
                int iX38 = 0;
                while (parcel.dataPosition() < iJ19) {
                    int i22 = parcel.readInt();
                    char c13 = (char) i22;
                    if (c13 == 2) {
                        zT2 = pd1.T(parcel, i22);
                    } else if (c13 == 3) {
                        zT13 = pd1.T(parcel, i22);
                    } else if (c13 != 4) {
                        pd1.e0(parcel, i22);
                    } else {
                        iX38 = pd1.X(parcel, i22);
                    }
                }
                pd1.F(parcel, iJ19);
                return new c78(iX38, zT2, zT13);
            case 20:
                int iJ20 = pd1.j0(parcel);
                ArrayList arrayListB3 = null;
                String strA32 = null;
                int iX39 = 0;
                boolean zT14 = false;
                int iX40 = 0;
                boolean zT15 = false;
                while (parcel.dataPosition() < iJ20) {
                    int i23 = parcel.readInt();
                    switch ((char) i23) {
                        case 2:
                            iX39 = pd1.X(parcel, i23);
                            break;
                        case 3:
                            zT14 = pd1.T(parcel, i23);
                            break;
                        case 4:
                            arrayListB3 = pd1.B(parcel, i23);
                            break;
                        case 5:
                            iX40 = pd1.X(parcel, i23);
                            break;
                        case 6:
                            strA32 = pd1.A(parcel, i23);
                            break;
                        case 7:
                            zT15 = pd1.T(parcel, i23);
                            break;
                        default:
                            pd1.e0(parcel, i23);
                            break;
                    }
                }
                pd1.F(parcel, iJ20);
                return new j78(iX39, zT14, arrayListB3, iX40, strA32, zT15);
            case 21:
                int iJ21 = pd1.j0(parcel);
                int iX41 = 0;
                int iX42 = 0;
                while (parcel.dataPosition() < iJ21) {
                    int i24 = parcel.readInt();
                    char c14 = (char) i24;
                    if (c14 == 2) {
                        iX5 = pd1.X(parcel, i24);
                    } else if (c14 == 3) {
                        iX41 = pd1.X(parcel, i24);
                    } else if (c14 != 4) {
                        pd1.e0(parcel, i24);
                    } else {
                        iX42 = pd1.X(parcel, i24);
                    }
                }
                pd1.F(parcel, iJ21);
                return new o13(iX5, iX41, iX42);
            case 22:
                return new BinderWrapper(parcel);
            case 23:
                int iJ22 = pd1.j0(parcel);
                z02[] z02VarArr = null;
                iv0 iv0Var = null;
                while (parcel.dataPosition() < iJ22) {
                    int i25 = parcel.readInt();
                    char c15 = (char) i25;
                    if (c15 == 1) {
                        bundleW = pd1.w(parcel, i25);
                    } else if (c15 == 2) {
                        z02VarArr = (z02[]) pd1.C(parcel, i25, z02.CREATOR);
                    } else if (c15 == 3) {
                        iX4 = pd1.X(parcel, i25);
                    } else if (c15 != 4) {
                        pd1.e0(parcel, i25);
                    } else {
                        iv0Var = (iv0) pd1.z(parcel, i25, iv0.CREATOR);
                    }
                }
                pd1.F(parcel, iJ22);
                f88 f88Var = new f88();
                f88Var.i = bundleW;
                f88Var.m = z02VarArr;
                f88Var.n = iX4;
                f88Var.o = iv0Var;
                return f88Var;
            case 24:
                int iJ23 = pd1.j0(parcel);
                bz5 bz5Var = null;
                int[] iArrX = null;
                int[] iArrX2 = null;
                boolean zT16 = false;
                boolean zT17 = false;
                int iX43 = 0;
                while (parcel.dataPosition() < iJ23) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 1:
                            bz5Var = (bz5) pd1.z(parcel, i26, bz5.CREATOR);
                            break;
                        case 2:
                            zT16 = pd1.T(parcel, i26);
                            break;
                        case 3:
                            zT17 = pd1.T(parcel, i26);
                            break;
                        case 4:
                            iArrX = pd1.x(parcel, i26);
                            break;
                        case 5:
                            iX43 = pd1.X(parcel, i26);
                            break;
                        case 6:
                            iArrX2 = pd1.x(parcel, i26);
                            break;
                        default:
                            pd1.e0(parcel, i26);
                            break;
                    }
                }
                pd1.F(parcel, iJ23);
                return new iv0(bz5Var, zT16, zT17, iArrX, iX43, iArrX2);
            case 25:
                int iJ24 = pd1.j0(parcel);
                while (parcel.dataPosition() < iJ24) {
                    int i27 = parcel.readInt();
                    if (((char) i27) != 2) {
                        pd1.e0(parcel, i27);
                    } else {
                        zT = pd1.T(parcel, i27);
                    }
                }
                pd1.F(parcel, iJ24);
                return new l88(zT);
            case 26:
                int iJ25 = pd1.j0(parcel);
                Bundle bundle = new Bundle();
                Scope[] scopeArr = am2.z;
                z02[] z02VarArr2 = am2.A;
                z02[] z02VarArr3 = z02VarArr2;
                String strA33 = null;
                IBinder iBinderW = null;
                Account account = null;
                String strA34 = null;
                int iX44 = 0;
                int iX45 = 0;
                int iX46 = 0;
                boolean zT18 = false;
                int iX47 = 0;
                boolean zT19 = false;
                while (parcel.dataPosition() < iJ25) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            iX44 = pd1.X(parcel, i28);
                            break;
                        case 2:
                            iX45 = pd1.X(parcel, i28);
                            break;
                        case 3:
                            iX46 = pd1.X(parcel, i28);
                            break;
                        case 4:
                            strA33 = pd1.A(parcel, i28);
                            break;
                        case 5:
                            iBinderW = pd1.W(parcel, i28);
                            break;
                        case 6:
                            scopeArr = (Scope[]) pd1.C(parcel, i28, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = pd1.w(parcel, i28);
                            break;
                        case '\b':
                            account = (Account) pd1.z(parcel, i28, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            pd1.e0(parcel, i28);
                            break;
                        case '\n':
                            z02VarArr2 = (z02[]) pd1.C(parcel, i28, z02.CREATOR);
                            break;
                        case 11:
                            z02VarArr3 = (z02[]) pd1.C(parcel, i28, z02.CREATOR);
                            break;
                        case '\f':
                            zT18 = pd1.T(parcel, i28);
                            break;
                        case '\r':
                            iX47 = pd1.X(parcel, i28);
                            break;
                        case 14:
                            zT19 = pd1.T(parcel, i28);
                            break;
                        case 15:
                            strA34 = pd1.A(parcel, i28);
                            break;
                    }
                }
                pd1.F(parcel, iJ25);
                return new am2(iX44, iX45, iX46, strA33, iBinderW, scopeArr, bundle, account, z02VarArr2, z02VarArr3, zT18, iX47, zT19, strA34);
            case 27:
                int iJ26 = pd1.j0(parcel);
                while (parcel.dataPosition() < iJ26) {
                    int i29 = parcel.readInt();
                    if (((char) i29) != 2) {
                        pd1.e0(parcel, i29);
                    } else {
                        iX3 = pd1.X(parcel, i29);
                    }
                }
                pd1.F(parcel, iJ26);
                return new r88(iX3);
            case 28:
                int iJ27 = pd1.j0(parcel);
                double dV8 = 0.0d;
                String strA35 = null;
                ArrayList arrayListB4 = null;
                mh3 mh3Var = null;
                ng0 ng0Var = null;
                ArrayList arrayListB5 = null;
                l88 l88Var = null;
                r88 r88Var = null;
                boolean zT20 = false;
                boolean zT21 = false;
                boolean zT22 = false;
                boolean zT23 = false;
                boolean zT24 = false;
                boolean zT25 = false;
                boolean zT26 = false;
                boolean zT27 = false;
                boolean zT28 = false;
                boolean zT29 = false;
                while (parcel.dataPosition() < iJ27) {
                    int i30 = parcel.readInt();
                    switch ((char) i30) {
                        case 2:
                            strA35 = pd1.A(parcel, i30);
                            break;
                        case 3:
                            arrayListB4 = pd1.B(parcel, i30);
                            break;
                        case 4:
                            zT20 = pd1.T(parcel, i30);
                            break;
                        case 5:
                            mh3Var = (mh3) pd1.z(parcel, i30, mh3.CREATOR);
                            break;
                        case 6:
                            zT21 = pd1.T(parcel, i30);
                            break;
                        case 7:
                            ng0Var = (ng0) pd1.z(parcel, i30, ng0.CREATOR);
                            break;
                        case '\b':
                            zT22 = pd1.T(parcel, i30);
                            break;
                        case '\t':
                            dV8 = pd1.V(parcel, i30);
                            break;
                        case '\n':
                            zT23 = pd1.T(parcel, i30);
                            break;
                        case 11:
                            zT24 = pd1.T(parcel, i30);
                            break;
                        case '\f':
                            zT25 = pd1.T(parcel, i30);
                            break;
                        case '\r':
                            arrayListB5 = pd1.B(parcel, i30);
                            break;
                        case 14:
                            zT26 = pd1.T(parcel, i30);
                            break;
                        case 15:
                            pd1.X(parcel, i30);
                            break;
                        case 16:
                            zT27 = pd1.T(parcel, i30);
                            break;
                        case 17:
                            l88Var = (l88) pd1.z(parcel, i30, l88.CREATOR);
                            break;
                        case 18:
                            r88Var = (r88) pd1.z(parcel, i30, r88.CREATOR);
                            break;
                        case 19:
                            zT28 = pd1.T(parcel, i30);
                            break;
                        case 20:
                            zT29 = pd1.T(parcel, i30);
                            break;
                        default:
                            pd1.e0(parcel, i30);
                            break;
                    }
                }
                pd1.F(parcel, iJ27);
                return new og0(strA35, arrayListB4, zT20, mh3Var, zT21, ng0Var, zT22, dV8, zT23, zT24, zT25, arrayListB5, zT26, zT27, l88Var, r88Var, zT28, zT29);
            default:
                int iJ28 = pd1.j0(parcel);
                String strA36 = null;
                while (parcel.dataPosition() < iJ28) {
                    int i31 = parcel.readInt();
                    char c16 = (char) i31;
                    if (c16 == 2) {
                        strA = pd1.A(parcel, i31);
                    } else if (c16 == 3) {
                        iX2 = pd1.X(parcel, i31);
                    } else if (c16 != 4) {
                        pd1.e0(parcel, i31);
                    } else {
                        strA36 = pd1.A(parcel, i31);
                    }
                }
                pd1.F(parcel, iJ28);
                return new eu4(strA, iX2, strA36);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g54[i];
            case 1:
                return new i54[i];
            case 2:
                return new k54[i];
            case 3:
                return new u54[i];
            case 4:
                return new v54[i];
            case 5:
                return new w54[i];
            case 6:
                return new h94[i];
            case 7:
                return new fq0[i];
            case 8:
                return new k6[i];
            case 9:
                return new MediaTrack[i];
            case 10:
                return new Scope[i];
            case 11:
                return new sq[i];
            case 12:
                return new n77[i];
            case 13:
                return new cm7[i];
            case 14:
                return new eo7[i];
            case 15:
                return new Status[i];
            case 16:
                return new x68[i];
            case 17:
                return new y68[i];
            case 18:
                return new z68[i];
            case 19:
                return new c78[i];
            case 20:
                return new j78[i];
            case 21:
                return new o13[i];
            case 22:
                return new BinderWrapper[i];
            case 23:
                return new f88[i];
            case 24:
                return new iv0[i];
            case 25:
                return new l88[i];
            case 26:
                return new am2[i];
            case 27:
                return new r88[i];
            case 28:
                return new og0[i];
            default:
                return new eu4[i];
        }
    }
}
