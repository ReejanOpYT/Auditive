package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e88 extends j18 implements IInterface {
    public final int e;

    public e88(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", (byte) 2);
        if (bArr.length == 25) {
            this.e = Arrays.hashCode(bArr);
        } else {
            cr4.m();
            throw null;
        }
    }

    public static byte[] o(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e88) {
            try {
                e88 e88Var = (e88) obj;
                if (e88Var.e == this.e) {
                    return Arrays.equals(n(), (byte[]) fv4.o(new fv4(e88Var.n())));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e;
    }

    @Override // defpackage.j18
    public final boolean m(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            fv4 fv4Var = new fv4(n());
            parcel2.writeNoException();
            b68.b(parcel2, fv4Var);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.e);
        return true;
    }

    public abstract byte[] n();
}
