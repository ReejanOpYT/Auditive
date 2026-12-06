package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dv0 extends r2 {
    public final int i;
    public final int m;
    public final PendingIntent n;
    public final String o;
    public final Integer p;
    public static final dv0 q = new dv0(0, null, null);
    public static final Parcelable.Creator<dv0> CREATOR = new ev6(16);

    public dv0(int i, int i2, PendingIntent pendingIntent, String str, Integer num) {
        this.i = i;
        this.m = i2;
        this.n = pendingIntent;
        this.o = str;
        this.p = num;
    }

    public static String b(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dv0)) {
            return false;
        }
        dv0 dv0Var = (dv0) obj;
        return this.m == dv0Var.m && vf1.s(this.n, dv0Var.n) && vf1.s(this.o, dv0Var.o) && vf1.s(this.p, dv0Var.p);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.m), this.n, this.o, this.p});
    }

    public final String toString() {
        pb4 pb4Var = new pb4(this);
        pb4Var.s(b(this.m), "statusCode");
        pb4Var.s(this.n, "resolution");
        pb4Var.s(this.o, "message");
        pb4Var.s(this.p, "clientMethodKey");
        return pb4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.H0(parcel, 1, 4);
        parcel.writeInt(this.i);
        be1.H0(parcel, 2, 4);
        parcel.writeInt(this.m);
        be1.A0(parcel, 3, this.n, i);
        be1.B0(parcel, 4, this.o);
        be1.y0(parcel, 5, this.p);
        be1.J0(parcel, iI0);
    }

    public dv0(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str, null);
    }
}
