package io.ktor.util.date;

import defpackage.a51;
import defpackage.ec1;
import defpackage.g21;
import defpackage.jb1;
import defpackage.ta6;
import defpackage.ua3;
import defpackage.xl3;
import defpackage.xt0;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
@ta6
public final class GMTDate implements Comparable<GMTDate> {
    private static final Lazy[] $childSerializers;
    public static final Companion Companion = new Companion();
    private static final GMTDate START;
    private final int dayOfMonth;
    private final WeekDay dayOfWeek;
    private final int dayOfYear;
    private final int hours;
    private final int minutes;
    private final Month month;
    private final int seconds;
    private final long timestamp;
    private final int year;

    /* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
    public static final class Companion {
        public final KSerializer serializer() {
            return GMTDate$$serializer.INSTANCE;
        }
    }

    static {
        xt0 xt0Var = new xt0((byte) 25);
        xl3 xl3Var = xl3.m;
        $childSerializers = new Lazy[]{null, null, null, ec1.g0(xl3Var, xt0Var), null, null, ec1.g0(xl3Var, new xt0((byte) 26)), null, null};
        START = a51.b(0L);
    }

    public /* synthetic */ GMTDate(int i, int i2, int i3, int i4, WeekDay weekDay, int i5, int i6, Month month, int i7, long j, SerializationConstructorMarker serializationConstructorMarker) {
        if (511 != (i & 511)) {
            jb1.O(i, 511, GMTDate$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.seconds = i2;
        this.minutes = i3;
        this.hours = i4;
        this.dayOfWeek = weekDay;
        this.dayOfMonth = i5;
        this.dayOfYear = i6;
        this.month = month;
        this.year = i7;
        this.timestamp = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        WeekDay[] weekDayArrValues = WeekDay.values();
        weekDayArrValues.getClass();
        return new EnumSerializer("io.ktor.util.date.WeekDay", weekDayArrValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_$0() {
        Month[] monthArrValues = Month.values();
        monthArrValues.getClass();
        return new EnumSerializer("io.ktor.util.date.Month", monthArrValues);
    }

    public static /* synthetic */ GMTDate copy$default(GMTDate gMTDate, int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = gMTDate.seconds;
        }
        if ((i7 & 2) != 0) {
            i2 = gMTDate.minutes;
        }
        if ((i7 & 4) != 0) {
            i3 = gMTDate.hours;
        }
        if ((i7 & 8) != 0) {
            weekDay = gMTDate.dayOfWeek;
        }
        if ((i7 & 16) != 0) {
            i4 = gMTDate.dayOfMonth;
        }
        if ((i7 & 32) != 0) {
            i5 = gMTDate.dayOfYear;
        }
        if ((i7 & 64) != 0) {
            month = gMTDate.month;
        }
        if ((i7 & Token.CASE) != 0) {
            i6 = gMTDate.year;
        }
        if ((i7 & 256) != 0) {
            j = gMTDate.timestamp;
        }
        long j2 = j;
        Month month2 = month;
        int i8 = i6;
        int i9 = i4;
        int i10 = i5;
        return gMTDate.copy(i, i2, i3, weekDay, i9, i10, month2, i8, j2);
    }

    public static final /* synthetic */ void write$Self$ktor_utils(GMTDate gMTDate, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        Lazy[] lazyArr = $childSerializers;
        compositeEncoder.o(0, gMTDate.seconds, serialDescriptor);
        compositeEncoder.o(1, gMTDate.minutes, serialDescriptor);
        compositeEncoder.o(2, gMTDate.hours, serialDescriptor);
        compositeEncoder.x(serialDescriptor, 3, (SerializationStrategy) lazyArr[3].getValue(), gMTDate.dayOfWeek);
        compositeEncoder.o(4, gMTDate.dayOfMonth, serialDescriptor);
        compositeEncoder.o(5, gMTDate.dayOfYear, serialDescriptor);
        compositeEncoder.x(serialDescriptor, 6, (SerializationStrategy) lazyArr[6].getValue(), gMTDate.month);
        compositeEncoder.o(7, gMTDate.year, serialDescriptor);
        compositeEncoder.C(serialDescriptor, 8, gMTDate.timestamp);
    }

    @Override // java.lang.Comparable
    public int compareTo(GMTDate gMTDate) {
        gMTDate.getClass();
        return ua3.y(this.timestamp, gMTDate.timestamp);
    }

    public final int component1() {
        return this.seconds;
    }

    public final int component2() {
        return this.minutes;
    }

    public final int component3() {
        return this.hours;
    }

    public final WeekDay component4() {
        return this.dayOfWeek;
    }

    public final int component5() {
        return this.dayOfMonth;
    }

    public final int component6() {
        return this.dayOfYear;
    }

    public final Month component7() {
        return this.month;
    }

    public final int component8() {
        return this.year;
    }

    public final long component9() {
        return this.timestamp;
    }

    public final GMTDate copy(int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j) {
        weekDay.getClass();
        month.getClass();
        return new GMTDate(i, i2, i3, weekDay, i4, i5, month, i6, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMTDate)) {
            return false;
        }
        GMTDate gMTDate = (GMTDate) obj;
        return this.seconds == gMTDate.seconds && this.minutes == gMTDate.minutes && this.hours == gMTDate.hours && this.dayOfWeek == gMTDate.dayOfWeek && this.dayOfMonth == gMTDate.dayOfMonth && this.dayOfYear == gMTDate.dayOfYear && this.month == gMTDate.month && this.year == gMTDate.year && this.timestamp == gMTDate.timestamp;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final WeekDay getDayOfWeek() {
        return this.dayOfWeek;
    }

    public final int getDayOfYear() {
        return this.dayOfYear;
    }

    public final int getHours() {
        return this.hours;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public final Month getMonth() {
        return this.month;
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + g21.c(this.year, (this.month.hashCode() + g21.c(this.dayOfYear, g21.c(this.dayOfMonth, (this.dayOfWeek.hashCode() + g21.c(this.hours, g21.c(this.minutes, Integer.hashCode(this.seconds) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public String toString() {
        return "GMTDate(seconds=" + this.seconds + ", minutes=" + this.minutes + ", hours=" + this.hours + ", dayOfWeek=" + this.dayOfWeek + ", dayOfMonth=" + this.dayOfMonth + ", dayOfYear=" + this.dayOfYear + ", month=" + this.month + ", year=" + this.year + ", timestamp=" + this.timestamp + ')';
    }

    public final GMTDate copy() {
        return a51.b(null);
    }

    public GMTDate(int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j) {
        weekDay.getClass();
        month.getClass();
        this.seconds = i;
        this.minutes = i2;
        this.hours = i3;
        this.dayOfWeek = weekDay;
        this.dayOfMonth = i4;
        this.dayOfYear = i5;
        this.month = month;
        this.year = i6;
        this.timestamp = j;
    }
}
