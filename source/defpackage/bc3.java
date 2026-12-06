package defpackage;

import java.io.Serializable;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public enum bc3 {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, VideoStream.RESOLUTION_UNKNOWN),
    BYTE_STRING(wb0.class, wb0.n),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);

    public final Class i;
    public final Object m;

    bc3(Class cls, Serializable serializable) {
        this.i = cls;
        this.m = serializable;
    }
}
