package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class i9 implements Parcelable {
    public static final Parcelable.Creator<i9> CREATOR = new i2(2);
    public final int[] d;
    public final ArrayList e;
    public final int[] f;
    public final int[] g;
    public final int h;
    public final String i;
    public final int j;
    public final int k;
    public final CharSequence l;
    public final int m;
    public final CharSequence n;
    public final ArrayList o;
    public final ArrayList p;
    public final boolean q;

    public i9(h9 h9Var) {
        int size = h9Var.a.size();
        this.d = new int[size * 6];
        if (!h9Var.g) {
            s7.q("Not on back stack");
            throw null;
        }
        this.e = new ArrayList(size);
        this.f = new int[size];
        this.g = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            fy fyVar = (fy) h9Var.a.get(i2);
            int i3 = i + 1;
            this.d[i] = fyVar.a;
            ArrayList arrayList = this.e;
            hx hxVar = fyVar.b;
            arrayList.add(hxVar != null ? hxVar.h : null);
            int[] iArr = this.d;
            iArr[i3] = fyVar.c ? 1 : 0;
            iArr[i + 2] = fyVar.d;
            iArr[i + 3] = fyVar.e;
            int i4 = i + 5;
            iArr[i + 4] = fyVar.f;
            i += 6;
            iArr[i4] = fyVar.g;
            this.f[i2] = fyVar.h.ordinal();
            this.g[i2] = fyVar.i.ordinal();
        }
        this.h = h9Var.f;
        this.i = h9Var.h;
        this.j = h9Var.r;
        this.k = h9Var.i;
        this.l = h9Var.j;
        this.m = h9Var.k;
        this.n = h9Var.l;
        this.o = h9Var.m;
        this.p = h9Var.n;
        this.q = h9Var.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.d);
        parcel.writeStringList(this.e);
        parcel.writeIntArray(this.f);
        parcel.writeIntArray(this.g);
        parcel.writeInt(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        TextUtils.writeToParcel(this.l, parcel, 0);
        parcel.writeInt(this.m);
        TextUtils.writeToParcel(this.n, parcel, 0);
        parcel.writeStringList(this.o);
        parcel.writeStringList(this.p);
        parcel.writeInt(this.q ? 1 : 0);
    }

    public i9(Parcel parcel) {
        this.d = parcel.createIntArray();
        this.e = parcel.createStringArrayList();
        this.f = parcel.createIntArray();
        this.g = parcel.createIntArray();
        this.h = parcel.readInt();
        this.i = parcel.readString();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.l = (CharSequence) creator.createFromParcel(parcel);
        this.m = parcel.readInt();
        this.n = (CharSequence) creator.createFromParcel(parcel);
        this.o = parcel.createStringArrayList();
        this.p = parcel.createStringArrayList();
        this.q = parcel.readInt() != 0;
    }
}
