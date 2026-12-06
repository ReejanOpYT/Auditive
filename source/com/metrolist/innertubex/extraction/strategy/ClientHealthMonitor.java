package com.metrolist.innertubex.extraction.strategy;

import defpackage.ed0;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ClientHealthMonitor {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ClientHealthMonitor NONE = new ClientHealthMonitor() { // from class: com.metrolist.innertubex.extraction.strategy.ClientHealthMonitor$Companion$NONE$1
            @Override // com.metrolist.innertubex.extraction.strategy.ClientHealthMonitor
            public /* bridge */ void recordFailure(String str, ClientFailureKind clientFailureKind, ClientHealthScope clientHealthScope) {
                super.recordFailure(str, clientFailureKind, clientHealthScope);
            }

            @Override // com.metrolist.innertubex.extraction.strategy.ClientHealthMonitor
            public /* bridge */ void recordSuccess(String str, ClientHealthScope clientHealthScope) {
                super.recordSuccess(str, clientHealthScope);
            }

            @Override // com.metrolist.innertubex.extraction.strategy.ClientHealthMonitor
            public /* bridge */ int scoreAdjustment(String str, ClientHealthScope clientHealthScope) {
                return super.scoreAdjustment(str, clientHealthScope);
            }
        };

        private Companion() {
        }

        public final ClientHealthMonitor getNONE() {
            return NONE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class DefaultImpls {
        @Deprecated
        public static void recordFailure(ClientHealthMonitor clientHealthMonitor, String str, ClientFailureKind clientFailureKind, ClientHealthScope clientHealthScope) {
            str.getClass();
            clientFailureKind.getClass();
            ClientHealthMonitor.super.recordFailure(str, clientFailureKind, clientHealthScope);
        }

        @Deprecated
        public static void recordSuccess(ClientHealthMonitor clientHealthMonitor, String str, ClientHealthScope clientHealthScope) {
            str.getClass();
            ClientHealthMonitor.super.recordSuccess(str, clientHealthScope);
        }

        @Deprecated
        public static int scoreAdjustment(ClientHealthMonitor clientHealthMonitor, String str, ClientHealthScope clientHealthScope) {
            str.getClass();
            return ClientHealthMonitor.super.scoreAdjustment(str, clientHealthScope);
        }
    }

    static /* synthetic */ void recordFailure$default(ClientHealthMonitor clientHealthMonitor, String str, ClientFailureKind clientFailureKind, ClientHealthScope clientHealthScope, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: recordFailure");
            return;
        }
        if ((i & 4) != 0) {
            clientHealthScope = null;
        }
        clientHealthMonitor.recordFailure(str, clientFailureKind, clientHealthScope);
    }

    static /* synthetic */ void recordSuccess$default(ClientHealthMonitor clientHealthMonitor, String str, ClientHealthScope clientHealthScope, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: recordSuccess");
            return;
        }
        if ((i & 2) != 0) {
            clientHealthScope = null;
        }
        clientHealthMonitor.recordSuccess(str, clientHealthScope);
    }

    static /* synthetic */ int scoreAdjustment$default(ClientHealthMonitor clientHealthMonitor, String str, ClientHealthScope clientHealthScope, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: scoreAdjustment");
            return 0;
        }
        if ((i & 2) != 0) {
            clientHealthScope = null;
        }
        return clientHealthMonitor.scoreAdjustment(str, clientHealthScope);
    }

    default void recordFailure(String str, ClientFailureKind clientFailureKind, ClientHealthScope clientHealthScope) {
        str.getClass();
        clientFailureKind.getClass();
    }

    default void recordSuccess(String str, ClientHealthScope clientHealthScope) {
        str.getClass();
    }

    default int scoreAdjustment(String str, ClientHealthScope clientHealthScope) {
        str.getClass();
        return 0;
    }
}
