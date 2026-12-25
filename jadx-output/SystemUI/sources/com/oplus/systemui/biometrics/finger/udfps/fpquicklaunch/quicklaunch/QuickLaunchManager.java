package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.WindowManager;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchContainer;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.ToolTipsController;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplus.systemui.qs.observer.SimpleModeObserver;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.observer.FocusModeSettingsObserver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QuickLaunchManager implements IReinitializeCallback, OplusBiometricAuthControllerEx.IFpSizeCallback {
    public static final Companion Companion = new Companion();
    public static final String TAG = "QuickLaunchManager";
    private static volatile QuickLaunchManager instance;
    public static boolean mIsSimpleMode;
    private static String mTopPkgName;
    private static PowerManager powerManager;
    public boolean alreadySentFastGlidedDelay;
    private final Context context;
    private final QuickLaunchManager$eventListener$1 eventListener;
    private final Lazy keyguardStateController$delegate;
    private final Lazy launcherApps$delegate;
    private final Lazy lp$delegate;
    public boolean mKeyguardOccluded;
    private final QuickLaunchManager$mSimpleModeObserver$1 mSimpleModeObserver;
    private QuickLaunchContainer quickLaunchView;
    private final List<IReinitializeCallback> reInitCallback;
    private final Handler uiHandler;
    private final Lazy updateMonitor$delegate;
    private final QuickLaunchManager$updateMonitorCallback$1 updateMonitorCallback;
    private final QuickLaunchManager$wakefulnessObserver$1 wakefulnessObserver;
    private final Lazy windowManager$delegate;
    public boolean windowShowing;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentName componentName;
            Configuration configuration;
            switch (this.$r8$classId) {
                case 0:
                    QuickLaunchManager quickLaunchManager = (QuickLaunchManager) this.this$0;
                    quickLaunchManager.mKeyguardOccluded = ((KeyguardStateControllerImpl) quickLaunchManager.getKeyguardStateController()).mOccluded;
                    ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(((QuickLaunchManager) this.this$0).wakefulnessObserver);
                    ((QuickLaunchManager) this.this$0).getUpdateMonitor().registerCallback(((QuickLaunchManager) this.this$0).updateMonitorCallback);
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().addFpSizeCallback((QuickLaunchManager) this.this$0);
                    ((QuickLaunchManager) this.this$0).mSimpleModeObserver.registerForUserSwitch(((QuickLaunchManager) this.this$0).getContext(), -1, false);
                    break;
                case 1:
                    QuickLaunchContainer quickLaunchContainer = ((QuickLaunchManager) this.this$0).quickLaunchView;
                    quickLaunchContainer.getClass();
                    quickLaunchContainer.updateItemsAttr();
                    break;
                case 2:
                    QuickLaunchContainer quickLaunchContainer2 = ((QuickLaunchManager) this.this$0).quickLaunchView;
                    quickLaunchContainer2.getClass();
                    quickLaunchContainer2.startLongPressAnim$1();
                    break;
                case 3:
                    ((QuickLaunchManager) this.this$0).unregisterInputEvent(false);
                    break;
                case 4:
                    ActivityManager.RunningTaskInfo topPackageTaskInfo = KeyguardUtils.Companion.getTopPackageTaskInfo(((QuickLaunchManager) this.this$0).getContext());
                    String packageName = null;
                    Integer numValueOf = (topPackageTaskInfo == null || (configuration = topPackageTaskInfo.configuration) == null) ? null : Integer.valueOf(configuration.orientation);
                    WindowManager windowManager = ((QuickLaunchManager) this.this$0).getWindowManager();
                    windowManager.getClass();
                    int rotation = windowManager.getDefaultDisplay().getRotation();
                    if (numValueOf != null && numValueOf.intValue() == 2 && rotation != 0) {
                        if (topPackageTaskInfo != null && (componentName = topPackageTaskInfo.topActivity) != null) {
                            packageName = componentName.getPackageName();
                        }
                        QuickLaunchManager.mTopPkgName = packageName;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            String str = QuickLaunchManager.mTopPkgName;
                            StringBuilder sb = new StringBuilder("onStartedGoingToSleep orientation=");
                            sb.append(numValueOf);
                            sb.append(", mScreenRotation=");
                            sb.append(rotation);
                            sb.append(", mTopPkgName=");
                            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "QuickLaunchManager-->", "SystemUi--Keyguard", sb);
                            break;
                        }
                    } else if (!((KeyguardStateControllerImpl) ((QuickLaunchManager) this.this$0).getKeyguardStateController()).mShowing) {
                        QuickLaunchManager.mTopPkgName = null;
                        break;
                    }
                    break;
                default:
                    ((Function0) this.this$0).invoke();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final QuickLaunchManager getInstance(Context context) {
            QuickLaunchManager quickLaunchManager;
            QuickLaunchManager quickLaunchManager2 = QuickLaunchManager.instance;
            if (quickLaunchManager2 != null) {
                return quickLaunchManager2;
            }
            synchronized (QuickLaunchManager.class) {
                quickLaunchManager = QuickLaunchManager.instance;
                if (quickLaunchManager == null) {
                    quickLaunchManager = new QuickLaunchManager(context);
                    QuickLaunchManager.instance = quickLaunchManager;
                    QuickLaunchManager.powerManager = (PowerManager) context.getSystemService("power");
                }
            }
            return quickLaunchManager;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$removeReinitializeCallback$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C20281 implements Predicate {
        public /* synthetic */ IReinitializeCallback $callback;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return ((IReinitializeCallback) obj) == this.$callback;
        }
    }

    /* renamed from: $r8$lambda$0eRJr_Wd42UncYTY-qFuSNvAYRs, reason: not valid java name */
    public static WindowManager m10164$r8$lambda$0eRJr_Wd42UncYTYqFuSNvAYRs(QuickLaunchManager quickLaunchManager) {
        return (WindowManager) quickLaunchManager.context.getSystemService("window");
    }

    /* renamed from: $r8$lambda$BeD4o2Ge0iyCkdU_-Z9NAob6ABU, reason: not valid java name */
    public static Unit m10165$r8$lambda$BeD4o2Ge0iyCkdU_Z9NAob6ABU(QuickLaunchManager quickLaunchManager) {
        quickLaunchManager.initQuickLaunchWindowIfNeed();
        QuickLaunchContainer quickLaunchContainer = quickLaunchManager.quickLaunchView;
        if (quickLaunchContainer != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("notifyFingerprintAuthSuccess isTouchDown=", "QuickLaunchManager-->", "SystemUi--Keyguard", quickLaunchContainer.getTouchDownOrMove());
            }
            quickLaunchManager.removeAllMessages();
            boolean z = quickLaunchContainer.isFastGlided;
            Handler handler = quickLaunchManager.uiHandler;
            if (z) {
                FlavorOneFeatureOption.INSTANCE.getClass();
                handler.sendEmptyMessageDelayed(102, FlavorOneFeatureOption.isFlavorOneDevice() ? 250L : 0L);
            } else {
                handler.sendMessageDelayed(handler.obtainMessage(102), 600L);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$gPJcrVaSz-d31dJbSvZ9LpQH26s, reason: not valid java name */
    public static Unit m10166$r8$lambda$gPJcrVaSzd31dJbSvZ9LpQH26s(QuickLaunchManager quickLaunchManager, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            QuickLaunchContainer quickLaunchContainer = quickLaunchManager.quickLaunchView;
            Boolean boolValueOf = quickLaunchContainer != null ? Boolean.valueOf(quickLaunchContainer.getTouchDownOrMove()) : null;
            Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat("unregisterInputEvent touchDownOrMove=" + boolValueOf + ", isKeyguardShowing=" + ((KeyguardStateControllerImpl) quickLaunchManager.getKeyguardStateController()).mShowing));
        }
        QuickLaunchContainer quickLaunchContainer2 = quickLaunchManager.quickLaunchView;
        quickLaunchContainer2.getClass();
        if ((!quickLaunchContainer2.getTouchDownOrMove() && !((KeyguardStateControllerImpl) quickLaunchManager.getKeyguardStateController()).mShowing) || z) {
            InputEventHelper.INSTANCE.unregisterKgdInputReceiver(z);
            quickLaunchManager.updateWindowVisibility(false);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$lYs-LCAzIhYbYAAfIO_NaObvCPQ, reason: not valid java name */
    public static Unit m10167$r8$lambda$lYsLCAzIhYbYAAfIO_NaObvCPQ(QuickLaunchManager quickLaunchManager) {
        if (((KeyguardStateControllerImpl) quickLaunchManager.getKeyguardStateController()).mShowing) {
            quickLaunchManager.initQuickLaunchWindowIfNeed();
            quickLaunchManager.updateWindowVisibility(false);
            quickLaunchManager.displayQuickLaunchTips();
        }
        return Unit.INSTANCE;
    }

    public static LauncherApps $r8$lambda$lglQrqNcgfoHnDpGigr4bfDdZkQ(QuickLaunchManager quickLaunchManager) {
        return (LauncherApps) quickLaunchManager.context.getSystemService(LauncherApps.class);
    }

    /* renamed from: $r8$lambda$rz6a2-oRcNfMTCk5FwsGkshopEM, reason: not valid java name */
    public static WindowManager.LayoutParams m10168$r8$lambda$rz6a2oRcNfMTCk5FwsGkshopEM(QuickLaunchManager quickLaunchManager) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.x = 0;
        layoutParams.y = 0;
        ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
        layoutParams.width = companion.getInstance(quickLaunchManager.context).getBaseDisplayWidth();
        layoutParams.height = companion.getInstance(quickLaunchManager.context).getBaseDisplayHeight();
        layoutParams.gravity = 81;
        layoutParams.format = -2;
        layoutParams.windowAnimations = -1;
        layoutParams.flags = (layoutParams.flags | 1848) & (-16777217);
        layoutParams.screenOrientation = 1;
        layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_END_EVENT;
        layoutParams.setTitle("KeyguardQuickLaunchView");
        layoutParams.privateFlags = 16;
        return layoutParams;
    }

    /* JADX WARN: Type inference failed for: r3v14, types: [com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$mSimpleModeObserver$1] */
    public QuickLaunchManager(Context context) {
        this.context = context;
        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(2);
        quickLaunchManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lp$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchManager$$ExternalSyntheticLambda0);
        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda02 = new QuickLaunchManager$$ExternalSyntheticLambda0(3);
        quickLaunchManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowManager$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchManager$$ExternalSyntheticLambda02);
        int i = 0;
        this.updateMonitor$delegate = LazyKt__LazyJVMKt.lazy(new QuickLaunchManager$$ExternalSyntheticLambda5(i));
        this.keyguardStateController$delegate = LazyKt__LazyJVMKt.lazy(new QuickLaunchManager$$ExternalSyntheticLambda5(1));
        this.reInitCallback = new ArrayList();
        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda03 = new QuickLaunchManager$$ExternalSyntheticLambda0(4);
        quickLaunchManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.launcherApps$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchManager$$ExternalSyntheticLambda03);
        final Looper mainLooper = Looper.getMainLooper();
        this.uiHandler = new Handler(mainLooper) { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$uiHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                ComponentName componentName;
                Configuration configuration;
                int i2 = message.what;
                QuickLaunchManager quickLaunchManager = this.this$0;
                switch (i2) {
                    case 100:
                        quickLaunchManager.unregisterInputEvent(false);
                        break;
                    case 101:
                        QuickLaunchManager.access$startLongPressAnim(quickLaunchManager);
                        break;
                    case 102:
                        quickLaunchManager.removeAllMessages();
                        ActivityManager.RunningTaskInfo topPackageTaskInfo = KeyguardUtils.Companion.getTopPackageTaskInfo(quickLaunchManager.getContext());
                        boolean zAccess$isDeviceLandscape = QuickLaunchManager.access$isDeviceLandscape(quickLaunchManager);
                        String packageName = null;
                        Integer numValueOf = (topPackageTaskInfo == null || (configuration = topPackageTaskInfo.configuration) == null) ? null : Integer.valueOf(configuration.orientation);
                        WindowManager windowManager = quickLaunchManager.getWindowManager();
                        windowManager.getClass();
                        int rotation = windowManager.getDefaultDisplay().getRotation();
                        if (((numValueOf == null || numValueOf.intValue() != 2) && !zAccess$isDeviceLandscape) || rotation == 0) {
                            if (topPackageTaskInfo != null && (componentName = topPackageTaskInfo.topActivity) != null) {
                                packageName = componentName.getPackageName();
                            }
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat(" window mTopPkgName=" + QuickLaunchManager.mTopPkgName + ",topPkgName=" + ((Object) packageName)));
                            }
                            if (!TextUtils.isEmpty(QuickLaunchManager.mTopPkgName) && TextUtils.equals(QuickLaunchManager.mTopPkgName, packageName)) {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                    OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(" add window return because mTopPkgName=", QuickLaunchManager.mTopPkgName, " rotation", "QuickLaunchManager-->", "SystemUi--Keyguard");
                                }
                                quickLaunchManager.removeAllMessages();
                                quickLaunchManager.unregisterInputEvent(false);
                                break;
                            } else {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                    QuickLaunchContainer quickLaunchContainer = quickLaunchManager.quickLaunchView;
                                    quickLaunchContainer.getClass();
                                    OplusLockIconView$$ExternalSyntheticOutline0.m("add window and start long press anim, touchDownOrMove=", "QuickLaunchManager-->", "SystemUi--Keyguard", quickLaunchContainer.getTouchDownOrMove());
                                }
                                QuickLaunchContainer quickLaunchContainer2 = quickLaunchManager.quickLaunchView;
                                quickLaunchContainer2.getClass();
                                if (quickLaunchContainer2.getTouchDownOrMove()) {
                                    quickLaunchManager.updateWindowVisibility(true);
                                    QuickLaunchManager.access$startLongPressAnim(quickLaunchManager);
                                }
                                quickLaunchManager.unregisterInputEvent(false);
                                break;
                            }
                        } else {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                StringBuilder sb = new StringBuilder("add window return because of orientation=");
                                sb.append(numValueOf);
                                sb.append(", mScreenRotation=");
                                sb.append(rotation);
                                sb.append(", isDeviceLandscape=");
                                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QuickLaunchManager-->", "SystemUi--Keyguard", sb, zAccess$isDeviceLandscape);
                            }
                            quickLaunchManager.removeAllMessages();
                            quickLaunchManager.unregisterInputEvent(false);
                            break;
                        }
                        break;
                }
            }
        };
        QuickLaunchManager$wakefulnessObserver$1 quickLaunchManager$wakefulnessObserver$1 = new QuickLaunchManager$wakefulnessObserver$1();
        quickLaunchManager$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = quickLaunchManager$wakefulnessObserver$1;
        this.mSimpleModeObserver = new SimpleModeObserver() { // from class: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$mSimpleModeObserver$1
            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                QuickLaunchManager quickLaunchManager = this.this$0;
                boolean zIsSimpleMode = companion.isSimpleMode(quickLaunchManager.getContext());
                if (zIsSimpleMode != QuickLaunchManager.mIsSimpleMode) {
                    QuickLaunchManager.mIsSimpleMode = zIsSimpleMode;
                    QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda04 = new QuickLaunchManager$$ExternalSyntheticLambda0(6);
                    quickLaunchManager$$ExternalSyntheticLambda04.f$0 = quickLaunchManager;
                    VarHandle.storeStoreFence();
                    quickLaunchManager.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda04);
                }
            }
        };
        QuickLaunchManager$updateMonitorCallback$1 quickLaunchManager$updateMonitorCallback$1 = new QuickLaunchManager$updateMonitorCallback$1();
        quickLaunchManager$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = quickLaunchManager$updateMonitorCallback$1;
        QuickLaunchManager$eventListener$1 quickLaunchManager$eventListener$1 = new QuickLaunchManager$eventListener$1();
        quickLaunchManager$eventListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.eventListener = quickLaunchManager$eventListener$1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }

    public static final boolean access$isDeviceLandscape(QuickLaunchManager quickLaunchManager) {
        int i = quickLaunchManager.context.getResources().getConfiguration().orientation;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "orientation ", "QuickLaunchManager-->", "SystemUi--Keyguard");
        }
        return i == 2;
    }

    public static final void access$startLongPressAnim(QuickLaunchManager quickLaunchManager) {
        if (quickLaunchManager.quickLaunchView == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            QuickLaunchContainer quickLaunchContainer = quickLaunchManager.quickLaunchView;
            quickLaunchContainer.getClass();
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("startLongPressAnim-> touchDownOrMove=", ", windowshow=", "QuickLaunchManager-->", quickLaunchContainer.getTouchDownOrMove(), quickLaunchManager.windowShowing));
        }
        QuickLaunchContainer quickLaunchContainer2 = quickLaunchManager.quickLaunchView;
        quickLaunchContainer2.getClass();
        if (quickLaunchContainer2.getTouchDownOrMove() && quickLaunchManager.windowShowing) {
            QuickLaunchContainer quickLaunchContainer3 = quickLaunchManager.quickLaunchView;
            quickLaunchContainer3.getClass();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = quickLaunchManager;
            VarHandle.storeStoreFence();
            quickLaunchContainer3.post(anonymousClass1);
            QuickLaunchContainer quickLaunchContainer4 = quickLaunchManager.quickLaunchView;
            quickLaunchContainer4.getClass();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
            anonymousClass12.this$0 = quickLaunchManager;
            VarHandle.storeStoreFence();
            quickLaunchContainer4.post(anonymousClass12);
            quickLaunchManager.updateWindowTouchable(true);
        }
    }

    public static void dismissQuickLaunchTips() {
        if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "QuickLaunchManager-->dismissQuickLaunchTips()");
        }
        ToolTipsController.Companion.getInstance().dismissTips();
    }

    public static final QuickLaunchManager getInstance(Context context) {
        return Companion.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyguardStateController getKeyguardStateController() {
        return (KeyguardStateController) this.keyguardStateController$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LauncherApps getLauncherApps() {
        return (LauncherApps) this.launcherApps$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowManager.LayoutParams getLp() {
        return (WindowManager.LayoutParams) this.lp$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyguardUpdateMonitor getUpdateMonitor() {
        return (KeyguardUpdateMonitor) this.updateMonitor$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowManager getWindowManager() {
        return (WindowManager) this.windowManager$delegate.getValue();
    }

    public final void addReinitializeCallback(IReinitializeCallback iReinitializeCallback) {
        int size = this.reInitCallback.size();
        int i = 0;
        while (true) {
            List<IReinitializeCallback> list = this.reInitCallback;
            if (i >= size) {
                list.add(iReinitializeCallback);
                return;
            } else if (list.get(i) == iReinitializeCallback) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void displayQuickLaunchTips() {
        PowerManager powerManager2 = powerManager;
        boolean zIsInteractive = powerManager2 != null ? powerManager2.isInteractive() : false;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            boolean z = ((KeyguardStateControllerImpl) getKeyguardStateController()).mShowing;
            QuickLaunchContainer quickLaunchContainer = this.quickLaunchView;
            Integer numValueOf = quickLaunchContainer != null ? Integer.valueOf(quickLaunchContainer.getVisibility()) : null;
            boolean zIsUserUnlocked = getUpdateMonitor().mUserManager.isUserUnlocked(KeyguardUpdateMonitor.getCurrentUser());
            boolean zIsShownToolTips = DataStorageHelper.Companion.getInstance(this.context).isShownToolTips();
            boolean z2 = getUpdateMonitor().mIsDreaming;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("displayQuickLaunchTips isKeyguardShowing=", ", isInteractive=", ", visibility=", z, zIsInteractive);
            sbM.append(numValueOf);
            sbM.append(", isUserUnlock=");
            sbM.append(zIsUserUnlocked);
            sbM.append(", isShownToolTips=");
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", isDreaming=", "QuickLaunchManager-->", sbM, zIsShownToolTips, z2));
        }
        if (isQuickLaunchAppEnable() && ((KeyguardStateControllerImpl) getKeyguardStateController()).mShowing && !getUpdateMonitor().isFingerprintAuthenticated() && zIsInteractive) {
            if (getUpdateMonitor().mUserManager.isUserUnlocked(KeyguardUpdateMonitor.getCurrentUser())) {
                DataStorageHelper.Companion companion = DataStorageHelper.Companion;
                if (!companion.getInstance(this.context).isShownToolTips() || getUpdateMonitor().mIsDreaming || getUpdateMonitor().mOplusKeyguardUpdateMonitor.getMultiUserBeginSwitch() || getUpdateMonitor().isBouncerShowing()) {
                    return;
                }
                NotificationShadeWindowController notificationShadeWindowController = (NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class);
                ToolTipsController.Companion.getInstance().showTips(notificationShadeWindowController != null ? notificationShadeWindowController.getWindowRootView() : null, this.context.getString(R.string.fingerprint_ql_guide_press_tips));
                companion.getInstance(this.context).updateToolTipsShow();
            }
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final void initQuickLaunchWindowIfNeed() {
        if (isQuickLaunchAppEnable() && this.quickLaunchView == null) {
            QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
            quickLaunchData.initData(this.context);
            addReinitializeCallback(quickLaunchData);
            addReinitializeCallback(this);
            InputEventHelper.INSTANCE.init(this.context);
            QuickLaunchContainer quickLaunchContainer = new QuickLaunchContainer(this.context, this, this.uiHandler);
            this.quickLaunchView = quickLaunchContainer;
            quickLaunchContainer.registerListener(this.eventListener);
            registerInputEvent();
        }
    }

    public final boolean isQuickLaunchAppEnable() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportFingerprintQuickLaunch() || !FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable() || !FpQLSetting.getInstance(this.context).mIsFpQuickLaunchEnable) {
            return false;
        }
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        return (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel() || !getUpdateMonitor().mDeviceProvisioned || FocusModeSettingsObserver.getsInstance().mIsFocusMode) ? false : true;
    }

    public final void notifyFpTouchDown() {
        QuickLaunchContainer quickLaunchContainer;
        if (isQuickLaunchAppEnable() && (quickLaunchContainer = this.quickLaunchView) != null) {
            quickLaunchContainer.setTouchUp(false);
        }
    }

    public final synchronized void notifyReinitialize() {
        Iterator<T> it = this.reInitCallback.iterator();
        while (it.hasNext()) {
            ((IReinitializeCallback) it.next()).reinitialize(this.context);
        }
    }

    public final void registerInputEvent() {
        if (isQuickLaunchAppEnable()) {
            if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil().onUserSwitchingByFp() && ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil().getMMultiUserDifferentFinger()) {
                return;
            }
            runOnUIThread(new QuickLaunchManager$$ExternalSyntheticLambda5(2));
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.IReinitializeCallback
    public void reinitialize(Context context) {
        getLp().x = 0;
        getLp().y = 0;
        WindowManager.LayoutParams lp = getLp();
        ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
        lp.width = companion.getInstance(context).getBaseDisplayWidth();
        getLp().height = companion.getInstance(context).getBaseDisplayHeight();
    }

    public final void removeAllMessages() {
        this.uiHandler.removeMessages(101);
        this.uiHandler.removeMessages(102);
    }

    public final void removeReinitializeCallback(IReinitializeCallback iReinitializeCallback) {
        List<IReinitializeCallback> list = this.reInitCallback;
        C20281 c20281 = new C20281();
        c20281.$callback = iReinitializeCallback;
        VarHandle.storeStoreFence();
        list.removeIf(c20281);
    }

    public final void runOnUIThread(Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
            return;
        }
        Handler handler = this.uiHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(5);
        anonymousClass1.this$0 = function0;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public final void unregisterInputEvent(boolean z) {
        if (this.quickLaunchView == null) {
            InputEventHelper.INSTANCE.unregisterKgdInputReceiver(z);
            return;
        }
        if (this.uiHandler.hasMessages(102)) {
            return;
        }
        QuickLaunchManager$$ExternalSyntheticLambda1 quickLaunchManager$$ExternalSyntheticLambda1 = new QuickLaunchManager$$ExternalSyntheticLambda1();
        quickLaunchManager$$ExternalSyntheticLambda1.f$0 = this;
        quickLaunchManager$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda1);
    }

    public final void unregisterInputEventDelayed() {
        Handler handler = this.uiHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, 100L);
    }

    public final void updateWindowScreenOrientation() {
        getLp().screenOrientation = !this.windowShowing ? 1 : -1;
    }

    public final void updateWindowTouchable(boolean z) {
        if (((getLp().flags & 16) == 0) == z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat("updateWindowTouchable, same touchable=" + z + ", not update"));
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("updateWindowTouchable, touchable=", "QuickLaunchManager-->", "SystemUi--Keyguard", z);
        }
        if (!z) {
            getLp().flags |= 24;
            return;
        }
        getLp().flags &= -25;
        try {
            QuickLaunchContainer quickLaunchContainer = this.quickLaunchView;
            quickLaunchContainer.getClass();
            if (quickLaunchContainer.isAttachedToWindow()) {
                getWindowManager().updateViewLayout(this.quickLaunchView, getLp());
            }
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat("update fails, e=" + e));
            }
        }
    }

    public final void updateWindowVisibility(boolean z) {
        boolean z2 = false;
        if (!InputEventHelper.INSTANCE.getRegistered()) {
            z = false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("updateWindowVisibility show=", ", windowshowing=", "QuickLaunchManager-->", z, this.windowShowing));
        }
        if (this.windowShowing != z) {
            removeAllMessages();
            QuickLaunchContainer quickLaunchContainer = this.quickLaunchView;
            if (quickLaunchContainer != null) {
                quickLaunchContainer.reset();
                quickLaunchContainer.updateMessage(-1);
            }
            dismissQuickLaunchTips();
            if (z) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("addQuickLaunchWindow , isKeyguardShowing=", ", windowShowing=", "QuickLaunchManager-->", ((KeyguardStateControllerImpl) getKeyguardStateController()).mShowing, this.windowShowing));
                }
                if (!this.windowShowing) {
                    try {
                        updateWindowScreenOrientation();
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            QuickLaunchContainer quickLaunchContainer2 = this.quickLaunchView;
                            quickLaunchContainer2.getClass();
                            Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat("addQuickLaunchWindow, isAttachedToWindow" + quickLaunchContainer2.isAttachedToWindow()));
                        }
                        QuickLaunchContainer quickLaunchContainer3 = this.quickLaunchView;
                        quickLaunchContainer3.getClass();
                        if (!quickLaunchContainer3.isAttachedToWindow()) {
                            getWindowManager().addView(this.quickLaunchView, getLp());
                        }
                        z2 = true;
                    } catch (Exception e) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat("add fails, e=" + e));
                        }
                    }
                    this.windowShowing = z2;
                }
            } else {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("removeQuickLaunchWindow, windowShowing=", "QuickLaunchManager-->", "SystemUi--Keyguard", this.windowShowing);
                }
                if (this.windowShowing) {
                    updateWindowTouchable(false);
                    try {
                        try {
                            if (this.quickLaunchView != null) {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                    QuickLaunchContainer quickLaunchContainer4 = this.quickLaunchView;
                                    quickLaunchContainer4.getClass();
                                    Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat("removeQuickLaunchWindow, isAttachedToWindow" + quickLaunchContainer4.isAttachedToWindow()));
                                }
                                getWindowManager().removeViewImmediate(this.quickLaunchView);
                            }
                        } catch (Exception e2) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "QuickLaunchManager-->".concat("remove fails, e=" + e2));
                            }
                        }
                        this.windowShowing = false;
                    } catch (Throwable th) {
                        this.windowShowing = false;
                        throw th;
                    }
                }
            }
            this.windowShowing = z;
        }
    }
}
