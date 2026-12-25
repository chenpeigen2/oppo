package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Pair;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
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
public final class GLPictorialLoader extends RmPictorialLoader {
    public static final Object WALLPAPER_LOCK = new Object();
    public PictorialLoader.IPictorialLoaderCallback mCallback;
    public List mCoverInfoList;
    public volatile PictorialWallpaperInfo mCurrentLockScreenWallpaperInfo;
    public volatile PictorialWallpaperInfo mCurrentPreloadWallpaperInfo;
    public Pair mDrawableCache;
    public volatile PictorialWallpaperInfo mNextLockScreenWallpaperInfo;
    public volatile PictorialWallpaperInfo mNextPreloadWallpaperInfo;
    public PictorialMediator mPictorialMediator;
    public Drawable mWallpaperDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetWallpaperRunnable implements Runnable {
        public PictorialLoader.IPictorialLoaderCallback mCallback;
        public GLPictorialLoader mPictorialLoader;
        public List mPreloadChangeListeners;
        public PictorialWallpaperLoader.WallpaperLoadRequest mRequest;
        public Drawable mResult;

        @Override // java.lang.Runnable
        public final void run() {
            PictorialWallpaperInfo pictorialWallpaperInfo = this.mRequest.getPictorialWallpaperInfo();
            KgdLogUtil.i("GLPictorialLoader", "asyncUpdateWallpaper load success , requestInfo = " + pictorialWallpaperInfo.getFilePath() + ", needUpdateWallpaper = true");
            this.mPictorialLoader.mCurrentLockScreenWallpaperInfo = pictorialWallpaperInfo;
            this.mPictorialLoader.mCurrentPreloadWallpaperInfo = pictorialWallpaperInfo;
            GLPictorialLoader gLPictorialLoader = this.mPictorialLoader;
            gLPictorialLoader.mWallpaperDrawable = this.mResult;
            gLPictorialLoader.mWallpaperDrawable = gLPictorialLoader.checkUserSetWallpaper(pictorialWallpaperInfo.getFilePath(), this.mPictorialLoader.mWallpaperDrawable);
            List list = this.mPreloadChangeListeners;
            if (list != null && !list.isEmpty()) {
                ((ArrayList) this.mPreloadChangeListeners).forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
            }
            PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = this.mCallback;
            if (iPictorialLoaderCallback != null) {
                ((PictorialWallpaperHelper$$ExternalSyntheticLambda1) iPictorialLoaderCallback).onTypeChange();
            }
            this.mRequest = null;
            this.mPictorialLoader = null;
            this.mPreloadChangeListeners = null;
            this.mResult = null;
        }
    }

    public final void asyncUpdateWallpaper(Context context, PictorialWallpaperInfo pictorialWallpaperInfo) throws Throwable {
        if (pictorialWallpaperInfo == null) {
            return;
        }
        PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(pictorialWallpaperInfo).setGauss(false);
        GLPictorialLoader$$ExternalSyntheticLambda0 gLPictorialLoader$$ExternalSyntheticLambda0 = new GLPictorialLoader$$ExternalSyntheticLambda0(0);
        gLPictorialLoader$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        PictorialWallpaperLoader.getInstance().loadWallpaper(context, gauss, gLPictorialLoader$$ExternalSyntheticLambda0);
    }

