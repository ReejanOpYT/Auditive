package com.metrolist.innertubex;

import defpackage.gc2;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface InnerTubeLogger {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final InnerTubeLogger NONE = new gc2((byte) 13);

        private Companion() {
        }

        public final InnerTubeLogger getNONE() {
            return NONE;
        }
    }

    void log(InnerTubeLogEvent innerTubeLogEvent);
}
