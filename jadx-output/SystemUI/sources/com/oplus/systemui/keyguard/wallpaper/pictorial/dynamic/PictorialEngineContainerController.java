package com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.os.Handler;
import android.os.Looper;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.base.HostCallback;
import com.android.keyguard.base.OplusKeyguardCtrl;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PictorialEngineContainerController implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PictorialEngineContainerController";
    private final ConfigurationController configurationController;
    private final DumpManager dumpManager;
    private final ActivityStarter mActivityStarter;
    public boolean mBouncerShow;
    private final Context mContext;
    public float mCurrentProcessY;
    public int mDensity;
    private String mFileUnzipUri;
    private Handler mHandler;
    private final HostCallback mHostCallback;
    public boolean mIsQsExpanded;
    private final KeyguardStateController mKeyguardStateControllerImpl;
    private final StatusBarKeyguardViewManager.KeyguardViewManagerCallback mKeyguardViewManagerCallback;
    public int mLastFlipFont;
    private String mLastLocale;
    public volatile boolean mLoadOplusKeyguardSuccess;
    private final KeyguardUpdateMonitorCallback mMonitorCallback;
    private volatile OplusKeyguardCtrl mOplusKeyguard;
    private final PictorialEngineContainer mPictorialEngineContainer;
    private final PictorialMediator mPictorialMediator;
    private PictorialPluginManager mPictorialPluginManager;
    public boolean mReloadOplusKeyguardLater;
    private Runnable mReloadOplusKeyguardTask;
    private final ScreenLifecycle.Observer mScreenObserver;
    private final StatusBarStateController.StateListener mStateListener;
    public int mStatusBarState;
    private final KeyguardUpdateMonitor mUpdateMonitor;
    public boolean mUserSwitching;
    public int mViewFlag;
    private ViewMediatorCallback mViewMediatorCallback;
    private final WakefulnessLifecycle.Observer mWakefulnessObserver;
    private final Lazy statusBarKeyguardViewManagerLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PictorialEngineContainerController(Context context, PictorialEngineContainer pictorialEngineContainer, ConfigurationController configurationController, Lazy lazy, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, ActivityStarter activityStarter, PictorialMediator pictorialMediator, DumpManager dumpManager) {
        this.mContext = context;
        this.mPictorialEngineContainer = pictorialEngineContainer;
        this.configurationController = configurationController;
        this.statusBarKeyguardViewManagerLazy = lazy;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateControllerImpl = keyguardStateController;
        this.mActivityStarter = activityStarter;
        this.mPictorialMediator = pictorialMediator;
        this.dumpManager = dumpManager;
        this.mLastLocale = "";
        PictorialEngineContainerController$mReloadOplusKeyguardTask$1 pictorialEngineContainerController$mReloadOplusKeyguardTask$1 = new PictorialEngineContainerController$mReloadOplusKeyguardTask$1();
        pictorialEngineContainerController$mReloadOplusKeyguardTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mReloadOplusKeyguardTask = pictorialEngineContainerController$mReloadOplusKeyguardTask$1;
        this.mStatusBarState = 1;
        Configuration configuration = context.getResources().getConfiguration();
        if ((configuration != null ? configuration.getLocales() : null) != null) {
            this.mLastLocale = configuration.getLocales().toLanguageTags();
        }
        if (configuration != null) {
            this.mDensity = configuration.densityDpi;
            this.mLastFlipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
        }
        this.mPictorialPluginManager = new PictorialPluginManager(context);
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.mHandler = new Handler(looperMyLooper);
        }
        pictorialEngineContainer.setMPictorialEngineContainerController(this);
        pictorialMediator.setPictorialEngineContainer(pictorialEngineContainer);
        dumpManager.registerDumpable(this);
        PictorialEngineContainerController$mScreenObserver$1 pictorialEngineContainerController$mScreenObserver$1 = new PictorialEngineContainerController$mScreenObserver$1();
        pictorialEngineContainerController$mScreenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = pictorialEngineContainerController$mScreenObserver$1;
        PictorialEngineContainerController$mWakefulnessObserver$1 pictorialEngineContainerController$mWakefulnessObserver$1 = new PictorialEngineContainerController$mWakefulnessObserver$1();
        pictorialEngineContainerController$mWakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = pictorialEngineContainerController$mWakefulnessObserver$1;
        PictorialEngineContainerController$mMonitorCallback$1 pictorialEngineContainerController$mMonitorCallback$1 = new PictorialEngineContainerController$mMonitorCallback$1();
        pictorialEngineContainerController$mMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMonitorCallback = pictorialEngineContainerController$mMonitorCallback$1;
        PictorialEngineContainerController$mStateListener$1 pictorialEngineContainerController$mStateListener$1 = new PictorialEngineContainerController$mStateListener$1();
        pictorialEngineContainerController$mStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateListener = pictorialEngineContainerController$mStateListener$1;
        PictorialEngineContainerController$mKeyguardViewManagerCallback$1 pictorialEngineContainerController$mKeyguardViewManagerCallback$1 = new PictorialEngineContainerController$mKeyguardViewManagerCallback$1();
        pictorialEngineContainerController$mKeyguardViewManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardViewManagerCallback = pictorialEngineContainerController$mKeyguardViewManagerCallback$1;
        PictorialEngineContainerController$mHostCallback$1 pictorialEngineContainerController$mHostCallback$1 = new PictorialEngineContainerController$mHostCallback$1();
        pictorialEngineContainerController$mHostCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHostCallback = pictorialEngineContainerController$mHostCallback$1;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusKeyguardCtrl oplusKeyguardCtrl = this.mOplusKeyguard;
        Object feverExeData = oplusKeyguardCtrl != null ? oplusKeyguardCtrl.getFeverExeData() : null;
        printWriter.println("PictorialEngineContainerController:");
        printWriter.println("  mLoadOplusKeyguardSuccess=" + this.mLoadOplusKeyguardSuccess);
        printWriter.println("  mOplusKeyguard=" + oplusKeyguardCtrl);
        printWriter.println("  enginePlugin=" + (oplusKeyguardCtrl != null ? oplusKeyguardCtrl.getEnginePlugin() : null));
        printWriter.println("  getFeverExeData=" + feverExeData);
    }

    public final ConfigurationController getConfigurationController() {
        return this.configurationController;
    }

    public final ActivityStarter getMActivityStarter() {
        return this.mActivityStarter;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final String getMFileUnzipUri() {
        return this.mFileUnzipUri;
    }

    public final KeyguardStateController getMKeyguardStateControllerImpl() {
        return this.mKeyguardStateControllerImpl;
    }

    public final PictorialEngineContainer getMPictorialEngineContainer() {
        return this.mPictorialEngineContainer;
    }

    public final PictorialMediator getMPictorialMediator() {
        return this.mPictorialMediator;
    }

    public final KeyguardUpdateMonitor getMUpdateMonitor() {
        return this.mUpdateMonitor;
    }

    public final Lazy getStatusBarKeyguardViewManagerLazy() {
        return this.statusBarKeyguardViewManagerLazy;
    }

    public final void onConfigChanged(Configuration configuration) {
        if (configuration.getLocales() != null) {
            String languageTags = configuration.getLocales().toLanguageTags();
            KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("onConfigurationChanged, locale = ", languageTags, ", mLastLocale= ", this.mLastLocale, TAG);
            if (!Intrinsics.areEqual(languageTags, this.mLastLocale)) {
                reloadOplusKeyguard();
            }
            this.mLastLocale = languageTags;
        }
        int flipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
        int i = configuration.densityDpi;
        int i2 = this.mLastFlipFont;
        int i3 = this.mDensity;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onConfigurationChanged. font = ", flipFont, i2, ", mLastFlipFont = ", ", density = ");
        sbM.append(i);
        sbM.append(", mDensity = ");
        sbM.append(i3);
        KgdLogUtil.i(TAG, sbM.toString());
        reloadOplusKeyguard();
        if (flipFont != this.mLastFlipFont) {
            this.mLastFlipFont = flipFont;
        }
        if (this.mDensity != i) {
            this.mDensity = i;
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onConfigurationChanged mDensity != density isKeyguardVisible:", TAG, this.mUpdateMonitor.isKeyguardVisible$1());
            if (!this.mUpdateMonitor.isKeyguardVisible$1()) {
                this.mReloadOplusKeyguardLater = true;
                return;
            }
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mReloadOplusKeyguardTask);
            }
            Handler handler2 = this.mHandler;
            if (handler2 != null) {
                handler2.postDelayed(this.mReloadOplusKeyguardTask, 100L);
            }
        }
    }

    public final void onViewAttached() {
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(this.mScreenObserver);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(this.mWakefulnessObserver);
        ((StatusBarStateControllerImpl) ((SysuiStatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class))).addCallback(this.mStateListener, 2);
        this.mUpdateMonitor.registerCallback(this.mMonitorCallback);
        ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).addCallback(this.mKeyguardViewManagerCallback);
    }

    public final void onViewDetached() {
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).removeObserver(this.mScreenObserver);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).removeObserver(this.mWakefulnessObserver);
        this.mUpdateMonitor.removeCallback(this.mMonitorCallback);
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get();
        statusBarKeyguardViewManager.mCallbacks.remove(this.mKeyguardViewManagerCallback);
    }

    public final void onVisibilityChange(boolean z) {
        if (this.mOplusKeyguard == null || this.mPictorialEngineContainer.getMOplusKeyguardView() == null) {
            return;
        }
        OlockStateUtil$$ExternalSyntheticOutline0.m("onVisibilityChange show = ", ", ", TAG, z, this.mUpdateMonitor.isKeyguardVisible$1());
        if (z && this.mUpdateMonitor.isKeyguardVisible$1()) {
            OplusKeyguardCtrl oplusKeyguardCtrl = this.mOplusKeyguard;
            if (oplusKeyguardCtrl != null) {
                oplusKeyguardCtrl.reset();
                return;
            }
            return;
        }
        OplusKeyguardCtrl oplusKeyguardCtrl2 = this.mOplusKeyguard;
        if (oplusKeyguardCtrl2 != null) {
            oplusKeyguardCtrl2.onRemoveWhenDouble();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void reloadOplusKeyguard() {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainerController.reloadOplusKeyguard():void");
    }

    public final void setMFileUnzipUri(String str) {
        this.mFileUnzipUri = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r0
  0x001b: PHI (r0v9 float) = (r0v5 float), (r0v6 float) binds: [B:10:0x0019, B:13:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProcessY(float r3) {
        /*
            r2 = this;
            com.android.keyguard.base.OplusKeyguardCtrl r0 = r2.mOplusKeyguard
            if (r0 == 0) goto L36
            com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainer r0 = r2.mPictorialEngineContainer
            android.view.View r0 = r0.getMOplusKeyguardView()
            if (r0 == 0) goto L36
            com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainer r0 = r2.mPictorialEngineContainer
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L15
            goto L30
        L15:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1d
        L1b:
            r3 = r0
            goto L23
        L1d:
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L23
            goto L1b
        L23:
            com.oplus.keyguard.utils.KeyguardUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            float r1 = r2.mCurrentProcessY
            r0.getClass()
            boolean r0 = com.oplus.keyguard.utils.KeyguardUtils.Companion.isFloatEqual(r3, r1)
            if (r0 == 0) goto L31
        L30:
            return
        L31:
            r2.mCurrentProcessY = r3
            r2.showOrHideOplusKeyguard()
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainerController.setProcessY(float):void");
    }

    public final void setViewFlag(int i) {
        this.mViewFlag = i;
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "setViewFlag flag = ", TAG);
        if ((this.mViewFlag & 4) != 0) {
            this.mPictorialEngineContainer.setLayerType(1, null);
        }
    }

    public final void setVisibility(int i) {
        if (this.mLoadOplusKeyguardSuccess && this.mUpdateMonitor.isKeyguardVisible$1()) {
            this.mPictorialEngineContainer.setVisibility(i);
        } else {
            this.mPictorialEngineContainer.setVisibility(8);
        }
    }

    public final void showOrHideOplusKeyguard() {
        if (this.mOplusKeyguard == null || this.mPictorialEngineContainer.getMOplusKeyguardView() == null) {
            return;
        }
        boolean zIsKeyguardVisible$1 = this.mUpdateMonitor.isKeyguardVisible$1();
        int i = this.mStatusBarState;
        boolean z = !this.mBouncerShow;
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        float f = this.mCurrentProcessY;
        companion.getClass();
        boolean zIsFloatEqual = KeyguardUtils.Companion.isFloatEqual(f, 1.0f);
        boolean z2 = ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() == 2;
        boolean z3 = !this.mIsQsExpanded;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("isNeedShow , mUpdateMonitor.isKeyguardVisible() = ", i, ", mStatusBarState = ", ", !mBouncerShow = ", zIsKeyguardVisible$1);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", KeyguardUtils.isFloatEqual(mCurrentProcessY, 1f) = ", ", mUpdateMonitor.isScreenOn() = ", sbM, z, zIsFloatEqual);
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", !mIsQsExpanded = ", TAG, sbM, z2, z3);
        if (!this.mUpdateMonitor.isKeyguardVisible$1() || this.mStatusBarState != 1 || this.mBouncerShow || this.mUserSwitching || ((KeyguardStateControllerImpl) this.mKeyguardStateControllerImpl).mKeyguardGoingAway || !KeyguardUtils.Companion.isFloatEqual(this.mCurrentProcessY, 1.0f) || ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() != 2 || this.mIsQsExpanded) {
            KgdLogUtil.i(TAG, "hide");
            OplusKeyguardCtrl oplusKeyguardCtrl = this.mOplusKeyguard;
            if (oplusKeyguardCtrl != null) {
                oplusKeyguardCtrl.hide();
                return;
            }
            return;
        }
        KgdLogUtil.i(TAG, "show");
        OplusKeyguardCtrl oplusKeyguardCtrl2 = this.mOplusKeyguard;
        if (oplusKeyguardCtrl2 != null) {
            oplusKeyguardCtrl2.show();
        }
    }
}
