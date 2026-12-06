package org.schabi.newpipe.extractor.utils;

import defpackage.oj5;
import java.io.Serializable;
import java.util.Objects;
import org.schabi.newpipe.extractor.Image;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class ImageSuffix implements Serializable {
    private final int height;
    private final Image.ResolutionLevel resolutionLevel;
    private final String suffix;
    private final int width;

    public ImageSuffix(String str, int i, int i2, Image.ResolutionLevel resolutionLevel) {
        this.suffix = str;
        this.height = i;
        this.width = i2;
        Objects.requireNonNull(resolutionLevel, "estimatedResolutionLevel is null");
        this.resolutionLevel = resolutionLevel;
    }

    public int getHeight() {
        return this.height;
    }

    public Image.ResolutionLevel getResolutionLevel() {
        return this.resolutionLevel;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public int getWidth() {
        return this.width;
    }

    public String toString() {
        String str = this.suffix;
        int i = this.height;
        int i2 = this.width;
        Image.ResolutionLevel resolutionLevel = this.resolutionLevel;
        StringBuilder sbR = oj5.r(i, "ImageSuffix {suffix=", str, ", height=", ", width=");
        sbR.append(i2);
        sbR.append(", resolutionLevel=");
        sbR.append(resolutionLevel);
        sbR.append("}");
        return sbR.toString();
    }
}
