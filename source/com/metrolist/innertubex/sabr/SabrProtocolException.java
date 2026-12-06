package com.metrolist.innertubex.sabr;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class SabrProtocolException extends IllegalStateException {
    private final Integer httpStatusCode;
    private final SabrFailureKind kind;

    public /* synthetic */ SabrProtocolException(String str, SabrFailureKind sabrFailureKind, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? SabrFailureKind.PROTOCOL : sabrFailureKind, (i & 4) != 0 ? null : num);
    }

    public final Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public final SabrFailureKind getKind() {
        return this.kind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SabrProtocolException(String str, SabrFailureKind sabrFailureKind, Integer num) {
        super(str);
        str.getClass();
        sabrFailureKind.getClass();
        this.kind = sabrFailureKind;
        this.httpStatusCode = num;
    }
}
