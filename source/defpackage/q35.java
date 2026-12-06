package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q35 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ q35(byte b) {
        this.a = b;
    }

    public static r35 a(Parcel parcel, ClassLoader classLoader) {
        iq6 iq6Var;
        if (classLoader == null) {
            classLoader = q35.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            iq6Var = y06.B;
        } else if (i == 1) {
            iq6Var = y06.G;
        } else {
            if (i != 2) {
                ed0.l(gn4.m(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            iq6Var = fc8.A;
        }
        return new r35(value, iq6Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return n.m;
                }
                ed0.l("superState must be null");
                return null;
            case 2:
                return new os5(parcel, classLoader);
            default:
                return new za7(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new r35[i];
            case 1:
                return new n[i];
            case 2:
                return new os5[i];
            default:
                return new za7[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return n.m;
                }
                ed0.l("superState must be null");
                return null;
            case 2:
                return new os5(parcel, null);
            default:
                return new za7(parcel, null);
        }
    }
}
