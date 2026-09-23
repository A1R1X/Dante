package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class zz implements Cloneable {
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new UnsupportedOperationException("GeneralPurposeBit is not Cloneable?", e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zz)) {
            return false;
        }
        zz zzVar = (zz) obj;
        return zzVar.f == this.f && zzVar.g == this.g && zzVar.d == this.d && zzVar.e == this.e;
    }

    public final int hashCode() {
        return (((((((this.f ? 1 : 0) * 17) + (this.g ? 1 : 0)) * 13) + (this.d ? 1 : 0)) * 7) + (this.e ? 1 : 0)) * 3;
    }
}
