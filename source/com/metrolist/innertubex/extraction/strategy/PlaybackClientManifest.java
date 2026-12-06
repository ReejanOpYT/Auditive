package com.metrolist.innertubex.extraction.strategy;

import com.metrolist.innertubex.models.YouTubeClient;
import defpackage.ed0;
import defpackage.g21;
import defpackage.gn4;
import defpackage.o90;
import defpackage.ua3;
import defpackage.wt1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jsoup.internal.SharedConstants;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackClientManifest {
    private final AuthenticationPolicy authentication;
    private final ClientContentCapabilities benchmarkContent;
    private final YouTubeClient client;
    private final ClientContentCapabilities content;
    private final String displayName;
    private final Set<String> evidence;
    private final String id;
    private final ClientLifecycle lifecycle;
    private final String notes;
    private final ClientPoTokenCapabilities poTokens;
    private final int priority;
    private final ClientRequestCapabilities request;
    private final ClientSelectionMode selectionMode;
    private final Set<PlaybackTransport> transports;

    /* JADX WARN: Multi-variable type inference failed */
    public PlaybackClientManifest(String str, String str2, YouTubeClient youTubeClient, ClientLifecycle clientLifecycle, ClientSelectionMode clientSelectionMode, AuthenticationPolicy authenticationPolicy, Set<? extends PlaybackTransport> set, ClientPoTokenCapabilities clientPoTokenCapabilities, ClientRequestCapabilities clientRequestCapabilities, ClientContentCapabilities clientContentCapabilities, ClientContentCapabilities clientContentCapabilities2, int i, Set<String> set2, String str3) {
        str.getClass();
        str2.getClass();
        youTubeClient.getClass();
        clientLifecycle.getClass();
        clientSelectionMode.getClass();
        authenticationPolicy.getClass();
        set.getClass();
        clientPoTokenCapabilities.getClass();
        clientRequestCapabilities.getClass();
        clientContentCapabilities.getClass();
        clientContentCapabilities2.getClass();
        set2.getClass();
        this.id = str;
        this.displayName = str2;
        this.client = youTubeClient;
        this.lifecycle = clientLifecycle;
        this.selectionMode = clientSelectionMode;
        this.authentication = authenticationPolicy;
        this.transports = set;
        this.poTokens = clientPoTokenCapabilities;
        this.request = clientRequestCapabilities;
        this.content = clientContentCapabilities;
        this.benchmarkContent = clientContentCapabilities2;
        this.priority = i;
        this.evidence = set2;
        this.notes = str3;
        Pattern patternCompile = Pattern.compile("[A-Z0-9_]+");
        patternCompile.getClass();
        if (!patternCompile.matcher(str).matches()) {
            ed0.d("Client manifest ID must be stable and uppercase: ".concat(str));
            throw null;
        }
        if (set.isEmpty() && clientSelectionMode != ClientSelectionMode.API_ONLY) {
            ed0.d(g21.o("Playback client ", str, " must declare at least one transport"));
            throw null;
        }
        if (set.contains(PlaybackTransport.SABR) != youTubeClient.getUseSabr()) {
            ed0.d(g21.o("Client ", str, " disagrees with its SABR request profile"));
            throw null;
        }
        if ((authenticationPolicy != AuthenticationPolicy.UNSUPPORTED) != youTubeClient.getLoginSupported()) {
            ed0.d(g21.o("Client ", str, " disagrees with its login request profile"));
            throw null;
        }
        if ((authenticationPolicy == AuthenticationPolicy.REQUIRED) != youTubeClient.getLoginRequired()) {
            ed0.d(g21.o("Client ", str, " disagrees with its required-login request profile"));
            throw null;
        }
        if (clientRequestCapabilities.getSignatureTimestamp() != youTubeClient.getUseSignatureTimestamp()) {
            ed0.d(g21.o("Client ", str, " disagrees with its signature timestamp request profile"));
            throw null;
        }
        if (clientRequestCapabilities.getEmbedded() != youTubeClient.isEmbedded()) {
            ed0.d(g21.o("Client ", str, " disagrees with its embedded request profile"));
            throw null;
        }
        if (!clientRequestCapabilities.getEncryptedHostFlags() || clientRequestCapabilities.getEmbedded()) {
            return;
        }
        ed0.d(g21.o("Client ", str, " requests encrypted host flags without an embedded player context"));
        throw null;
    }

    public final String component1() {
        return this.id;
    }

    public final ClientContentCapabilities component10() {
        return this.content;
    }

    public final ClientContentCapabilities component11() {
        return this.benchmarkContent;
    }

    public final int component12() {
        return this.priority;
    }

    public final Set<String> component13() {
        return this.evidence;
    }

    public final String component14() {
        return this.notes;
    }

    public final String component2() {
        return this.displayName;
    }

    public final YouTubeClient component3() {
        return this.client;
    }

    public final ClientLifecycle component4() {
        return this.lifecycle;
    }

    public final ClientSelectionMode component5() {
        return this.selectionMode;
    }

    public final AuthenticationPolicy component6() {
        return this.authentication;
    }

    public final Set<PlaybackTransport> component7() {
        return this.transports;
    }

    public final ClientPoTokenCapabilities component8() {
        return this.poTokens;
    }

    public final ClientRequestCapabilities component9() {
        return this.request;
    }

    public final PlaybackClientManifest copy(String str, String str2, YouTubeClient youTubeClient, ClientLifecycle clientLifecycle, ClientSelectionMode clientSelectionMode, AuthenticationPolicy authenticationPolicy, Set<? extends PlaybackTransport> set, ClientPoTokenCapabilities clientPoTokenCapabilities, ClientRequestCapabilities clientRequestCapabilities, ClientContentCapabilities clientContentCapabilities, ClientContentCapabilities clientContentCapabilities2, int i, Set<String> set2, String str3) {
        str.getClass();
        str2.getClass();
        youTubeClient.getClass();
        clientLifecycle.getClass();
        clientSelectionMode.getClass();
        authenticationPolicy.getClass();
        set.getClass();
        clientPoTokenCapabilities.getClass();
        clientRequestCapabilities.getClass();
        clientContentCapabilities.getClass();
        clientContentCapabilities2.getClass();
        set2.getClass();
        return new PlaybackClientManifest(str, str2, youTubeClient, clientLifecycle, clientSelectionMode, authenticationPolicy, set, clientPoTokenCapabilities, clientRequestCapabilities, clientContentCapabilities, clientContentCapabilities2, i, set2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaybackClientManifest)) {
            return false;
        }
        PlaybackClientManifest playbackClientManifest = (PlaybackClientManifest) obj;
        return ua3.m(this.id, playbackClientManifest.id) && ua3.m(this.displayName, playbackClientManifest.displayName) && ua3.m(this.client, playbackClientManifest.client) && this.lifecycle == playbackClientManifest.lifecycle && this.selectionMode == playbackClientManifest.selectionMode && this.authentication == playbackClientManifest.authentication && ua3.m(this.transports, playbackClientManifest.transports) && ua3.m(this.poTokens, playbackClientManifest.poTokens) && ua3.m(this.request, playbackClientManifest.request) && ua3.m(this.content, playbackClientManifest.content) && ua3.m(this.benchmarkContent, playbackClientManifest.benchmarkContent) && this.priority == playbackClientManifest.priority && ua3.m(this.evidence, playbackClientManifest.evidence) && ua3.m(this.notes, playbackClientManifest.notes);
    }

    public final AuthenticationPolicy getAuthentication() {
        return this.authentication;
    }

    public final ClientContentCapabilities getBenchmarkContent() {
        return this.benchmarkContent;
    }

    public final YouTubeClient getClient() {
        return this.client;
    }

    public final ClientContentCapabilities getContent() {
        return this.content;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Set<String> getEvidence() {
        return this.evidence;
    }

    public final String getId() {
        return this.id;
    }

    public final ClientLifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final ClientPoTokenCapabilities getPoTokens() {
        return this.poTokens;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final ClientRequestCapabilities getRequest() {
        return this.request;
    }

    public final ClientSelectionMode getSelectionMode() {
        return this.selectionMode;
    }

    public final Set<PlaybackTransport> getTransports() {
        return this.transports;
    }

    public int hashCode() {
        int iHashCode = (this.evidence.hashCode() + g21.c(this.priority, (this.benchmarkContent.hashCode() + ((this.content.hashCode() + ((this.request.hashCode() + ((this.poTokens.hashCode() + ((this.transports.hashCode() + ((this.authentication.hashCode() + ((this.selectionMode.hashCode() + ((this.lifecycle.hashCode() + ((this.client.hashCode() + gn4.d(this.id.hashCode() * 31, 31, this.displayName)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31;
        String str = this.notes;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isAutomatic() {
        return this.selectionMode == ClientSelectionMode.AUTOMATIC;
    }

    public final boolean isPlaybackClient() {
        return this.selectionMode != ClientSelectionMode.API_ONLY;
    }

    public final boolean supportsProvider(Set<? extends PoTokenProviderKind> set) {
        set.getClass();
        List listE = o90.E(this.poTokens.getPlayer(), this.poTokens.getGvs());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (((PoTokenRule) obj).getRequirement() == PoTokenRequirement.REQUIRED) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Set<PoTokenProviderKind> providers = ((PoTokenRule) it.next()).getProviders();
            if ((providers instanceof Collection) && providers.isEmpty()) {
                return false;
            }
            Iterator<T> it2 = providers.iterator();
            while (it2.hasNext()) {
                if (set.contains((PoTokenProviderKind) it2.next())) {
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.displayName;
        YouTubeClient youTubeClient = this.client;
        ClientLifecycle clientLifecycle = this.lifecycle;
        ClientSelectionMode clientSelectionMode = this.selectionMode;
        AuthenticationPolicy authenticationPolicy = this.authentication;
        Set<PlaybackTransport> set = this.transports;
        ClientPoTokenCapabilities clientPoTokenCapabilities = this.poTokens;
        ClientRequestCapabilities clientRequestCapabilities = this.request;
        ClientContentCapabilities clientContentCapabilities = this.content;
        ClientContentCapabilities clientContentCapabilities2 = this.benchmarkContent;
        int i = this.priority;
        Set<String> set2 = this.evidence;
        String str3 = this.notes;
        StringBuilder sbU = g21.u("PlaybackClientManifest(id=", str, ", displayName=", str2, ", client=");
        sbU.append(youTubeClient);
        sbU.append(", lifecycle=");
        sbU.append(clientLifecycle);
        sbU.append(", selectionMode=");
        sbU.append(clientSelectionMode);
        sbU.append(", authentication=");
        sbU.append(authenticationPolicy);
        sbU.append(", transports=");
        sbU.append(set);
        sbU.append(", poTokens=");
        sbU.append(clientPoTokenCapabilities);
        sbU.append(", request=");
        sbU.append(clientRequestCapabilities);
        sbU.append(", content=");
        sbU.append(clientContentCapabilities);
        sbU.append(", benchmarkContent=");
        sbU.append(clientContentCapabilities2);
        sbU.append(", priority=");
        sbU.append(i);
        sbU.append(", evidence=");
        sbU.append(set2);
        sbU.append(", notes=");
        sbU.append(str3);
        sbU.append(")");
        return sbU.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PlaybackClientManifest(String str, String str2, YouTubeClient youTubeClient, ClientLifecycle clientLifecycle, ClientSelectionMode clientSelectionMode, AuthenticationPolicy authenticationPolicy, Set set, ClientPoTokenCapabilities clientPoTokenCapabilities, ClientRequestCapabilities clientRequestCapabilities, ClientContentCapabilities clientContentCapabilities, ClientContentCapabilities clientContentCapabilities2, int i, Set set2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        ClientPoTokenCapabilities clientPoTokenCapabilities2 = (i2 & Token.CASE) != 0 ? new ClientPoTokenCapabilities(null, null, null, 7, null) : clientPoTokenCapabilities;
        ClientRequestCapabilities clientRequestCapabilities2 = (i2 & 256) != 0 ? new ClientRequestCapabilities(false, null, null, null, false, false, false, Token.SWITCH, null) : clientRequestCapabilities;
        ClientContentCapabilities clientContentCapabilities3 = (i2 & 512) != 0 ? new ClientContentCapabilities(null, null, null, null, null, null, 63, null) : clientContentCapabilities;
        this(str, str2, youTubeClient, clientLifecycle, clientSelectionMode, authenticationPolicy, set, clientPoTokenCapabilities2, clientRequestCapabilities2, clientContentCapabilities3, (i2 & 1024) != 0 ? clientContentCapabilities3 : clientContentCapabilities2, i, (i2 & 4096) != 0 ? wt1.i : set2, (i2 & SharedConstants.DefaultBufferSize) != 0 ? null : str3);
    }
}
