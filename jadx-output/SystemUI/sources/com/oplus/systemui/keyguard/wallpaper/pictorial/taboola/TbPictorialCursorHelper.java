package com.oplus.systemui.keyguard.wallpaper.pictorial.taboola;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TbPictorialCursorHelper extends PictorialCursorHelper {
    public static void fitPictorialDetailsIntent(TbPictorialWallpaperInfo tbPictorialWallpaperInfo) {
        Intent intent = new Intent();
        intent.putExtra("imageId", tbPictorialWallpaperInfo.getImageId());
        intent.putExtra("type", 4);
        intent.setAction(((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getActionSeePictorialDetails());
        tbPictorialWallpaperInfo.setClickDetailIntent(intent);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final PictorialGuideEntity getPictorialGuidInfo(Context context, ContentResolver contentResolver, Uri uri) {
        try {
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            try {
                if (cursorQuery == null) {
                    KgdLogUtil.i("TbPictorialCursorHelper", "getPictorialGuidInfo cursor is null");
                    if (cursorQuery == null) {
                        return null;
                    }
                } else if (cursorQuery.moveToFirst()) {
                    PictorialGuideEntity pictorialGuideEntity = new PictorialGuideEntity();
                    int columnIndex = cursorQuery.getColumnIndex("guide_content");
                    if (columnIndex == -1 || TextUtils.isEmpty(cursorQuery.getString(columnIndex))) {
                        pictorialGuideEntity.setContent("");
                    } else {
                        pictorialGuideEntity.setContent(((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getContext().getResources().getString(R.string.taboola_magazine_swipe_left_to_see_more));
                    }
                    pictorialGuideEntity.setTextSize(PictorialCursorHelper.getSize(cursorQuery, context, "guide_size", 16));
                    KgdLogUtil.i("TbPictorialCursorHelper", "getPictorialGuidInfo successful guideEntity=" + pictorialGuideEntity);
                    cursorQuery.close();
                    return pictorialGuideEntity;
                }
                cursorQuery.close();
                return null;
            } finally {
            }
        } catch (Exception e) {
            KgdLogUtil.e("TbPictorialCursorHelper", "getPictorialGuidInfo get an exception = ", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0468  */
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper.Params r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialCursorHelper.getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper$Params):java.util.List");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final boolean getPictorialSupportTaglineStatus(ContentResolver contentResolver, Uri uri) {
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        if (pictorialMediator == null) {
            return false;
        }
        return PictorialUtils.isWidgetTaglineSupport(pictorialMediator.getContext(), pictorialMediator.getPictorialPackageName());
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
}
