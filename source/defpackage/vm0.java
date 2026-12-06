package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class vm0 extends IOException {
    public vm0(File file, File file2, String str) {
        file.getClass();
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        sb.append(": ".concat(str));
        super(sb.toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vm0(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbT = gn4.t(j, "Pos: ", ", limit: ");
        sbT.append(j2);
        sbT.append(", len: ");
        sbT.append(i);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbT.toString()), indexOutOfBoundsException);
    }

    public /* synthetic */ vm0(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public vm0(Throwable th) {
        super(th != null ? th.getMessage() : null, th);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vm0(int i, int i2, int i3, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbT = gn4.t(i, "Pos: ", ", limit: ");
        sbT.append(i2);
        sbT.append(", len: ");
        sbT.append(i3);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbT.toString()), indexOutOfBoundsException);
    }
}
