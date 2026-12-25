package android.support.v4.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class FileProvider extends ContentProvider {
    private static final String ATTR_NAME = "name";
    private static final String ATTR_PATH = "path";
    private static final String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
    private static final String TAG_CACHE_PATH = "cache-path";
    private static final String TAG_EXTERNAL = "external-path";
    private static final String TAG_EXTERNAL_CACHE = "external-cache-path";
    private static final String TAG_EXTERNAL_FILES = "external-files-path";
    private static final String TAG_EXTERNAL_MEDIA = "external-media-path";
    private static final String TAG_FILES_PATH = "files-path";
    private static final String TAG_ROOT_PATH = "root-path";
    private PathStrategy mStrategy;
    private static final String[] COLUMNS = {"_display_name", "_size"};
    private static final File DEVICE_ROOT = new File("/");
    private static HashMap<String, PathStrategy> sCache = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PathStrategy {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SimplePathStrategy implements PathStrategy {
        public String mAuthority;
        public HashMap mRoots;

        public final File getFileForUri(Uri uri) throws IOException {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = (File) this.mRoots.get(strDecode);
            if (file == null) {
                Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m(uri, "Unable to find configured root for "));
                return null;
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                Gson$$ExternalSyntheticBUOutline0.m(file2, "Failed to resolve canonical path for ");
                return null;
            }
        }
    }

    private static File buildPath(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    private static String[] copyOf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    private static PathStrategy getPathStrategy(Context context, String str) {
        PathStrategy pathStrategy;
        synchronized (sCache) {
            try {
                pathStrategy = sCache.get(str);
                if (pathStrategy == null) {
                    try {
                        pathStrategy = parsePathStrategy(context, str);
                        sCache.put(str, pathStrategy);
                    } catch (IOException e) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pathStrategy;
    }

    public static Uri getUriForFile(Context context, String str, File file) throws IOException {
        SimplePathStrategy simplePathStrategy = (SimplePathStrategy) getPathStrategy(context, str);
        simplePathStrategy.getClass();
        try {
            String canonicalPath = file.getCanonicalPath();
            Map.Entry entry = null;
            for (Map.Entry entry2 : simplePathStrategy.mRoots.entrySet()) {
                String path = ((File) entry2.getValue()).getPath();
                if (canonicalPath.startsWith(path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                    entry = entry2;
                }
            }
            if (entry == null) {
                Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Failed to find configured root that contains ", canonicalPath));
                return null;
            }
            String path2 = ((File) entry.getValue()).getPath();
            return new Uri.Builder().scheme("content").authority(simplePathStrategy.mAuthority).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
        } catch (IOException unused) {
            Gson$$ExternalSyntheticBUOutline0.m(file, "Failed to resolve canonical path for ");
            return null;
        }
    }

    private static int modeToMode(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if (HangViewsConstants.JSON_ITEM_WHITE.equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Invalid mode: ", str));
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.support.v4.content.FileProvider.PathStrategy parsePathStrategy(android.content.Context r7, java.lang.String r8) {
        /*
            android.support.v4.content.FileProvider$SimplePathStrategy r0 = new android.support.v4.content.FileProvider$SimplePathStrategy
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.mRoots = r1
            r0.mAuthority = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            android.content.pm.PackageManager r1 = r7.getPackageManager()
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ProviderInfo r8 = r1.resolveContentProvider(r8, r2)
            android.content.pm.PackageManager r1 = r7.getPackageManager()
            java.lang.String r2 = "android.support.FILE_PROVIDER_PATHS"
            android.content.res.XmlResourceParser r8 = r8.loadXmlMetaData(r1, r2)
            r1 = 0
            if (r8 == 0) goto Ld5
        L28:
            int r2 = r8.next()
            r3 = 1
            if (r2 == r3) goto Ld4
            r3 = 2
            if (r2 != r3) goto L28
            java.lang.String r2 = r8.getName()
            java.lang.String r3 = "name"
            java.lang.String r3 = r8.getAttributeValue(r1, r3)
            java.lang.String r4 = "path"
            java.lang.String r4 = r8.getAttributeValue(r1, r4)
            java.lang.String r5 = "root-path"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L4d
            java.io.File r2 = android.support.v4.content.FileProvider.DEVICE_ROOT
            goto Lac
        L4d:
            java.lang.String r5 = "files-path"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L5a
            java.io.File r2 = r7.getFilesDir()
            goto Lac
        L5a:
            java.lang.String r5 = "cache-path"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L67
            java.io.File r2 = r7.getCacheDir()
            goto Lac
        L67:
            java.lang.String r5 = "external-path"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L74
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()
            goto Lac
        L74:
            java.lang.String r5 = "external-files-path"
            boolean r5 = r5.equals(r2)
            r6 = 0
            if (r5 == 0) goto L87
            java.io.File[] r2 = r7.getExternalFilesDirs(r1)
            int r5 = r2.length
            if (r5 <= 0) goto Lab
            r2 = r2[r6]
            goto Lac
        L87:
            java.lang.String r5 = "external-cache-path"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L99
            java.io.File[] r2 = r7.getExternalCacheDirs()
            int r5 = r2.length
            if (r5 <= 0) goto Lab
            r2 = r2[r6]
            goto Lac
        L99:
            java.lang.String r5 = "external-media-path"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto Lab
            java.io.File[] r2 = r7.getExternalMediaDirs()
            int r5 = r2.length
            if (r5 <= 0) goto Lab
            r2 = r2[r6]
            goto Lac
        Lab:
            r2 = r1
        Lac:
            if (r2 == 0) goto L28
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.io.File r2 = buildPath(r2, r4)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto Lce
            java.io.File r2 = r2.getCanonicalFile()     // Catch: java.io.IOException -> Lc7
            java.util.HashMap r4 = r0.mRoots
            r4.put(r3, r2)
            goto L28
        Lc7:
            r7 = move-exception
            java.lang.String r8 = "Failed to resolve canonical path for "
            androidx.core.content.FileProvider$$ExternalSyntheticBUOutline0.m(r8, r2, r7)
            return r1
        Lce:
            java.lang.String r7 = "Name must not be empty"
            okio.Path$$ExternalSyntheticBUOutline0.m(r7)
            return r1
        Ld4:
            return r0
        Ld5:
            java.lang.String r7 = "Missing android.support.FILE_PROVIDER_PATHS meta-data"
            okio.Path$$ExternalSyntheticBUOutline0.m(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.content.FileProvider.parsePathStrategy(android.content.Context, java.lang.String):android.support.v4.content.FileProvider$PathStrategy");
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        this.mStrategy = getPathStrategy(context, providerInfo.authority);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return ((SimplePathStrategy) this.mStrategy).getFileForUri(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) throws IOException {
        File fileForUri = ((SimplePathStrategy) this.mStrategy).getFileForUri(uri);
        int iLastIndexOf = fileForUri.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileForUri.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        return ParcelFileDescriptor.open(((SimplePathStrategy) this.mStrategy).getFileForUri(uri), modeToMode(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws IOException {
        int i;
        File fileForUri = ((SimplePathStrategy) this.mStrategy).getFileForUri(uri);
        if (strArr == null) {
            strArr = COLUMNS;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = fileForUri.getName();
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileForUri.length());
            }
            i2 = i;
        }
        String[] strArrCopyOf = copyOf(strArr3, i2);
        Object[] objArrCopyOf = copyOf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrCopyOf, 1);
        matrixCursor.addRow(objArrCopyOf);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    private static Object[] copyOf(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }
}
