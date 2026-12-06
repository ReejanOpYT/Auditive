package com.metrolist.innertubex;

import defpackage.qt1;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class InnerTubeLoggerKt {
    public static final void d(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map<String, String> map) {
        innerTubeLogger.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        innerTubeLogger.log(new InnerTubeLogEvent(InnerTubeLogLevel.DEBUG, str, str2, str3, map));
    }

    public static /* synthetic */ void d$default(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = qt1.i;
        }
        d(innerTubeLogger, str, str2, str3, map);
    }

    public static final void e(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map<String, String> map) {
        innerTubeLogger.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        innerTubeLogger.log(new InnerTubeLogEvent(InnerTubeLogLevel.ERROR, str, str2, str3, map));
    }

    public static /* synthetic */ void e$default(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = qt1.i;
        }
        e(innerTubeLogger, str, str2, str3, map);
    }

    public static final void i(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map<String, String> map) {
        innerTubeLogger.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        innerTubeLogger.log(new InnerTubeLogEvent(InnerTubeLogLevel.INFO, str, str2, str3, map));
    }

    public static /* synthetic */ void i$default(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = qt1.i;
        }
        i(innerTubeLogger, str, str2, str3, map);
    }

    public static final void w(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map<String, String> map) {
        innerTubeLogger.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        innerTubeLogger.log(new InnerTubeLogEvent(InnerTubeLogLevel.WARN, str, str2, str3, map));
    }

    public static /* synthetic */ void w$default(InnerTubeLogger innerTubeLogger, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = qt1.i;
        }
        w(innerTubeLogger, str, str2, str3, map);
    }
}
