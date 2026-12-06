package defpackage;

import java.io.Serializable;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public enum eu7 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(VideoStream.RESOLUTION_UNKNOWN),
    BYTE_STRING(xb0.m),
    ENUM(null),
    MESSAGE(null);

    public final Object i;

    eu7(Serializable serializable) {
        this.i = serializable;
    }
}
