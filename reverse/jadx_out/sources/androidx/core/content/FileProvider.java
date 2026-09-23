package androidx.core.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import defpackage.pv;
import defpackage.s7;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-964a05699ffa2af3a11256f9362a078710f3d3b5aa2790094721d2d81d12ef58 */
/* loaded from: classes.dex */
public class FileProvider extends ContentProvider {
    public static final String[] g = {"_display_name", "_size"};
    public static final File h = new File("/");
    public static final HashMap i = new HashMap();
    public final Object d = new Object();
    public String e;
    public pv f;

    public static String a(String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '/') ? str : str.substring(0, str.length() - 1);
    }

    public static pv c(Context context, String str) {
        pv pvVarE;
        HashMap map = i;
        synchronized (map) {
            try {
                pvVarE = (pv) map.get(str);
                if (pvVarE == null) {
                    try {
                        try {
                            pvVarE = e(context, str);
                            map.put(str, pvVarE);
                        } catch (IOException e) {
                            throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                        }
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pvVarE;
    }

    public static Uri d(Context context, File file) throws IOException {
        pv pvVarC = c(context, "com.kiberportal.lite.provider");
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : pvVarC.b.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                String strA = a(canonicalPath);
                String strA2 = a(path);
                if (strA.equals(strA2) || strA.startsWith(strA2.concat("/"))) {
                    if (entry == null || path.length() > ((File) entry.getValue()).getPath().length()) {
                        entry = entry2;
                    }
                }
            }
            if (entry == null) {
                s7.g(canonicalPath, "Failed to find configured root that contains ");
                return null;
            }
            String path2 = ((File) entry.getValue()).getPath();
            return new Uri.Builder().scheme("content").authority(pvVarC.a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
        } catch (IOException unused) {
            s7.g(file, "Failed to resolve canonical path for ");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.pv e(android.content.Context r7, java.lang.String r8) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            pv r0 = new pv
            r0.<init>(r8)
            android.content.pm.PackageManager r1 = r7.getPackageManager()
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ProviderInfo r1 = r1.resolveContentProvider(r8, r2)
            r2 = 0
            if (r1 == 0) goto Le5
            android.content.pm.PackageManager r8 = r7.getPackageManager()
            java.lang.String r3 = "android.support.FILE_PROVIDER_PATHS"
            android.content.res.XmlResourceParser r8 = r1.loadXmlMetaData(r8, r3)
            if (r8 == 0) goto Ldf
        L1e:
            int r1 = r8.next()
            r3 = 1
            if (r1 == r3) goto Lde
            r3 = 2
            if (r1 != r3) goto L1e
            java.lang.String r1 = r8.getName()
            java.lang.String r3 = "name"
            java.lang.String r3 = r8.getAttributeValue(r2, r3)
            java.lang.String r4 = "path"
            java.lang.String r4 = r8.getAttributeValue(r2, r4)
            java.lang.String r5 = "root-path"
            boolean r5 = r5.equals(r1)
            r6 = 0
            if (r5 == 0) goto L44
            java.io.File r1 = androidx.core.content.FileProvider.h
            goto La2
        L44:
            java.lang.String r5 = "files-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L51
            java.io.File r1 = r7.getFilesDir()
            goto La2
        L51:
            java.lang.String r5 = "cache-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L5e
            java.io.File r1 = r7.getCacheDir()
            goto La2
        L5e:
            java.lang.String r5 = "external-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L6b
            java.io.File r1 = android.os.Environment.getExternalStorageDirectory()
            goto La2
        L6b:
            java.lang.String r5 = "external-files-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L7d
            java.io.File[] r1 = r7.getExternalFilesDirs(r2)
            int r5 = r1.length
            if (r5 <= 0) goto La1
            r1 = r1[r6]
            goto La2
        L7d:
            java.lang.String r5 = "external-cache-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L8f
            java.io.File[] r1 = r7.getExternalCacheDirs()
            int r5 = r1.length
            if (r5 <= 0) goto La1
            r1 = r1[r6]
            goto La2
        L8f:
            java.lang.String r5 = "external-media-path"
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto La1
            java.io.File[] r1 = defpackage.ov.a(r7)
            int r5 = r1.length
            if (r5 <= 0) goto La1
            r1 = r1[r6]
            goto La2
        La1:
            r1 = r2
        La2:
            if (r1 == 0) goto L1e
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r4 = r4[r6]
            if (r4 == 0) goto Lb2
            java.io.File r5 = new java.io.File
            r5.<init>(r1, r4)
            r1 = r5
        Lb2:
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto Ld8
            java.io.File r1 = r1.getCanonicalFile()     // Catch: java.io.IOException -> Lc3
            java.util.HashMap r4 = r0.b
            r4.put(r3, r1)
            goto L1e
        Lc3:
            r7 = move-exception
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to resolve canonical path for "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0, r7)
            throw r8
        Ld8:
            java.lang.String r7 = "Name must not be empty"
            defpackage.s7.h(r7)
            return r2
        Lde:
            return r0
        Ldf:
            java.lang.String r7 = "Missing android.support.FILE_PROVIDER_PATHS meta-data"
            defpackage.s7.h(r7)
            return r2
        Le5:
            java.lang.String r7 = "Couldn't find meta-data for provider with authority "
            defpackage.s7.g(r8, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.FileProvider.e(android.content.Context, java.lang.String):pv");
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority.split(";")[0];
        synchronized (this.d) {
            this.e = str;
        }
        HashMap map = i;
        synchronized (map) {
            map.remove(str);
        }
    }

    public final pv b() {
        pv pvVar;
        synchronized (this.d) {
            try {
                if (this.e == null) {
                    throw new NullPointerException("mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                }
                if (this.f == null) {
                    this.f = c(getContext(), this.e);
                }
                pvVar = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pvVar;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return b().a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        File fileA = b().a(uri);
        int iLastIndexOf = fileA.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileA.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        int i2;
        File fileA = b().a(uri);
        if ("r".equals(str)) {
            i2 = 268435456;
        } else if ("w".equals(str) || "wt".equals(str)) {
            i2 = 738197504;
        } else if ("wa".equals(str)) {
            i2 = 704643072;
        } else if ("rw".equals(str)) {
            i2 = 939524096;
        } else {
            if (!"rwt".equals(str)) {
                s7.g(str, "Invalid mode: ");
                return null;
            }
            i2 = 1006632960;
        }
        return ParcelFileDescriptor.open(fileA, i2);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i2;
        File fileA = b().a(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = g;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i3 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i3] = "_display_name";
                i2 = i3 + 1;
                objArr[i3] = queryParameter == null ? fileA.getName() : queryParameter;
            } else if ("_size".equals(str3)) {
                strArr3[i3] = "_size";
                i2 = i3 + 1;
                objArr[i3] = Long.valueOf(fileA.length());
            }
            i3 = i2;
        }
        String[] strArr4 = new String[i3];
        System.arraycopy(strArr3, 0, strArr4, 0, i3);
        Object[] objArr2 = new Object[i3];
        System.arraycopy(objArr, 0, objArr2, 0, i3);
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr2);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}
