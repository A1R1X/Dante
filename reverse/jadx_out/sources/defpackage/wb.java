package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wb implements Parcelable {
    public static final Parcelable.Creator<wb> CREATOR = new i2(4);
    public final vc0 d;
    public final vc0 e;
    public final tm f;
    public final vc0 g;
    public final int h;
    public final int i;
    public final int j;

    public wb(vc0 vc0Var, vc0 vc0Var2, tm tmVar, vc0 vc0Var3, int i) {
        Objects.requireNonNull(vc0Var, "start cannot be null");
        Objects.requireNonNull(vc0Var2, "end cannot be null");
        Objects.requireNonNull(tmVar, "validator cannot be null");
        this.d = vc0Var;
        this.e = vc0Var2;
        this.g = vc0Var3;
        this.h = i;
        this.f = tmVar;
        if (vc0Var3 != null && vc0Var.d.compareTo(vc0Var3.d) > 0) {
            s7.h("start Month cannot be after current Month");
            throw null;
        }
        if (vc0Var3 != null && vc0Var3.d.compareTo(vc0Var2.d) > 0) {
            s7.h("current Month cannot be after end Month");
            throw null;
        }
        if (i < 0 || i > h31.c(null).getMaximum(7)) {
            s7.h("firstDayOfWeek is not valid");
            throw null;
        }
        this.j = vc0Var.d(vc0Var2) + 1;
        this.i = (vc0Var2.f - vc0Var.f) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return this.d.equals(wbVar.d) && this.e.equals(wbVar.e) && Objects.equals(this.g, wbVar.g) && this.h == wbVar.h && this.f.equals(wbVar.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.d, this.e, this.g, Integer.valueOf(this.h), this.f});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.d, 0);
        parcel.writeParcelable(this.e, 0);
        parcel.writeParcelable(this.g, 0);
        parcel.writeParcelable(this.f, 0);
        parcel.writeInt(this.h);
    }
}
