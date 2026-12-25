package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GLPictorialCursorHelper extends PictorialCursorHelper {
    public static void fitPictorialDetailsIntent(VerticalPictorialWallpaperInfo verticalPictorialWallpaperInfo) {
        Intent intent = new Intent();
        intent.putExtra("imageId", verticalPictorialWallpaperInfo.getImageId());
        intent.putExtra("type", 4);
        intent.setAction(((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getActionSeePictorialDetails());
        verticalPictorialWallpaperInfo.setClickDetailIntent(intent);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final PictorialGuideEntity getPictorialGuidInfo(Context context, ContentResolver contentResolver, Uri uri) {
        try {
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            try {
                if (cursorQuery == null) {
                    KgdLogUtil.i("GLPictorialCursorHelper", "getPictorialGuidInfo cursor is null");
                    if (cursorQuery == null) {
                        return null;
                    }
                } else if (cursorQuery.moveToFirst()) {
                    PictorialGuideEntity pictorialGuideEntity = new PictorialGuideEntity();
                    int columnIndex = cursorQuery.getColumnIndex("guide_content");
                    if (columnIndex != -1) {
                        pictorialGuideEntity.setContent(cursorQuery.getString(columnIndex));
                    }
                    pictorialGuideEntity.setTextSize(PictorialCursorHelper.getSize(cursorQuery, context, "guide_size", 12));
                    KgdLogUtil.i("GLPictorialCursorHelper", "getPictorialGuidInfo successful guideEntity=" + pictorialGuideEntity);
                    cursorQuery.close();
                    return pictorialGuideEntity;
                }
                cursorQuery.close();
                return null;
            } finally {
            }
        } catch (Exception e) {
            KgdLogUtil.e("GLPictorialCursorHelper", "getPictorialGuidInfo get an exception = ", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d1 A[PHI: r2 r9
  0x03d1: PHI (r2v13 android.database.Cursor) = (r2v12 android.database.Cursor), (r2v15 android.database.Cursor) binds: [B:137:0x0401, B:158:0x03d1] A[DONT_GENERATE, DONT_INLINE]
  0x03d1: PHI (r9v5 java.lang.String) = (r9v3 java.lang.String), (r9v10 java.lang.String) binds: [B:137:0x0401, B:158:0x03d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v22, types: [android.os.ParcelFileDescriptor] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper.Params r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.glance.GLPictorialCursorHelper.getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper$Params):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[SYNTHETIC] */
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
            java.lang.String r9 = "Exception = "
            java.lang.String r1 = "GLPictorialCursorHelper"
            java.lang.String r0 = "getPictorialMessageViewInfo successfully"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)
            r6 = 0
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r2 = r10
            r3 = r11
            android.database.Cursor r10 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L80
            r11 = 2131235192(0x7f081178, float:1.8086571E38)
            r2 = 1
            if (r10 != 0) goto L42
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo r13 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r13.<init>()     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r13.setEntryShow(r2)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            android.content.res.Resources r12 = r12.getResources()     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            android.graphics.drawable.Drawable r12 = r12.getDrawable(r11, r8)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r13.setEntryDrawable(r12)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r13.setEntryDrawableRes(r11)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            java.lang.String r11 = "getPictorialMessageViewInfo failed use default"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r11)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            if (r10 == 0) goto L3a
            r10.close()
        L3a:
            return r13
        L3b:
            r0 = move-exception
            r9 = r0
            r8 = r10
            goto L9a
        L3f:
            r0 = move-exception
            r11 = r0
            goto L83
        L42:
            boolean r3 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            if (r3 == 0) goto L79
            java.lang.String r3 = "entryShow"
            int r3 = r10.getColumnIndexOrThrow(r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            int r3 = r10.getInt(r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            if (r3 != r2) goto L55
            goto L56
        L55:
            r2 = 0
        L56:
            java.lang.String r3 = "entryImageId"
            int r3 = r10.getColumnIndexOrThrow(r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            int r3 = r10.getInt(r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            android.graphics.drawable.Drawable r11 = com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper.getPictorialDrawable(r12, r13, r3, r11)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo r12 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r12.<init>()     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r12.setEntryShow(r2)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r12.setEntryDrawable(r11)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r12.setEntryDrawableRes(r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3f
            r10.close()
            return r12
        L79:
            r10.close()
            goto L99
        L7d:
            r0 = move-exception
            r9 = r0
            goto L9a
        L80:
            r0 = move-exception
            r11 = r0
            r10 = r8
        L83:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r12.<init>(r9)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r9 = r11.getMessage()     // Catch: java.lang.Throwable -> L3b
            r12.append(r9)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L3b
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r9)     // Catch: java.lang.Throwable -> L3b
            if (r10 == 0) goto L99
            goto L79
        L99:
            return r8
        L9a:
            if (r8 == 0) goto L9f
            r8.close()
        L9f:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.glance.GLPictorialCursorHelper.getPictorialMessageViewInfo(android.content.ContentResolver, android.net.Uri, android.content.Context, android.content.res.Resources):com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageViewInfo");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final boolean getPictorialSupportTaglineStatus(ContentResolver contentResolver, Uri uri) {
        try {
            return ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getContext().getPackageManager().getPackageInfo("com.glance.internet", 0).getLongVersionCode() >= 40000;
        } catch (PackageManager.NameNotFoundException e) {
            KgdLogUtil.i("GLPictorialCursorHelper", " check isSupportTaglineMessage,NameNotFoundException,error=" + e.getMessage());
            return false;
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
