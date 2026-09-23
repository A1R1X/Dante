package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public final class t60 implements Iterator, f50 {
    public String d;
    public boolean e;
    public final /* synthetic */ p8 f;

    public t60(p8 p8Var) {
        this.f = p8Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.d == null && !this.e) {
            String line = ((BufferedReader) this.f.b).readLine();
            this.d = line;
            if (line == null) {
                this.e = true;
            }
        }
        return this.d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.d;
        this.d = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
