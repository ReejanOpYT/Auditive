package com.auditive.app.data.artwork;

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
final class ITunesSearchResponse {
    private final List<ITunesResult> results;
    public static final Companion Companion = new Companion();
    private static final Lazy[] $childSerializers = {ec1.g0(xl3.m, new b())};

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return ITunesSearchResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ITunesSearchResponse(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.results = pt1.i;
        } else {
            this.results = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ITunesResult$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ITunesSearchResponse copy$default(ITunesSearchResponse iTunesSearchResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = iTunesSearchResponse.results;
        }
        return iTunesSearchResponse.copy(list);
    }

    public static final /* synthetic */ void write$Self$LastWave_app_release(ITunesSearchResponse iTunesSearchResponse, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy[] lazyArr = $childSerializers;
        if (!compositeEncoder.D(serialDescriptor) && ua3.m(iTunesSearchResponse.results, pt1.i)) {
            return;
        }
        compositeEncoder.x(serialDescriptor, 0, (SerializationStrategy) lazyArr[0].getValue(), iTunesSearchResponse.results);
    }

    public final List<ITunesResult> component1() {
        return this.results;
    }

    public final ITunesSearchResponse copy(List<ITunesResult> list) {
        list.getClass();
        return new ITunesSearchResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ITunesSearchResponse) && ua3.m(this.results, ((ITunesSearchResponse) obj).results);
    }

    public final List<ITunesResult> getResults() {
        return this.results;
    }

    public int hashCode() {
        return this.results.hashCode();
    }

    public String toString() {
        return gn4.r("ITunesSearchResponse(results=", ")", this.results);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ITunesSearchResponse() {
        this((List) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    public ITunesSearchResponse(List<ITunesResult> list) {
        list.getClass();
        this.results = list;
    }

    public /* synthetic */ ITunesSearchResponse(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? pt1.i : list);
    }
}
