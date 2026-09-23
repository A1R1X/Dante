package defpackage;

/* loaded from: classes.dex */
public abstract class w00 {
    public static final mo a = new mo(7);

    public static byte[] a(String str) {
        try {
            return a.d(str, str.length());
        } catch (Exception e) {
            zm zmVar = new zm("exception decoding Hex string: " + e.getMessage());
            zmVar.d = e;
            throw zmVar;
        }
    }
}
