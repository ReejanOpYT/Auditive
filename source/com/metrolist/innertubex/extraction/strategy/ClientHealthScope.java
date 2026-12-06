package com.metrolist.innertubex.extraction.strategy;

import com.metrolist.innertubex.extraction.ContentHints;
import defpackage.ec1;
import defpackage.gn4;
import defpackage.jb1;
import defpackage.oj5;
import defpackage.ta6;
import defpackage.ua3;
import defpackage.w10;
import defpackage.xl3;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
public final class ClientHealthScope {
    private final boolean authenticated;
    private final ClientHealthContent content;
    private final boolean wantVideo;
    public static final Companion Companion = new Companion(null);
    private static final Lazy[] $childSerializers = {ec1.g0(xl3.m, new w10(8)), null, null};

    public /* synthetic */ ClientHealthScope(int i, ClientHealthContent clientHealthContent, boolean z, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            jb1.O(i, 7, ClientHealthScope$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.content = clientHealthContent;
        this.authenticated = z;
        this.wantVideo = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ClientHealthContent.Companion.serializer();
    }

    public static /* synthetic */ ClientHealthScope copy$default(ClientHealthScope clientHealthScope, ClientHealthContent clientHealthContent, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            clientHealthContent = clientHealthScope.content;
        }
        if ((i & 2) != 0) {
            z = clientHealthScope.authenticated;
        }
        if ((i & 4) != 0) {
            z2 = clientHealthScope.wantVideo;
        }
        return clientHealthScope.copy(clientHealthContent, z, z2);
    }

    public static final /* synthetic */ void write$Self$com_github_MetrolistGroup_innertubex(ClientHealthScope clientHealthScope, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.x(serialDescriptor, 0, (SerializationStrategy) $childSerializers[0].getValue(), clientHealthScope.content);
        compositeEncoder.r(serialDescriptor, 1, clientHealthScope.authenticated);
        compositeEncoder.r(serialDescriptor, 2, clientHealthScope.wantVideo);
    }

    public final ClientHealthContent component1() {
        return this.content;
    }

    public final boolean component2() {
        return this.authenticated;
    }

    public final boolean component3() {
        return this.wantVideo;
    }

    public final ClientHealthScope copy(ClientHealthContent clientHealthContent, boolean z, boolean z2) {
        clientHealthContent.getClass();
        return new ClientHealthScope(clientHealthContent, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientHealthScope)) {
            return false;
        }
        ClientHealthScope clientHealthScope = (ClientHealthScope) obj;
        return this.content == clientHealthScope.content && this.authenticated == clientHealthScope.authenticated && this.wantVideo == clientHealthScope.wantVideo;
    }

    public final boolean getAuthenticated() {
        return this.authenticated;
    }

    public final ClientHealthContent getContent() {
        return this.content;
    }

    public final boolean getWantVideo() {
        return this.wantVideo;
    }

    public int hashCode() {
        return Boolean.hashCode(this.wantVideo) + gn4.e(this.content.hashCode() * 31, 31, this.authenticated);
    }

    public String toString() {
        ClientHealthContent clientHealthContent = this.content;
        boolean z = this.authenticated;
        boolean z2 = this.wantVideo;
        StringBuilder sb = new StringBuilder("ClientHealthScope(content=");
        sb.append(clientHealthContent);
        sb.append(", authenticated=");
        sb.append(z);
        sb.append(", wantVideo=");
        return oj5.m(")", z2, sb);
    }

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClientHealthScope from(ContentHints contentHints, boolean z) {
            ClientHealthContent clientHealthContent;
            contentHints.getClass();
            Boolean boolIsUploaded = contentHints.isUploaded();
            Boolean bool = Boolean.TRUE;
            if (ua3.m(boolIsUploaded, bool)) {
                clientHealthContent = ClientHealthContent.UPLOAD;
            } else if (ua3.m(contentHints.isLive(), bool)) {
                clientHealthContent = ClientHealthContent.LIVE;
            } else if (ua3.m(contentHints.isAgeRestricted(), bool)) {
                clientHealthContent = ClientHealthContent.AGE_RESTRICTED;
            } else if (ua3.m(contentHints.isKidsContent(), bool)) {
                clientHealthContent = ClientHealthContent.KIDS;
            } else {
                clientHealthContent = ua3.m(contentHints.isExplicit(), bool) ? ClientHealthContent.EXPLICIT : ClientHealthContent.NORMAL;
            }
            return new ClientHealthScope(clientHealthContent, z, contentHints.getWantVideo());
        }

        public final KSerializer serializer() {
            return ClientHealthScope$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public ClientHealthScope(ClientHealthContent clientHealthContent, boolean z, boolean z2) {
        clientHealthContent.getClass();
        this.content = clientHealthContent;
        this.authenticated = z;
        this.wantVideo = z2;
    }
}
