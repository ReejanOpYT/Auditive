package defpackage;

import java.util.List;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ir2 extends jr2 {
    public final String w;
    public final m23 x;

    public ir2(String str, ir2 ir2Var, String str2, long j, int i, long j2, sp1 sp1Var, String str3, String str4, long j3, long j4, boolean z, List list) {
        super(str, ir2Var, j, i, j2, sp1Var, str3, str4, j3, j4, z);
        this.w = str2;
        this.x = m23.k(list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ir2(String str, long j, long j2, String str2, String str3) {
        this(str, null, VideoStream.RESOLUTION_UNKNOWN, 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, rt5.p);
        j23 j23Var = m23.m;
    }
}
