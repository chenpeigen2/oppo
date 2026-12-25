package com.oplus.wallpaper.sdk.dao;

import android.app.WallpaperInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class BuiltInLiveWallpaperDao {
    private static final String COLOR_FUL_ENGINE_PKG = "com.heytap.colorfulengine";
    private static final int CUSTOM_LIVE_WALLPAPER = 3;
    private static final int CUTE_PET_WALLPAPER = 5;
    private static final String IS_PAIR_WALLPAPER = "is_pair_wallpaper";
    private static final String IS_VISIBLE = "isVisible";
    private static final int SYSTEM_LIVE_WALLPAPER = 1;
    private static final String TAG = "BuiltInLiveWallpaperDao";
    private static final String THUMBNAIL_SMALL_URI = "thumbnail_small_uri";
    private static final int WEATHER_WALLPAPER = 4;
    private static BuiltInLiveWallpaperDao sBuiltInLiveWallpaperDao;
    private Context mAppContext;
    private List<String> mApkPackageName = Arrays.asList("com.oneplus.wallpaper", OplusWallpaperAnimControllerImpl.LIVEPICKER_PKG_NAME);
    private List<String> mHidePackageAndClassList = Arrays.asList("com.google.android.apps.maps", "com.heytap.colorfulengine", "com.android.wallpaper.livepicker.service.video.OnLineFoldWallpaperService");

    private BuiltInLiveWallpaperDao(Context context) {
        this.mAppContext = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.drawable.Drawable createDrawable(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "createDrawable: file ! exists uriStr: "
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r2 = "BuiltInLiveWallpaperDao"
            r3 = 0
            if (r1 == 0) goto L11
            java.lang.String r5 = "createDrawable: uriStr isEmpty "
            android.util.Log.e(r2, r5)
            return r3
        L11:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L2a
            java.net.URI r4 = new java.net.URI     // Catch: java.lang.Exception -> L2a
            r4.<init>(r6)     // Catch: java.lang.Exception -> L2a
            r1.<init>(r4)     // Catch: java.lang.Exception -> L2a
            boolean r4 = r1.exists()     // Catch: java.lang.Exception -> L2a
            if (r4 == 0) goto L2c
            java.lang.String r6 = r1.getAbsolutePath()     // Catch: java.lang.Exception -> L2a
            android.graphics.Bitmap r6 = android.graphics.BitmapFactory.decodeFile(r6)     // Catch: java.lang.Exception -> L2a
            goto L42
        L2a:
            r6 = move-exception
            goto L3c
        L2c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2a
            r1.<init>(r0)     // Catch: java.lang.Exception -> L2a
            r1.append(r6)     // Catch: java.lang.Exception -> L2a
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> L2a
            android.util.Log.e(r2, r6)     // Catch: java.lang.Exception -> L2a
            goto L41
        L3c:
            java.lang.String r0 = "createDrawable: e = "
            com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m(r0, r2, r6)
        L41:
            r6 = r3
        L42:
            if (r6 == 0) goto L50
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.Context r5 = r5.mAppContext
            android.content.res.Resources r5 = r5.getResources()
            r0.<init>(r5, r6)
            return r0
        L50:
            java.lang.String r5 = "createDrawable: bitmap is null "
            android.util.Log.e(r2, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.dao.BuiltInLiveWallpaperDao.createDrawable(java.lang.String):android.graphics.drawable.Drawable");
    }

    public static BuiltInLiveWallpaperDao getInstance(Context context) {
        BuiltInLiveWallpaperDao builtInLiveWallpaperDao;
        synchronized (BuiltInLiveWallpaperDao.class) {
            try {
                if (sBuiltInLiveWallpaperDao == null) {
                    sBuiltInLiveWallpaperDao = new BuiltInLiveWallpaperDao(context.getApplicationContext());
                }
                builtInLiveWallpaperDao = sBuiltInLiveWallpaperDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return builtInLiveWallpaperDao;
    }

    private List<ResolveInfo> getResolveInfo(List<String> list) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.mAppContext.getPackageManager();
        Intent intent = new Intent("android.service.wallpaper.WallpaperService");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            intent.setPackage(it.next());
            arrayList.addAll(packageManager.queryIntentServices(intent, 128));
        }
        return arrayList;
    }

    private Drawable getThumbnailDrawable(String str) {
        ComponentName componentNameUnflattenFromString;
        LiveWallpaper liveWallpaperByComponentName;
        if (TextUtils.isEmpty(str) || (componentNameUnflattenFromString = ComponentName.unflattenFromString(str)) == null || (liveWallpaperByComponentName = getLiveWallpaperByComponentName(componentNameUnflattenFromString)) == null) {
            return null;
        }
        return liveWallpaperByComponentName.getSmallScreenThumbnail() != null ? liveWallpaperByComponentName.getSmallScreenThumbnail() : liveWallpaperByComponentName.getThumbnail();
    }

    private WallpaperInfo getWallpaperInfo(ResolveInfo resolveInfo) {
        try {
            return new WallpaperInfo(this.mAppContext, resolveInfo);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private boolean isLiveWallpaperBlackList(String str, String str2, List<String> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        return list.contains(str) || list.contains(str2);
    }

    public LiveWallpaper getLiveWallpaperByComponentName(ComponentName componentName) {
        for (LiveWallpaper liveWallpaper : getWallpapers(true)) {
            if (liveWallpaper.getWallpaperComponentName().getPackageName().equals(componentName.getPackageName()) && liveWallpaper.getWallpaperComponentName().getClassName().equals(componentName.getClassName())) {
                return liveWallpaper;
            }
        }
        return null;
    }

    public List<LiveWallpaper> getPairWallpapers() {
        ArrayList arrayList = new ArrayList();
        for (LiveWallpaper liveWallpaper : getWallpapers()) {
            if (liveWallpaper.isPairWallpaper()) {
                arrayList.add(liveWallpaper);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.oplus.wallpaper.sdk.dao.LiveWallpaper> getWallpapers(boolean r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<java.lang.String> r1 = r10.mApkPackageName
            if (r11 == 0) goto L15
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.List<java.lang.String> r2 = r10.mApkPackageName
            r1.<init>(r2)
            java.lang.String r2 = "com.heytap.colorfulengine"
            r1.add(r2)
        L15:
            java.util.List r1 = r10.getResolveInfo(r1)
            android.content.Context r2 = r10.mAppContext
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            java.util.Iterator r1 = r1.iterator()
        L23:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lb4
            java.lang.Object r3 = r1.next()
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
            android.app.WallpaperInfo r4 = r10.getWallpaperInfo(r3)
            if (r4 != 0) goto L36
            goto L23
        L36:
            android.content.pm.ServiceInfo r5 = r3.serviceInfo
            r6 = 1
            if (r5 == 0) goto L48
            android.os.Bundle r5 = r5.metaData
            if (r5 == 0) goto L48
            java.lang.String r7 = "isVisible"
            boolean r5 = r5.getBoolean(r7, r6)
            if (r5 != 0) goto L48
            goto L23
        L48:
            if (r11 != 0) goto L5b
            java.lang.String r5 = r4.getPackageName()
            java.lang.String r7 = r4.getServiceName()
            java.util.List<java.lang.String> r8 = r10.mHidePackageAndClassList
            boolean r5 = r10.isLiveWallpaperBlackList(r5, r7, r8)
            if (r5 == 0) goto L5b
            goto L23
        L5b:
            android.content.pm.ServiceInfo r5 = r4.getServiceInfo()
            android.os.Bundle r5 = r5.metaData
            java.lang.String r7 = "thumbnail_small_uri"
            r8 = -1
            int r5 = r5.getInt(r7, r8)
            r7 = 0
            if (r5 <= 0) goto L81
            android.content.Context r8 = r10.mAppContext     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            android.content.pm.ServiceInfo r9 = r4.getServiceInfo()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            java.lang.String r9 = r9.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            android.content.Context r8 = r8.createPackageContext(r9, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            android.graphics.drawable.Drawable r5 = r8.getDrawable(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            goto L82
        L7d:
            r5 = move-exception
            r5.printStackTrace()
        L81:
            r5 = 0
        L82:
            android.graphics.drawable.Drawable r8 = r4.loadThumbnail(r2)
            boolean r9 = r8 instanceof android.graphics.drawable.BitmapDrawable
            if (r9 == 0) goto L94
            r9 = r8
            android.graphics.drawable.BitmapDrawable r9 = (android.graphics.drawable.BitmapDrawable) r9
            android.graphics.Paint r9 = r9.getPaint()
            r9.setDither(r6)
        L94:
            android.content.pm.ServiceInfo r3 = r3.serviceInfo
            if (r3 == 0) goto La5
            android.os.Bundle r3 = r3.metaData
            if (r3 == 0) goto La5
            java.lang.String r9 = "is_pair_wallpaper"
            boolean r3 = r3.getBoolean(r9, r7)
            if (r3 != r6) goto La5
            goto La6
        La5:
            r6 = r7
        La6:
            com.oplus.wallpaper.sdk.dao.LiveWallpaper r3 = new com.oplus.wallpaper.sdk.dao.LiveWallpaper
            android.content.ComponentName r4 = r4.getComponent()
            r3.<init>(r5, r8, r4, r6)
            r0.add(r3)
            goto L23
        Lb4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.wallpaper.sdk.dao.BuiltInLiveWallpaperDao.getWallpapers(boolean):java.util.List");
    }

    public Drawable getThumbnailDrawable(Wallpaper wallpaper) {
        int type = wallpaper.getType();
        if (type == 1 || type == 3 || type == 4) {
            return getThumbnailDrawable(wallpaper.getLiveComponentName());
        }
        if (type != 5) {
            return null;
        }
        return createDrawable(wallpaper.getStaticFileUri());
    }

    public List<LiveWallpaper> getWallpapers() {
        return getWallpapers(false);
    }
}
