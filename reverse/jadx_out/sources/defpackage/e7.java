package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class e7 {
    public final String a;
    public final String b;
    public Drawable c;
    public boolean d;
    public final boolean e;
    public boolean f;

    public e7(String str, String str2, Drawable drawable, boolean z, boolean z2) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = drawable;
        this.d = z;
        this.e = z2;
        this.f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7)) {
            return false;
        }
        e7 e7Var = (e7) obj;
        return this.a.equals(e7Var.a) && a40.a(this.b, e7Var.b) && a40.a(this.c, e7Var.c) && this.d == e7Var.d && this.e == e7Var.e && this.f == e7Var.f;
    }

    public final int hashCode() {
        int iG = c40.g(this.a.hashCode() * 31, 31, this.b);
        Drawable drawable = this.c;
        return Boolean.hashCode(this.f) + c40.h(c40.h((iG + (drawable == null ? 0 : drawable.hashCode())) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppItem(packageName=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", isSelected=");
        sb.append(this.d);
        sb.append(", isSystem=");
        sb.append(this.e);
        sb.append(", isDirect=");
        return c40.m(sb, this.f, ')');
    }
}