    public final boolean checkCurrentScreenDrawable(PictorialWallpaperInfo pictorialWallpaperInfo) {
        if (pictorialWallpaperInfo == null) {
            return false;
        }
        String filePath = pictorialWallpaperInfo.getFilePath();
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        synchronized (WALLPAPER_LOCK) {
            try {
                Drawable wallpaperDrawable = pictorialWallpaperInfo.getWallpaperDrawable();
                this.mWallpaperDrawable = wallpaperDrawable;
                Drawable drawableCheckUserSetWallpaper = checkUserSetWallpaper(filePath, wallpaperDrawable);
                this.mWallpaperDrawable = drawableCheckUserSetWallpaper;
                if (drawableCheckUserSetWallpaper == null && TextUtils.equals(filePath, (CharSequence) this.mDrawableCache.first)) {
                    this.mWallpaperDrawable = (Drawable) this.mDrawableCache.second;
                    KgdLogUtil.i("GLPictorialLoader", "mWallpaperDrawable from:  mWallpaperDrawable = mDrawableCache.second");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.mWallpaperDrawable != null;
    }

    public final Drawable checkUserSetWallpaper(String str, Drawable drawable) {
        Bitmap bitmapAsUser;
        if (TextUtils.isEmpty(str)) {
            KgdLogUtil.i("GLPictorialLoader", "checkUserSetWallpaper filePath is empty so return");
            return drawable;
        }
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        if (!str.contentEquals(this.mPictorialMediator.getPictorialAppData().getSignOfUserWallpaperUri().toString())) {
            KgdLogUtil.i("GLPictorialLoader", "checkUserSetWallpaper is not user wallpaper so return");
            return drawable;
        }
        if (this.mPictorialMediator.getContext() == null) {
            KgdLogUtil.i("GLPictorialLoader", "checkUserSetWallpaper context is null so return");
            return drawable;
        }
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(this.mPictorialMediator.getContext());
        if (wallpaperManager == null) {
            KgdLogUtil.i("GLPictorialLoader", "checkUserSetWallpaper wallpaperManager is null so return");
            return this.mPictorialMediator.getContext().getResources().getDrawable(R.drawable.kgd_preview_img_1, null);
        }
        try {
            bitmapAsUser = wallpaperManager.getBitmapAsUser(KeyguardUpdateMonitor.getCurrentUser(), false, 2);
        } catch (Exception e) {
            KgdLogUtil.i("GLPictorialLoader", "checkUserSetWallpaper getBitmapAsUser error : " + e.getMessage());
            bitmapAsUser = null;
        }
        return bitmapAsUser != null ? new BitmapDrawable(bitmapAsUser) : this.mPictorialMediator.getContext().getResources().getDrawable(R.drawable.kgd_preview_img_1, null);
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
        List list;
        KgdLogUtil.i("GLPictorialLoader", "disable");
        this.mDrawableCache = new Pair(null, null);
        if (KeyguardUpdateMonitor.getCurrentUser() == 0 || (list = this.mCoverInfoList) == null) {
            return;
        }
        list.clear();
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
        if (!isEnable()) {
            KgdLogUtil.i("GLPictorialLoader", "getPreloadWallpaper isEnable is false");
            return null;
        }
        if (this.mWallpaperDrawable != null) {
            KgdLogUtil.i("GLPictorialLoader", "getPreloadWallpaper return mWallpaperDrawable");
            return this.mWallpaperDrawable;
        }
        if (this.mCurrentPreloadWallpaperInfo == null) {
            KgdLogUtil.i("GLPictorialLoader", "getPreloadWallpaper mCurrentPreloadWallpaperInfo is null");
            return null;
        }
        if (checkCurrentScreenDrawable(this.mCurrentPreloadWallpaperInfo)) {
            KgdLogUtil.i("GLPictorialLoader", "getPreloadWallpaper has drawableCache");
            return this.mWallpaperDrawable;
        }
        KgdLogUtil.i("GLPictorialLoader", "getPreloadWallpaper asyncUpdateWallpaper");
        asyncUpdateWallpaper(context, this.mCurrentPreloadWallpaperInfo);
        return null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final Drawable getWallpaper(Context context) throws Throwable {
        if (!isEnableLockScreen(context)) {
            KgdLogUtil.i("GLPictorialLoader", "getWallpaper isUnEnableLockScreen");
            return null;
        }
        if (this.mWallpaperDrawable != null) {
            KgdLogUtil.i("GLPictorialLoader", "getWallpaper return mWallpaperDrawable");
            return this.mWallpaperDrawable;
        }
        if (this.mCurrentLockScreenWallpaperInfo == null) {
            KgdLogUtil.i("GLPictorialLoader", "getWallpaper mCurrentLockScreenWallpaperInfo is null");
            return null;
        }
        if (checkCurrentScreenDrawable(this.mCurrentLockScreenWallpaperInfo)) {
            KgdLogUtil.i("GLPictorialLoader", "getWallpaper has drawableCache");
            return this.mWallpaperDrawable;
        }
        KgdLogUtil.i("GLPictorialLoader", "getWallpaper asyncUpdateWallpaper");
        asyncUpdateWallpaper(context, this.mCurrentLockScreenWallpaperInfo);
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
        return this.mPictorialMediator.isMainSwitchOn() && KeyguardUpdateMonitor.getCurrentUser() == 0 && this.mPictorialMediator.mEnablePlaySwitchOn && PictorialMediator.isUserUnlocked$1() && this.mPictorialMediator.isDeviceProvisioned();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean isEnableLockScreen(Context context) {
        if (this.mPictorialMediator == null) {
            this.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        }
        PictorialMediator pictorialMediator = this.mPictorialMediator;
        if (!pictorialMediator.mPictorialExist || !pictorialMediator.mEnablePlaySwitchOn || !pictorialMediator.isAutoPlaySwitchOn() || KeyguardUpdateMonitor.getCurrentUser() != 0) {
            return false;
        }
        this.mPictorialMediator.getClass();
        return PictorialMediator.isUserUnlocked$1() && this.mPictorialMediator.isDeviceProvisioned() && KeyguardUtils.isDefaultKeyguardInSettings(context) && !KeyguardCustomizeManager.Companion.getInstance().needDisablePictorial();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final boolean isWallpaperLoaded() {
        return this.mWallpaperDrawable != null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void onWallpaperChange(List list) {
        this.mCoverInfoList.clear();
        this.mCoverInfoList = list;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseCurrentDrawable() {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("GLPictorialLoader", "releaseCurrentDrawable recycleBitmap" + this.mWallpaperDrawable);
        }
        OplusImageUtils.recycleBitmap(this.mWallpaperDrawable);
        synchronized (WALLPAPER_LOCK) {
            this.mWallpaperDrawable = null;
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseDrawableAndInfo() {
        KgdLogUtil.i("GLPictorialLoader", "releaseDrawable");
        synchronized (WALLPAPER_LOCK) {
            this.mWallpaperDrawable = null;
        }
        if (this.mCurrentLockScreenWallpaperInfo != null) {
            this.mCurrentLockScreenWallpaperInfo.setWallpaperDrawable(null);
            this.mCurrentLockScreenWallpaperInfo = null;
        }
        if (this.mCurrentPreloadWallpaperInfo != null) {
            this.mCurrentPreloadWallpaperInfo.setWallpaperDrawable(null);
            this.mCurrentPreloadWallpaperInfo = null;
        }
        if (this.mNextLockScreenWallpaperInfo != null) {
            this.mNextLockScreenWallpaperInfo.setWallpaperDrawable(null);
            this.mNextLockScreenWallpaperInfo = null;
        }
        if (this.mNextPreloadWallpaperInfo != null) {
            this.mNextPreloadWallpaperInfo.setWallpaperDrawable(null);
            this.mNextPreloadWallpaperInfo = null;
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void releaseDrawableCache() {
        KgdLogUtil.i("GLPictorialLoader", "releaseDrawableCache");
        this.mDrawableCache = new Pair(null, null);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public void setEnable(boolean z) {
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
        KgdLogUtil.i("GLPictorialLoader", "updateCurrentPreloadWallpaper");
        updateCurrentWallpaper(context);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateCurrentWallpaper(Context context) throws Throwable {
        boolean zIsEnableLockScreen = isEnableLockScreen(context);
        boolean zIsEnable = isEnable();
        if (zIsEnableLockScreen || zIsEnable) {
            List list = this.mCoverInfoList;
            PictorialWallpaperInfo pictorialWallpaperInfo = (list == null || list.size() <= 0) ? null : (PictorialWallpaperInfo) this.mCoverInfoList.get(0);
            if (pictorialWallpaperInfo == null) {
                return;
            }
            this.mCurrentLockScreenWallpaperInfo = null;
            this.mCurrentPreloadWallpaperInfo = null;
            if (!checkCurrentScreenDrawable(pictorialWallpaperInfo)) {
                KgdLogUtil.i("GLPictorialLoader", "updateLockScreenWallpaper drawable is null, async update");
                asyncUpdateWallpaper(context, pictorialWallpaperInfo);
                return;
            }
            KgdLogUtil.i("GLPictorialLoader", "updateLockScreenWallpaper drawable is not null , sync update");
            this.mCurrentLockScreenWallpaperInfo = pictorialWallpaperInfo;
            this.mCurrentPreloadWallpaperInfo = pictorialWallpaperInfo;
            PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = this.mCallback;
            if (iPictorialLoaderCallback != null) {
                ((PictorialWallpaperHelper$$ExternalSyntheticLambda1) iPictorialLoaderCallback).onTypeChange();
            }
            if (this.mPreloadChangeListeners.isEmpty()) {
                return;
            }
            ((ArrayList) this.mPreloadChangeListeners).forEach(new OplusPictorialLoader$$ExternalSyntheticLambda1(1));
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateNextWallpaper(Context context) throws Throwable {
        List list;
        int i = 1;
        PictorialWallpaperInfo pictorialWallpaperInfo = null;
        if (isEnableLockScreen(context) && (list = this.mCoverInfoList) != null) {
            int size = list.size();
            if (size > 1) {
                pictorialWallpaperInfo = (PictorialWallpaperInfo) this.mCoverInfoList.get(1);
            } else if (size == 1) {
                pictorialWallpaperInfo = (PictorialWallpaperInfo) this.mCoverInfoList.get(0);
            }
        }
        this.mNextLockScreenWallpaperInfo = pictorialWallpaperInfo;
        this.mNextPreloadWallpaperInfo = pictorialWallpaperInfo;
        if (pictorialWallpaperInfo != null) {
            PictorialWallpaperLoader.WallpaperLoadRequest gauss = new PictorialWallpaperLoader.WallpaperLoadRequest().setPictorialWallpaperInfo(new VerticalPictorialWallpaperInfo(pictorialWallpaperInfo)).setGauss(false);
            GLPictorialLoader$$ExternalSyntheticLambda0 gLPictorialLoader$$ExternalSyntheticLambda0 = new GLPictorialLoader$$ExternalSyntheticLambda0(i);
            gLPictorialLoader$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            PictorialWallpaperLoader.getInstance().loadWallpaper(context, gauss, gLPictorialLoader$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void updateWelcomePreloadWallpaper(Context context) {
    }
}
