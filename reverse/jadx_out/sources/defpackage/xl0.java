package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public enum xl0 {
    e("http/1.0"),
    f("http/1.1"),
    g("spdy/3.1"),
    h("h2"),
    i("h2_prior_knowledge"),
    j("quic");

    public final String d;

    xl0(String str) {
        this.d = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.d;
    }
}
