package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.IOplusKeyguardStyleServiceCallback;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.BaseDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PictorialWallpaperHelper extends BaseWallpaperHelper implements ConfigurationController.ConfigurationListener {
    public static volatile PictorialWallpaperHelper sInstance;
    public volatile int mActiveObtainGeneration;
    public volatile int mDisplayState;
    public final AnonymousClass2 mDisplayStateListener;
    public final AtomicInteger mFoldDiscardGeneration;
    public volatile long mFoldSuppressUntilElapsed;
    public boolean mHasFetchWallpaperWhenKeyguardShow;
    public volatile boolean mHasWallpaperInit;
    public final OplusKgdImmersiveController mImmersiveController;
    public final KeyguardStateControllerImpl mKeyguardStateControllerImpl;
    public final IOplusKeyguardStyleServiceCallback mKssCallback;
    public int mLastDisplayShortSide;
    public volatile String mLastSyncedPictorialFileUri;
    public KeyguardUpdateMonitorCallback mMonitorCallback;
    public volatile String mPanoramicAodOldFileUri;
    public final AtomicReference mPendingSyncPictorialFileUri;
    public volatile String mPictorialCacheKey;
    public PictorialLoader mPictorialLoader;
    public final PictorialWallpaperHelper$$ExternalSyntheticLambda1 mPictorialLoaderCallback;
    public final PictorialMediator mPictorialMediator;
    public final AnonymousClass5 mPictorialMediatorCallback;
    public final AnonymousClass6 mPictorialStateWatcherObserver;
    public final List mPreloadChangeListeners;
    public final ConcurrentHashMap mSaveBitmapLatchHashMap;
    public final ScreenLifecycle mScreenLifecycle;
    public final AnonymousClass3 mScreenObserver;
    public long mScreenOffTime;
    public volatile boolean mShouldUpdateUiWhenPanoramicAod;
    public final AnonymousClass1 mStateChangedListener;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public volatile KeyguardWallpaperInfo mWallpaperInfo;
    public final AnonymousClass7 mWallpaperObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements DeviceStateController.StateChangedListener {
        public int mLastFoldState;
        public /* synthetic */ PictorialWallpaperHelper this$0;

        @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
        public final void onStateChanged(int i) {
            if (i == 0 || i == 3) {
                int i2 = this.mLastFoldState;
                if (i2 == -1) {
                    this.mLastFoldState = i;
                    return;
                }
                if (i2 != i) {
                    this.mLastFoldState = i;
                    PictorialWallpaperHelper pictorialWallpaperHelper = this.this$0;
                    int iIncrementAndGet = pictorialWallpaperHelper.mFoldDiscardGeneration.incrementAndGet();
                    pictorialWallpaperHelper.mFoldSuppressUntilElapsed = SystemClock.elapsedRealtime() + 1200;
                    KgdLogUtil.i("PictorialWallpaperHelper", MutableVectorKt$$ExternalSyntheticOutline0.m("fold_suppress start state=", i, iIncrementAndGet, " discardGen=", " suppressMs=1200"));
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements BaseDisplayUtil.OplusDisplayStateListener {
        public /* synthetic */ PictorialWallpaperHelper this$0;

        @Override // com.oplus.systemui.aod.display.BaseDisplayUtil.OplusDisplayStateListener
        public final void onDisplayChanged(int i) {
            if (this.this$0.mDisplayState != i) {
                this.this$0.mDisplayState = i;
                int i2 = 1;
                if (this.this$0.mDisplayState == 1) {
                    Executor mainExecutor = ((BaseWallpaperHelper) this.this$0).mContext.getMainExecutor();
                    PictorialWallpaperHelper$$ExternalSyntheticLambda2 pictorialWallpaperHelper$$ExternalSyntheticLambda2 = new PictorialWallpaperHelper$$ExternalSyntheticLambda2(i2);
                    pictorialWallpaperHelper$$ExternalSyntheticLambda2.f$0 = this;
                    VarHandle.storeStoreFence();
                    mainExecutor.execute(pictorialWallpaperHelper$$ExternalSyntheticLambda2);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements ScreenLifecycle.Observer {
        public /* synthetic */ PictorialWallpaperHelper this$0;

        /* JADX WARN: Removed duplicated region for block: B:27:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00f6  */
        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onScreenTurnedOff() {
            /*
                Method dump skipped, instructions count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.AnonymousClass3.onScreenTurnedOff():void");
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            KgdLogUtil.i("PictorialWallpaperHelper", "onScreenTurnedOn");
            PictorialWallpaperHelper.m10264$$Nest$mhandleStatisticExposeStart(this.this$0, Boolean.FALSE);
            PictorialWallpaperStatistic.updateFirstUploadScreenState(((BaseWallpaperHelper) this.this$0).mContext, this.this$0.mWallpaperInfo);
            PictorialWallpaperStatistic.statisticPictorialSwitchState(((BaseWallpaperHelper) this.this$0).mContext, this.this$0.mWallpaperInfo);
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurningOn() {
            KgdLogUtil.i("PictorialWallpaperHelper", "onScreenTurningOn");
            this.this$0.mHasFetchWallpaperWhenKeyguardShow = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$5, reason: invalid class name */
    public final class AnonymousClass5 implements PictorialMediator.IPictorialMediatorCallback {
        public /* synthetic */ PictorialWallpaperHelper this$0;

        @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator.IPictorialMediatorCallback
        public final void onSwitchPictorialApp() {
            PictorialWallpaperHelper pictorialWallpaperHelper = this.this$0;
            pictorialWallpaperHelper.mPictorialLoader = pictorialWallpaperHelper.mPictorialMediator.getPictorialFactory().getPictorialLoader();
            List list = pictorialWallpaperHelper.mPreloadChangeListeners;
            PictorialWallpaperHelper$5$$ExternalSyntheticLambda0 pictorialWallpaperHelper$5$$ExternalSyntheticLambda0 = new PictorialWallpaperHelper$5$$ExternalSyntheticLambda0();
            pictorialWallpaperHelper$5$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ArrayList) list).forEach(pictorialWallpaperHelper$5$$ExternalSyntheticLambda0);
            pictorialWallpaperHelper.mPictorialLoader.setPictorialLoaderCallback(pictorialWallpaperHelper.mPictorialLoaderCallback);
        }

        @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator.IPictorialMediatorCallback
        public final void onWallpaperChanged(List list, boolean z) {
            if (list == null || list.isEmpty()) {
                return;
            }
            int i = this.this$0.mActiveObtainGeneration;
            int i2 = this.this$0.mFoldDiscardGeneration.get();
            PictorialWallpaperHelper pictorialWallpaperHelper = this.this$0;
            if (i == i2) {
                PictorialWallpaperHelper.m10265$$Nest$mwallpaperChange(pictorialWallpaperHelper, list, z);
                return;
            }
            KgdLogUtil.i("PictorialWallpaperHelper", "fold_discard wallpaperChange activeGen=" + pictorialWallpaperHelper.mActiveObtainGeneration + " discardGen=" + this.this$0.mFoldDiscardGeneration.get() + " updateViews=false");
            PictorialWallpaperHelper.m10265$$Nest$mwallpaperChange(this.this$0, list, false);
            PictorialWallpaperHelper pictorialWallpaperHelper2 = this.this$0;
            pictorialWallpaperHelper2.mPictorialLoader.updateCurrentPreloadWallpaper(((BaseWallpaperHelper) pictorialWallpaperHelper2).mContext);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$6, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass6 implements PictorialStateWatcher.Observer {
        public /* synthetic */ PictorialWallpaperHelper this$0;

        @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
        public final void onBackToKeyguard() {
            PictorialWallpaperHelper pictorialWallpaperHelper = this.this$0;
            pictorialWallpaperHelper.mPictorialMediator.setSkipLockScreenUpdateForCaptionClick(false);
            if (pictorialWallpaperHelper.mKeyguardStateControllerImpl.mShowing) {
                return;
            }
            pictorialWallpaperHelper.mPictorialLoader.setHasAlreadyFetchFromSlidePage(false);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialWallpaperHelper", "onBackToKeyguard update wallpaper");
            }
            pictorialWallpaperHelper.setCurrentAndPreloadNext();
            pictorialWallpaperHelper.mPictorialLoader.setHasAlreadyFetchFromSlidePage(true);
        }

        @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
        public final void onPictorialAutoSwitchChange(boolean z) {
            AtomicReference atomicReference = this.this$0.mPendingSyncPictorialFileUri;
            if (z) {
                atomicReference.compareAndSet(null, Boolean.TRUE);
            } else {
                atomicReference.compareAndSet(Boolean.TRUE, Boolean.FALSE);
            }
        }

        @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
        public final void onPictorialMainSwitchChange(boolean z) {
            PictorialWallpaperHelper pictorialWallpaperHelper = this.this$0;
            if (!z) {
                pictorialWallpaperHelper.releaseDrawableAndInfo();
                pictorialWallpaperHelper.mPictorialLoader.releaseDrawableCache();
            }
            if (z || !pictorialWallpaperHelper.mPictorialMediator.isMainSwitchOffAndCanLeftSwipe()) {
                return;
            }
            pictorialWallpaperHelper.mPictorialLoader.updateWelcomePreloadWallpaper(((BaseWallpaperHelper) pictorialWallpaperHelper).mContext);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$7, reason: invalid class name */
    public final class AnonymousClass7 implements WallpaperChangeWatcher.Observer {
        public /* synthetic */ PictorialWallpaperHelper this$0;

        @Override // com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher.Observer
        public final void onWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo) {
            if (PictorialUtils.isSameWallpaperInfo(keyguardWallpaperInfo, this.this$0.mWallpaperInfo)) {
                return;
            }
            boolean zIsPanoramicAodEnable = SmoothTransitionController.isPanoramicAodEnable(((BaseWallpaperHelper) this.this$0).mContext);
            if (zIsPanoramicAodEnable && TextUtils.isEmpty(this.this$0.mPanoramicAodOldFileUri)) {
                PictorialWallpaperHelper pictorialWallpaperHelper = this.this$0;
                pictorialWallpaperHelper.mPanoramicAodOldFileUri = PictorialWallpaperHelper.extractFileUri(pictorialWallpaperHelper.mWallpaperInfo);
            }
            String strExtractFileUri = zIsPanoramicAodEnable ? this.this$0.mPanoramicAodOldFileUri : PictorialWallpaperHelper.extractFileUri(keyguardWallpaperInfo);
            if (!zIsPanoramicAodEnable) {
                this.this$0.mPanoramicAodOldFileUri = null;
            }
            this.this$0.writePictorialFileUriAsync(strExtractFileUri);
            this.this$0.mWallpaperInfo = keyguardWallpaperInfo;
            if (this.this$0.mScreenLifecycle.getScreenState() == 2) {
                PictorialWallpaperStatistic.statisticExposeEnd(9, this.this$0.mWallpaperInfo, zIsPanoramicAodEnable);
            }
            PictorialWallpaperHelper.m10264$$Nest$mhandleStatisticExposeStart(this.this$0, Boolean.FALSE);
            PictorialWallpaperStatistic.statisticScreenState(((BaseWallpaperHelper) this.this$0).mContext, this.this$0.mWallpaperInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper$8, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass8 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ PictorialWallpaperHelper this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDreamingStateChanged(boolean z) {
            if (z) {
                return;
            }
            this.this$0.mHasFetchWallpaperWhenKeyguardShow = false;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            if (z) {
                PictorialWallpaperHelper.m10264$$Nest$mhandleStatisticExposeStart(this.this$0, Boolean.FALSE);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IPictorialPreloadListener {
    }

    public static void $r8$lambda$63fJd0s_tT6l7eWJv_yJ0JDZAY0(PictorialWallpaperHelper pictorialWallpaperHelper) throws InterruptedException {
        CountDownLatch countDownLatch;
        String currentSourceKey = pictorialWallpaperHelper.getCurrentSourceKey();
        if (currentSourceKey != null && !currentSourceKey.isEmpty() && (countDownLatch = (CountDownLatch) pictorialWallpaperHelper.mSaveBitmapLatchHashMap.remove(currentSourceKey)) != null) {
            try {
                countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                KgdLogUtil.i("PictorialWallpaperHelper", "releaseDrawable InterruptedException:" + e.getMessage());
            }
        }
        if (pictorialWallpaperHelper.mUpdateMonitor.mKeyguardShowing) {
            return;
        }
        synchronized (pictorialWallpaperHelper.wallpaperLock) {
            pictorialWallpaperHelper.mPictorialLoader.releaseCurrentDrawable();
        }
    }

    public static /* synthetic */ void $r8$lambda$inzShttEsOe3IFfF_XOWZpPKEAU(PictorialWallpaperHelper pictorialWallpaperHelper, Bitmap bitmap, CountDownLatch countDownLatch) {
        KgdLogUtil.i("PictorialWallpaperHelper", "save fileCacheBitmap");
        OplusWallpaperBitmapUtil.savePictorialBitmap(pictorialWallpaperHelper.mContext, bitmap);
        countDownLatch.countDown();
    }

    public static void $r8$lambda$zQ0UEYwecD9kL6nyxnQrh5xgNvA(PictorialWallpaperHelper pictorialWallpaperHelper, String str) {
        PictorialMediator pictorialMediator = pictorialWallpaperHelper.mPictorialMediator;
        Context context = pictorialWallpaperHelper.mContext;
        if (pictorialMediator.mPictorialCursorHelper != null && context != null && !TextUtils.isEmpty(str)) {
            Settings.System.putStringForUser(context.getContentResolver(), "pictorial_file_uri", str, -2);
            KeyguardVFXController$$ExternalSyntheticOutline0.m(new StringBuilder("updatePictorialFileUri fileUri = "), str, "PictorialCursorHelper");
        }
        pictorialWallpaperHelper.mLastSyncedPictorialFileUri = str;
        pictorialWallpaperHelper.mPendingSyncPictorialFileUri.compareAndSet(Boolean.TRUE, Boolean.FALSE);
    }

    /* renamed from: -$$Nest$mhandleStatisticExposeStart, reason: not valid java name */
    public static void m10264$$Nest$mhandleStatisticExposeStart(PictorialWallpaperHelper pictorialWallpaperHelper, Boolean bool) {
        if (pictorialWallpaperHelper.mWallpaperInfo == null) {
            KgdLogUtil.i("PictorialWallpaperHelper", "mWallpaperInfo is null, return");
            return;
        }
        if (!pictorialWallpaperHelper.mWallpaperInfo.isPictorialType()) {
            KgdLogUtil.i("PictorialWallpaperHelper", "is not PictorialType, return");
            return;
        }
        if (!pictorialWallpaperHelper.isEnable()) {
            KgdLogUtil.i("PictorialWallpaperHelper", "pictorial wallpaper enable false");
            return;
        }
        if (!pictorialWallpaperHelper.mUpdateMonitor.isKeyguardVisible$1()) {
            KgdLogUtil.i("PictorialWallpaperHelper", "isKeyguardVisible false");
            return;
        }
        if (pictorialWallpaperHelper.mScreenLifecycle.getScreenState() != 2 && !bool.booleanValue()) {
            KgdLogUtil.i("PictorialWallpaperHelper", "isScreenOn false");
            return;
        }
        OplusKgdImmersiveController oplusKgdImmersiveController = pictorialWallpaperHelper.mImmersiveController;
        if (oplusKgdImmersiveController == null || oplusKgdImmersiveController.isImmersiveWallpaperState < 3) {
            PictorialWallpaperStatistic.statisticExposeStart(pictorialWallpaperHelper.mWallpaperInfo, SmoothTransitionController.isPanoramicAodEnable(pictorialWallpaperHelper.mContext));
        } else {
            KgdLogUtil.i("PictorialWallpaperHelper", "immersive state, return");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* renamed from: -$$Nest$mwallpaperChange, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m10265$$Nest$mwallpaperChange(com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper r6, java.util.List r7, boolean r8) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "wallpaperChange wallpapers = "
            r0.<init>(r1)
            int r1 = r7.size()
            r0.append(r1)
            java.lang.String r1 = ", updateViews = "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", isShowing = "
            r0.append(r1)
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r1 = r6.mKeyguardStateControllerImpl
            boolean r1 = r1.mShowing
            java.lang.String r2 = "PictorialWallpaperHelper"
            com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0.m(r2, r0, r1)
            com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader r0 = r6.mPictorialLoader
            r0.onWallpaperChange(r7)
            com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader r7 = r6.mPictorialLoader
            r0 = 0
            r7.setHasAlreadyFetchFromSlidePage(r0)
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r7 = r6.mKeyguardStateControllerImpl
            boolean r7 = r7.mShowing
            r1 = 1
            if (r7 != 0) goto L4d
            com.oplusos.systemui.common.feature.FeatureOption r7 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r7.getClass()
            boolean r7 = com.oplusos.systemui.common.feature.FeatureOption.isDragonfly()
            if (r7 != 0) goto L4d
            android.content.Context r7 = r6.mContext
            boolean r7 = com.oplus.systemui.aod.display.SmoothTransitionController.isPanoramicAodEnable(r7)
            if (r7 == 0) goto L4b
            goto L4d
        L4b:
            r7 = r0
            goto L4e
        L4d:
            r7 = r1
        L4e:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.util.concurrent.atomic.AtomicReference r4 = r6.mPendingSyncPictorialFileUri
            java.lang.Object r4 = r4.get()
            boolean r4 = r3.equals(r4)
            com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader r5 = r6.mPictorialLoader
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r5 = r5.getCurrentLockScreenWallpaperInfo()
            if (r5 != 0) goto L64
            r5 = r1
            goto L65
        L64:
            r5 = r0
        L65:
            if (r8 == 0) goto La6
            if (r7 != 0) goto L6d
            if (r4 != 0) goto L6d
            if (r5 == 0) goto La6
        L6d:
            if (r4 == 0) goto L87
            android.content.Context r7 = r6.mContext
            boolean r7 = com.oplus.systemui.aod.display.SmoothTransitionController.isPanoramicAodEnable(r7)
            if (r7 == 0) goto L87
            java.lang.String r7 = r6.mPanoramicAodOldFileUri
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L87
            com.android.keyguard.wallpaper.KeyguardWallpaperInfo r7 = r6.mWallpaperInfo
            java.lang.String r7 = extractFileUri(r7)
            r6.mPanoramicAodOldFileUri = r7
        L87:
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r7 = r6.mPictorialMediator
            boolean r7 = r7.mSkipLockScreenUpdateForCaptionClick
            if (r7 == 0) goto L94
            java.lang.String r6 = "wallpaperChange: skip lock screen update for caption click"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r2, r6)
            return
        L94:
            r6.setCurrentAndPreloadNext()
            com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader r7 = r6.mPictorialLoader
            r7.setHasAlreadyFetchFromSlidePage(r1)
            if (r4 == 0) goto Lbe
            java.util.concurrent.atomic.AtomicReference r6 = r6.mPendingSyncPictorialFileUri
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.compareAndSet(r3, r7)
            return
        La6:
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r7 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r7.getClass()
            boolean r7 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportOplusGLPictorial
            if (r7 == 0) goto Lbe
            boolean r7 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isKeepHeyTapPictorial
            if (r7 == 0) goto Lbe
            java.lang.String r7 = "setPictorialAppSwitching false"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r2, r7)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator r6 = r6.mPictorialMediator
            r6.setPictorialAppSwitching(r0)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.m10265$$Nest$mwallpaperChange(com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper, java.util.List, boolean):void");
    }

    public PictorialWallpaperHelper(Context context) {
        super(context);
        this.mPreloadChangeListeners = new ArrayList();
        this.mSaveBitmapLatchHashMap = new ConcurrentHashMap();
        this.mPendingSyncPictorialFileUri = new AtomicReference();
        this.mPictorialCacheKey = null;
        this.mHasWallpaperInit = false;
        this.mDisplayState = 0;
        this.mShouldUpdateUiWhenPanoramicAod = true;
        this.mScreenOffTime = 0L;
        this.mFoldSuppressUntilElapsed = 0L;
        this.mFoldDiscardGeneration = new AtomicInteger(0);
        this.mActiveObtainGeneration = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.mLastFoldState = -1;
        VarHandle.storeStoreFence();
        this.mStateChangedListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayStateListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = anonymousClass3;
        IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback = new IOplusKeyguardStyleServiceCallback() { // from class: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.4
            @Override // android.os.IInterface
            public IBinder asBinder() {
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
            @Override // com.oplus.keyguard.IOplusKeyguardStyleServiceCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onCall(java.lang.String r8, android.os.Bundle r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "onAODUiStateChanged"
                    boolean r0 = r0.equals(r8)
                    java.lang.String r1 = "onUiStateChanged"
                    if (r0 != 0) goto L14
                    boolean r0 = r1.equals(r8)
                    if (r0 != 0) goto L14
                    goto L8b
                L14:
                    if (r9 != 0) goto L18
                    goto L8b
                L18:
                    com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper r0 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.this
                    android.content.Context r0 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.access$400(r0)
                    boolean r0 = com.oplus.systemui.aod.display.SmoothTransitionController.isPanoramicAodEnable(r0)
                    if (r0 != 0) goto L25
                    goto L8b
                L25:
                    java.lang.String r0 = "shouldUpdateUi"
                    r2 = 1
                    boolean r0 = r9.getBoolean(r0, r2)
                    java.lang.String r3 = "uiState"
                    r4 = -1
                    int r9 = r9.getInt(r3, r4)
                    boolean r1 = r1.equals(r8)
                    r3 = 0
                    if (r1 == 0) goto L43
                    com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState r1 = com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE
                    r1 = 5
                    if (r9 != r1) goto L43
                    r1 = r2
                    goto L44
                L43:
                    r1 = r3
                L44:
                    boolean r4 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                    if (r4 == 0) goto L69
                    java.lang.String r4 = " state = "
                    java.lang.String r5 = " force = "
                    java.lang.String r6 = "shouldUpdateUi:"
                    java.lang.StringBuilder r9 = com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r6, r9, r4, r5, r0)
                    r9.append(r1)
                    java.lang.String r4 = " method = "
                    r9.append(r4)
                    r9.append(r8)
                    java.lang.String r8 = r9.toString()
                    java.lang.String r9 = "PictorialWallpaperHelper"
                    com.oplusos.keyguard.utils.KgdLogUtil.d(r9, r8)
                L69:
                    com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper r8 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.this
                    r8.mShouldUpdateUiWhenPanoramicAod = r0
                    com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper r8 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.this
                    if (r0 == 0) goto L79
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
                    com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.m10264$$Nest$mhandleStatisticExposeStart(r8, r7)
                    return
                L79:
                    r9 = 6
                    com.android.keyguard.wallpaper.KeyguardWallpaperInfo r8 = r8.mWallpaperInfo
                    com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperStatistic.statisticExposeEnd(r9, r8, r2)
                    com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper r7 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.this
                    int r8 = r7.mDisplayState
                    if (r8 != r2) goto L8b
                    java.lang.String r8 = "screen_off_p_aod"
                    r7.updateAndFetchWallpaper(r8, r3)
                L8b:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper.AnonymousClass4.onCall(java.lang.String, android.os.Bundle):void");
            }
        };
        this.mKssCallback = iOplusKeyguardStyleServiceCallback;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPictorialMediatorCallback = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPictorialStateWatcherObserver = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWallpaperObserver = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMonitorCallback = anonymousClass8;
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        this.mPictorialMediator = pictorialMediator;
        this.mPictorialLoader = pictorialMediator.getPictorialFactory().getPictorialLoader();
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateControllerImpl = (KeyguardStateControllerImpl) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
        pictorialMediator.registerCallback(anonymousClass5);
        this.mImmersiveController = (OplusKgdImmersiveController) ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKgdImmersiveController();
        ScreenLifecycle screenLifecycle = (ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class);
        this.mScreenLifecycle = screenLifecycle;
        screenLifecycle.mObservers.add(anonymousClass3);
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        this.mLastDisplayShortSide = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        ((ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class)).addCallback(this);
        PictorialStateWatcher.getInstance().addCallback((PictorialStateWatcher.Observer) anonymousClass6);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled()) {
            DeviceStateController.getInstance().addCallback(anonymousClass1);
        }
        PictorialWallpaperHelper$$ExternalSyntheticLambda1 pictorialWallpaperHelper$$ExternalSyntheticLambda1 = new PictorialWallpaperHelper$$ExternalSyntheticLambda1();
        pictorialWallpaperHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPictorialLoaderCallback = pictorialWallpaperHelper$$ExternalSyntheticLambda1;
        this.mPictorialLoader.setPictorialLoaderCallback(pictorialWallpaperHelper$$ExternalSyntheticLambda1);
        WallpaperChangeWatcher.getInstance().addCallback((WallpaperChangeWatcher.Observer) anonymousClass7);
        keyguardUpdateMonitor.registerCallback(this.mMonitorCallback);
        SmoothTransitionController.getInstance(context).registerSmoothTransitionCallback(iOplusKeyguardStyleServiceCallback, false, true);
        AODDisplayUtil.getInstance(this.mContext).registerOplusDisplayStateListener(anonymousClass2);
    }

    public static String extractFileUri(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        Uri fileUri;
        if (!(keyguardWallpaperInfo instanceof PictorialWallpaperInfo) || (fileUri = ((PictorialWallpaperInfo) keyguardWallpaperInfo).getFileUri()) == null) {
            return null;
        }
        return fileUri.toString();
    }

    private String getCurrentSourceKey() {
        PictorialWallpaperInfo currentLockScreenWallpaperInfo = this.mPictorialLoader.getCurrentLockScreenWallpaperInfo();
        if (currentLockScreenWallpaperInfo != null) {
            return currentLockScreenWallpaperInfo.getImageId();
        }
        return null;
    }

    public static PictorialWallpaperHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (PictorialWallpaperHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new PictorialWallpaperHelper(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void clearWallpapers() {
        this.mPictorialLoader.clearWallpapers();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final Bitmap copyWallpaperBitmapSafely() {
        synchronized (this.wallpaperLock) {
            try {
                Drawable wallpaper = this.mPictorialLoader.getWallpaper(this.mContext);
                String currentSourceKey = getCurrentSourceKey();
                if (wallpaper == null) {
                    if (currentSourceKey != null && currentSourceKey.equals(this.mPictorialCacheKey)) {
                        KgdLogUtil.i("PictorialWallpaperHelper", "read fileCacheBitmap");
                        Bitmap pictorialBitmap = OplusWallpaperBitmapUtil.readPictorialBitmap(this.mContext);
                        if (pictorialBitmap != null && pictorialBitmap.getConfig() != null) {
                            return pictorialBitmap.copy(pictorialBitmap.getConfig(), pictorialBitmap.isMutable());
                        }
                    }
                    return null;
                }
                if (!(wallpaper instanceof BitmapDrawable)) {
                    return null;
                }
                Bitmap bitmap = ((BitmapDrawable) wallpaper).getBitmap();
                if (bitmap != null && !bitmap.isRecycled() && bitmap.getConfig() != null) {
                    if (!this.mHasWallpaperInit) {
                        savePictorialBitmap(bitmap, currentSourceKey);
                        this.mHasWallpaperInit = true;
                    }
                    return bitmap.copy(bitmap.getConfig(), bitmap.isMutable());
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void disable(BaseWallpaperHelper baseWallpaperHelper) {
        this.mPictorialLoader.setEnable(false);
        releaseDrawableAndInfo();
        this.mPictorialLoader.disable();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void enable(BaseWallpaperHelper baseWallpaperHelper) {
        this.mPictorialLoader.setEnable(true);
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportOtherPictorial) {
            setCurrentAndPreloadNext();
        } else {
            if (this.mPictorialMediator.mPictorialAppSwitching) {
                return;
            }
            setCurrentAndPreloadNext();
        }
    }

    public PictorialLoader getPictorialLoader() {
        return this.mPictorialLoader;
    }

    public PictorialSpaceBean getPictorialSpaceBean() {
        return null;
    }

    public Drawable getPreloadWallpaper() {
        if (isEnable()) {
            return this.mPictorialLoader.getPreloadWallpaper(this.mContext);
        }
        return null;
    }

    public PictorialWallpaperInfo getPreloadWallpaperInfo() {
        return this.mPictorialLoader.getCurrentPreloadWallpaperInfo();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public Drawable getWallpaper() {
        Drawable wallpaper;
        if (!isEnableLockScreen()) {
            KgdLogUtil.i("PictorialWallpaperHelper", "getWallpaper fail,sine PictorialLoader isEnableLockScreen is false");
            return null;
        }
        synchronized (this.wallpaperLock) {
            wallpaper = this.mPictorialLoader.getWallpaper(this.mContext);
        }
        return wallpaper;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public KeyguardWallpaperInfo getWallpaperInfo() {
        return this.mPictorialLoader.getCurrentLockScreenWallpaperInfo();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void hide() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = this.mKeyguardStateControllerImpl;
        boolean z = keyguardStateControllerImpl != null && keyguardStateControllerImpl.mShowing;
        boolean zIsPanoramicAodEnable = SmoothTransitionController.isPanoramicAodEnable(this.mContext);
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(" isPanoramicAod : ", "PictorialWallpaperHelper", new StringBuilder("hide, isKeyguardHiding : "), !z, zIsPanoramicAodEnable);
        if (!z) {
            this.mHasFetchWallpaperWhenKeyguardShow = false;
            releaseDrawableAndInfo();
        }
        KeyguardStateControllerImpl keyguardStateControllerImpl2 = this.mKeyguardStateControllerImpl;
        if (keyguardStateControllerImpl2 == null || !keyguardStateControllerImpl2.mShowing) {
            PictorialWallpaperStatistic.statisticExposeEnd(1, this.mWallpaperInfo, zIsPanoramicAodEnable);
        } else {
            PictorialWallpaperStatistic.statisticExposeEnd(5, this.mWallpaperInfo, zIsPanoramicAodEnable);
        }
        if (SmoothTransitionController.isPanoramicAodEnable(this.mContext) && !this.mUpdateMonitor.mKeyguardOccluded && PictorialWallpaperStatistic.isCurrentWallpaperExposedWhenPanoramicAod(this.mWallpaperInfo)) {
            updateAndFetchWallpaper("keyguard_hide", false);
        }
    }

    public final boolean isEnable() {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        PictorialMediator pictorialMediator = this.mPictorialMediator;
        return (pictorialMediator.isMainSwitchOn() || pictorialMediator.isMainSwitchOffAndCanLeftSwipe()) && KeyguardUpdateMonitor.getCurrentUser() == 0 && (keyguardUpdateMonitor = this.mUpdateMonitor) != null && keyguardUpdateMonitor.mUserManager.isUserUnlocked(0) && keyguardUpdateMonitor.mDeviceProvisioned;
    }

    public final boolean isEnableLockScreen() {
        return this.mPictorialLoader.isEnableLockScreen(this.mContext);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        int iMin = Math.min(configuration.windowConfiguration.getBounds().width(), configuration.windowConfiguration.getBounds().height());
        if (iMin <= 0 || iMin == this.mLastDisplayShortSide) {
            return;
        }
        KgdLogUtil.i("PictorialWallpaperHelper", "onConfigChanged display short side: " + this.mLastDisplayShortSide + " -> " + iMin);
        this.mLastDisplayShortSide = iMin;
        if (isEnableLockScreen()) {
            this.mPictorialLoader.updateCurrentWallpaper(this.mContext);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void onKeyguardDone() {
        releaseDrawableAndInfo();
        this.mPictorialLoader.releasePreloadCache();
        this.mPictorialLoader.releaseDrawableCache();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void onSimStateChange(int i) {
        if (i == 5) {
            setCurrentAndPreloadNext();
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper, com.oplus.systemui.keyguard.wallpaper.OnWallpaperChangeListener
    public final void onWallpaperChange(int i) {
        super.onWallpaperChange(i);
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportOplusGLPictorial && KeyguardFeatureOption.isKeepHeyTapPictorial) {
            KgdLogUtil.i("PictorialWallpaperHelper", "setPictorialAppSwitching false");
            this.mPictorialMediator.setPictorialAppSwitching(false);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void releaseDrawable() {
        PictorialWallpaperHelper$$ExternalSyntheticLambda2 pictorialWallpaperHelper$$ExternalSyntheticLambda2 = new PictorialWallpaperHelper$$ExternalSyntheticLambda2(0);
        pictorialWallpaperHelper$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        PictorialUtils.runOnWorkThread(pictorialWallpaperHelper$$ExternalSyntheticLambda2);
    }

    public final void releaseDrawableAndInfo() {
        this.mPanoramicAodOldFileUri = null;
        synchronized (this.wallpaperLock) {
            this.mPictorialLoader.releaseDrawableAndInfo();
        }
    }

    public final void savePictorialBitmap(Bitmap bitmap, String str) {
        if (str == null || str.isEmpty() || str.equals(this.mPictorialCacheKey)) {
            return;
        }
        this.mPictorialCacheKey = str;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mSaveBitmapLatchHashMap.put(str, countDownLatch);
        PictorialWallpaperHelper$$ExternalSyntheticLambda0 pictorialWallpaperHelper$$ExternalSyntheticLambda0 = new PictorialWallpaperHelper$$ExternalSyntheticLambda0();
        pictorialWallpaperHelper$$ExternalSyntheticLambda0.f$0 = this;
        pictorialWallpaperHelper$$ExternalSyntheticLambda0.f$1 = bitmap;
        pictorialWallpaperHelper$$ExternalSyntheticLambda0.f$2 = countDownLatch;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.runOnIOThread(pictorialWallpaperHelper$$ExternalSyntheticLambda0);
    }

    public final void setCurrentAndPreloadNext() {
        ScreenLifecycle screenLifecycle;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isLihgtOsLowLevel() && (screenLifecycle = this.mScreenLifecycle) != null && screenLifecycle.getScreenState() == 2 && this.mScreenOffTime > 0 && this.mPictorialMediator.mIsLastDrawBitmapFromPictorial) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mScreenOffTime;
            if (jCurrentTimeMillis < 3000) {
                KgdLogUtil.i("PictorialWallpaperHelper", "[RapidScreen] setCurrentAndPreloadNext: rapid screen on/off detected, timeSinceScreenOff=" + jCurrentTimeMillis + "ms, screen is ON, block wallpaper refresh to avoid flickering");
                return;
            }
        }
        this.mPictorialLoader.updateCurrentWallpaper(this.mContext);
        if (SmoothTransitionController.isPanoramicAodEnable(this.mContext)) {
            return;
        }
        this.mPictorialLoader.updateNextWallpaper(this.mContext);
    }

    public void setPreloadWallpaperChangeListener(IPictorialPreloadListener iPictorialPreloadListener) {
        if (this.mPreloadChangeListeners.contains(iPictorialPreloadListener)) {
            return;
        }
        this.mPreloadChangeListeners.add(iPictorialPreloadListener);
        this.mPictorialLoader.setPreloadWallpaperChangeListener(iPictorialPreloadListener);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final void show() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = this.mKeyguardStateControllerImpl;
        boolean z = keyguardStateControllerImpl != null && keyguardStateControllerImpl.mShowing;
        boolean z2 = (this.mUpdateMonitor == null || this.mScreenLifecycle.getScreenState() == 2) ? false : true;
        boolean z3 = this.mPictorialLoader.getCurrentLockScreenWallpaperInfo() == null;
        boolean zIsPanoramicAodEnable = SmoothTransitionController.isPanoramicAodEnable(this.mContext);
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("show, keyguardShow : ", ", infoIsNull : ", ", isScreenOff : ", z, z3);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isPanoramicAod : ", ", isPictorialAppSwitching:", sbM, z2, zIsPanoramicAodEnable);
        PictorialMediator pictorialMediator = this.mPictorialMediator;
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("PictorialWallpaperHelper", sbM, pictorialMediator.mPictorialAppSwitching);
        if (z && z3 && !z2 && !zIsPanoramicAodEnable && pictorialMediator.isAutoPlaySwitchOn()) {
            this.mHasFetchWallpaperWhenKeyguardShow = true;
            updateAndFetchWallpaper("keyguard_show", false);
        }
    }

    public final void showWallpaperAddRotaDialog(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.mPictorialLoader.showWallpaperAddRotaDialog(this.mContext, drawable);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final int type() {
        return 1;
    }

    public final void updateAndFetchWallpaper(String str, boolean z) {
        if (isEnable()) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("PictorialWallpaperHelper", "updateAndFetchWallpaper: cur=" + z + " r=" + str);
            }
            this.mActiveObtainGeneration = this.mFoldDiscardGeneration.get();
            if (z) {
                setCurrentAndPreloadNext();
            }
            boolean zIsPanoramicAodEnable = SmoothTransitionController.isPanoramicAodEnable(this.mContext);
            PictorialMediator pictorialMediator = this.mPictorialMediator;
            if (zIsPanoramicAodEnable) {
                pictorialMediator.obtainPictorialWallpaper(str, null, true, true, true);
            } else {
                pictorialMediator.obtainPictorialWallpaper(str, null, true, true, false);
            }
            this.mPictorialLoader.setHasAlreadyFetchFromSlidePage(false);
        }
    }

    public final void updateCurrentPreloadWallpaper() {
        this.mPictorialLoader.updateCurrentPreloadWallpaper(this.mContext);
    }

    public final void updateWelcomeWallpaper() {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialWallpaperHelper", "updateWelcomeWallpaper");
        }
        this.mPictorialLoader.updateWelcomePreloadWallpaper(this.mContext);
    }

    public final void writePictorialFileUriAsync(String str) {
        if (TextUtils.isEmpty(str) || !isEnableLockScreen() || TextUtils.equals(str, this.mLastSyncedPictorialFileUri)) {
            return;
        }
        PictorialWallpaperHelper$$ExternalSyntheticLambda3 pictorialWallpaperHelper$$ExternalSyntheticLambda3 = new PictorialWallpaperHelper$$ExternalSyntheticLambda3();
        pictorialWallpaperHelper$$ExternalSyntheticLambda3.f$0 = this;
        pictorialWallpaperHelper$$ExternalSyntheticLambda3.f$1 = str;
        VarHandle.storeStoreFence();
        PictorialUtils.runOnWorkThread(pictorialWallpaperHelper$$ExternalSyntheticLambda3);
    }
}
