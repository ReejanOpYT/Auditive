package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class ib3 extends IOException {
    public boolean i;

    public static ib3 a() {
        return new ib3("Protocol message had invalid UTF-8.");
    }

    public static gb3 b() {
        return new gb3("Protocol message tag had invalid wire type.");
    }

    public static ib3 c() {
        return new ib3("CodedInputStream encountered a malformed varint.");
    }

    public static ib3 d() {
        return new ib3("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static ib3 e() {
        return new ib3("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
