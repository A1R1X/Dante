package defpackage;

import android.database.Cursor;
import java.io.IOException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class z8 implements Runnable {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z8(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    public ps0 a() throws IOException {
        f40 f40Var = (f40) this.e;
        ps0 ps0Var = new ps0();
        Cursor cursorM = f40Var.a.m(new pt("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", 2));
        while (cursorM.moveToNext()) {
            try {
                ps0Var.add(Integer.valueOf(cursorM.getInt(0)));
            } finally {
            }
        }
        cursorM.close();
        ps0 ps0VarC = ym.c(ps0Var);
        if (ps0VarC.d.isEmpty()) {
            return ps0VarC;
        }
        if (((f40) this.e).h == null) {
            s7.q("Required value was null.");
            return null;
        }
        py pyVar = ((f40) this.e).h;
        if (pyVar != null) {
            pyVar.e();
            return ps0VarC;
        }
        s7.h("Required value was null.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x02a6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.run():void");
    }
}
