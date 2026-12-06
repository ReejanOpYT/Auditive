package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j18 extends Binder implements IInterface {
    public final /* synthetic */ byte d;

    public j18(String str, byte b) {
        this.d = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        byte b = this.d;
        return this;
    }

    public boolean m(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.d) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                w18 w18Var = (w18) this;
                switch (i) {
                    case 3:
                        s18.b(parcel);
                        break;
                    case 4:
                        s18.b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        s18.b(parcel);
                        break;
                    case 7:
                        s18.b(parcel);
                        break;
                    case 8:
                        h28 h28Var = (h28) s18.a(parcel, h28.CREATOR);
                        s18.b(parcel);
                        w18Var.f.post(new v4(w18Var, h28Var, (byte) 13));
                        break;
                    case 9:
                        s18.b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return m(i, parcel, parcel2);
            default:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return m(i, parcel, parcel2);
        }
    }
}
