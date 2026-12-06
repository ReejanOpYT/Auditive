package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tg4 extends Binder implements q03 {
    public final /* synthetic */ MultiInstanceInvalidationService d;

    public tg4(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.d = multiInstanceInvalidationService;
        attachInterface(this, q03.b);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // defpackage.q03
    public final void j(int i, String[] strArr) {
        strArr.getClass();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.d;
        synchronized (multiInstanceInvalidationService.n) {
            String str = (String) multiInstanceInvalidationService.m.get(Integer.valueOf(i));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int iBeginBroadcast = multiInstanceInvalidationService.n.beginBroadcast();
            int i2 = 0;
            while (true) {
                ug4 ug4Var = multiInstanceInvalidationService.n;
                if (i2 >= iBeginBroadcast) {
                    ug4Var.finishBroadcast();
                    return;
                }
                try {
                    Object broadcastCookie = ug4Var.getBroadcastCookie(i2);
                    broadcastCookie.getClass();
                    Integer num = (Integer) broadcastCookie;
                    int iIntValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.m.get(num);
                    if (i != iIntValue && str.equals(str2)) {
                        try {
                            ((p03) multiInstanceInvalidationService.n.getBroadcastItem(i2)).b(strArr);
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                    i2++;
                } catch (Throwable th) {
                    multiInstanceInvalidationService.n.finishBroadcast();
                    throw th;
                }
            }
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = q03.b;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        p03 p03Var = null;
        p03 p03Var2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                j(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(p03.a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p03)) {
                    o03 o03Var = new o03();
                    o03Var.d = strongBinder;
                    p03Var2 = o03Var;
                } else {
                    p03Var2 = (p03) iInterfaceQueryLocalInterface;
                }
            }
            int i3 = parcel.readInt();
            p03Var2.getClass();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.d;
            synchronized (multiInstanceInvalidationService.n) {
                multiInstanceInvalidationService.n.unregister(p03Var2);
            }
            parcel2.writeNoException();
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(p03.a);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof p03)) {
                o03 o03Var2 = new o03();
                o03Var2.d = strongBinder2;
                p03Var = o03Var2;
            } else {
                p03Var = (p03) iInterfaceQueryLocalInterface2;
            }
        }
        String string = parcel.readString();
        p03Var.getClass();
        int i4 = 0;
        if (string != null) {
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.d;
            synchronized (multiInstanceInvalidationService2.n) {
                try {
                    int i5 = multiInstanceInvalidationService2.i + 1;
                    multiInstanceInvalidationService2.i = i5;
                    if (multiInstanceInvalidationService2.n.register(p03Var, Integer.valueOf(i5))) {
                        multiInstanceInvalidationService2.m.put(Integer.valueOf(i5), string);
                        i4 = i5;
                    } else {
                        multiInstanceInvalidationService2.i--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        parcel2.writeNoException();
        parcel2.writeInt(i4);
        return true;
    }
}
