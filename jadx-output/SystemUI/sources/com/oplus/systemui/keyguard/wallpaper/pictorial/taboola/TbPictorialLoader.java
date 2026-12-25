package com.oplus.systemui.keyguard.wallpaper.pictorial.taboola;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Pair;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$$ExternalSyntheticLambda1;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader$$ExternalSyntheticLambda1;
import com.oplus.systemui.utils.OplusImageUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TbPictorialLoader extends RmPictorialLoader {
    public static final Object LIST_LOCK = new Object();
    public PictorialLoader.IPictorialLoaderCallback mCallback;
    public List mCoverInfoList;
    public Drawable mCurrentLockScreenDrawable;
    public PictorialWallpaperInfo mCurrentLockScreenWallpaperInfo;
    public Drawable mCurrentPreloadDrawable;
    public PictorialWallpaperInfo mCurrentPreloadWallpaperInfo;
    public boolean mEnable;
    public Pair mLockScreenNextDrawableCache;
    public PictorialWallpaperInfo mNextLockScreenWallpaperInfo;
    public PictorialWallpaperInfo mNextPreloadWallpaperInfo;
    public PictorialMediator mPictorialMediator;
    public Pair mPreloadNextDrawableCache;
    public KeyguardUpdateMonitor mUpdateMonitor;

    public static void releaseWallpaperInfoBitmaps(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (pictorialWallpaperInfo == null) {
            return;
        }
        Drawable wallpaperDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
        OplusImageUtils.recycleBitmap(wallpaperDrawable);
        pictorialWallpaperInfo.setWallpaperDrawable(null);
        PictorialWallpaperInfo preloadWallpaper = pictorialWallpaperInfo.getPreloadWallpaper();
        if (preloadWallpaper != null) {
            Drawable wallpaperDrawable2 = preloadWallpaper.getWallpaperDrawable();
            if (wallpaperDrawable2 != wallpaperDrawable) {
                OplusImageUtils.recycleBitmap(wallpaperDrawable2);
            }
            preloadWallpaper.setWallpaperDrawable(null);
        }
    }

    public final void asyncUpdateWallpaper$1(Context context, PictorialWallpaperInfo pictorialWallpaperInfo, boolean z) throws Throwable {
        if (pictorialWallpaperInfo == null) {
            return;
        }
        PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(pictorialWallpaperInfo).setGauss(false);
        TbPictorialLoader$$ExternalSyntheticLambda0 tbPictorialLoader$$ExternalSyntheticLambda0 = new TbPictorialLoader$$ExternalSyntheticLambda0(1);
        tbPictorialLoader$$ExternalSyntheticLambda0.f$0 = this;
        tbPictorialLoader$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        PictorialWallpaperLoader.getInstance().loadWallpaper(context, gauss, tbPictorialLoader$$ExternalSyntheticLambda0);
    }

    public final boolean checkCurrentLockScreenDrawable$1(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (pictorialWallpaperInfo == null) {
            return false;
        }
        String filePath = pictorialWallpaperInfo.getFilePath();
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        Drawable wallpaperDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
        this.mCurrentLockScreenDrawable = wallpaperDrawable;
        if (wallpaperDrawable == null && TextUtils.equals(filePath, (CharSequence) this.mLockScreenNextDrawableCache.first)) {
            this.mCurrentLockScreenDrawable = (Drawable) this.mLockScreenNextDrawableCache.second;
        }
        KgdLogUtil.i("TbPictorialLoader", "checkCurrentLockScreenDrawable info.getWallpaperDrawable() change:" + this.mCurrentLockScreenDrawable);
        return this.mCurrentLockScreenDrawable != null;
    }

    public final boolean checkCurrentPreloadDrawable$1(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (pictorialWallpaperInfo == null) {
            return false;
        }
        String filePath = pictorialWallpaperInfo.getFilePath();
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        Drawable wallpaperDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
        this.mCurrentPreloadDrawable = wallpaperDrawable;
        if (wallpaperDrawable == null && TextUtils.equals(filePath, (CharSequence) this.mPreloadNextDrawableCache.first)) {
            this.mCurrentPreloadDrawable = (Drawable) this.mPreloadNextDrawableCache.second;
        }
        return this.mCurrentPreloadDrawable != null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void clearWallpapers() {
        synchronized (LIST_LOCK) {
            try {
                List list = this.mCoverInfoList;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void disable() {
        recycleAndClearNextCache();
        if (KeyguardUpdateMonitor.getCurrentUser() != 0) {
            KgdLogUtil.i("TbPictorialLoader", "user Switched to the sub user clear the mCoverInfoList");
            synchronized (LIST_LOCK) {
                try {
                    List list = this.mCoverInfoList;
                    if (list != null) {
                        list.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public PictorialWallpaperInfo getCurrentLockScreenWallpaperInfo() {
        return this.mCurrentLockScreenWallpaperInfo;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public PictorialWallpaperInfo getCurrentPreloadWallpaperInfo() {
        return this.mCurrentPreloadWallpaperInfo;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final Drawable getPreloadWallpaper(Context context) throws Throwable {
        Drawable drawable = this.mCurrentPreloadDrawable;
        if (drawable != null) {
            return drawable;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentPreloadWallpaperInfo;
        if (pictorialWallpaperInfo == null) {
            KgdLogUtil.i("TbPictorialLoader", "getPreloadWallpaper mCurrentPreloadWallpaperInfo is null");
            return null;
        }
        if (checkCurrentPreloadDrawable$1(pictorialWallpaperInfo)) {
            return this.mCurrentPreloadDrawable;
        }
        asyncUpdateWallpaper$1(context, this.mCurrentPreloadWallpaperInfo, false);
        return null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final Drawable getWallpaper(Context context) throws Throwable {
        KgdLogUtil.i("TbPictorialLoader", "start getWallpaper");
        if (this.mCurrentLockScreenDrawable != null) {
            KgdLogUtil.i("TbPictorialLoader", "getWallpaper mCurrentLockScreenDrawable != null mCurrentLockScreenDrawable=" + this.mCurrentLockScreenDrawable);
            return this.mCurrentLockScreenDrawable;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentLockScreenWallpaperInfo;
        if (pictorialWallpaperInfo == null) {
            KgdLogUtil.i("TbPictorialLoader", "getWallpaper mCurrentLockScreenWallpaperInfo is null");
        } else {
            if (checkCurrentLockScreenDrawable$1(pictorialWallpaperInfo)) {
                KgdLogUtil.i("TbPictorialLoader", "getWallpaper sync return drawable");
                return this.mCurrentLockScreenDrawable;
            }
            KgdLogUtil.i("TbPictorialLoader", "getWallpaper asyncUpdateWallpaper");
            asyncUpdateWallpaper$1(context, this.mCurrentLockScreenWallpaperInfo, true);
        }
        KgdLogUtil.i("TbPictorialLoader", "getWallpaper  return null");
        return null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean hasAlreadyFetchFromSlidePage() {
        return false;
    }

    public final boolean isEnable() {
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        if (!this.mPictorialMediator.isMainSwitchOn() || KeyguardUpdateMonitor.getCurrentUser() != 0) {
            return false;
        }
        this.mPictorialMediator.getClass();
        return PictorialMediator.isUserUnlocked$1() && this.mUpdateMonitor.mDeviceProvisioned;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean isEnableLockScreen(Context context) {
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        PictorialMediator pictorialMediator = this.mPictorialMediator;
        if (!pictorialMediator.mPictorialExist || !pictorialMediator.isMainSwitchOn() || !this.mPictorialMediator.isAutoPlaySwitchOn() || KeyguardUpdateMonitor.getCurrentUser() != 0) {
            return false;
        }
        this.mPictorialMediator.getClass();
        return PictorialMediator.isUserUnlocked$1() && this.mUpdateMonitor.mDeviceProvisioned && KeyguardUtils.isDefaultKeyguardInSettings(context) && !KeyguardCustomizeManager.Companion.getInstance().needDisablePictorial();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean isWallpaperLoaded() {
        return this.mCurrentLockScreenDrawable != null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void onWallpaperChange(List list) {
        synchronized (LIST_LOCK) {
            this.mCoverInfoList.clear();
            if (list == null) {
                list = new ArrayList();
            }
            this.mCoverInfoList = list;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0079 A[Catch: all -> 0x0077, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x0077, blocks: (B:34:0x0057, B:36:0x005b, B:38:0x0061, B:40:0x006c, B:41:0x0075, B:45:0x0079), top: B:53:0x0057 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void preloadNextWallpaper$1(android.content.Context r7, boolean r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r6.isEnableLockScreen(r7)
            if (r0 != 0) goto La
            if (r8 == 0) goto La
            goto La3
        La:
            r1 = 0
            r2 = 0
            r3 = 1
            if (r8 == 0) goto L3e
            if (r0 != 0) goto L12
            goto L39
        L12:
            java.lang.Object r4 = com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialLoader.LIST_LOCK
            monitor-enter(r4)
            java.util.List r0 = r6.mCoverInfoList     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L38
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L29
            if (r0 <= r3) goto L2b
            java.util.List r0 = r6.mCoverInfoList     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L29
            r2 = r0
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r2 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r2     // Catch: java.lang.Throwable -> L29
            goto L36
        L29:
            r6 = move-exception
            goto L3c
        L2b:
            if (r0 != r3) goto L36
            java.util.List r0 = r6.mCoverInfoList     // Catch: java.lang.Throwable -> L29
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L29
            r2 = r0
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r2 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r2     // Catch: java.lang.Throwable -> L29
        L36:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L29
            goto L39
        L38:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L29
        L39:
            r6.mNextLockScreenWallpaperInfo = r2
            goto L7c
        L3c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L29
            throw r6
        L3e:
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r4 = r6.mNextLockScreenWallpaperInfo
            if (r4 == 0) goto L54
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r4 = r4.getPreloadWallpaper()
            if (r4 == 0) goto L54
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r2 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r0 = r6.mNextLockScreenWallpaperInfo
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r0 = r0.getPreloadWallpaper()
            r2.<init>(r0)
            goto L7a
        L54:
            java.lang.Object r4 = com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialLoader.LIST_LOCK
            monitor-enter(r4)
            java.util.List r5 = r6.mCoverInfoList     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L79
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L77
            if (r5 <= r3) goto L79
            r0 = r0 ^ r3
            java.util.List r3 = r6.mCoverInfoList     // Catch: java.lang.Throwable -> L77
            java.lang.Object r0 = r3.get(r0)     // Catch: java.lang.Throwable -> L77
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r0 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r0     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L79
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r2 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo     // Catch: java.lang.Throwable -> L77
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r0 = r0.getPreloadWallpaper()     // Catch: java.lang.Throwable -> L77
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L77
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L77
            goto L7a
        L77:
            r6 = move-exception
            goto La4
        L79:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L77
        L7a:
            r6.mNextPreloadWallpaperInfo = r2
        L7c:
            if (r2 == 0) goto La3
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r0 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo
            r0.<init>(r2)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader$WallpaperLoadRequest r2 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader$WallpaperLoadRequest
            r2.<init>()
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader$WallpaperLoadRequest r0 = r2.setPictorialWallpaperInfo(r0)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader$WallpaperLoadRequest r0 = r0.setGauss(r1)
            com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialLoader$$ExternalSyntheticLambda0 r2 = new com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialLoader$$ExternalSyntheticLambda0
            r2.<init>(r1)
            r2.f$0 = r6
            r2.f$1 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader r6 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.getInstance()
            r6.loadWallpaper(r7, r0, r2)
        La3:
            return
        La4:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L77
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialLoader.preloadNextWallpaper$1(android.content.Context, boolean):void");
    }

    public final void recycleAndClearNextCache() {
        Pair pair = this.mLockScreenNextDrawableCache;
        if (pair != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair.second);
        }
        this.mLockScreenNextDrawableCache = new Pair(null, null);
        Pair pair2 = this.mPreloadNextDrawableCache;
        if (pair2 != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair2.second);
        }
        this.mPreloadNextDrawableCache = new Pair(null, null);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseCurrentDrawable() {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("TbPictorialLoader", "releaseCurrentDrawable recycleBitmap" + this.mCurrentLockScreenDrawable);
        }
        OplusImageUtils.recycleBitmap(this.mCurrentLockScreenDrawable);
        this.mCurrentLockScreenDrawable = null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseDrawableAndInfo() {
        ArrayList arrayList;
        Drawable drawable;
        OplusImageUtils.recycleBitmap(this.mCurrentLockScreenDrawable);
        OplusImageUtils.recycleBitmap(this.mCurrentPreloadDrawable);
        this.mCurrentLockScreenDrawable = null;
        this.mCurrentPreloadDrawable = null;
        releaseWallpaperInfoBitmaps(this.mCurrentLockScreenWallpaperInfo);
        this.mCurrentLockScreenWallpaperInfo = null;
        releaseWallpaperInfoBitmaps(this.mCurrentPreloadWallpaperInfo);
        this.mCurrentPreloadWallpaperInfo = null;
        releaseWallpaperInfoBitmaps(this.mNextLockScreenWallpaperInfo);
        this.mNextLockScreenWallpaperInfo = null;
        releaseWallpaperInfoBitmaps(this.mNextPreloadWallpaperInfo);
        this.mNextPreloadWallpaperInfo = null;
        recycleAndClearNextCache();
        synchronized (LIST_LOCK) {
            arrayList = this.mCoverInfoList == null ? null : new ArrayList(this.mCoverInfoList);
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                PictorialWallpaperInfo pictorialWallpaperInfo = (PictorialWallpaperInfo) obj;
                if (pictorialWallpaperInfo != null) {
                    Drawable drawable2 = pictorialWallpaperInfo.mWallpaperDrawable;
                    if (drawable2 != null) {
                        OplusImageUtils.recycleBitmap(drawable2);
                        pictorialWallpaperInfo.mWallpaperDrawable = null;
                    }
                    PictorialWallpaperInfo preloadWallpaper = pictorialWallpaperInfo.getPreloadWallpaper();
                    if (preloadWallpaper != null && (drawable = preloadWallpaper.mWallpaperDrawable) != null) {
                        OplusImageUtils.recycleBitmap(drawable);
                        preloadWallpaper.mWallpaperDrawable = null;
                    }
                }
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseDrawableCache() {
        recycleAndClearNextCache();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setHasAlreadyFetchFromSlidePage(boolean z) {
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setPictorialLoaderCallback(PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback) {
        this.mCallback = iPictorialLoaderCallback;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateCurrentPreloadWallpaper(Context context) throws Throwable {
        updatePreloadWallpaper$1(context, isEnable(), isEnableLockScreen(context));
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateCurrentWallpaper(Context context) throws Throwable {
        PictorialWallpaperInfo pictorialWallpaperInfo;
        if (isEnableLockScreen(context)) {
            synchronized (LIST_LOCK) {
                try {
                    List list = this.mCoverInfoList;
                    if (list == null || list.size() <= 0) {
                        pictorialWallpaperInfo = null;
                    } else {
                        pictorialWallpaperInfo = (PictorialWallpaperInfo) this.mCoverInfoList.get(0);
                        if (this.mPictorialMediator == null) {
                            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pictorialWallpaperInfo != null) {
                KgdLogUtil.i("TbPictorialLoader", "updateLockScreenWallpaper info is not null =".concat(pictorialWallpaperInfo.toString()));
                this.mCurrentLockScreenWallpaperInfo = null;
                if (checkCurrentLockScreenDrawable$1(pictorialWallpaperInfo)) {
                    KgdLogUtil.i("TbPictorialLoader", "updateLockScreenWallpaper drawable is not null , sync update");
                    this.mCurrentLockScreenWallpaperInfo = pictorialWallpaperInfo;
                    PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = this.mCallback;
                    if (iPictorialLoaderCallback != null) {
                        ((PictorialWallpaperHelper$$ExternalSyntheticLambda1) iPictorialLoaderCallback).onTypeChange();
                    }
                } else {
                    KgdLogUtil.i("TbPictorialLoader", "updateLockScreenWallpaper drawable is null, async update");
                    asyncUpdateWallpaper$1(context, pictorialWallpaperInfo, true);
                }
            }
        }
        updatePreloadWallpaper$1(context, isEnable(), isEnableLockScreen(context));
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateNextWallpaper(Context context) throws Throwable {
        preloadNextWallpaper$1(context, true);
        preloadNextWallpaper$1(context, false);
    }

    public final void updatePreloadWallpaper$1(Context context, boolean z, boolean z2) throws Throwable {
        PictorialWallpaperInfo pictorialWallpaperInfo;
        if (z) {
            synchronized (LIST_LOCK) {
                try {
                    List list = this.mCoverInfoList;
                    if (list != null && !list.isEmpty()) {
                        this.mCoverInfoList.size();
                        List list2 = this.mCoverInfoList;
                        if (!z2) {
                            PictorialWallpaperInfo pictorialWallpaperInfo2 = (PictorialWallpaperInfo) list2.get(0);
                            if (pictorialWallpaperInfo2 != null) {
                                KgdLogUtil.i("TbPictorialLoader", "fetchPreloadWallpaperInfo,index = 0");
                                pictorialWallpaperInfo = new PictorialWallpaperInfo(pictorialWallpaperInfo2);
                            }
                        } else if (list2 != null) {
                            pictorialWallpaperInfo = ((PictorialWallpaperInfo) list2.get(0)).getPreloadWallpaper();
                        }
                    }
                    pictorialWallpaperInfo = null;
                } finally {
                }
            }
            if (pictorialWallpaperInfo == null) {
                return;
            }
            this.mCurrentPreloadWallpaperInfo = null;
            if (!checkCurrentPreloadDrawable$1(pictorialWallpaperInfo)) {
                KgdLogUtil.i("TbPictorialLoader", "updatePreloadWallpaper : drawable is null, async update");
                asyncUpdateWallpaper$1(context, pictorialWallpaperInfo, false);
                return;
            }
            KgdLogUtil.i("TbPictorialLoader", "updatePreloadWallpaper : drawable is not null , sync update");
            this.mCurrentPreloadWallpaperInfo = pictorialWallpaperInfo;
            if (this.mPreloadChangeListeners.isEmpty()) {
                return;
            }
            ((ArrayList) this.mPreloadChangeListeners).forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateWelcomePreloadWallpaper(Context context) {
        this.mCurrentPreloadWallpaperInfo = null;
        this.mCurrentPreloadDrawable = null;
        KgdLogUtil.i("TbPictorialLoader", "updateWelcomePreloadWallpaper : drawable is null, async update");
        PictorialWallpaperLoader.getInstance().loadWallpaperWelcome(context, new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(new PictorialWallpaperInfo()).setGauss(false), new TbPictorialLoader$$ExternalSyntheticLambda2());
    }
}
