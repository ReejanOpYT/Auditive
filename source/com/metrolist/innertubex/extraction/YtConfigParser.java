package com.metrolist.innertubex.extraction;

import defpackage.cy0;
import defpackage.ed0;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface YtConfigParser {

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class DefaultImpls {
        @Deprecated
        public static Object fetchEmbeddedConfig(YtConfigParser ytConfigParser, String str, boolean z, cy0<? super PlayerConfig> cy0Var) {
            return YtConfigParser.super.fetchEmbeddedConfig(str, z, cy0Var);
        }
    }

    static /* synthetic */ Object fetchConfig$default(YtConfigParser ytConfigParser, String str, boolean z, cy0 cy0Var, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: fetchConfig");
            return null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return ytConfigParser.fetchConfig(str, z, cy0Var);
    }

    static /* synthetic */ Object fetchEmbeddedConfig$default(YtConfigParser ytConfigParser, String str, boolean z, cy0 cy0Var, int i, Object obj) {
        if (obj != null) {
            ed0.h("Super calls with default arguments not supported in this target, function: fetchEmbeddedConfig");
            return null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return ytConfigParser.fetchEmbeddedConfig(str, z, cy0Var);
    }

    Object fetchConfig(String str, boolean z, cy0<? super PlayerConfig> cy0Var);

    default Object fetchEmbeddedConfig(String str, boolean z, cy0<? super PlayerConfig> cy0Var) {
        return fetchConfig(str, z, cy0Var);
    }
}
