package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class me1 extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface("com.discord.socialsdk.rpc.IDiscordRpcCallback");
            parcel.readString();
            parcel2.writeNoException();
            return true;
        }
        if (i != 2) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.discord.socialsdk.rpc.IDiscordRpcCallback");
            return true;
        }
        parcel.enforceInterface("com.discord.socialsdk.rpc.IDiscordRpcCallback");
        Log.d("DiscordIpcTransport", "Discord RPC closed: " + parcel.readInt() + " - " + parcel.readString());
        parcel2.writeNoException();
        return true;
    }
}
