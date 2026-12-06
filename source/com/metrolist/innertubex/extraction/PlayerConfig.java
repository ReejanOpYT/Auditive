package com.metrolist.innertubex.extraction;

import defpackage.g21;
import defpackage.oj5;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PlayerConfig {
    private final String clientVersion;
    private final String encryptedHostFlags;
    private final String playerUrl;
    private final Integer signatureTimestamp;
    private final String visitorData;

    public PlayerConfig(String str, Integer num, String str2, String str3, String str4) {
        str.getClass();
        this.playerUrl = str;
        this.signatureTimestamp = num;
        this.visitorData = str2;
        this.clientVersion = str3;
        this.encryptedHostFlags = str4;
    }

    public static /* synthetic */ PlayerConfig copy$default(PlayerConfig playerConfig, String str, Integer num, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playerConfig.playerUrl;
        }
        if ((i & 2) != 0) {
            num = playerConfig.signatureTimestamp;
        }
        if ((i & 4) != 0) {
            str2 = playerConfig.visitorData;
        }
        if ((i & 8) != 0) {
            str3 = playerConfig.clientVersion;
        }
        if ((i & 16) != 0) {
            str4 = playerConfig.encryptedHostFlags;
        }
        String str5 = str4;
        String str6 = str2;
        return playerConfig.copy(str, num, str6, str3, str5);
    }

    public final String component1() {
        return this.playerUrl;
    }

    public final Integer component2() {
        return this.signatureTimestamp;
    }

    public final String component3() {
        return this.visitorData;
    }

    public final String component4() {
        return this.clientVersion;
    }

    public final String component5() {
        return this.encryptedHostFlags;
    }

    public final PlayerConfig copy(String str, Integer num, String str2, String str3, String str4) {
        str.getClass();
        return new PlayerConfig(str, num, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerConfig)) {
            return false;
        }
        PlayerConfig playerConfig = (PlayerConfig) obj;
        return ua3.m(this.playerUrl, playerConfig.playerUrl) && ua3.m(this.signatureTimestamp, playerConfig.signatureTimestamp) && ua3.m(this.visitorData, playerConfig.visitorData) && ua3.m(this.clientVersion, playerConfig.clientVersion) && ua3.m(this.encryptedHostFlags, playerConfig.encryptedHostFlags);
    }

    public final String getClientVersion() {
        return this.clientVersion;
    }

    public final String getEncryptedHostFlags() {
        return this.encryptedHostFlags;
    }

    public final String getPlayerUrl() {
        return this.playerUrl;
    }

    public final Integer getSignatureTimestamp() {
        return this.signatureTimestamp;
    }

    public final String getVisitorData() {
        return this.visitorData;
    }

    public int hashCode() {
        int iHashCode = this.playerUrl.hashCode() * 31;
        Integer num = this.signatureTimestamp;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.visitorData;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clientVersion;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.encryptedHostFlags;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String strPresence = ExtractionModelsKt.presence(this.playerUrl);
        boolean z = this.signatureTimestamp != null;
        String strPresence2 = ExtractionModelsKt.presence(this.visitorData);
        String strPresence3 = ExtractionModelsKt.presence(this.clientVersion);
        String strPresence4 = ExtractionModelsKt.presence(this.encryptedHostFlags);
        StringBuilder sb = new StringBuilder("PlayerConfig(playerUrl=");
        sb.append(strPresence);
        sb.append(", signatureTimestamp=");
        sb.append(z);
        sb.append(", visitorData=");
        g21.x(sb, strPresence2, ", clientVersion=", strPresence3, ", encryptedHostFlags=");
        return oj5.o(sb, strPresence4, ")");
    }

    public /* synthetic */ PlayerConfig(String str, Integer num, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, str2, str3, (i & 16) != 0 ? null : str4);
    }
}
