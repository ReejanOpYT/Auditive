package com.metrolist.innertubex.extraction.strategy;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface PlaybackClientCatalogView {
    PlaybackClientOption find(String str);

    List<PlaybackClientManifest> getAutomaticManifests();

    Set<String> profileIds(PlaybackClientManifest playbackClientManifest, boolean z);
}
