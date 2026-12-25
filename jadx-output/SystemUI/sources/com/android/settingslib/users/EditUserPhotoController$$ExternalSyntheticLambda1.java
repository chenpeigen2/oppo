package com.android.settingslib.users;

import android.net.Uri;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EditUserPhotoController$$ExternalSyntheticLambda1 implements Callable {
    public /* synthetic */ EditUserPhotoController f$0;
    public /* synthetic */ Uri f$1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x001c A[EXC_TOP_SPLITTER, PHI: r3 r5
  0x001c: PHI (r3v4 android.graphics.Bitmap) = (r3v9 android.graphics.Bitmap), (r3v7 android.graphics.Bitmap) binds: [B:19:0x0033, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x001c: PHI (r5v6 ??) = (r5v14 ??), (r5v15 ??) binds: [B:19:0x0033, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.InputStream] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() throws java.lang.Throwable {
        /*
            r5 = this;
            com.android.settingslib.users.EditUserPhotoController r0 = r5.f$0
            android.net.Uri r5 = r5.f$1
            r0.getClass()
            java.lang.String r1 = "Cannot close image stream"
            java.lang.String r2 = "EditUserPhotoController"
            r3 = 0
            android.app.Activity r0 = r0.mActivity     // Catch: java.lang.Throwable -> L2a java.io.FileNotFoundException -> L2c
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L2a java.io.FileNotFoundException -> L2c
            java.io.InputStream r5 = r0.openInputStream(r5)     // Catch: java.lang.Throwable -> L2a java.io.FileNotFoundException -> L2c
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeStream(r5)     // Catch: java.lang.Throwable -> L25 java.io.FileNotFoundException -> L28
            if (r5 == 0) goto L36
        L1c:
            r5.close()     // Catch: java.io.IOException -> L20
            goto L36
        L20:
            r5 = move-exception
            android.util.Log.w(r2, r1, r5)
            goto L36
        L25:
            r0 = move-exception
            r3 = r5
            goto L37
        L28:
            r0 = move-exception
            goto L2e
        L2a:
            r0 = move-exception
            goto L37
        L2c:
            r0 = move-exception
            r5 = r3
        L2e:
            java.lang.String r4 = "Cannot find image file"
            android.util.Log.w(r2, r4, r0)     // Catch: java.lang.Throwable -> L25
            if (r5 == 0) goto L36
            goto L1c
        L36:
            return r3
        L37:
            if (r3 == 0) goto L41
            r3.close()     // Catch: java.io.IOException -> L3d
            goto L41
        L3d:
            r5 = move-exception
            android.util.Log.w(r2, r1, r5)
        L41:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.users.EditUserPhotoController$$ExternalSyntheticLambda1.call():java.lang.Object");
    }
}
