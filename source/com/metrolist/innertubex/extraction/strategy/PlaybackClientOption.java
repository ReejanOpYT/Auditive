package com.metrolist.innertubex.extraction.strategy;

import com.metrolist.innertubex.models.YouTubeClient;
import defpackage.g21;
import defpackage.gn4;
import defpackage.ua3;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackClientOption {
    private final YouTubeClient client;
    private final String displayName;
    private final String id;
    private final PlaybackClientManifest manifest;

    public PlaybackClientOption(String str, String str2, YouTubeClient youTubeClient, PlaybackClientManifest playbackClientManifest) {
        str.getClass();
        str2.getClass();
        youTubeClient.getClass();
        playbackClientManifest.getClass();
        this.id = str;
        this.displayName = str2;
        this.client = youTubeClient;
        this.manifest = playbackClientManifest;
    }

    public static /* synthetic */ PlaybackClientOption copy$default(PlaybackClientOption playbackClientOption, String str, String str2, YouTubeClient youTubeClient, PlaybackClientManifest playbackClientManifest, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playbackClientOption.id;
        }
        if ((i & 2) != 0) {
            str2 = playbackClientOption.displayName;
        }
        if ((i & 4) != 0) {
            youTubeClient = playbackClientOption.client;
        }
        if ((i & 8) != 0) {
            playbackClientManifest = playbackClientOption.manifest;
        }
        return playbackClientOption.copy(str, str2, youTubeClient, playbackClientManifest);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.displayName;
    }

    public final YouTubeClient component3() {
        return this.client;
    }

    public final PlaybackClientManifest component4() {
        return this.manifest;
    }

    public final PlaybackClientOption copy(String str, String str2, YouTubeClient youTubeClient, PlaybackClientManifest playbackClientManifest) {
        str.getClass();
        str2.getClass();
        youTubeClient.getClass();
        playbackClientManifest.getClass();
        return new PlaybackClientOption(str, str2, youTubeClient, playbackClientManifest);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaybackClientOption)) {
            return false;
        }
        PlaybackClientOption playbackClientOption = (PlaybackClientOption) obj;
        return ua3.m(this.id, playbackClientOption.id) && ua3.m(this.displayName, playbackClientOption.displayName) && ua3.m(this.client, playbackClientOption.client) && ua3.m(this.manifest, playbackClientOption.manifest);
    }

    public final YouTubeClient getClient() {
        return this.client;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getId() {
        return this.id;
    }

    public final PlaybackClientManifest getManifest() {
        return this.manifest;
    }

    public int hashCode() {
        return this.manifest.hashCode() + ((this.client.hashCode() + gn4.d(this.id.hashCode() * 31, 31, this.displayName)) * 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.displayName;
        YouTubeClient youTubeClient = this.client;
        PlaybackClientManifest playbackClientManifest = this.manifest;
        StringBuilder sbU = g21.u("PlaybackClientOption(id=", str, ", displayName=", str2, ", client=");
        sbU.append(youTubeClient);
        sbU.append(", manifest=");
        sbU.append(playbackClientManifest);
        sbU.append(")");
        return sbU.toString();
    }
}
