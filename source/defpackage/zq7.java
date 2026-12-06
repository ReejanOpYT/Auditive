package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zq7 extends r2 {
    public static final Parcelable.Creator<zq7> CREATOR = new ev6((byte) 9);
    public final int i;
    public final Uri m;
    public final int n;
    public final int o;

    /* JADX WARN: Illegal instructions before constructor call */
    public zq7(JSONObject jSONObject) {
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        this(uri, jSONObject.optInt("width", 0), jSONObject.optInt("height", 0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zq7)) {
            zq7 zq7Var = (zq7) obj;
            if (vf1.s(this.m, zq7Var.m) && this.n == zq7Var.n && this.o == zq7Var.o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.m, Integer.valueOf(this.n), Integer.valueOf(this.o)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String string = this.m.toString();
        StringBuilder sbR = g21.r(this.n, this.o, "Image ", "x", Stream.ID_UNKNOWN);
        sbR.append(string);
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iI0 = be1.I0(parcel, 20293);
        be1.H0(parcel, 1, 4);
        parcel.writeInt(this.i);
        be1.A0(parcel, 2, this.m, i);
        be1.H0(parcel, 3, 4);
        parcel.writeInt(this.n);
        be1.H0(parcel, 4, 4);
        parcel.writeInt(this.o);
        be1.J0(parcel, iI0);
    }

    public zq7(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ed0.j("url cannot be null");
            throw null;
        }
        if (i < 0 || i2 < 0) {
            ed0.j("width and height must not be negative");
            throw null;
        }
    }

    public zq7(int i, Uri uri, int i2, int i3) {
        this.i = i;
        this.m = uri;
        this.n = i2;
        this.o = i3;
    }
}
