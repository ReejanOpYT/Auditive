package com.metrolist.innertubex.sabr;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ProtoWireKt {
    private static final int FIRST_RESERVED_FIELD_NUMBER = 19000;
    private static final int LAST_RESERVED_FIELD_NUMBER = 19999;
    private static final int MAX_PROTOBUF_FIELD_NUMBER = 536870911;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isValidProtobufFieldNumber(long j) {
        if (1 > j || j >= 536870912) {
            return false;
        }
        return 19000 > j || j >= 20000;
    }
}
