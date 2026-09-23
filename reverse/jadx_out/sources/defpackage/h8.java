package defpackage;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class h8 {
    public static volatile h8 a;

    static {
        h8 h8Var = new h8();
        String property = System.getProperty("org.tukaani.xz.ArrayCache");
        if (property == null) {
            property = "Dummy";
        }
        if (property.equals("Basic")) {
            a = y9.a;
        } else {
            if (!property.equals("Dummy")) {
                throw new Error(gg0.s("Unsupported value '", property, "' in the system property org.tukaani.xz.ArrayCache. Supported values: Dummy, Basic"));
            }
            a = h8Var;
        }
    }

    public byte[] a(int i) {
        return new byte[i];
    }

    public void b(byte[] bArr) {
    }
}
