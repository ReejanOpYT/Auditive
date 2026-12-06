package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.SnapshotStateList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lq6 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public static SnapshotStateList a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = lq6.class.getClassLoader();
        }
        int i = parcel.readInt();
        if (i == 0) {
            return new SnapshotStateList();
        }
        k65 k65VarG = qo6.m.g();
        for (int i2 = 0; i2 < i; i2++) {
            k65VarG.add(parcel.readValue(classLoader));
        }
        return new SnapshotStateList(k65VarG.d());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                return new j14(parcel, null);
            default:
                return new r66(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new SnapshotStateList[i];
            case 1:
                return new j14[i];
            default:
                return new r66[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                return new j14(parcel, classLoader);
            default:
                return new r66(parcel, classLoader);
        }
    }
}
