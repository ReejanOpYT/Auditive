package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ev6 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ev6(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        int iX = 0;
        boolean zT = false;
        boolean zT2 = false;
        int iX2 = 0;
        int iX3 = 0;
        int iX4 = 0;
        int iX5 = 0;
        ArrayList arrayListD = null;
        String strA = null;
        String strA2 = null;
        f48 f48Var = null;
        String strA3 = null;
        sq sqVar = null;
        Account account = null;
        dv0 dv0Var = null;
        ArrayList arrayListB = null;
        Uri uri = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                return new fv6(parcel);
            case 1:
                String string = parcel.readString();
                string.getClass();
                String string2 = parcel.readString();
                String[] strArrCreateStringArray = parcel.createStringArray();
                strArrCreateStringArray.getClass();
                return new g67(string, string2, m23.l(strArrCreateStringArray));
            case 2:
                return new p97(parcel.readLong(), parcel.readLong());
            case 3:
                return new pk7(parcel);
            case 4:
                return new cq7(parcel);
            case 5:
                return new dq7(parcel);
            case 6:
                int iJ0 = pd1.j0(parcel);
                while (parcel.dataPosition() < iJ0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iX = pd1.X(parcel, i);
                    } else if (c != 2) {
                        pd1.e0(parcel, i);
                    } else {
                        arrayListD = pd1.D(parcel, i, xb4.CREATOR);
                    }
                }
                pd1.F(parcel, iJ0);
                return new e37(iX, arrayListD);
            case 7:
                int iJ1 = pd1.j0(parcel);
                int iX6 = 0;
                while (parcel.dataPosition() < iJ1) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        iX5 = pd1.X(parcel, i2);
                    } else if (c2 == 2) {
                        iX6 = pd1.X(parcel, i2);
                    } else if (c2 != 3) {
                        pd1.e0(parcel, i2);
                    } else {
                        intent = (Intent) pd1.z(parcel, i2, Intent.CREATOR);
                    }
                }
                pd1.F(parcel, iJ1);
                return new g18(iX5, iX6, intent);
            case 8:
                int iJ2 = pd1.j0(parcel);
                long jZ = 0;
                String strA4 = null;
                String strA5 = null;
                String strA6 = null;
                String strA7 = null;
                Uri uri2 = null;
                String strA8 = null;
                String strA9 = null;
                ArrayList arrayListD2 = null;
                String strA10 = null;
                String strA11 = null;
                while (parcel.dataPosition() < iJ2) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 2:
                            strA4 = pd1.A(parcel, i3);
                            break;
                        case 3:
                            strA5 = pd1.A(parcel, i3);
                            break;
                        case 4:
                            strA6 = pd1.A(parcel, i3);
                            break;
                        case 5:
                            strA7 = pd1.A(parcel, i3);
                            break;
                        case 6:
                            uri2 = (Uri) pd1.z(parcel, i3, Uri.CREATOR);
                            break;
                        case 7:
                            strA8 = pd1.A(parcel, i3);
                            break;
                        case '\b':
                            jZ = pd1.Z(parcel, i3);
                            break;
                        case '\t':
                            strA9 = pd1.A(parcel, i3);
                            break;
                        case '\n':
                            arrayListD2 = pd1.D(parcel, i3, Scope.CREATOR);
                            break;
                        case 11:
                            strA10 = pd1.A(parcel, i3);
                            break;
                        case '\f':
                            strA11 = pd1.A(parcel, i3);
                            break;
                        default:
                            pd1.e0(parcel, i3);
                            break;
                    }
                }
                pd1.F(parcel, iJ2);
                return new GoogleSignInAccount(strA4, strA5, strA6, strA7, uri2, strA8, jZ, strA9, arrayListD2, strA10, strA11);
            case 9:
                int iJ3 = pd1.j0(parcel);
                int iX7 = 0;
                int iX8 = 0;
                while (parcel.dataPosition() < iJ3) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iX4 = pd1.X(parcel, i4);
                    } else if (c3 == 2) {
                        uri = (Uri) pd1.z(parcel, i4, Uri.CREATOR);
                    } else if (c3 == 3) {
                        iX7 = pd1.X(parcel, i4);
                    } else if (c3 != 4) {
                        pd1.e0(parcel, i4);
                    } else {
                        iX8 = pd1.X(parcel, i4);
                    }
                }
                pd1.F(parcel, iJ3);
                return new zq7(iX4, uri, iX7, iX8);
            case 10:
                int iJ4 = pd1.j0(parcel);
                String strA12 = null;
                while (parcel.dataPosition() < iJ4) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        arrayListB = pd1.B(parcel, i5);
                    } else if (c4 != 2) {
                        pd1.e0(parcel, i5);
                    } else {
                        strA12 = pd1.A(parcel, i5);
                    }
                }
                pd1.F(parcel, iJ4);
                return new e28(strA12, arrayListB);
            case 11:
                int iJ5 = pd1.j0(parcel);
                m28 m28Var = null;
                while (parcel.dataPosition() < iJ5) {
                    int i6 = parcel.readInt();
                    char c5 = (char) i6;
                    if (c5 == 1) {
                        iX3 = pd1.X(parcel, i6);
                    } else if (c5 == 2) {
                        dv0Var = (dv0) pd1.z(parcel, i6, dv0.CREATOR);
                    } else if (c5 != 3) {
                        pd1.e0(parcel, i6);
                    } else {
                        m28Var = (m28) pd1.z(parcel, i6, m28.CREATOR);
                    }
                }
                pd1.F(parcel, iJ5);
                return new h28(iX3, dv0Var, m28Var);
            case 12:
                int iJ6 = pd1.j0(parcel);
                int iX9 = -1;
                long jZ2 = 0;
                long jZ3 = 0;
                int iX10 = 0;
                int iX11 = 0;
                int iX12 = 0;
                int iX13 = 0;
                String strA13 = null;
                String strA14 = null;
                while (parcel.dataPosition() < iJ6) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 1:
                            iX10 = pd1.X(parcel, i7);
                            break;
                        case 2:
                            iX11 = pd1.X(parcel, i7);
                            break;
                        case 3:
                            iX12 = pd1.X(parcel, i7);
                            break;
                        case 4:
                            jZ2 = pd1.Z(parcel, i7);
                            break;
                        case 5:
                            jZ3 = pd1.Z(parcel, i7);
                            break;
                        case 6:
                            strA13 = pd1.A(parcel, i7);
                            break;
                        case 7:
                            strA14 = pd1.A(parcel, i7);
                            break;
                        case '\b':
                            iX13 = pd1.X(parcel, i7);
                            break;
                        case '\t':
                            iX9 = pd1.X(parcel, i7);
                            break;
                        default:
                            pd1.e0(parcel, i7);
                            break;
                    }
                }
                pd1.F(parcel, iJ6);
                return new xb4(iX10, iX11, iX12, jZ2, jZ3, strA13, strA14, iX13, iX9);
            case 13:
                int iJ7 = pd1.j0(parcel);
                int iX14 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iJ7) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        iX2 = pd1.X(parcel, i8);
                    } else if (c6 == 2) {
                        account = (Account) pd1.z(parcel, i8, Account.CREATOR);
                    } else if (c6 == 3) {
                        iX14 = pd1.X(parcel, i8);
                    } else if (c6 != 4) {
                        pd1.e0(parcel, i8);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) pd1.z(parcel, i8, GoogleSignInAccount.CREATOR);
                    }
                }
                pd1.F(parcel, iJ7);
                return new l28(iX2, account, iX14, googleSignInAccount);
            case 14:
                int iJ8 = pd1.j0(parcel);
                int iX15 = 0;
                boolean zT3 = false;
                boolean zT4 = false;
                IBinder iBinderW = null;
                dv0 dv0Var2 = null;
                while (parcel.dataPosition() < iJ8) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iX15 = pd1.X(parcel, i9);
                    } else if (c7 == 2) {
                        iBinderW = pd1.W(parcel, i9);
                    } else if (c7 == 3) {
                        dv0Var2 = (dv0) pd1.z(parcel, i9, dv0.CREATOR);
                    } else if (c7 == 4) {
                        zT3 = pd1.T(parcel, i9);
                    } else if (c7 != 5) {
                        pd1.e0(parcel, i9);
                    } else {
                        zT4 = pd1.T(parcel, i9);
                    }
                }
                pd1.F(parcel, iJ8);
                return new m28(iX15, iBinderW, dv0Var2, zT3, zT4);
            case 15:
                int iJ9 = pd1.j0(parcel);
                boolean zT5 = false;
                boolean zT6 = false;
                String strA15 = null;
                String strA16 = null;
                IBinder iBinderW2 = null;
                nu4 nu4Var = null;
                while (parcel.dataPosition() < iJ9) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 2:
                            strA15 = pd1.A(parcel, i10);
                            break;
                        case 3:
                            strA16 = pd1.A(parcel, i10);
                            break;
                        case 4:
                            iBinderW2 = pd1.W(parcel, i10);
                            break;
                        case 5:
                            nu4Var = (nu4) pd1.z(parcel, i10, nu4.CREATOR);
                            break;
                        case 6:
                            zT5 = pd1.T(parcel, i10);
                            break;
                        case 7:
                            zT6 = pd1.T(parcel, i10);
                            break;
                        default:
                            pd1.e0(parcel, i10);
                            break;
                    }
                }
                pd1.F(parcel, iJ9);
                return new ng0(strA15, strA16, iBinderW2, nu4Var, zT5, zT6);
            case 16:
                int iJ10 = pd1.j0(parcel);
                int iX16 = 0;
                int iX17 = 0;
                PendingIntent pendingIntent = null;
                String strA17 = null;
                Integer numY = null;
                while (parcel.dataPosition() < iJ10) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        iX16 = pd1.X(parcel, i11);
                    } else if (c8 == 2) {
                        iX17 = pd1.X(parcel, i11);
                    } else if (c8 == 3) {
                        pendingIntent = (PendingIntent) pd1.z(parcel, i11, PendingIntent.CREATOR);
                    } else if (c8 == 4) {
                        strA17 = pd1.A(parcel, i11);
                    } else if (c8 != 5) {
                        pd1.e0(parcel, i11);
                    } else {
                        numY = pd1.Y(parcel, i11);
                    }
                }
                pd1.F(parcel, iJ10);
                return new dv0(iX16, iX17, pendingIntent, strA17, numY);
            case 17:
                int iJ11 = pd1.j0(parcel);
                long jZ4 = 0;
                long jZ5 = 0;
                String strA18 = null;
                String strA19 = null;
                String strA20 = null;
                String strA21 = null;
                String strA22 = null;
                String strA23 = null;
                String strA24 = null;
                String strA25 = null;
                String strA26 = null;
                cm7 cm7Var = null;
                while (parcel.dataPosition() < iJ11) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 2:
                            strA18 = pd1.A(parcel, i12);
                            break;
                        case 3:
                            strA19 = pd1.A(parcel, i12);
                            break;
                        case 4:
                            jZ4 = pd1.Z(parcel, i12);
                            break;
                        case 5:
                            strA20 = pd1.A(parcel, i12);
                            break;
                        case 6:
                            strA21 = pd1.A(parcel, i12);
                            break;
                        case 7:
                            strA22 = pd1.A(parcel, i12);
                            break;
                        case '\b':
                            strA23 = pd1.A(parcel, i12);
                            break;
                        case '\t':
                            strA24 = pd1.A(parcel, i12);
                            break;
                        case '\n':
                            strA25 = pd1.A(parcel, i12);
                            break;
                        case 11:
                            jZ5 = pd1.Z(parcel, i12);
                            break;
                        case '\f':
                            strA26 = pd1.A(parcel, i12);
                            break;
                        case '\r':
                            cm7Var = (cm7) pd1.z(parcel, i12, cm7.CREATOR);
                            break;
                        default:
                            pd1.e0(parcel, i12);
                            break;
                    }
                }
                pd1.F(parcel, iJ11);
                return new i6(strA18, strA19, jZ4, strA20, strA21, strA22, strA23, strA24, strA25, jZ5, strA26, cm7Var);
            case 18:
                int iJ12 = pd1.j0(parcel);
                int iX18 = 0;
                boolean zT7 = false;
                boolean zT8 = false;
                boolean zT9 = false;
                boolean zT10 = false;
                String strA27 = null;
                String strA28 = null;
                String strA29 = null;
                String strA30 = null;
                String strA31 = null;
                while (parcel.dataPosition() < iJ12) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 2:
                            iX18 = pd1.X(parcel, i13);
                            break;
                        case 3:
                            zT7 = pd1.T(parcel, i13);
                            break;
                        case 4:
                            zT8 = pd1.T(parcel, i13);
                            break;
                        case 5:
                            strA27 = pd1.A(parcel, i13);
                            break;
                        case 6:
                            strA28 = pd1.A(parcel, i13);
                            break;
                        case 7:
                            strA29 = pd1.A(parcel, i13);
                            break;
                        case '\b':
                            strA30 = pd1.A(parcel, i13);
                            break;
                        case '\t':
                            strA31 = pd1.A(parcel, i13);
                            break;
                        case '\n':
                            zT9 = pd1.T(parcel, i13);
                            break;
                        case 11:
                            zT10 = pd1.T(parcel, i13);
                            break;
                        default:
                            pd1.e0(parcel, i13);
                            break;
                    }
                }
                pd1.F(parcel, iJ12);
                return new v28(iX18, zT7, zT8, strA27, strA28, strA29, strA30, strA31, zT9, zT10);
            case 19:
                int iJ13 = pd1.j0(parcel);
                double dV = 0.0d;
                double dV2 = 0.0d;
                int iX19 = 0;
                int iX20 = 0;
                h48 h48Var = null;
                while (parcel.dataPosition() < iJ13) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 2:
                            dV = pd1.V(parcel, i14);
                            break;
                        case 3:
                            zT2 = pd1.T(parcel, i14);
                            break;
                        case 4:
                            iX19 = pd1.X(parcel, i14);
                            break;
                        case 5:
                            sqVar = (sq) pd1.z(parcel, i14, sq.CREATOR);
                            break;
                        case 6:
                            iX20 = pd1.X(parcel, i14);
                            break;
                        case 7:
                            h48Var = (h48) pd1.z(parcel, i14, h48.CREATOR);
                            break;
                        case '\b':
                            dV2 = pd1.V(parcel, i14);
                            break;
                        default:
                            pd1.e0(parcel, i14);
                            break;
                    }
                }
                pd1.F(parcel, iJ13);
                j38 j38Var = new j38();
                j38Var.i = dV;
                j38Var.m = zT2;
                j38Var.n = iX19;
                j38Var.o = sqVar;
                j38Var.p = iX20;
                j38Var.q = h48Var;
                j38Var.r = dV2;
                return j38Var;
            case 20:
                int iJ14 = pd1.j0(parcel);
                int iX21 = 0;
                int iX22 = 0;
                int iX23 = 0;
                boolean zT11 = false;
                boolean zT12 = false;
                while (parcel.dataPosition() < iJ14) {
                    int i15 = parcel.readInt();
                    char c9 = (char) i15;
                    if (c9 == 1) {
                        iX21 = pd1.X(parcel, i15);
                    } else if (c9 == 2) {
                        zT11 = pd1.T(parcel, i15);
                    } else if (c9 == 3) {
                        zT12 = pd1.T(parcel, i15);
                    } else if (c9 == 4) {
                        iX22 = pd1.X(parcel, i15);
                    } else if (c9 != 5) {
                        pd1.e0(parcel, i15);
                    } else {
                        iX23 = pd1.X(parcel, i15);
                    }
                }
                pd1.F(parcel, iJ14);
                return new bz5(iX21, iX22, iX23, zT11, zT12);
            case 21:
                int iJ15 = pd1.j0(parcel);
                String strA32 = null;
                while (parcel.dataPosition() < iJ15) {
                    int i16 = parcel.readInt();
                    char c10 = (char) i16;
                    if (c10 == 1) {
                        strA3 = pd1.A(parcel, i16);
                    } else if (c10 != 2) {
                        pd1.e0(parcel, i16);
                    } else {
                        strA32 = pd1.A(parcel, i16);
                    }
                }
                pd1.F(parcel, iJ15);
                return new k01(strA3, strA32);
            case 22:
                int iJ16 = pd1.j0(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < iJ16) {
                    int i17 = parcel.readInt();
                    char c11 = (char) i17;
                    if (c11 == 2) {
                        pd1.k0(parcel, i17, 4);
                        f = parcel.readFloat();
                    } else if (c11 == 3) {
                        pd1.k0(parcel, i17, 4);
                        f2 = parcel.readFloat();
                    } else if (c11 != 4) {
                        pd1.e0(parcel, i17);
                    } else {
                        pd1.k0(parcel, i17, 4);
                        f3 = parcel.readFloat();
                    }
                }
                pd1.F(parcel, iJ16);
                return new f48(f, f2, f3);
            case 23:
                int iJ17 = pd1.j0(parcel);
                f48 f48Var2 = null;
                while (parcel.dataPosition() < iJ17) {
                    int i18 = parcel.readInt();
                    char c12 = (char) i18;
                    if (c12 == 2) {
                        f48Var = (f48) pd1.z(parcel, i18, f48.CREATOR);
                    } else if (c12 != 3) {
                        pd1.e0(parcel, i18);
                    } else {
                        f48Var2 = (f48) pd1.z(parcel, i18, f48.CREATOR);
                    }
                }
                pd1.F(parcel, iJ17);
                return new h48(f48Var, f48Var2);
            case 24:
                int iJ18 = pd1.j0(parcel);
                while (parcel.dataPosition() < iJ18) {
                    int i19 = parcel.readInt();
                    if (((char) i19) != 2) {
                        pd1.e0(parcel, i19);
                    } else {
                        strA2 = pd1.A(parcel, i19);
                    }
                }
                pd1.F(parcel, iJ18);
                return new o28(strA2);
            case 25:
                int iJ19 = pd1.j0(parcel);
                long jZ6 = -1;
                int iX24 = 0;
                boolean zT13 = false;
                String strA33 = null;
                while (parcel.dataPosition() < iJ19) {
                    int i20 = parcel.readInt();
                    char c13 = (char) i20;
                    if (c13 == 1) {
                        strA33 = pd1.A(parcel, i20);
                    } else if (c13 == 2) {
                        iX24 = pd1.X(parcel, i20);
                    } else if (c13 == 3) {
                        jZ6 = pd1.Z(parcel, i20);
                    } else if (c13 != 4) {
                        pd1.e0(parcel, i20);
                    } else {
                        zT13 = pd1.T(parcel, i20);
                    }
                }
                pd1.F(parcel, iJ19);
                return new z02(strA33, iX24, jZ6, zT13);
            case 26:
                int iJ20 = pd1.j0(parcel);
                long jZ7 = 0;
                long jZ8 = 0;
                boolean zT14 = false;
                boolean zT15 = false;
                boolean zT16 = false;
                String strA34 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < iJ20) {
                    int i21 = parcel.readInt();
                    switch ((char) i21) {
                        case 2:
                            jZ7 = pd1.Z(parcel, i21);
                            break;
                        case 3:
                            strA34 = pd1.A(parcel, i21);
                            break;
                        case 4:
                            jZ8 = pd1.Z(parcel, i21);
                            break;
                        case 5:
                            zT14 = pd1.T(parcel, i21);
                            break;
                        case 6:
                            int iA0 = pd1.a0(parcel, i21);
                            int iDataPosition = parcel.dataPosition();
                            if (iA0 != 0) {
                                String[] strArrCreateStringArray2 = parcel.createStringArray();
                                parcel.setDataPosition(iDataPosition + iA0);
                                strArr = strArrCreateStringArray2;
                            } else {
                                strArr = null;
                            }
                            break;
                        case 7:
                            zT15 = pd1.T(parcel, i21);
                            break;
                        case '\b':
                            zT16 = pd1.T(parcel, i21);
                            break;
                        default:
                            pd1.e0(parcel, i21);
                            break;
                    }
                }
                pd1.F(parcel, iJ20);
                return new j6(jZ7, strA34, jZ8, zT14, strArr, zT15, zT16);
            case 27:
                int iJ21 = pd1.j0(parcel);
                boolean zT17 = false;
                k01 k01Var = null;
                while (parcel.dataPosition() < iJ21) {
                    int i22 = parcel.readInt();
                    char c14 = (char) i22;
                    if (c14 == 2) {
                        zT = pd1.T(parcel, i22);
                    } else if (c14 == 3) {
                        strA = pd1.A(parcel, i22);
                    } else if (c14 == 4) {
                        zT17 = pd1.T(parcel, i22);
                    } else if (c14 != 5) {
                        pd1.e0(parcel, i22);
                    } else {
                        k01Var = (k01) pd1.z(parcel, i22, k01.CREATOR);
                    }
                }
                pd1.F(parcel, iJ21);
                return new mh3(zT, strA, zT17, k01Var);
            case 28:
                int iJ22 = pd1.j0(parcel);
                long jZ9 = 0;
                String strA35 = null;
                String strA36 = null;
                Integer numY2 = null;
                String strA37 = null;
                while (parcel.dataPosition() < iJ22) {
                    int i23 = parcel.readInt();
                    char c15 = (char) i23;
                    if (c15 == 2) {
                        strA36 = pd1.A(parcel, i23);
                    } else if (c15 == 3) {
                        jZ9 = pd1.Z(parcel, i23);
                    } else if (c15 == 4) {
                        numY2 = pd1.Y(parcel, i23);
                    } else if (c15 == 5) {
                        strA37 = pd1.A(parcel, i23);
                    } else if (c15 != 6) {
                        pd1.e0(parcel, i23);
                    } else {
                        strA35 = pd1.A(parcel, i23);
                    }
                }
                pd1.F(parcel, iJ22);
                Pattern pattern = zg0.a;
                if (strA35 == null) {
                    jSONObject = null;
                } else {
                    try {
                        jSONObject = new JSONObject(strA35);
                    } catch (JSONException unused) {
                        jSONObject = null;
                    }
                }
                return new MediaError(strA36, jZ9, numY2, strA37, jSONObject);
            default:
                int iJ23 = pd1.j0(parcel);
                long jZ10 = 0;
                long jZ11 = 0;
                int iX25 = 0;
                String strA38 = null;
                String strA39 = null;
                k54 k54Var = null;
                ArrayList arrayListD3 = null;
                n77 n77Var = null;
                String strA40 = null;
                ArrayList arrayListD4 = null;
                ArrayList arrayListD5 = null;
                String strA41 = null;
                cm7 cm7Var2 = null;
                String strA42 = null;
                String strA43 = null;
                String strA44 = null;
                String strA45 = null;
                while (parcel.dataPosition() < iJ23) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 2:
                            strA38 = pd1.A(parcel, i24);
                            break;
                        case 3:
                            iX25 = pd1.X(parcel, i24);
                            break;
                        case 4:
                            strA39 = pd1.A(parcel, i24);
                            break;
                        case 5:
                            k54Var = (k54) pd1.z(parcel, i24, k54.CREATOR);
                            break;
                        case 6:
                            jZ10 = pd1.Z(parcel, i24);
                            break;
                        case 7:
                            arrayListD3 = pd1.D(parcel, i24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            n77Var = (n77) pd1.z(parcel, i24, n77.CREATOR);
                            break;
                        case '\t':
                            strA40 = pd1.A(parcel, i24);
                            break;
                        case '\n':
                            arrayListD4 = pd1.D(parcel, i24, j6.CREATOR);
                            break;
                        case 11:
                            arrayListD5 = pd1.D(parcel, i24, i6.CREATOR);
                            break;
                        case '\f':
                            strA41 = pd1.A(parcel, i24);
                            break;
                        case '\r':
                            cm7Var2 = (cm7) pd1.z(parcel, i24, cm7.CREATOR);
                            break;
                        case 14:
                            jZ11 = pd1.Z(parcel, i24);
                            break;
                        case 15:
                            strA42 = pd1.A(parcel, i24);
                            break;
                        case 16:
                            strA43 = pd1.A(parcel, i24);
                            break;
                        case 17:
                            strA44 = pd1.A(parcel, i24);
                            break;
                        case 18:
                            strA45 = pd1.A(parcel, i24);
                            break;
                        default:
                            pd1.e0(parcel, i24);
                            break;
                    }
                }
                pd1.F(parcel, iJ23);
                return new MediaInfo(strA38, iX25, strA39, k54Var, jZ10, arrayListD3, n77Var, strA40, arrayListD4, arrayListD5, strA41, cm7Var2, jZ11, strA42, strA43, strA44, strA45);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new fv6[i];
            case 1:
                return new g67[i];
            case 2:
                return new p97[i];
            case 3:
                return new pk7[i];
            case 4:
                return new cq7[i];
            case 5:
                return new dq7[i];
            case 6:
                return new e37[i];
            case 7:
                return new g18[i];
            case 8:
                return new GoogleSignInAccount[i];
            case 9:
                return new zq7[i];
            case 10:
                return new e28[i];
            case 11:
                return new h28[i];
            case 12:
                return new xb4[i];
            case 13:
                return new l28[i];
            case 14:
                return new m28[i];
            case 15:
                return new ng0[i];
            case 16:
                return new dv0[i];
            case 17:
                return new i6[i];
            case 18:
                return new v28[i];
            case 19:
                return new j38[i];
            case 20:
                return new bz5[i];
            case 21:
                return new k01[i];
            case 22:
                return new f48[i];
            case 23:
                return new h48[i];
            case 24:
                return new o28[i];
            case 25:
                return new z02[i];
            case 26:
                return new j6[i];
            case 27:
                return new mh3[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
