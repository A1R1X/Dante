package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class ro {
    public final Executor a;
    public final nl0 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public so[] g;
    public byte[] h;

    public ro(AssetManager assetManager, Executor executor, nl0 nl0Var, String str, File file) {
        byte[] bArr;
        this.a = executor;
        this.b = nl0Var;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 24:
                case 25:
                    bArr = c.r;
                    break;
                case 26:
                    bArr = c.q;
                    break;
                case 27:
                    bArr = c.p;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = c.o;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = c.n;
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.b.d();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new qo(this, i, serializable, 0));
    }
}
