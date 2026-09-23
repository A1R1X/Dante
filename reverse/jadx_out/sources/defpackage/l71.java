package defpackage;

import com.kiberportal.lite.WarpConfigsActivity;
import java.io.File;
import java.io.FileFilter;
import java.util.List;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final /* synthetic */ class l71 implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        List list = WarpConfigsActivity.c0;
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        name.getClass();
        return xw0.j0(name, "nova_warp_import", true) && rv.g0(file).equalsIgnoreCase("conf");
    }
}
