package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new j2(parcel);
            case 1:
                i6 i6Var = new i6(parcel);
                i6Var.d = parcel.readByte() != 0;
                return i6Var;
            case 2:
                return new i9(parcel);
            case 3:
                return new j9(parcel);
            case 4:
                return new wb((vc0) parcel.readParcelable(vc0.class.getClassLoader()), (vc0) parcel.readParcelable(vc0.class.getClassLoader()), (tm) parcel.readParcelable(tm.class.getClassLoader()), (vc0) parcel.readParcelable(vc0.class.getClassLoader()), parcel.readInt());
            case 5:
                return new tm(parcel.readLong());
            case 6:
                tx txVar = new tx();
                txVar.d = parcel.readString();
                txVar.e = parcel.readInt();
                return txVar;
            case 7:
                xx xxVar = new xx();
                xxVar.h = null;
                xxVar.i = new ArrayList();
                xxVar.j = new ArrayList();
                xxVar.d = parcel.createStringArrayList();
                xxVar.e = parcel.createStringArrayList();
                xxVar.f = (i9[]) parcel.createTypedArray(i9.CREATOR);
                xxVar.g = parcel.readInt();
                xxVar.h = parcel.readString();
                xxVar.i = parcel.createStringArrayList();
                xxVar.j = parcel.createTypedArrayList(j9.CREATOR);
                xxVar.k = parcel.createTypedArrayList(tx.CREATOR);
                return xxVar;
            case 8:
                return new cy(parcel);
            case 9:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new x30((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 10:
                parcel.getClass();
                q50 q50Var = new q50(parcel);
                q50Var.d = new int[0];
                int[] iArrCreateIntArray = parcel.createIntArray();
                if (iArrCreateIntArray == null) {
                    iArrCreateIntArray = new int[0];
                }
                q50Var.d = iArrCreateIntArray;
                return q50Var;
            case 11:
                p60 p60Var = new p60();
                p60Var.d = parcel.readInt();
                p60Var.e = parcel.readInt();
                p60Var.f = parcel.readInt() == 1;
                return p60Var;
            case 12:
                fb0 fb0Var = new fb0(parcel);
                fb0Var.d = ((Integer) parcel.readValue(fb0.class.getClassLoader())).intValue();
                return fb0Var;
            case 13:
                return vc0.a(parcel.readInt(), parcel.readInt());
            case 14:
                id0 id0Var = new id0(parcel);
                id0Var.d = parcel.readInt();
                return id0Var;
            case 15:
                return new ParcelImpl(parcel);
            case 16:
                yv0 yv0Var = new yv0();
                yv0Var.d = parcel.readInt();
                yv0Var.e = parcel.readInt();
                yv0Var.g = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    yv0Var.f = iArr;
                    parcel.readIntArray(iArr);
                }
                return yv0Var;
            default:
                zv0 zv0Var = new zv0();
                zv0Var.d = parcel.readInt();
                zv0Var.e = parcel.readInt();
                int i2 = parcel.readInt();
                zv0Var.f = i2;
                if (i2 > 0) {
                    int[] iArr2 = new int[i2];
                    zv0Var.g = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i3 = parcel.readInt();
                zv0Var.h = i3;
                if (i3 > 0) {
                    int[] iArr3 = new int[i3];
                    zv0Var.i = iArr3;
                    parcel.readIntArray(iArr3);
                }
                zv0Var.k = parcel.readInt() == 1;
                zv0Var.l = parcel.readInt() == 1;
                zv0Var.m = parcel.readInt() == 1;
                zv0Var.j = parcel.readArrayList(yv0.class.getClassLoader());
                return zv0Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new j2[i];
            case 1:
                return new i6[i];
            case 2:
                return new i9[i];
            case 3:
                return new j9[i];
            case 4:
                return new wb[i];
            case 5:
                return new tm[i];
            case 6:
                return new tx[i];
            case 7:
                return new xx[i];
            case 8:
                return new cy[i];
            case 9:
                return new x30[i];
            case 10:
                return new q50[i];
            case 11:
                return new p60[i];
            case 12:
                return new fb0[i];
            case 13:
                return new vc0[i];
            case 14:
                return new id0[i];
            case 15:
                return new ParcelImpl[i];
            case 16:
                return new yv0[i];
            default:
                return new zv0[i];
        }
    }
}
