package com.metrolist.innertubex.extraction;

import com.metrolist.innertubex.models.response.PlayerResponse;
import defpackage.cy0;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ExtractionCipherService {
    Object initialize(cy0<? super Unit> cy0Var);

    Object preloadPlayerCode(String str, cy0<? super Unit> cy0Var);

    Object prewarmEjs(cy0<? super Unit> cy0Var);

    Object processFormats(String str, List<PlayerResponse.StreamingData.Format> list, cy0<? super List<PlayerResponse.StreamingData.Format>> cy0Var);
}
