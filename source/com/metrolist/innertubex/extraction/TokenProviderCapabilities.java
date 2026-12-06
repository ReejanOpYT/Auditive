package com.metrolist.innertubex.extraction;

import com.metrolist.innertubex.extraction.strategy.PoTokenProviderKind;
import defpackage.ua3;
import defpackage.wt1;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class TokenProviderCapabilities {
    private final Set<PoTokenProviderKind> providers;
    private final boolean usesWebView;

    public /* synthetic */ TokenProviderCapabilities(Set set, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? wt1.i : set, (i & 2) != 0 ? false : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TokenProviderCapabilities copy$default(TokenProviderCapabilities tokenProviderCapabilities, Set set, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            set = tokenProviderCapabilities.providers;
        }
        if ((i & 2) != 0) {
            z = tokenProviderCapabilities.usesWebView;
        }
        return tokenProviderCapabilities.copy(set, z);
    }

    public final Set<PoTokenProviderKind> component1() {
        return this.providers;
    }

    public final boolean component2() {
        return this.usesWebView;
    }

    public final TokenProviderCapabilities copy(Set<? extends PoTokenProviderKind> set, boolean z) {
        set.getClass();
        return new TokenProviderCapabilities(set, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenProviderCapabilities)) {
            return false;
        }
        TokenProviderCapabilities tokenProviderCapabilities = (TokenProviderCapabilities) obj;
        return ua3.m(this.providers, tokenProviderCapabilities.providers) && this.usesWebView == tokenProviderCapabilities.usesWebView;
    }

    public final Set<PoTokenProviderKind> getProviders() {
        return this.providers;
    }

    public final boolean getUsesWebView() {
        return this.usesWebView;
    }

    public int hashCode() {
        return Boolean.hashCode(this.usesWebView) + (this.providers.hashCode() * 31);
    }

    public String toString() {
        return "TokenProviderCapabilities(providers=" + this.providers + ", usesWebView=" + this.usesWebView + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TokenProviderCapabilities(Set<? extends PoTokenProviderKind> set, boolean z) {
        set.getClass();
        this.providers = set;
        this.usesWebView = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TokenProviderCapabilities() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }
}
