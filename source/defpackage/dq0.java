package defpackage;

import android.os.Parcel;
import org.schabi.newpipe.extractor.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dq0 extends RuntimeException {
    public dq0(String str, Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        int iDataSize = parcel.dataSize();
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
        sb.append(str);
        sb.append(" Parcel: pos=");
        sb.append(iDataPosition);
        sb.append(" size=");
        sb.append(iDataSize);
        super(sb.toString());
    }

    public dq0(sw5 sw5Var) {
        StringBuilder sb = new StringBuilder("HTTP ");
        rw5 rw5Var = sw5Var.a;
        sb.append(rw5Var.o);
        sb.append(Stream.ID_UNKNOWN);
        sb.append(rw5Var.n);
        super(sb.toString());
    }
}
