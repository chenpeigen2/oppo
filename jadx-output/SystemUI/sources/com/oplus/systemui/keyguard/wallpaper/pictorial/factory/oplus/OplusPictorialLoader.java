package com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Pair;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialPreloadView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$$ExternalSyntheticLambda1;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialLoader$$ExternalSyntheticLambda0;
import com.oplus.systemui.utils.OplusImageUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.BrandUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusPictorialLoader extends PictorialLoader {
    public static final Object LIST_LOCK = new Object();
    public PictorialLoader.IPictorialLoaderCallback mCallback;
    public volatile Drawable mCurrentLockScreenDrawable;
    public volatile PictorialWallpaperInfo mCurrentLockScreenWallpaperInfo;
    public volatile Drawable mCurrentPreloadDrawable;
    public volatile PictorialWallpaperInfo mCurrentPreloadWallpaperInfo;
    public boolean mHasAlreadyFetchFromSlidePage;
    public PictorialMediator mPictorialMediator;
    public volatile Drawable mPreloadWelcomeDrawable;
    public volatile List mCoverInfoList = new ArrayList();
    public Pair mLockScreenNextDrawableCache = new Pair(null, null);
    public boolean mEnable = true;
    public final List mPreloadChangeListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class SetWallpaperRunnable implements Runnable {
        public PictorialLoader.IPictorialLoaderCallback mCallback;
        public boolean mIsLockScreen;
        public OplusPictorialLoader mPictorialLoader;
        public List mPreloadChangeListeners;
        public PictorialWallpaperLoader.WallpaperLoadRequest mRequest;
        public Drawable mResult;

        @Override // java.lang.Runnable
        public final void run() {
            PictorialWallpaperInfo pictorialWallpaperInfo = this.mRequest.getPictorialWallpaperInfo();
            StringBuilder sb = new StringBuilder("asyncUpdateWallpaper load success , requestInfo = ");
            sb.append(pictorialWallpaperInfo.getFileUri().toSafeString());
            sb.append(", needUpdateWallpaper = true, isLockScreen = ");
            OplusChargeAnimController$$ExternalSyntheticOutline0.m("PictorialLoader-oplus", sb, this.mIsLockScreen);
            boolean z = this.mIsLockScreen;
            OplusPictorialLoader oplusPictorialLoader = this.mPictorialLoader;
            if (z) {
                oplusPictorialLoader.mCurrentLockScreenWallpaperInfo = pictorialWallpaperInfo;
                this.mPictorialLoader.mCurrentLockScreenDrawable = this.mResult;
                if (!this.mPictorialLoader.mEnable) {
                    KgdLogUtil.w("PictorialLoader-oplus", "asyncUpdateWallpaper mEnable is false and is in lock screen, key is" + this.mRequest.getCacheKey());
                    return;
                } else {
                    PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = this.mCallback;
                    if (iPictorialLoaderCallback != null) {
                        ((PictorialWallpaperHelper$$ExternalSyntheticLambda1) iPictorialLoaderCallback).onTypeChange();
                    }
                }
            } else {
                oplusPictorialLoader.mCurrentPreloadWallpaperInfo = pictorialWallpaperInfo;
                this.mPictorialLoader.mCurrentPreloadDrawable = this.mResult;
                if (!this.mPreloadChangeListeners.isEmpty()) {
                    ((ArrayList) this.mPreloadChangeListeners).forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
                    this.mPictorialLoader.finishAsyncUpdateCurrentPreloadWallpaper();
                }
            }
            this.mRequest = null;
            this.mPictorialLoader = null;
            this.mPreloadChangeListeners = null;
            this.mResult = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SetWelcomeWallpaperRunnable implements Runnable {
        public OplusPictorialLoader mPictorialLoader;
        public List mPreloadChangeListeners;
        public Drawable mResult;

        @Override // java.lang.Runnable
        public final void run() {
            KgdLogUtil.i("PictorialLoader-oplus", "SetWelcomeWallpaperRunnable run");
            this.mPictorialLoader.mPreloadWelcomeDrawable = this.mResult;
            this.mPictorialLoader.mCurrentPreloadDrawable = this.mResult;
            if (!this.mPreloadChangeListeners.isEmpty()) {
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

    public final void asyncUpdateWallpaper$2(Context context, PictorialWallpaperInfo pictorialWallpaperInfo, boolean z) throws Throwable {
        if (pictorialWallpaperInfo == null) {
            return;
        }
        PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(pictorialWallpaperInfo).setUri(pictorialWallpaperInfo.getFileUri()).setGauss(false);
        OplusPictorialLoader$$ExternalSyntheticLambda0 oplusPictorialLoader$$ExternalSyntheticLambda0 = new OplusPictorialLoader$$ExternalSyntheticLambda0();
        oplusPictorialLoader$$ExternalSyntheticLambda0.f$0 = this;
        oplusPictorialLoader$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        PictorialWallpaperLoader.getInstance().loadWallpaper(context, gauss, oplusPictorialLoader$$ExternalSyntheticLambda0);
    }

    public final boolean checkCurrentLockScreenDrawable$2(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (pictorialWallpaperInfo == null) {
            return false;
        }
        String string = pictorialWallpaperInfo.getFileUri().toString();
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        this.mCurrentLockScreenDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
        if (this.mCurrentLockScreenDrawable == null && TextUtils.equals(string, (CharSequence) this.mLockScreenNextDrawableCache.first)) {
            this.mCurrentLockScreenDrawable = (Drawable) this.mLockScreenNextDrawableCache.second;
        }
        return this.mCurrentLockScreenDrawable != null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void clearWallpapers() {
        synchronized (LIST_LOCK) {
            this.mCoverInfoList.clear();
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void disable() {
        Pair pair = this.mLockScreenNextDrawableCache;
        if (pair != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair.second);
        }
        this.mLockScreenNextDrawableCache = new Pair(null, null);
        if (KeyguardUpdateMonitor.getCurrentUser() != 0) {
            KgdLogUtil.i("PictorialLoader-oplus", "user Switched to the sub user clear the mCoverInfoList");
            synchronized (LIST_LOCK) {
                this.mCoverInfoList.clear();
            }
        }
    }

    public final void finishAsyncUpdateCurrentPreloadWallpaper() {
        if (!SmoothTransitionController.isPanoramicAodEnable(getSavePictorialMediator().getContext()) || ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).isKeyguardVisible$1() || this.mCurrentPreloadDrawable == null) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialLoader-oplus", "finishAsyncUpdateCurrentPreloadWallpaper recycleBitmap");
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
        if (this.mCurrentPreloadDrawable != null) {
            return this.mCurrentPreloadDrawable;
        }
        if (this.mCurrentPreloadWallpaperInfo == null) {
            KgdLogUtil.i("PictorialLoader-oplus", "getPreloadWallpaper mCurrentPreloadWallpaperInfo is null");
            return null;
        }
        PictorialWallpaperInfo pictorialWallpaperInfo = this.mCurrentPreloadWallpaperInfo;
        if (pictorialWallpaperInfo != null && !TextUtils.isEmpty(pictorialWallpaperInfo.getFileUri().toString())) {
            this.mCurrentPreloadDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
            if (this.mCurrentPreloadDrawable != null) {
                return this.mCurrentPreloadDrawable;
            }
        }
        asyncUpdateWallpaper$2(context, this.mCurrentPreloadWallpaperInfo, false);
        return null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final Drawable getWallpaper(Context context) throws Throwable {
        if (this.mCurrentLockScreenDrawable != null) {
            return this.mCurrentLockScreenDrawable;
        }
        if (this.mCurrentLockScreenWallpaperInfo == null) {
            KgdLogUtil.i("PictorialLoader-oplus", "getWallpaper mCurrentLockScreenWallpaperInfo is null");
            return null;
        }
        if (checkCurrentLockScreenDrawable$2(this.mCurrentLockScreenWallpaperInfo)) {
            KgdLogUtil.i("PictorialLoader-oplus", "getWallpaper sync return drawable");
            return this.mCurrentLockScreenDrawable;
        }
        asyncUpdateWallpaper$2(context, this.mCurrentLockScreenWallpaperInfo, true);
        return null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean hasAlreadyFetchFromSlidePage() {
        return this.mHasAlreadyFetchFromSlidePage;
    }

    public final boolean isEnable() {
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        if (!this.mPictorialMediator.isMainSwitchOn() || KeyguardUpdateMonitor.getCurrentUser() != 0) {
            return false;
        }
        this.mPictorialMediator.getClass();
        return PictorialMediator.isUserUnlocked$1() && this.mPictorialMediator.isDeviceProvisioned();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isEnableLockScreen(android.content.Context r4) {
        /*
            r3 = this;
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r0 = r3.mPictorialMediator
            if (r0 != 0) goto L10
            java.lang.Class<com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator> r0 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator.class
            com.android.systemui.DependencyEx r1 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r1.getDependency(r0)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r0 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator) r0
            r3.mPictorialMediator = r0
        L10:
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r0 = r3.mPictorialMediator
            boolean r1 = r0.mPictorialExist
            r2 = 0
            if (r1 == 0) goto L74
            boolean r0 = r0.isMainSwitchOn()
            if (r0 == 0) goto L74
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r0 = r3.mPictorialMediator
            boolean r0 = r0.isAutoPlaySwitchOn()
            if (r0 != 0) goto L45
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r0 = r3.mPictorialMediator
            boolean r1 = r0.mIsSupportPictorialFestivalWallpaper
            if (r1 != 0) goto L2d
            r0 = r2
            goto L2f
        L2d:
            boolean r0 = r0.mIsPictorialFestivalWallpaperReady
        L2f:
            if (r0 == 0) goto L74
            java.lang.Class<com.android.keyguard.OplusKeyguardDependencyEx> r0 = com.android.keyguard.OplusKeyguardDependencyEx.class
            com.android.systemui.DependencyEx r1 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r1.getDependency(r0)
            com.android.keyguard.OplusKeyguardDependencyEx r0 = (com.android.keyguard.OplusKeyguardDependencyEx) r0
            com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController r0 = r0.getKeyguardStyleClockController()
            boolean r0 = r0.isConfigPackageAsGalleryClock()
            if (r0 != 0) goto L74
        L45:
            int r0 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
            if (r0 != 0) goto L74
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r0 = r3.mPictorialMediator
            r0.getClass()
            boolean r0 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator.isUserUnlocked$1()
            if (r0 == 0) goto L74
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r3 = r3.mPictorialMediator
            boolean r3 = r3.isDeviceProvisioned()
            if (r3 == 0) goto L74
            com.oplus.keyguard.utils.KeyguardUtils$Companion r3 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            boolean r3 = r3.isDefaultKeyguardInSettings(r4)
            if (r3 == 0) goto L74
            com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager$Companion r3 = com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager.Companion
            com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager r3 = r3.getInstance()
            boolean r3 = r3.needDisablePictorial()
            if (r3 != 0) goto L74
            r3 = 1
            return r3
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader.isEnableLockScreen(android.content.Context):boolean");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean isWallpaperLoaded() {
        return this.mCurrentLockScreenDrawable != null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void onWallpaperChange(List list) {
        synchronized (LIST_LOCK) {
            try {
                this.mCoverInfoList.clear();
                if (list != null) {
                    this.mCoverInfoList = list;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseCurrentDrawable() {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialLoader-oplus", "releaseCurrentDrawable recycleBitmap" + this.mCurrentLockScreenDrawable);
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
        if (this.mCurrentLockScreenWallpaperInfo != null) {
            OplusImageUtils.recycleBitmap(this.mCurrentLockScreenWallpaperInfo.getWallpaperDrawable());
            this.mCurrentLockScreenWallpaperInfo.setWallpaperDrawable(null);
            this.mCurrentLockScreenWallpaperInfo = null;
        }
        if (this.mCurrentPreloadWallpaperInfo != null) {
            OplusImageUtils.recycleBitmap(this.mCurrentPreloadWallpaperInfo.getWallpaperDrawable());
            this.mCurrentPreloadWallpaperInfo.setWallpaperDrawable(null);
            this.mCurrentPreloadWallpaperInfo = null;
        }
        synchronized (LIST_LOCK) {
            this.mCoverInfoList.forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(0));
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseDrawableCache() {
        Pair pair = this.mLockScreenNextDrawableCache;
        if (pair != null) {
            OplusImageUtils.recycleBitmap((Drawable) pair.second);
        }
        this.mLockScreenNextDrawableCache = new Pair(null, null);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releasePreloadCache() {
        if (this.mPreloadChangeListeners.isEmpty()) {
            return;
        }
        ((ArrayList) this.mPreloadChangeListeners).forEach(new RmPictorialLoader$$ExternalSyntheticLambda0());
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void removePreloadWallpaperChangeListener(PictorialPreloadView pictorialPreloadView) {
        this.mPreloadChangeListeners.remove(pictorialPreloadView);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setHasAlreadyFetchFromSlidePage(boolean z) {
        this.mHasAlreadyFetchFromSlidePage = z;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setPictorialLoaderCallback(PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback) {
        this.mCallback = iPictorialLoaderCallback;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setPreloadWallpaperChangeListener(PictorialWallpaperHelper.IPictorialPreloadListener iPictorialPreloadListener) {
        if (this.mPreloadChangeListeners.contains(iPictorialPreloadListener)) {
            return;
        }
        this.mPreloadChangeListeners.add(iPictorialPreloadListener);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void showWallpaperAddRotaDialog(Context context, Drawable drawable) {
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateCurrentPreloadWallpaper(Context context) throws Throwable {
        updatePreloadWallpaper$2(context, isEnable(), isEnableLockScreen(context));
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateCurrentWallpaper(Context context) throws Throwable {
        PictorialWallpaperInfo pictorialWallpaperInfo;
        int size;
        if (isEnableLockScreen(context)) {
            if (this.mCoverInfoList == null || (size = this.mCoverInfoList.size()) <= 0) {
                pictorialWallpaperInfo = null;
            } else {
                pictorialWallpaperInfo = (PictorialWallpaperInfo) this.mCoverInfoList.get(0);
                if (this.mHasAlreadyFetchFromSlidePage && size > 1) {
                    pictorialWallpaperInfo = (PictorialWallpaperInfo) this.mCoverInfoList.get(1);
                }
            }
            if (pictorialWallpaperInfo != null) {
                if (this.mCurrentLockScreenWallpaperInfo != null) {
                    PictorialWallpaperInfo pictorialWallpaperInfo2 = this.mCurrentLockScreenWallpaperInfo;
                    OplusImageUtils.recycleBitmap(pictorialWallpaperInfo2.getWallpaperDrawable());
                    pictorialWallpaperInfo2.setWallpaperDrawable(null);
                    PictorialWallpaperInfo preloadWallpaper = pictorialWallpaperInfo2.getPreloadWallpaper();
                    if (preloadWallpaper != null) {
                        OplusImageUtils.recycleBitmap(preloadWallpaper.getWallpaperDrawable());
                        preloadWallpaper.setWallpaperDrawable(null);
                    }
                }
                this.mCurrentLockScreenWallpaperInfo = null;
                if (checkCurrentLockScreenDrawable$2(pictorialWallpaperInfo)) {
                    KgdLogUtil.i("PictorialLoader-oplus", "updateLockScreenWallpaper drawable is not null , sync update");
                    this.mCurrentLockScreenWallpaperInfo = pictorialWallpaperInfo;
                    PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = this.mCallback;
                    if (iPictorialLoaderCallback != null) {
                        ((PictorialWallpaperHelper$$ExternalSyntheticLambda1) iPictorialLoaderCallback).onTypeChange();
                    }
                } else {
                    KgdLogUtil.i("PictorialLoader-oplus", "updateLockScreenWallpaper drawable is null, async update");
                    asyncUpdateWallpaper$2(context, pictorialWallpaperInfo, true);
                }
            }
        } else {
            KgdLogUtil.i("PictorialLoader-oplus", "updateLockScreenWallpaper return, lock screen disable");
        }
        updatePreloadWallpaper$2(context, isEnable(), isEnableLockScreen(context));
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateNextWallpaper(Context context) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePreloadWallpaper$2(android.content.Context r7, boolean r8, boolean r9) throws java.lang.Throwable {
        /*
            r6 = this;
            if (r8 != 0) goto L4
            goto Laa
        L4:
            java.util.List r8 = r6.mCoverInfoList
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.String r3 = "PictorialLoader-oplus"
            if (r8 == 0) goto L6f
            java.util.List r8 = r6.mCoverInfoList
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L16
            goto L6f
        L16:
            java.util.List r8 = r6.mCoverInfoList
            int r8 = r8.size()
            if (r9 == 0) goto L3e
            java.util.List r9 = r6.mCoverInfoList
            if (r9 == 0) goto L6f
            java.util.List r9 = r6.mCoverInfoList
            java.lang.Object r9 = r9.get(r1)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r9 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r9
            boolean r4 = r6.mHasAlreadyFetchFromSlidePage
            if (r4 == 0) goto L39
            if (r8 <= r0) goto L39
            java.util.List r8 = r6.mCoverInfoList
            java.lang.Object r8 = r8.get(r0)
            r9 = r8
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r9 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r9
        L39:
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r8 = r9.getPreloadWallpaper()
            goto L70
        L3e:
            boolean r8 = r6.mHasAlreadyFetchFromSlidePage
            if (r8 == 0) goto L4d
            java.util.List r8 = r6.mCoverInfoList
            int r8 = r8.size()
            r9 = 2
            if (r8 < r9) goto L4d
            r8 = r0
            goto L4e
        L4d:
            r8 = r1
        L4e:
            java.util.List r9 = r6.mCoverInfoList
            java.lang.Object r9 = r9.get(r8)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r9 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r9
            if (r9 == 0) goto L6f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "fetchPreloadWallpaperInfo,index = "
            r4.<init>(r5)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r8)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r8 = new com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo
            r8.<init>(r9)
            goto L70
        L6f:
            r8 = r2
        L70:
            if (r8 != 0) goto L73
            goto Laa
        L73:
            r6.mCurrentPreloadWallpaperInfo = r2
            android.net.Uri r9 = r8.getFileUri()
            java.lang.String r9 = r9.toString()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 == 0) goto L84
            goto Lab
        L84:
            android.graphics.drawable.Drawable r9 = r8.getWallpaperDrawable()
            r6.mCurrentPreloadDrawable = r9
            android.graphics.drawable.Drawable r9 = r6.mCurrentPreloadDrawable
            if (r9 == 0) goto Lab
            java.lang.String r7 = "updatePreloadWallpaper : drawable is not null , sync update"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r7)
            r6.mCurrentPreloadWallpaperInfo = r8
            java.util.List r7 = r6.mPreloadChangeListeners
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto Laa
            java.util.List r6 = r6.mPreloadChangeListeners
            com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader$$ExternalSyntheticLambda1 r7 = new com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader$$ExternalSyntheticLambda1
            r7.<init>(r0)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r6.forEach(r7)
        Laa:
            return
        Lab:
            java.lang.String r9 = "updatePreloadWallpaper : drawable is null, async update"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r3, r9)
            r6.asyncUpdateWallpaper$2(r7, r8, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader.updatePreloadWallpaper$2(android.content.Context, boolean, boolean):void");
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateWelcomePreloadWallpaper(Context context) {
        BrandUtils.INSTANCE.getClass();
        if (BrandUtils.isOneplus && !getSavePictorialMediator().getCanUpdateWelcomePreloadWallpaper()) {
            KgdLogUtil.i("PictorialLoader-oplus", "updateWelcomePreloadWallpaper : isOnePlus true and mCanUpdateWelcomePreloadWallpaper is false");
            return;
        }
        this.mCurrentPreloadWallpaperInfo = null;
        this.mCurrentPreloadDrawable = this.mPreloadWelcomeDrawable;
        if (this.mCurrentPreloadDrawable == null) {
            KgdLogUtil.i("PictorialLoader-oplus", "updateWelcomePreloadWallpaper : drawable is null, async update");
            PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(new PictorialWallpaperInfo()).setGauss(false);
            OplusPictorialLoader$$ExternalSyntheticLambda3 oplusPictorialLoader$$ExternalSyntheticLambda3 = new OplusPictorialLoader$$ExternalSyntheticLambda3();
            oplusPictorialLoader$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            PictorialWallpaperLoader.getInstance().loadWallpaperWelcome(context, gauss, oplusPictorialLoader$$ExternalSyntheticLambda3);
            return;
        }
        KgdLogUtil.i("PictorialLoader-oplus", "updateWelcomePreloadWallpaper : drawable is not null , sync update");
        this.mCurrentPreloadWallpaperInfo = new PictorialWallpaperInfo();
        if (this.mPreloadChangeListeners.isEmpty()) {
            return;
        }
        ((ArrayList) this.mPreloadChangeListeners).forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
    }
}
