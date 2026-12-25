package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LHPictorialCursorHelper extends PictorialCursorHelper {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final int getPictorialActivateNotShow(ContentResolver contentResolver, Uri uri) {
        if (contentResolver == null) {
            KgdLogUtil.w("PictorialCursorHelper(LH)", "getPictorialActivateNotShow contentResolver is null");
            return -2;
        }
        if (uri == null) {
            KgdLogUtil.w("PictorialCursorHelper(LH)", "getPictorialActivateNotShow uri is null");
            return -2;
        }
        try {
            Bundle bundleCall = contentResolver.call(uri, "activateNotShow", (String) null, (Bundle) null);
            if (bundleCall == null) {
                KgdLogUtil.w("PictorialCursorHelper(LH)", "getPictorialActivateNotShow resultBundle is null");
                return -2;
            }
            int i = bundleCall.getInt("result", -2);
            if (i == 1 || i == 0) {
                return i;
            }
            return -2;
        } catch (Exception e) {
            KgdLogUtil.e("PictorialCursorHelper(LH)", "Exception = " + e.getMessage());
            return -2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03f3 A[EDGE_INSN: B:167:0x03f3->B:133:0x03f3 BREAK  A[LOOP:0: B:35:0x00d3->B:131:0x03cc], PHI: r2 r8
  0x03f3: PHI (r2v12 android.database.Cursor) = (r2v11 android.database.Cursor), (r2v14 android.database.Cursor), (r2v14 android.database.Cursor) binds: [B:147:0x042a, B:132:0x03f1, B:167:0x03f3] A[DONT_GENERATE, DONT_INLINE]
  0x03f3: PHI (r8v5 java.util.ArrayList) = (r8v3 java.util.ArrayList), (r8v8 java.util.ArrayList), (r8v12 java.util.ArrayList) binds: [B:147:0x042a, B:132:0x03f1, B:167:0x03f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0412 A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #9 {all -> 0x00bb, blocks: (B:21:0x00a5, B:23:0x00ab, B:32:0x00c9, B:35:0x00d3, B:37:0x012e, B:39:0x0181, B:42:0x01bf, B:47:0x01d1, B:50:0x01f3, B:53:0x01fe, B:56:0x0207, B:57:0x0212, B:60:0x0219, B:62:0x0226, B:65:0x022f, B:67:0x023c, B:70:0x0245, B:72:0x0252, B:75:0x025b, B:77:0x0268, B:80:0x0271, B:82:0x027e, B:85:0x0287, B:86:0x0292, B:87:0x02ce, B:94:0x0309, B:98:0x032c, B:100:0x0332, B:102:0x0357, B:104:0x035c, B:107:0x0365, B:108:0x0371, B:111:0x037b, B:113:0x0381, B:115:0x0386, B:128:0x03c3, B:144:0x040c, B:146:0x0412, B:118:0x0391, B:121:0x039b, B:124:0x03a9, B:91:0x02ee, B:93:0x0305), top: B:162:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0430  */
    /* JADX WARN: Type inference failed for: r23v1, types: [com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo, com.oplus.systemui.keyguard.wallpaper.pictorial.lehua.LHPictorialWallpaperInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper.Params r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.lehua.LHPictorialCursorHelper.getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper$Params):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo getPictorialMessageViewInfo(android.content.ContentResolver r10, android.net.Uri r11, android.content.Context r12, android.content.res.Resources r13) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r9 = "PictorialCursorHelper(LH)"
            java.lang.String r1 = "Exception = "
            java.lang.String r0 = "getPictorialMessageViewInfo failed since cursor is null,uri"
            r6 = 0
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r2 = r10
            r3 = r11
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L81
            if (r10 != 0) goto L37
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            if (r11 == 0) goto L31
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r11.append(r3)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            com.oplusos.keyguard.utils.KgdLogUtil.d(r9, r11)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            goto L31
        L29:
            r0 = move-exception
            r9 = r0
            r8 = r10
            goto La1
        L2e:
            r0 = move-exception
            r11 = r0
            goto L84
        L31:
            if (r10 == 0) goto L36
            r10.close()
        L36:
            return r8
        L37:
            boolean r11 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            if (r11 == 0) goto L7a
            java.lang.String r11 = "entryShow"
            int r11 = r10.getColumnIndexOrThrow(r11)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            int r11 = r10.getInt(r11)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r0 = 1
            if (r11 != r0) goto L4b
            goto L4c
        L4b:
            r0 = 0
        L4c:
            java.lang.String r11 = "entryImageId"
            int r11 = r10.getColumnIndexOrThrow(r11)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            int r11 = r10.getInt(r11)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r2 = 2131235192(0x7f081178, float:1.8086571E38)
            android.graphics.drawable.Drawable r12 = com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper.getPictorialDrawable(r12, r13, r11, r2)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo r13 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r13.<init>()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r13.setEntryShow(r0)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r13.setEntryDrawable(r12)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            r13.setEntryDrawableRes(r11)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
            if (r11 == 0) goto L76
            java.lang.String r11 = "getPictorialMessageViewInfo successfully"
            com.oplusos.keyguard.utils.KgdLogUtil.d(r9, r11)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2e
        L76:
            r10.close()
            return r13
        L7a:
            r10.close()
            goto La0
        L7e:
            r0 = move-exception
            r9 = r0
            goto La1
        L81:
            r0 = move-exception
            r11 = r0
            r10 = r8
        L84:
            boolean r12 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Throwable -> L29
            if (r12 == 0) goto L9d
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r12.<init>(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r11 = r11.getMessage()     // Catch: java.lang.Throwable -> L29
            r12.append(r11)     // Catch: java.lang.Throwable -> L29
            java.lang.String r11 = r12.toString()     // Catch: java.lang.Throwable -> L29
            com.oplusos.keyguard.utils.KgdLogUtil.d(r9, r11)     // Catch: java.lang.Throwable -> L29
        L9d:
            if (r10 == 0) goto La0
            goto L7a
        La0:
            return r8
        La1:
            if (r8 == 0) goto La6
            r8.close()
        La6:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.lehua.LHPictorialCursorHelper.getPictorialMessageViewInfo(android.content.ContentResolver, android.net.Uri, android.content.Context, android.content.res.Resources):com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final boolean getPictorialSupportTaglineStatus(ContentResolver contentResolver, Uri uri) {
        if (contentResolver == null || uri == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uri, null, null, null, null);
            } catch (Exception e) {
                KgdLogUtil.i("PictorialCursorHelper(LH)", "getPictorialSupportTaglineStatus Exception:" + e.getMessage());
                if (0 != 0) {
                }
            }
            if (cursorQuery == null) {
                KgdLogUtil.i("PictorialCursorHelper(LH)", "getPictorialSupportTaglineStatus cursor is null !!!");
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            if (cursorQuery.moveToFirst()) {
                while (cursorQuery.getColumnIndex("lehua_support_tagline_status_value") == -1) {
                    if (!cursorQuery.moveToNext()) {
                    }
                }
                boolean z = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("lehua_support_tagline_status_value")) == 1;
                cursorQuery.close();
                return z;
            }
            KgdLogUtil.i("PictorialCursorHelper(LH)", "getPictorialSupportTaglineStatus cursor is Empty!!!");
            cursorQuery.close();
            return false;
        } finally {
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final void insert(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        if (contentResolver == null || uri == null || contentValues.isEmpty()) {
            return;
        }
        contentResolver.insert(uri, contentValues);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final void reportStatisticData(ContentResolver contentResolver, Uri uri, String str, Bundle bundle) {
        if (contentResolver == null || uri == null || bundle.isEmpty()) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        for (String str2 : bundle.keySet()) {
            contentValues.put(str2, String.valueOf(bundle.get(str2)));
        }
        contentResolver.insert(uri, contentValues);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final void update(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        if (contentResolver == null || uri == null || contentValues.isEmpty()) {
            return;
        }
        contentResolver.update(uri, contentValues, null, null);
    }
}
