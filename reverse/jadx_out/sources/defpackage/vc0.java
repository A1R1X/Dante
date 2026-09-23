package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class vc0 implements Comparable, Parcelable {
    public static final Parcelable.Creator<vc0> CREATOR = new i2(13);
    public final Calendar d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public String j;

    public vc0(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = h31.a(calendar);
        this.d = calendarA;
        this.e = calendarA.get(2);
        this.f = calendarA.get(1);
        this.g = calendarA.getMaximum(7);
        this.h = calendarA.getActualMaximum(5);
        this.i = calendarA.getTimeInMillis();
    }

    public static vc0 a(int i, int i2) {
        Calendar calendarC = h31.c(null);
        calendarC.set(1, i);
        calendarC.set(2, i2);
        return new vc0(calendarC);
    }

    public static vc0 b(long j) {
        Calendar calendarC = h31.c(null);
        calendarC.setTimeInMillis(j);
        return new vc0(calendarC);
    }

    public final String c() {
        if (this.j == null) {
            long timeInMillis = this.d.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = h31.a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.j = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.d.compareTo(((vc0) obj).d);
    }

    public final int d(vc0 vc0Var) {
        if (this.d instanceof GregorianCalendar) {
            return (vc0Var.e - this.e) + ((vc0Var.f - this.f) * 12);
        }
        s7.h("Only Gregorian calendars are supported.");
        return 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc0)) {
            return false;
        }
        vc0 vc0Var = (vc0) obj;
        return this.e == vc0Var.e && this.f == vc0Var.f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.e), Integer.valueOf(this.f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f);
        parcel.writeInt(this.e);
    }
}
