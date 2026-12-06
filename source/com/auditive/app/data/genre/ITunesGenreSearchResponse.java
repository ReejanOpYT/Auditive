package com.auditive.app.data.genre;

import defpackage.ec1;
import defpackage.gn4;
import defpackage.pt1;
import defpackage.ta6;
import defpackage.ua3;
import defpackage.xl3;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
final class ITunesGenreSearchResponse {
    private final List<ITunesGenreResult> results;
    public static final Companion Companion = new Companion();
    private static final Lazy[] $childSerializers = {ec1.g0(xl3.m, new b())};

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ITunesGenreSearchResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ITunesGenreSearchResponse(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.results = pt1.i;
        } else {
            this.results = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ITunesGenreResult$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ITunesGenreSearchResponse copy$default(ITunesGenreSearchResponse iTunesGenreSearchResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = iTunesGenreSearchResponse.results;
        }
        return iTunesGenreSearchResponse.copy(list);
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(ITunesGenreSearchResponse iTunesGenreSearchResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy[] lazyArr = $childSerializers;
        if (!compositeEncoder.D(serialDescriptor) && ua3.m(iTunesGenreSearchResponse.results, pt1.i)) {
            return;
        }
        compositeEncoder.x(serialDescriptor, 0, (SerializationStrategy) lazyArr[0].getValue(), iTunesGenreSearchResponse.results);
    }

    public final List<ITunesGenreResult> component1() {
        return this.results;
    }

    public final ITunesGenreSearchResponse copy(List<ITunesGenreResult> list) {
        list.getClass();
        return new ITunesGenreSearchResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ITunesGenreSearchResponse) && ua3.m(this.results, ((ITunesGenreSearchResponse) obj).results);
    }

    public final List<ITunesGenreResult> getResults() {
        return this.results;
    }

    public int hashCode() {
        return this.results.hashCode();
    }

    public String toString() {
        return gn4.r("ITunesGenreSearchResponse(results=", ")", this.results);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ITunesGenreSearchResponse() {
        this((List) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public ITunesGenreSearchResponse(List<ITunesGenreResult> list) {
        list.getClass();
        this.results = list;
    }

    public /* synthetic */ ITunesGenreSearchResponse(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? pt1.i : list);
    }
}
