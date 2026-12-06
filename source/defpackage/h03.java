package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.discord.socialsdk.rpc.IDiscordRpcService;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h03 implements IDiscordRpcService {
    public final IBinder d;

    public h03(IBinder iBinder) {
        this.d = iBinder;
    }

    public final g03 a(long j, me1 me1Var) {
        g03 e03Var;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.discord.socialsdk.rpc.IDiscordRpcService");
            parcelObtain.writeLong(j);
            parcelObtain.writeString("1");
            parcelObtain.writeStrongBinder(me1Var);
            this.d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            IBinder strongBinder = parcelObtain2.readStrongBinder();
            int i = f03.d;
            if (strongBinder == null) {
                e03Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.discord.socialsdk.rpc.IDiscordRpcConnection");
                e03Var = iInterfaceQueryLocalInterface instanceof g03 ? (g03) iInterfaceQueryLocalInterface : new e03(strongBinder);
            }
            return e03Var;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.d;
    }
}
