package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ i(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return j.e;
                }
                s7.q("superState must be null");
                return null;
            case 1:
                return new ua(parcel, classLoader);
            case 2:
                return new td(parcel, classLoader);
            case 3:
                return new wk(parcel, classLoader);
            case 4:
                return new va0(parcel, classLoader);
            case 5:
                return new yo0(parcel, classLoader);
            case 6:
                return new yu0(parcel, classLoader);
            case 7:
                return new bz0(parcel, classLoader);
            default:
                return new f01(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new j[i];
            case 1:
                return new ua[i];
            case 2:
                return new td[i];
            case 3:
                return new wk[i];
            case 4:
                return new va0[i];
            case 5:
                return new yo0[i];
            case 6:
                return new yu0[i];
            case 7:
                return new bz0[i];
            default:
                return new f01[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return j.e;
                }
                s7.q("superState must be null");
                return null;
            case 1:
                return new ua(parcel, null);
            case 2:
                return new td(parcel, null);
            case 3:
                return new wk(parcel, null);
            case 4:
                return new va0(parcel, null);
            case 5:
                return new yo0(parcel, null);
            case 6:
                return new yu0(parcel, null);
            case 7:
                return new bz0(parcel, null);
            default:
                return new f01(parcel, null);
        }
    }
}
