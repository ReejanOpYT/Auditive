package org.schabi.newpipe.extractor;

import defpackage.oj5;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class Image implements Serializable {
    public static final int HEIGHT_UNKNOWN = -1;
    public static final int WIDTH_UNKNOWN = -1;
    private final ResolutionLevel estimatedResolutionLevel;
    private final int height;
    private final String url;
    private final int width;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public enum ResolutionLevel {
        HIGH,
        MEDIUM,
        LOW,
        UNKNOWN;

        public static ResolutionLevel fromHeight(int i) {
            if (i <= 0) {
                return UNKNOWN;
            }
            if (i < 175) {
                return LOW;
            }
            return i < 720 ? MEDIUM : HIGH;
        }
    }

    public Image(String str, int i, int i2, ResolutionLevel resolutionLevel) {
        this.url = str;
        this.height = i;
        this.width = i2;
        Objects.requireNonNull(resolutionLevel, "estimatedResolutionLevel is null");
        this.estimatedResolutionLevel = resolutionLevel;
    }

    public ResolutionLevel getEstimatedResolutionLevel() {
        return this.estimatedResolutionLevel;
    }

    public int getHeight() {
        return this.height;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public String toString() {
        String str = this.url;
        int i = this.height;
        int i2 = this.width;
        ResolutionLevel resolutionLevel = this.estimatedResolutionLevel;
        StringBuilder sbR = oj5.r(i, "Image {url=", str, ", height=", ", width=");
        sbR.append(i2);
        sbR.append(", estimatedResolutionLevel=");
        sbR.append(resolutionLevel);
        sbR.append("}");
        return sbR.toString();
    }
}
