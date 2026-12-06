package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class dq7 implements nb4 {
    public static final Parcelable.Creator<dq7> CREATOR = new ev6(5);
    public final String i;
    public final String m;

    public dq7(Parcel parcel) {
        String string = parcel.readString();
        int i = nl7.a;
        this.i = string;
        this.m = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            dq7 dq7Var = (dq7) obj;
            if (this.i.equals(dq7Var.i) && this.m.equals(dq7Var.m)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.nb4
    public final void g(j54 j54Var) {
        String str = this.i;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    b = 0;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b = 1;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b = 2;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b = 3;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b = 4;
                }
                break;
        }
        String str2 = this.m;
        switch (b) {
            case 0:
                j54Var.c = str2;
                break;
            case 1:
                j54Var.a = str2;
                break;
            case 2:
                j54Var.g = str2;
                break;
            case 3:
                j54Var.d = str2;
                break;
            case 4:
                j54Var.b = str2;
                break;
        }
    }

    public final int hashCode() {
        return this.m.hashCode() + gn4.d(527, 31, this.i);
    }

    public final String toString() {
        return "VC: " + this.i + "=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.i);
        parcel.writeString(this.m);
    }

    public dq7(String str, String str2) {
        this.i = f18.J(str);
        this.m = str2;
    }
}
