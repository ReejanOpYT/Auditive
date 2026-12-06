package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.media.MediaDescription;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q28 implements Parcelable.Creator {
    public static final q28 b = new q28(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ q28(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        fq0 fq0Var = null;
        boolean zT = false;
        switch (this.a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return sm.o;
                }
                int iJ0 = pd1.j0(parcel);
                while (parcel.dataPosition() < iJ0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        fq0Var = (fq0) pd1.z(parcel, i, fq0.CREATOR);
                    } else if (c != 2) {
                        pd1.e0(parcel, i);
                    } else {
                        zT = pd1.T(parcel, i);
                    }
                }
                pd1.F(parcel, iJ0);
                return new sm(fq0Var, zT);
            case 1:
                parcel.getClass();
                return new j5(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 2:
                return new tm(parcel);
            case 3:
                uo uoVar = new uo(parcel);
                uoVar.i = parcel.readByte() != 0;
                return uoVar;
            case 4:
                String string = parcel.readString();
                string.getClass();
                return new pp(parcel.readInt(), string);
            case 5:
                return new m10(parcel);
            case 6:
                return new n10(parcel);
            case 7:
                return new w40(parcel);
            case 8:
                return new ni0(parcel);
            case 9:
                return new oi0(parcel);
            case 10:
                return new gp0(parcel);
            case 11:
                return new n81(parcel.readInt());
            case 12:
                return new sp1(parcel);
            case 13:
                return new rp1(parcel);
            case 14:
                return new iw1(parcel);
            case 15:
                ld2 ld2Var = new ld2();
                ld2Var.i = parcel.readString();
                ld2Var.m = parcel.readInt();
                return ld2Var;
            case 16:
                qd2 qd2Var = new qd2();
                qd2Var.p = null;
                qd2Var.q = new ArrayList();
                qd2Var.r = new ArrayList();
                qd2Var.i = parcel.createStringArrayList();
                qd2Var.m = parcel.createStringArrayList();
                qd2Var.n = (m10[]) parcel.createTypedArray(m10.CREATOR);
                qd2Var.o = parcel.readInt();
                qd2Var.p = parcel.readString();
                qd2Var.q = parcel.createStringArrayList();
                qd2Var.r = parcel.createTypedArrayList(n10.CREATOR);
                qd2Var.s = parcel.createTypedArrayList(ld2.CREATOR);
                return qd2Var;
            case 17:
                return new vd2(parcel);
            case 18:
                return new xl2(parcel);
            case 19:
                return new bs2(parcel);
            case 20:
                return new as2(parcel);
            case 21:
                return new e13(parcel);
            case 22:
                return new f13(parcel);
            case 23:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new l83((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                return new ea3(parcel);
            case 25:
                ho3 ho3Var = new ho3();
                ho3Var.i = parcel.readInt();
                ho3Var.m = parcel.readInt();
                ho3Var.n = parcel.readInt() == 1;
                return ho3Var;
            case 26:
                n14 n14Var = new n14(parcel);
                n14Var.i = ((Integer) parcel.readValue(n14.class.getClassLoader())).intValue();
                return n14Var;
            case 27:
                return new y14(parcel);
            case 28:
                return new MediaBrowserCompat$MediaItem(parcel);
            default:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sm[i];
            case 1:
                return new j5[i];
            case 2:
                return new tm[i];
            case 3:
                return new uo[i];
            case 4:
                return new pp[i];
            case 5:
                return new m10[i];
            case 6:
                return new n10[i];
            case 7:
                return new w40[i];
            case 8:
                return new ni0[i];
            case 9:
                return new oi0[i];
            case 10:
                return new gp0[i];
            case 11:
                return new n81[i];
            case 12:
                return new sp1[i];
            case 13:
                return new rp1[i];
            case 14:
                return new iw1[i];
            case 15:
                return new ld2[i];
            case 16:
                return new qd2[i];
            case 17:
                return new vd2[i];
            case 18:
                return new xl2[i];
            case 19:
                return new bs2[i];
            case 20:
                return new as2[i];
            case 21:
                return new e13[i];
            case 22:
                return new f13[i];
            case 23:
                return new l83[i];
            case 24:
                return new ea3[i];
            case 25:
                return new ho3[i];
            case 26:
                return new n14[i];
            case 27:
                return new y14[i];
            case 28:
                return new MediaBrowserCompat$MediaItem[i];
            default:
                return new MediaDescriptionCompat[i];
        }
    }
}
