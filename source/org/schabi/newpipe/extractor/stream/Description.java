package org.schabi.newpipe.extractor.stream;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class Description implements Serializable {
    public static final Description EMPTY_DESCRIPTION = new Description(VideoStream.RESOLUTION_UNKNOWN, 3);
    public static final int HTML = 1;
    public static final int MARKDOWN = 2;
    public static final int PLAIN_TEXT = 3;
    private final String content;
    private final int type;

    public Description(String str, int i) {
        this.type = i;
        this.content = str == null ? VideoStream.RESOLUTION_UNKNOWN : str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Description description = (Description) obj;
            if (this.type == description.type && Objects.equals(this.content, description.content)) {
                return true;
            }
        }
        return false;
    }

    public String getContent() {
        return this.content;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(this.content, Integer.valueOf(this.type));
    }
}
