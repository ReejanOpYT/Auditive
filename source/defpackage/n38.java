package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n38 extends j18 {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n38(byte b) {
        super("com.google.android.gms.cast.internal.IBundleCallback", (byte) 1);
        this.e = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.cast.internal.ICastDeviceControllerListener", (byte) 1);
                break;
            default:
                break;
        }
    }

    public void A(String str, byte[] bArr) {
        rt3 rt3Var = r58.G;
        r58.G.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    public abstract void B(int i, long j);

    public abstract void C(long j);

    @Override // defpackage.j18
    public final boolean m(int i, Parcel parcel, Parcel parcel2) {
        switch (this.e) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Bundle bundle = (Bundle) a68.a(parcel, Bundle.CREATOR);
                a68.d(parcel);
                o(bundle);
                return true;
            default:
                switch (i) {
                    case 1:
                        int i2 = parcel.readInt();
                        a68.d(parcel);
                        n(i2);
                        break;
                    case 2:
                        sq sqVar = (sq) a68.a(parcel, sq.CREATOR);
                        String string = parcel.readString();
                        String string2 = parcel.readString();
                        boolean z = parcel.readInt() != 0;
                        a68.d(parcel);
                        r(sqVar, string, string2, z);
                        break;
                    case 3:
                        int i3 = parcel.readInt();
                        a68.d(parcel);
                        s(i3);
                        break;
                    case 4:
                        parcel.readString();
                        parcel.readDouble();
                        int i4 = a68.a;
                        parcel.readInt();
                        a68.d(parcel);
                        w();
                        break;
                    case 5:
                        String string3 = parcel.readString();
                        String string4 = parcel.readString();
                        a68.d(parcel);
                        z(string3, string4);
                        break;
                    case 6:
                        String string5 = parcel.readString();
                        byte[] bArrCreateByteArray = parcel.createByteArray();
                        a68.d(parcel);
                        A(string5, bArrCreateByteArray);
                        break;
                    case 7:
                        int i5 = parcel.readInt();
                        a68.d(parcel);
                        u(i5);
                        break;
                    case 8:
                        int i6 = parcel.readInt();
                        a68.d(parcel);
                        t(i6);
                        break;
                    case 9:
                        int i7 = parcel.readInt();
                        a68.d(parcel);
                        v(i7);
                        break;
                    case 10:
                        parcel.readString();
                        long j = parcel.readLong();
                        int i8 = parcel.readInt();
                        a68.d(parcel);
                        B(i8, j);
                        break;
                    case 11:
                        parcel.readString();
                        long j2 = parcel.readLong();
                        a68.d(parcel);
                        C(j2);
                        break;
                    case 12:
                        o28 o28Var = (o28) a68.a(parcel, o28.CREATOR);
                        a68.d(parcel);
                        y(o28Var);
                        break;
                    case 13:
                        j38 j38Var = (j38) a68.a(parcel, j38.CREATOR);
                        a68.d(parcel);
                        x(j38Var);
                        break;
                    case 14:
                        int i9 = parcel.readInt();
                        a68.d(parcel);
                        p(i9);
                        break;
                    case 15:
                        int i10 = parcel.readInt();
                        a68.d(parcel);
                        q(i10);
                        break;
                    default:
                        return false;
                }
                return true;
        }
    }

    public abstract void n(int i);

    public abstract void o(Bundle bundle);

    public void p(int i) {
    }

    public void q(int i) {
    }

    public abstract void r(sq sqVar, String str, String str2, boolean z);

    public abstract void s(int i);

    public abstract void t(int i);

    public abstract void u(int i);

    public abstract void v(int i);

    public void w() {
        r58.G.b("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    public abstract void x(j38 j38Var);

    public abstract void y(o28 o28Var);

    public abstract void z(String str, String str2);
}
