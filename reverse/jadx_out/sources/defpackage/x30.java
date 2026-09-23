package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class x30 implements Parcelable {
    public static final Parcelable.Creator<x30> CREATOR = new i2(9);
    public final IntentSender d;
    public final Intent e;
    public final int f;
    public final int g;

    public x30(IntentSender intentSender, Intent intent, int i, int i2) {
        this.d = intentSender;
        this.e = intent;
        this.f = i;
        this.g = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.d, i);
        parcel.writeParcelable(this.e, i);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }
}
