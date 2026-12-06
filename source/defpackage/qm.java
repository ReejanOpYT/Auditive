package defpackage;

import com.google.android.gms.common.api.Status;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class qm extends Exception {
    public final Status i;

    public qm(Status status) {
        int i = status.i;
        String str = status.m;
        str = str == null ? VideoStream.RESOLUTION_UNKNOWN : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2 + String.valueOf(str).length());
        sb.append(i);
        sb.append(": ");
        sb.append(str);
        super(sb.toString());
        this.i = status;
    }
}
