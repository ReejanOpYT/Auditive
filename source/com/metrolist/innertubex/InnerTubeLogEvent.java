package com.metrolist.innertubex;

import defpackage.g21;
import defpackage.gn4;
import defpackage.qt1;
import defpackage.ua3;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class InnerTubeLogEvent {
    private final Map<String, String> details;
    private final InnerTubeLogLevel level;
    private final String mediaId;
    private final String message;
    private final String tag;

    public InnerTubeLogEvent(InnerTubeLogLevel innerTubeLogLevel, String str, String str2, String str3, Map<String, String> map) {
        innerTubeLogLevel.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        this.level = innerTubeLogLevel;
        this.tag = str;
        this.message = str2;
        this.mediaId = str3;
        this.details = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InnerTubeLogEvent copy$default(InnerTubeLogEvent innerTubeLogEvent, InnerTubeLogLevel innerTubeLogLevel, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            innerTubeLogLevel = innerTubeLogEvent.level;
        }
        if ((i & 2) != 0) {
            str = innerTubeLogEvent.tag;
        }
        if ((i & 4) != 0) {
            str2 = innerTubeLogEvent.message;
        }
        if ((i & 8) != 0) {
            str3 = innerTubeLogEvent.mediaId;
        }
        if ((i & 16) != 0) {
            map = innerTubeLogEvent.details;
        }
        Map map2 = map;
        String str4 = str2;
        return innerTubeLogEvent.copy(innerTubeLogLevel, str, str4, str3, map2);
    }

    public final InnerTubeLogLevel component1() {
        return this.level;
    }

    public final String component2() {
        return this.tag;
    }

    public final String component3() {
        return this.message;
    }

    public final String component4() {
        return this.mediaId;
    }

    public final Map<String, String> component5() {
        return this.details;
    }

    public final InnerTubeLogEvent copy(InnerTubeLogLevel innerTubeLogLevel, String str, String str2, String str3, Map<String, String> map) {
        innerTubeLogLevel.getClass();
        str.getClass();
        str2.getClass();
        map.getClass();
        return new InnerTubeLogEvent(innerTubeLogLevel, str, str2, str3, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerTubeLogEvent)) {
            return false;
        }
        InnerTubeLogEvent innerTubeLogEvent = (InnerTubeLogEvent) obj;
        return this.level == innerTubeLogEvent.level && ua3.m(this.tag, innerTubeLogEvent.tag) && ua3.m(this.message, innerTubeLogEvent.message) && ua3.m(this.mediaId, innerTubeLogEvent.mediaId) && ua3.m(this.details, innerTubeLogEvent.details);
    }

    public final Map<String, String> getDetails() {
        return this.details;
    }

    public final InnerTubeLogLevel getLevel() {
        return this.level;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iD = gn4.d(gn4.d(this.level.hashCode() * 31, 31, this.tag), 31, this.message);
        String str = this.mediaId;
        return this.details.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        InnerTubeLogLevel innerTubeLogLevel = this.level;
        String str = this.tag;
        String str2 = this.message;
        String str3 = this.mediaId;
        Map<String, String> map = this.details;
        StringBuilder sb = new StringBuilder("InnerTubeLogEvent(level=");
        sb.append(innerTubeLogLevel);
        sb.append(", tag=");
        sb.append(str);
        sb.append(", message=");
        g21.x(sb, str2, ", mediaId=", str3, ", details=");
        sb.append(map);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ InnerTubeLogEvent(InnerTubeLogLevel innerTubeLogLevel, String str, String str2, String str3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(innerTubeLogLevel, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? qt1.i : map);
    }
}
