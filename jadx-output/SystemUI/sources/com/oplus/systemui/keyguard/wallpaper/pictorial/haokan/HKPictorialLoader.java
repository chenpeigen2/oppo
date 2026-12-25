package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Pair;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.display.SmoothTransitionController;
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
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HKPictorialLoader extends RmPictorialLoader {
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
    public Drawable mPreloadWelcomeDrawable;
    public KeyguardUpdateMonitor mUpdateMonitor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetWallpaperRunnable implements Runnable {
        public PictorialLoader.IPictorialLoaderCallback mCallback;
        public boolean mIsLockScreen;
        public HKPictorialLoader mPictorialLoader;
        public List mPreloadChangeListeners;
        public PictorialWallpaperLoader.WallpaperLoadRequest mRequest;
        public Drawable mResult;

        @Override // java.lang.Runnable
        public final void run() {
            PictorialWallpaperInfo pictorialWallpaperInfo = this.mRequest.getPictorialWallpaperInfo();
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialLoader(HK)", "asyncUpdateWallpaper load success , requestInfo = " + pictorialWallpaperInfo.getFilePath() + ", needUpdateWallpaper = true, isLockScreen = " + this.mIsLockScreen);
            }
            boolean z = this.mIsLockScreen;
            HKPictorialLoader hKPictorialLoader = this.mPictorialLoader;
            if (z) {
                hKPictorialLoader.mCurrentLockScreenWallpaperInfo = pictorialWallpaperInfo;
                hKPictorialLoader.mCurrentLockScreenDrawable = this.mResult;
                PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = this.mCallback;
                if (iPictorialLoaderCallback != null) {
                    ((PictorialWallpaperHelper$$ExternalSyntheticLambda1) iPictorialLoaderCallback).onTypeChange();
                }
            } else {
                hKPictorialLoader.mCurrentPreloadWallpaperInfo = pictorialWallpaperInfo;
                hKPictorialLoader.mCurrentPreloadDrawable = this.mResult;
                List list = this.mPreloadChangeListeners;
                if (list != null && !list.isEmpty()) {
                    ((ArrayList) this.mPreloadChangeListeners).forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
                    this.mPictorialLoader.finishAsyncUpdateCurrentPreloadWallpaper();
                }
            }
            this.mRequest = null;
            this.mPictorialLoader = null;
            this.mPreloadChangeListeners = null;
            this.mResult = null;
        }

        public void setIsLockScreen(boolean z) {
            this.mIsLockScreen = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetWelcomeWallpaperRunnable implements Runnable {
        public HKPictorialLoader mPictorialLoader;
        public List mPreloadChangeListeners;
        public Drawable mResult;

        @Override // java.lang.Runnable
        public final void run() {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialLoader(HK)", "SetWelcomeWallpaperRunnable run");
            }
            HKPictorialLoader hKPictorialLoader = this.mPictorialLoader;
            Drawable drawable = this.mResult;
            hKPictorialLoader.mPreloadWelcomeDrawable = drawable;
            hKPictorialLoader.mCurrentPreloadDrawable = drawable;
            List list = this.mPreloadChangeListeners;
            if (list != null && !list.isEmpty()) {
                this.mPreloadChangeListeners.forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
            }
            this.mPictorialLoader = null;
            this.mResult = null;
        }
    }

    private PictorialMediator getSavePictorialMediator() {
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        return this.mPictorialMediator;
    }

    public final void asyncUpdateWallpaper(Context context, PictorialWallpaperInfo pictorialWallpaperInfo, boolean z) throws Throwable {
        if (pictorialWallpaperInfo == null) {
            return;
        }
        PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(pictorialWallpaperInfo).setGauss(false);
        HKPictorialLoader$$ExternalSyntheticLambda0 hKPictorialLoader$$ExternalSyntheticLambda0 = new HKPictorialLoader$$ExternalSyntheticLambda0(0);
        hKPictorialLoader$$ExternalSyntheticLambda0.f$0 = this;
        hKPictorialLoader$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        PictorialWallpaperLoader.getInstance().loadWallpaper(context, gauss, hKPictorialLoader$$ExternalSyntheticLambda0);
    }

    public final boolean checkCurrentLockScreenDrawable(PictorialWallpaperInfo pictorialWallpaperInfo) throws IOException {
        if (pictorialWallpaperInfo == null) {
            return false;
        }
        String filePath = pictorialWallpaperInfo.getFilePath();
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        this.mCurrentLockScreenDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
        Drawable drawableCheckUserSetWallpaper = checkUserSetWallpaper(pictorialWallpaperInfo);
        this.mCurrentLockScreenDrawable = drawableCheckUserSetWallpaper;
        if (drawableCheckUserSetWallpaper == null && TextUtils.equals(filePath, (CharSequence) this.mLockScreenNextDrawableCache.first)) {
            this.mCurrentLockScreenDrawable = (Drawable) this.mLockScreenNextDrawableCache.second;
        }
        return this.mCurrentLockScreenDrawable != null;
    }

    public final boolean checkCurrentPreloadDrawable(PictorialWallpaperInfo pictorialWallpaperInfo) throws IOException {
        if (pictorialWallpaperInfo == null) {
            return false;
        }
        String filePath = pictorialWallpaperInfo.getFilePath();
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        this.mCurrentPreloadDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
        Drawable drawableCheckUserSetWallpaper = checkUserSetWallpaper(pictorialWallpaperInfo);
        this.mCurrentPreloadDrawable = drawableCheckUserSetWallpaper;
        if (drawableCheckUserSetWallpaper == null && TextUtils.equals(filePath, (CharSequence) this.mPreloadNextDrawableCache.first)) {
            this.mCurrentPreloadDrawable = (Drawable) this.mPreloadNextDrawableCache.second;
        }
        return this.mCurrentPreloadDrawable != null;
    }

    public final Drawable checkUserSetWallpaper(PictorialWallpaperInfo pictorialWallpaperInfo) throws IOException {
        WallpaperManager wallpaperManager;
        ParcelFileDescriptor wallpaperFile;
        FileDescriptor fileDescriptor;
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        if (this.mPictorialMediator.getContext() != null && pictorialWallpaperInfo.getGroupType() == 2 && (wallpaperManager = WallpaperManager.getInstance(this.mPictorialMediator.getContext())) != null && (wallpaperFile = wallpaperManager.getWallpaperFile(2)) != null && (fileDescriptor = wallpaperFile.getFileDescriptor()) != null) {
            Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor);
            try {
                wallpaperFile.close();
                return bitmapDecodeFileDescriptor == null ? pictorialWallpaperInfo.getWallpaperDrawable() : new BitmapDrawable(bitmapDecodeFileDescriptor);
            } catch (IOException unused) {
                return pictorialWallpaperInfo.getWallpaperDrawable();
            }
        }
        return pictorialWallpaperInfo.getWallpaperDrawable();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void clearWallpapers() {
        List list = this.mCoverInfoList;
        if (list != null) {
            list.clear();
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void disable() {
        Pair pair = this.mLockScreenNextDrawableCache;
        if (pair != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair.second);
        }
        Pair pair2 = this.mPreloadNextDrawableCache;
        if (pair2 != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair2.second);
        }
        this.mLockScreenNextDrawableCache = new Pair(null, null);
        this.mPreloadNextDrawableCache = new Pair(null, null);
        if (KeyguardUpdateMonitor.getCurrentUser() != 0) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialLoader(HK)", "user Switched to the sub user clear the mCoverInfoList");
            }
            List list = this.mCoverInfoList;
            if (list != null) {
                list.clear();
            }
        }
    }

    public final void finishAsyncUpdateCurrentPreloadWallpaper() {
        if (!SmoothTransitionController.isPanoramicAodEnable(getSavePictorialMediator().getContext()) || ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).isKeyguardVisible$1() || this.mCurrentPreloadDrawable == null) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialLoader(HK)", "finishAsyncUpdateCurrentPreloadWallpaper recycleBitmap");
        }
        OplusImageUtils.recycleBitmap(this.mCurrentPreloadDrawable);
        this.mCurrentPreloadDrawable = null;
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
            if (!LogUtil.getNormalDebug()) {
                return null;
            }
            KgdLogUtil.d("PictorialLoader(HK)", "getPreloadWallpaper mCurrentPreloadWallpaperInfo is null");
            return null;
        }
        if (checkCurrentPreloadDrawable(pictorialWallpaperInfo)) {
            return this.mCurrentPreloadDrawable;
        }
        asyncUpdateWallpaper(context, this.mCurrentPreloadWallpaperInfo, false);
        return null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final Drawable getWallpaper(Context context) throws Throwable {
        Drawable drawable = this.mCurrentLockScreenDrawable;
        if (drawable != null) {
            return drawable;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentLockScreenWallpaperInfo;
        if (pictorialWallpaperInfo == null) {
            if (!LogUtil.getNormalDebug()) {
                return null;
            }
            KgdLogUtil.d("PictorialLoader(HK)", "getWallpaper mCurrentLockScreenWallpaperInfo is null");
            return null;
        }
        if (!checkCurrentLockScreenDrawable(pictorialWallpaperInfo)) {
            asyncUpdateWallpaper(context, this.mCurrentLockScreenWallpaperInfo, true);
            return null;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialLoader(HK)", "getWallpaper sync return drawable");
        }
        return this.mCurrentLockScreenDrawable;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean hasAlreadyFetchFromSlidePage() {
        return false;
    }

    public final boolean isEnable() {
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        return this.mPictorialMediator.isMainSwitchOn() && KeyguardUpdateMonitor.getCurrentUser() == 0 && this.mUpdateMonitor.mDeviceProvisioned;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean isEnableLockScreen(Context context) {
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        PictorialMediator pictorialMediator = this.mPictorialMediator;
        return pictorialMediator.mPictorialExist && pictorialMediator.isMainSwitchOn() && this.mPictorialMediator.isAutoPlaySwitchOn() && KeyguardUpdateMonitor.getCurrentUser() == 0 && this.mUpdateMonitor.mDeviceProvisioned && KeyguardUtils.isDefaultKeyguardInSettings(context) && !KeyguardCustomizeManager.Companion.getInstance().needDisablePictorial();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean isWallpaperLoaded() {
        return this.mCurrentLockScreenDrawable != null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void onWallpaperChange(List list) {
        this.mCoverInfoList.clear();
        this.mCoverInfoList = list;
    }

    public final void preloadNextWallpaper(Context context, boolean z) throws Throwable {
        List list;
        boolean zIsEnableLockScreen = isEnableLockScreen(context);
        if (zIsEnableLockScreen || !z) {
            PictorialWallpaperInfo pictorialWallpaperInfo = null;
            int i = 1;
            if (z) {
                if (zIsEnableLockScreen && (list = this.mCoverInfoList) != null) {
                    int size = list.size();
                    if (size > 1) {
                        pictorialWallpaperInfo = (PictorialWallpaperInfo) this.mCoverInfoList.get(1);
                    } else if (size == 1) {
                        pictorialWallpaperInfo = (PictorialWallpaperInfo) this.mCoverInfoList.get(0);
                    }
                }
                this.mNextLockScreenWallpaperInfo = pictorialWallpaperInfo;
            } else {
                PictorialWallpaperInfo pictorialWallpaperInfo2 = this.mNextLockScreenWallpaperInfo;
                if (pictorialWallpaperInfo2 == null || pictorialWallpaperInfo2.getPreloadWallpaper() == null) {
                    List list2 = this.mCoverInfoList;
                    if (list2 != null && list2.size() > 1) {
                        PictorialWallpaperInfo pictorialWallpaperInfo3 = (PictorialWallpaperInfo) this.mCoverInfoList.get(!zIsEnableLockScreen ? 1 : 0);
                        if (pictorialWallpaperInfo3 != null) {
                            pictorialWallpaperInfo = new PictorialWallpaperInfo(pictorialWallpaperInfo3);
                        }
                    }
                } else {
                    pictorialWallpaperInfo = new PictorialWallpaperInfo(this.mNextLockScreenWallpaperInfo.getPreloadWallpaper());
                }
                this.mNextPreloadWallpaperInfo = pictorialWallpaperInfo;
            }
            if (pictorialWallpaperInfo != null) {
                PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(new PictorialWallpaperInfo(pictorialWallpaperInfo)).setGauss(false);
                HKPictorialLoader$$ExternalSyntheticLambda0 hKPictorialLoader$$ExternalSyntheticLambda0 = new HKPictorialLoader$$ExternalSyntheticLambda0(i);
                hKPictorialLoader$$ExternalSyntheticLambda0.f$0 = this;
                hKPictorialLoader$$ExternalSyntheticLambda0.f$1 = z;
                VarHandle.storeStoreFence();
                PictorialWallpaperLoader.getInstance().loadWallpaper(context, gauss, hKPictorialLoader$$ExternalSyntheticLambda0);
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseCurrentDrawable() {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialLoader(HK)", "releaseCurrentDrawable recycleBitmap" + this.mCurrentLockScreenDrawable);
        }
        OplusImageUtils.recycleBitmap(this.mCurrentLockScreenDrawable);
        this.mCurrentLockScreenDrawable = null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseDrawableAndInfo() {
        OplusImageUtils.recycleBitmap(this.mCurrentLockScreenDrawable);
        OplusImageUtils.recycleBitmap(this.mCurrentPreloadDrawable);
        this.mCurrentLockScreenDrawable = null;
        this.mCurrentPreloadDrawable = null;
        this.mPreloadWelcomeDrawable = null;
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentLockScreenWallpaperInfo;
        if (pictorialWallpaperInfo != null) {
            OplusImageUtils.recycleBitmap(pictorialWallpaperInfo.getWallpaperDrawable());
            this.mCurrentLockScreenWallpaperInfo.setWallpaperDrawable(null);
            this.mCurrentLockScreenWallpaperInfo = null;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo2 = this.mCurrentPreloadWallpaperInfo;
        if (pictorialWallpaperInfo2 != null) {
            OplusImageUtils.recycleBitmap(pictorialWallpaperInfo2.getWallpaperDrawable());
            this.mCurrentPreloadWallpaperInfo.setWallpaperDrawable(null);
            this.mCurrentPreloadWallpaperInfo = null;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo3 = this.mNextLockScreenWallpaperInfo;
        if (pictorialWallpaperInfo3 != null) {
            OplusImageUtils.recycleBitmap(pictorialWallpaperInfo3.getWallpaperDrawable());
            this.mNextLockScreenWallpaperInfo.setWallpaperDrawable(null);
            this.mNextLockScreenWallpaperInfo = null;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo4 = this.mNextPreloadWallpaperInfo;
        if (pictorialWallpaperInfo4 != null) {
            OplusImageUtils.recycleBitmap(pictorialWallpaperInfo4.getWallpaperDrawable());
            this.mNextPreloadWallpaperInfo.setWallpaperDrawable(null);
            this.mNextPreloadWallpaperInfo = null;
        }
        Pair pair = this.mPreloadNextDrawableCache;
        if (pair != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair.second);
        }
        this.mPreloadNextDrawableCache = new Pair(null, null);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseDrawableCache() {
        Pair pair = this.mLockScreenNextDrawableCache;
        if (pair != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair.second);
        }
        Pair pair2 = this.mPreloadNextDrawableCache;
        if (pair2 != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair2.second);
        }
        this.mLockScreenNextDrawableCache = new Pair(null, null);
        this.mPreloadNextDrawableCache = new Pair(null, null);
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
        boolean zIsEnable = isEnable();
        isEnableLockScreen(context);
        updatePreloadWallpaper(context, zIsEnable);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateCurrentWallpaper(Context context) throws Throwable {
        if (isEnableLockScreen(context)) {
            List list = this.mCoverInfoList;
            PictorialWallpaperInfo pictorialWallpaperInfo = (list == null || list.size() <= 0) ? null : (PictorialWallpaperInfo) this.mCoverInfoList.get(0);
            if (pictorialWallpaperInfo != null) {
                this.mCurrentLockScreenWallpaperInfo = null;
                if (checkCurrentLockScreenDrawable(pictorialWallpaperInfo)) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("PictorialLoader(HK)", "updateLockScreenWallpaper drawable is not null , sync update");
                    }
                    this.mCurrentLockScreenWallpaperInfo = pictorialWallpaperInfo;
                    PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = this.mCallback;
                    if (iPictorialLoaderCallback != null) {
                        ((PictorialWallpaperHelper$$ExternalSyntheticLambda1) iPictorialLoaderCallback).onTypeChange();
                    }
                } else {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("PictorialLoader(HK)", "updateLockScreenWallpaper drawable is null, async update");
                    }
                    asyncUpdateWallpaper(context, pictorialWallpaperInfo, true);
                }
            }
        }
        boolean zIsEnable = isEnable();
        isEnableLockScreen(context);
        updatePreloadWallpaper(context, zIsEnable);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateNextWallpaper(Context context) throws Throwable {
        preloadNextWallpaper(context, true);
        preloadNextWallpaper(context, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePreloadWallpaper(android.content.Context r4, boolean r5) throws java.lang.Throwable {
        /*
            r3 = this;
            if (r5 != 0) goto L3
            goto L47
        L3:
            java.util.List r5 = r3.mCoverInfoList
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L24
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L10
            goto L24
        L10:
            java.util.List r5 = r3.mCoverInfoList
            r5.size()
            java.util.List r5 = r3.mCoverInfoList
            if (r5 == 0) goto L24
            java.lang.Object r5 = r5.get(r0)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r5 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r5
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r5 = r5.getPreloadWallpaper()
            goto L25
        L24:
            r5 = r1
        L25:
            if (r5 != 0) goto L28
            goto L47
        L28:
            r3.mCurrentPreloadWallpaperInfo = r1
            boolean r1 = r3.checkCurrentPreloadDrawable(r5)
            if (r1 == 0) goto L48
            r3.mCurrentPreloadWallpaperInfo = r5
            java.util.List r4 = r3.mPreloadChangeListeners
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L47
            java.util.List r3 = r3.mPreloadChangeListeners
            com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader$$ExternalSyntheticLambda1 r4 = new com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader$$ExternalSyntheticLambda1
            r5 = 1
            r4.<init>(r5)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.forEach(r4)
        L47:
            return
        L48:
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r1 == 0) goto L56
            java.lang.String r1 = "PictorialLoader(HK)"
            java.lang.String r2 = "updatePreloadWallpaper : drawable is null, async update"
            com.oplusos.keyguard.utils.KgdLogUtil.d(r1, r2)
        L56:
            r3.asyncUpdateWallpaper(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialLoader.updatePreloadWallpaper(android.content.Context, boolean):void");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateWelcomePreloadWallpaper(Context context) {
        this.mCurrentPreloadWallpaperInfo = null;
        Drawable drawable = this.mPreloadWelcomeDrawable;
        this.mCurrentPreloadDrawable = drawable;
        if (drawable == null) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialLoader(HK)", "updateWelcomePreloadWallpaper : drawable is null, async update");
            }
            PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(new PictorialWallpaperInfo()).setGauss(false);
            HKPictorialLoader$$ExternalSyntheticLambda3 hKPictorialLoader$$ExternalSyntheticLambda3 = new HKPictorialLoader$$ExternalSyntheticLambda3();
            hKPictorialLoader$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            PictorialWallpaperLoader.getInstance().loadWallpaperWelcome(context, gauss, hKPictorialLoader$$ExternalSyntheticLambda3);
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialLoader(HK)", "updateWelcomePreloadWallpaper : drawable is not null , sync update");
        }
        this.mCurrentPreloadWallpaperInfo = new PictorialWallpaperInfo();
        if (this.mPreloadChangeListeners.isEmpty()) {
            return;
        }
        ((ArrayList) this.mPreloadChangeListeners).forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
    }
}
