package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.be1;
import defpackage.dv0;
import defpackage.fx5;
import defpackage.pb4;
import defpackage.ph7;
import defpackage.r2;
import defpackage.v58;
import defpackage.vf1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends r2 implements fx5, ReflectedParcelable {
    public final int i;
    public final String m;
    public final PendingIntent n;
    public final dv0 o;
    public static final Status p = new Status(0, null, null, null);
    public static final Status q = new Status(15, null, null, null);
    public static final Status r = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new v58(15);

    public Status(int i, String str, PendingIntent pendingIntent, dv0 dv0Var) {
        this.i = i;
        this.m = str;
        this.n = pendingIntent;
        this.o = dv0Var;
    }

    @Override // defpackage.fx5
    public final Status a() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.i == status.i && vf1.s(this.m, status.m) && vf1.s(this.n, status.n) && vf1.s(this.o, status.o);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.i), this.m, this.n, this.o});
    }

    public final String toString() {
        pb4 pb4Var = new pb4(this);
        String strE = this.m;
        if (strE == null) {
            int i = this.i;
            switch (i) {
                case -1:
                    strE = "SUCCESS_CACHE";
                    break;
                case 0:
                    strE = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strE = ph7.e(i, "unknown status code: ", new StringBuilder(String.valueOf(i).length() + 21));
                    break;
                case 2:
                    strE = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strE = "SERVICE_DISABLED";
                    break;
                case 4:
                    strE = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strE = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strE = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strE = "NETWORK_ERROR";
                    break;
                case 8:
                    strE = "INTERNAL_ERROR";
                    break;
                case 10:
                    strE = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strE = "ERROR";
                    break;
                case 14:
                    strE = "INTERRUPTED";
                    break;
                case 15:
                    strE = "TIMEOUT";
                    break;
                case 16:
                    strE = "CANCELED";
                    break;
                case 17:
                    strE = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strE = "DEAD_CLIENT";
                    break;
                case 19:
                    strE = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strE = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strE = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strE = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        pb4Var.s(strE, "statusCode");
        pb4Var.s(this.n, "resolution");
        return pb4Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.H0(parcel, 1, 4);
        parcel.writeInt(this.i);
        be1.B0(parcel, 2, this.m);
        be1.A0(parcel, 3, this.n, i);
        be1.A0(parcel, 4, this.o, i);
        be1.J0(parcel, iI0);
    }
}
