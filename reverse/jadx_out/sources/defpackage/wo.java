package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class wo {
    public final boolean a;
    public final String b;

    public wo(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo)) {
            return false;
        }
        wo woVar = (wo) obj;
        return this.a == woVar.a && a40.a(this.b, woVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticLogSettingsConfig(enabled=");
        sb.append(this.a);
        sb.append(", level=");
        return c40.l(sb, this.b, ')');
    }

    public /* synthetic */ wo() {
        this(false, "error");
    }
}
