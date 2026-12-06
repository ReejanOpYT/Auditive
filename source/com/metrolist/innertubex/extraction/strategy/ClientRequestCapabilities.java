package com.metrolist.innertubex.extraction.strategy;

import defpackage.gn4;
import defpackage.oj5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ClientRequestCapabilities {
    private final boolean cookies;
    private final boolean embedded;
    private final boolean encryptedHostFlags;
    private final JavaScriptRequirement nTransform;
    private final JavaScriptRequirement signatureCipher;
    private final boolean signatureTimestamp;
    private final WebViewRequirement webView;

    public /* synthetic */ ClientRequestCapabilities(boolean z, JavaScriptRequirement javaScriptRequirement, JavaScriptRequirement javaScriptRequirement2, WebViewRequirement webViewRequirement, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? JavaScriptRequirement.NEVER : javaScriptRequirement, (i & 4) != 0 ? JavaScriptRequirement.NEVER : javaScriptRequirement2, (i & 8) != 0 ? WebViewRequirement.NONE : webViewRequirement, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4);
    }

    public static /* synthetic */ ClientRequestCapabilities copy$default(ClientRequestCapabilities clientRequestCapabilities, boolean z, JavaScriptRequirement javaScriptRequirement, JavaScriptRequirement javaScriptRequirement2, WebViewRequirement webViewRequirement, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = clientRequestCapabilities.signatureTimestamp;
        }
        if ((i & 2) != 0) {
            javaScriptRequirement = clientRequestCapabilities.signatureCipher;
        }
        if ((i & 4) != 0) {
            javaScriptRequirement2 = clientRequestCapabilities.nTransform;
        }
        if ((i & 8) != 0) {
            webViewRequirement = clientRequestCapabilities.webView;
        }
        if ((i & 16) != 0) {
            z2 = clientRequestCapabilities.cookies;
        }
        if ((i & 32) != 0) {
            z3 = clientRequestCapabilities.embedded;
        }
        if ((i & 64) != 0) {
            z4 = clientRequestCapabilities.encryptedHostFlags;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z2;
        JavaScriptRequirement javaScriptRequirement3 = javaScriptRequirement2;
        return clientRequestCapabilities.copy(z, javaScriptRequirement, javaScriptRequirement3, webViewRequirement, z7, z5, z6);
    }

    public final boolean component1() {
        return this.signatureTimestamp;
    }

    public final JavaScriptRequirement component2() {
        return this.signatureCipher;
    }

    public final JavaScriptRequirement component3() {
        return this.nTransform;
    }

    public final WebViewRequirement component4() {
        return this.webView;
    }

    public final boolean component5() {
        return this.cookies;
    }

    public final boolean component6() {
        return this.embedded;
    }

    public final boolean component7() {
        return this.encryptedHostFlags;
    }

    public final ClientRequestCapabilities copy(boolean z, JavaScriptRequirement javaScriptRequirement, JavaScriptRequirement javaScriptRequirement2, WebViewRequirement webViewRequirement, boolean z2, boolean z3, boolean z4) {
        javaScriptRequirement.getClass();
        javaScriptRequirement2.getClass();
        webViewRequirement.getClass();
        return new ClientRequestCapabilities(z, javaScriptRequirement, javaScriptRequirement2, webViewRequirement, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientRequestCapabilities)) {
            return false;
        }
        ClientRequestCapabilities clientRequestCapabilities = (ClientRequestCapabilities) obj;
        return this.signatureTimestamp == clientRequestCapabilities.signatureTimestamp && this.signatureCipher == clientRequestCapabilities.signatureCipher && this.nTransform == clientRequestCapabilities.nTransform && this.webView == clientRequestCapabilities.webView && this.cookies == clientRequestCapabilities.cookies && this.embedded == clientRequestCapabilities.embedded && this.encryptedHostFlags == clientRequestCapabilities.encryptedHostFlags;
    }

    public final boolean getCookies() {
        return this.cookies;
    }

    public final boolean getEmbedded() {
        return this.embedded;
    }

    public final boolean getEncryptedHostFlags() {
        return this.encryptedHostFlags;
    }

    public final JavaScriptRequirement getNTransform() {
        return this.nTransform;
    }

    public final JavaScriptRequirement getSignatureCipher() {
        return this.signatureCipher;
    }

    public final boolean getSignatureTimestamp() {
        return this.signatureTimestamp;
    }

    public final WebViewRequirement getWebView() {
        return this.webView;
    }

    public int hashCode() {
        return Boolean.hashCode(this.encryptedHostFlags) + gn4.e(gn4.e((this.webView.hashCode() + ((this.nTransform.hashCode() + ((this.signatureCipher.hashCode() + (Boolean.hashCode(this.signatureTimestamp) * 31)) * 31)) * 31)) * 31, 31, this.cookies), 31, this.embedded);
    }

    public String toString() {
        boolean z = this.signatureTimestamp;
        JavaScriptRequirement javaScriptRequirement = this.signatureCipher;
        JavaScriptRequirement javaScriptRequirement2 = this.nTransform;
        WebViewRequirement webViewRequirement = this.webView;
        boolean z2 = this.cookies;
        boolean z3 = this.embedded;
        boolean z4 = this.encryptedHostFlags;
        StringBuilder sb = new StringBuilder("ClientRequestCapabilities(signatureTimestamp=");
        sb.append(z);
        sb.append(", signatureCipher=");
        sb.append(javaScriptRequirement);
        sb.append(", nTransform=");
        sb.append(javaScriptRequirement2);
        sb.append(", webView=");
        sb.append(webViewRequirement);
        sb.append(", cookies=");
        gn4.B(sb, z2, ", embedded=", z3, ", encryptedHostFlags=");
        return oj5.m(")", z4, sb);
    }

    public ClientRequestCapabilities(boolean z, JavaScriptRequirement javaScriptRequirement, JavaScriptRequirement javaScriptRequirement2, WebViewRequirement webViewRequirement, boolean z2, boolean z3, boolean z4) {
        javaScriptRequirement.getClass();
        javaScriptRequirement2.getClass();
        webViewRequirement.getClass();
        this.signatureTimestamp = z;
        this.signatureCipher = javaScriptRequirement;
        this.nTransform = javaScriptRequirement2;
        this.webView = webViewRequirement;
        this.cookies = z2;
        this.embedded = z3;
        this.encryptedHostFlags = z4;
    }

    public ClientRequestCapabilities() {
        this(false, null, null, null, false, false, false, Token.SWITCH, null);
    }
}
