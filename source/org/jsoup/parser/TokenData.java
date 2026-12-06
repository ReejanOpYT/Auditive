package org.jsoup.parser;

import org.jsoup.internal.StringUtil;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
class TokenData {
    private StringBuilder builder;
    private String value;

    private void flipToBuilder() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        this.builder = sbBorrowBuilder;
        sbBorrowBuilder.append(this.value);
        this.value = null;
    }

    public void append(char c) {
        StringBuilder sb = this.builder;
        if (sb != null) {
            sb.append(c);
        } else if (this.value == null) {
            this.value = String.valueOf(c);
        } else {
            flipToBuilder();
            this.builder.append(c);
        }
    }

    public void appendCodePoint(int i) {
        StringBuilder sb = this.builder;
        if (sb != null) {
            sb.appendCodePoint(i);
        } else if (this.value == null) {
            this.value = String.valueOf(Character.toChars(i));
        } else {
            flipToBuilder();
            this.builder.appendCodePoint(i);
        }
    }

    public boolean hasData() {
        return (this.builder == null && this.value == null) ? false : true;
    }

    public void reset() {
        StringBuilder sb = this.builder;
        if (sb != null) {
            StringUtil.releaseBuilderVoid(sb);
            this.builder = null;
        }
        this.value = null;
    }

    public void set(String str) {
        reset();
        this.value = str;
    }

    public String toString() {
        StringBuilder sb = this.builder;
        if (sb != null) {
            return sb.toString();
        }
        String str = this.value;
        return str != null ? str : VideoStream.RESOLUTION_UNKNOWN;
    }

    public String value() {
        StringBuilder sb = this.builder;
        if (sb == null) {
            String str = this.value;
            return str != null ? str : VideoStream.RESOLUTION_UNKNOWN;
        }
        this.value = sb.toString();
        StringUtil.releaseBuilder(this.builder);
        this.builder = null;
        return this.value;
    }

    public void append(String str) {
        StringBuilder sb = this.builder;
        if (sb != null) {
            sb.append(str);
        } else if (this.value != null) {
            flipToBuilder();
            this.builder.append(str);
        } else {
            this.value = str;
        }
    }
}
