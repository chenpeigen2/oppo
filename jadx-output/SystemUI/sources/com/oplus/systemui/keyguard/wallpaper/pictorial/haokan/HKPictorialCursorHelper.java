package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.keyguard.widget.LockscreenWidget;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HKPictorialCursorHelper extends PictorialCursorHelper {
    public static void setPictorialInfo(Cursor cursor, HKPictorialWallpaperInfo hKPictorialWallpaperInfo, Context context, boolean z, int i) {
        String str;
        Map<String, Object> cursorData = PictorialCursorHelper.getCursorData(cursor);
        String string = cursor.getString(cursor.getColumnIndexOrThrow("imageId"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("groupId"));
        int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("groupType"));
        String string3 = cursor.getString(cursor.getColumnIndexOrThrow("fileUri"));
        String string4 = cursor.getString(cursor.getColumnIndexOrThrow("filePath"));
        hKPictorialWallpaperInfo.setImageId(string);
        hKPictorialWallpaperInfo.setGroupType(i2);
        hKPictorialWallpaperInfo.setGroupId(string2);
        if (!TextUtils.isEmpty(string3)) {
            hKPictorialWallpaperInfo.setFileUri(Uri.parse(string3));
        }
        if (cursor.getColumnIndex("showTagline") != -1) {
            hKPictorialWallpaperInfo.setShowTagline(cursor.getInt(cursor.getColumnIndexOrThrow("showTagline")));
        }
        if (cursor.getColumnIndex("logoImg") != -1) {
            hKPictorialWallpaperInfo.setLogoImg(cursor.getString(cursor.getColumnIndexOrThrow("logoImg")));
        }
        if (cursor.getColumnIndex("liftImg") != -1) {
            hKPictorialWallpaperInfo.setLiftImg(cursor.getString(cursor.getColumnIndexOrThrow("liftImg")));
        }
        if (cursor.getColumnIndex("logoText") != -1) {
            hKPictorialWallpaperInfo.setLogoText(cursor.getString(cursor.getColumnIndexOrThrow("logoText")));
        }
        if (cursor.getColumnIndex("subTitle") != -1) {
            hKPictorialWallpaperInfo.setSubTitle(cursor.getString(cursor.getColumnIndexOrThrow("subTitle")));
        }
        if (cursor.getColumnIndex("taglineBackgroundColor") != -1) {
            hKPictorialWallpaperInfo.setTaglineBackgroundColor(cursor.getString(cursor.getColumnIndexOrThrow("taglineBackgroundColor")));
        }
        if (cursor.getColumnIndex("taglineCtaBackgroundColor") != -1) {
            hKPictorialWallpaperInfo.setTaglineCtaBackgroundColor(cursor.getString(cursor.getColumnIndexOrThrow("taglineCtaBackgroundColor")));
        }
        hKPictorialWallpaperInfo.setFilePath(string4);
        hKPictorialWallpaperInfo.setDataMap(cursorData);
        if (z) {
            String string5 = cursor.getString(cursor.getColumnIndexOrThrow("clickText"));
            int color = PictorialCursorHelper.getColor(cursor, "viewButtonColor", "#ffffffff");
            String string6 = cursor.getString(cursor.getColumnIndexOrThrow(ItemInfo.KEY_TITLE));
            int color2 = PictorialCursorHelper.getColor(cursor, "titleColor", "#e6ffffff");
            int color3 = PictorialCursorHelper.getColor(cursor, "contentColor", "#e6ffffff");
            String string7 = cursor.getString(cursor.getColumnIndexOrThrow("content"));
            String string8 = cursor.getColumnIndex("copyrightDesc") != -1 ? cursor.getString(cursor.getColumnIndexOrThrow("copyrightDesc")) : null;
            String string9 = cursor.getString(cursor.getColumnIndexOrThrow("webUrl"));
            String string10 = cursor.getString(cursor.getColumnIndexOrThrow("deepLink"));
            int i3 = cursor.getColumnIndex("needPullUpPwd") != -1 ? cursor.getInt(cursor.getColumnIndexOrThrow("needPullUpPwd")) : -1;
            String string11 = cursor.getColumnIndex("gaid") != -1 ? cursor.getString(cursor.getColumnIndexOrThrow("gaid")) : null;
            boolean z2 = cursor.getColumnIndex("valid") != -1 && cursor.getInt(cursor.getColumnIndexOrThrow("valid")) == 1;
            if (!TextUtils.isEmpty(string11) && i == 0) {
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getPictorialBuriedHelper().addWallPaper(context, string11, string, z2);
            }
            hKPictorialWallpaperInfo.setClickText(string5);
            hKPictorialWallpaperInfo.setMoreButtonColor(color);
            hKPictorialWallpaperInfo.setTextTitle(string6);
            hKPictorialWallpaperInfo.setTitleColor(color2);
            hKPictorialWallpaperInfo.setContentColor(color3);
            hKPictorialWallpaperInfo.setTextContent(string7);
            hKPictorialWallpaperInfo.setCopyrightDesc(string8);
            hKPictorialWallpaperInfo.setWebUrl(string9);
            hKPictorialWallpaperInfo.setDeepLink(string10);
            hKPictorialWallpaperInfo.setNeedPWD(i3 == -1);
            hKPictorialWallpaperInfo.setIsValidWallpaper(z2);
            hKPictorialWallpaperInfo.setUuid(string11);
            try {
                Bundle extras = cursor.getExtras();
                extras.setClassLoader(LockscreenWidget.class.getClassLoader());
                hKPictorialWallpaperInfo.setLockscreenWidget((LockscreenWidget) extras.getParcelable("lockscreenWidget", LockscreenWidget.class));
                str = " PictorialCursorHelper(HK)";
            } catch (Exception e) {
                str = " PictorialCursorHelper(HK)";
                KgdLogUtil.i(str, "get LockscreenWidget error:" + e.getMessage());
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            String webUrl = hKPictorialWallpaperInfo.getWebUrl();
            boolean zIsEmpty = TextUtils.isEmpty(webUrl);
            String strEncodeToString = FlexibleUtils.DEFAULT_TAG;
            String strEncodeToString2 = !zIsEmpty ? Base64.getEncoder().encodeToString(webUrl.getBytes(StandardCharsets.UTF_8)) : FlexibleUtils.DEFAULT_TAG;
            if (!TextUtils.isEmpty(hKPictorialWallpaperInfo.getDeepLink())) {
                strEncodeToString = Base64.getEncoder().encodeToString(hKPictorialWallpaperInfo.getDeepLink().getBytes(StandardCharsets.UTF_8));
            }
            intent.setData(Uri.parse("http://92?imageid=" + hKPictorialWallpaperInfo.getImageId() + "&deeplink=" + strEncodeToString + "&weburl=" + strEncodeToString2));
            intent.putExtra("webUrl", webUrl);
            intent.putExtra("deepLink", hKPictorialWallpaperInfo.getDeepLink());
            intent.putExtra("imageId", hKPictorialWallpaperInfo.getImageId());
            if (hKPictorialWallpaperInfo.getFileUri() != null) {
                intent.putExtra("fileUri", hKPictorialWallpaperInfo.getFileUri().toSafeString());
            }
            if (!PictorialUtils.checkPictorialDetailsIntent(context, intent)) {
                KgdLogUtil.i(str, "can not get detail intent from webUrl !");
                PictorialUtils.fitPictorialDetailsIntent(context, hKPictorialWallpaperInfo);
            } else {
                KgdLogUtil.i(str, "intent detail : " + intent);
                hKPictorialWallpaperInfo.setClickDetailIntent(intent);
            }
        }
    }

    public static void setPictorialInfoWithDefInfo(Cursor cursor, Context context, HKPictorialWallpaperInfo hKPictorialWallpaperInfo, Context context2, Resources resources) throws Resources.NotFoundException {
        int size = PictorialCursorHelper.getSize(cursor, context, "titleSize", 12);
        Drawable pictorialDrawable = PictorialCursorHelper.getPictorialDrawable(context2, resources, cursor.getInt(cursor.getColumnIndexOrThrow("viewButtonBackground")), R.drawable.kgd_pictorial_click_more_btn);
        Drawable pictorialDrawable2 = PictorialCursorHelper.getPictorialDrawable(context2, resources, cursor.getInt(cursor.getColumnIndexOrThrow("viewButtonPressedId")), R.drawable.kgd_pictorial_click_more_btn);
        int size2 = PictorialCursorHelper.getSize(cursor, context, "viewButtonSize", 10);
        int size3 = PictorialCursorHelper.getSize(cursor, context, "contentSize", 12);
        int size4 = PictorialCursorHelper.getSize(cursor, context, "viewButtonMarginLeft", 0);
        hKPictorialWallpaperInfo.setMoreButtonPressedBg(pictorialDrawable2);
        hKPictorialWallpaperInfo.setMoreButtonSize(size2);
        hKPictorialWallpaperInfo.setMoreButtonMarginLeft(size4);
        hKPictorialWallpaperInfo.setContentSize(size3);
        hKPictorialWallpaperInfo.setTitleSize(size);
        hKPictorialWallpaperInfo.setMoreButtonBg(pictorialDrawable);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final PictorialGuideEntity getPictorialGuidInfo(Context context, ContentResolver contentResolver, Uri uri) {
        KgdLogUtil.i(" PictorialCursorHelper(HK)", "getPictorialGuidInfo start");
        try {
            Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
            try {
                if (cursorQuery == null) {
                    KgdLogUtil.i(" PictorialCursorHelper(HK)", "getPictorialGuidInfo cursor is null");
                    if (cursorQuery == null) {
                        return null;
                    }
                } else if (cursorQuery.moveToFirst()) {
                    PictorialGuideEntity pictorialGuideEntity = new PictorialGuideEntity();
                    int columnIndex = cursorQuery.getColumnIndex("guide_content");
                    if (columnIndex != -1) {
                        pictorialGuideEntity.setContent(cursorQuery.getString(columnIndex));
                    }
                    pictorialGuideEntity.setTextSize(PictorialCursorHelper.getSize(cursorQuery, context, "guide_size", 16));
                    KgdLogUtil.i(" PictorialCursorHelper(HK)", "getPictorialGuidInfo successful guideEntity=" + pictorialGuideEntity);
                    cursorQuery.close();
                    return pictorialGuideEntity;
                }
                cursorQuery.close();
                return null;
            } finally {
            }
        } catch (Exception e) {
            KgdLogUtil.e(" PictorialCursorHelper(HK)", "getPictorialGuidInfo get an exception = ", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014f  */
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper.Params r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialCursorHelper.getPictorialImageDataList(com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper$Params):java.util.List");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper
    public final boolean getPictorialSupportTaglineStatus(ContentResolver contentResolver, Uri uri) {
        Exception exc;
        boolean z = false;
        if (contentResolver == null || uri == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uri, null, null, null, null);
                if (cursorQuery == null) {
                    KgdLogUtil.i(" PictorialCursorHelper(HK)", "getPictorialSupportTaglineStatus cursor is null !!!");
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return false;
                }
                if (cursorQuery.moveToFirst()) {
                    boolean z2 = false;
                    do {
                        try {
                            if (cursorQuery.getColumnIndex("haokan_support_tagline_status_value") != -1) {
                                z2 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("haokan_support_tagline_status_value")) == 1;
                            }
                        } catch (Exception e) {
                            exc = e;
                            z = z2;
                            KgdLogUtil.i(" PictorialCursorHelper(HK)", "getPictorialSupportTaglineStatus Exception:" + exc.getMessage());
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return z;
                        }
                    } while (cursorQuery.moveToNext());
                    z = z2;
                } else {
                    KgdLogUtil.i(" PictorialCursorHelper(HK)", "getPictorialSupportTaglineStatus cursor is Empty!!!");
                }
                cursorQuery.close();
                return z;
            } finally {
            }
        } catch (Exception e2) {
            exc = e2;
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
