package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m54 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        t03 t03Var = null;
        switch (this.a) {
            case 0:
                return new MediaMetadataCompat(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 3:
                String string = parcel.readString();
                string.getClass();
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 < i; i2++) {
                    String string2 = parcel.readString();
                    string2.getClass();
                    String string3 = parcel.readString();
                    string3.getClass();
                    linkedHashMap.put(string2, string3);
                }
                return new o94(string, linkedHashMap);
            case 4:
                return new ob4(parcel);
            case 5:
                return new jc4(parcel);
            case 6:
                return new xf4(parcel);
            case 7:
                return new og4(parcel);
            case 8:
                return new pg4(parcel);
            case 9:
                parcel.getClass();
                return new gp4(parcel);
            case 10:
                tr4 tr4Var = new tr4(parcel);
                tr4Var.i = parcel.readInt();
                return tr4Var;
            case 11:
                return new ParcelImpl(parcel);
            case 12:
                return new n35(parcel.readFloat());
            case 13:
                return new o35(parcel.readInt());
            case 14:
                return new p35(parcel.readLong());
            case 15:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.i = parcel.readInt();
                parcelableVolumeInfo.n = parcel.readInt();
                parcelableVolumeInfo.o = parcel.readInt();
                parcelableVolumeInfo.p = parcel.readInt();
                parcelableVolumeInfo.m = parcel.readInt();
                return parcelableVolumeInfo;
            case 16:
                return new q65(parcel);
            case 17:
                return new PlaybackStateCompat(parcel);
            case 18:
                return new ok5(parcel);
            case 19:
                return new pk5(parcel);
            case 20:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 21:
                ix5 ix5Var = new ix5();
                IBinder strongBinder = parcel.readStrongBinder();
                int i3 = hx5.e;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(t03.c);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof t03)) {
                        s03 s03Var = new s03();
                        s03Var.d = strongBinder;
                        t03Var = s03Var;
                    } else {
                        t03Var = (t03) iInterfaceQueryLocalInterface;
                    }
                }
                ix5Var.i = t03Var;
                return ix5Var;
            case 22:
                ArrayList arrayList = new ArrayList();
                parcel.readList(arrayList, oo6.class.getClassLoader());
                return new po6(arrayList);
            case 23:
                return new oo6(parcel.readLong(), parcel.readLong(), parcel.readInt());
            case 24:
                return new wo6(parcel);
            case 25:
                return new rs6(parcel);
            case 26:
                return new ss6();
            case 27:
                return new vs6(parcel);
            case 28:
                nt6 nt6Var = new nt6();
                nt6Var.i = parcel.readInt();
                nt6Var.m = parcel.readInt();
                nt6Var.o = parcel.readInt() == 1;
                int i4 = parcel.readInt();
                if (i4 > 0) {
                    int[] iArr = new int[i4];
                    nt6Var.n = iArr;
                    parcel.readIntArray(iArr);
                }
                return nt6Var;
            default:
                ot6 ot6Var = new ot6();
                ot6Var.i = parcel.readInt();
                ot6Var.m = parcel.readInt();
                int i5 = parcel.readInt();
                ot6Var.n = i5;
                if (i5 > 0) {
                    int[] iArr2 = new int[i5];
                    ot6Var.o = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i6 = parcel.readInt();
                ot6Var.p = i6;
                if (i6 > 0) {
                    int[] iArr3 = new int[i6];
                    ot6Var.q = iArr3;
                    parcel.readIntArray(iArr3);
                }
                ot6Var.s = parcel.readInt() == 1;
                ot6Var.t = parcel.readInt() == 1;
                ot6Var.u = parcel.readInt() == 1;
                ot6Var.r = parcel.readArrayList(nt6.class.getClassLoader());
                return ot6Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new MediaMetadataCompat[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new MediaSessionCompat$Token[i];
            case 3:
                return new o94[i];
            case 4:
                return new ob4[i];
            case 5:
                return new jc4[i];
            case 6:
                return new xf4[i];
            case 7:
                return new og4[i];
            case 8:
                return new pg4[i];
            case 9:
                return new gp4[i];
            case 10:
                return new tr4[i];
            case 11:
                return new ParcelImpl[i];
            case 12:
                return new n35[i];
            case 13:
                return new o35[i];
            case 14:
                return new p35[i];
            case 15:
                return new ParcelableVolumeInfo[i];
            case 16:
                return new q65[i];
            case 17:
                return new PlaybackStateCompat[i];
            case 18:
                return new ok5[i];
            case 19:
                return new pk5[i];
            case 20:
                return new RatingCompat[i];
            case 21:
                return new ix5[i];
            case 22:
                return new po6[i];
            case 23:
                return new oo6[i];
            case 24:
                return new wo6[i];
            case 25:
                return new rs6[i];
            case 26:
                return new ss6[i];
            case 27:
                return new vs6[i];
            case 28:
                return new nt6[i];
            default:
                return new ot6[i];
        }
    }
}
