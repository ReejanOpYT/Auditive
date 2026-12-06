package com.metrolist.innertubex.extraction.strategy;

import defpackage.ec1;
import defpackage.jb1;
import defpackage.ta6;
import defpackage.w10;
import defpackage.xl3;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumSerializer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
public enum ClientFailureKind {
    PLAYER_REQUEST,
    PLAYABILITY,
    TOKEN,
    MEDIA_FORBIDDEN,
    MEDIA_FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = jb1.u(values());
    public static final Companion Companion = new Companion(null);
    private static final Lazy $cachedSerializer$delegate = ec1.g0(xl3.m, new w10(6));

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _init_$_anonymous_() {
        ClientFailureKind[] clientFailureKindArrValues = values();
        clientFailureKindArrValues.getClass();
        return new EnumSerializer("com.metrolist.innertubex.extraction.strategy.ClientFailureKind", clientFailureKindArrValues);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) ClientFailureKind.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }
}
