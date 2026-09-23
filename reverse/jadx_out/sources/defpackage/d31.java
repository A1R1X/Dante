package defpackage;

import java.util.zip.ZipException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class d31 extends ZipException {
    public d31(fc1 fc1Var, vb1 vb1Var) {
        super("Unsupported compression method " + vb1Var.d + " (" + fc1Var.name() + ") used in entry " + vb1Var.getName());
    }

    public d31(c31 c31Var, vb1 vb1Var) {
        super("Unsupported feature " + c31Var + " used in entry " + vb1Var.getName());
    }
}
