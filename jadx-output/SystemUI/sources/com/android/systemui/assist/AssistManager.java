package com.android.systemui.assist;

import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.SearchManager;
import android.app.StatusBarManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.metrics.LogMaker;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemClock;
import android.service.voice.VisualQueryAttentionResult;
import android.util.Log;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import com.android.internal.app.AssistUtils;
import com.android.internal.app.IVisualQueryDetectionAttentionListener;
import com.android.internal.app.IVisualQueryRecognitionStatusListener;
import com.android.internal.app.IVoiceInteractionSessionListener;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.assist.AssistDisclosure;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.assist.domain.interactor.AssistInteractor;
import com.android.systemui.assist.ui.DefaultUiController;
import com.android.systemui.dreams.conditions.AssistantAttentionCondition$visualQueryAttentionListener$1;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shutdown.ShutDownDependencyEx;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.topwindoweffects.data.repository.InvocationEffectEnabler;
import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.util.OpUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.IntStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class AssistManager {
    public final ActivityManager mActivityManager;
    public final AssistDisclosure mAssistDisclosure;
    public final AssistLogger mAssistLogger;
    public int[] mAssistOverrideInvocationTypes;
    public final AssistUtils mAssistUtils;
    public final Handler mBgHandler;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final DisplayTracker mDisplayTracker;
    public final AssistInteractor mInteractor;
    public final LauncherProxyService mLauncherProxyService;
    public final Optional mOptionalInvocationEffectEnabler;
    public final PhoneStateMonitor mPhoneStateMonitor;
    public final SecureSettings mSecureSettings;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final Lazy mSysUiState;
    public final DefaultUiController mUiController;
    public final UserTracker mUserTracker;
    public final List mVisualQueryAttentionListeners = new ArrayList();
    public final IVisualQueryDetectionAttentionListener mVisualQueryDetectionAttentionListener = new IVisualQueryDetectionAttentionListener.Stub() { // from class: com.android.systemui.assist.AssistManager.1
        public void onAttentionGained(VisualQueryAttentionResult visualQueryAttentionResult) {
            AssistManager.m5472$$Nest$mhandleVisualAttentionChanged(AssistManager.this, true);
        }

        public void onAttentionLost(int i) {
            AssistManager.m5472$$Nest$mhandleVisualAttentionChanged(AssistManager.this, false);
        }
    };
    public long mGlobalActionTime = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.assist.AssistManager$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ AssistManager this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onAssistantGestureCompletion(float f) {
            DefaultUiController defaultUiController = this.this$0.mUiController;
            if (defaultUiController.mOptionalInvocationEffectGestureController.isPresent() && ((SqueezeEffectRepositoryImpl) defaultUiController.mOptionalInvocationEffectGestureController.get()).isGestureEffectEnabled()) {
                ((SqueezeEffectRepositoryImpl) defaultUiController.mOptionalInvocationEffectGestureController.get()).onGestureCompletion();
            } else {
                defaultUiController.animateInvocationCompletion();
                defaultUiController.logInvocationProgressMetrics(1.0f, defaultUiController.mInvocationInProgress);
            }
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onAssistantProgress(float f) {
            DefaultUiController defaultUiController = this.this$0.mUiController;
            if (defaultUiController.mOptionalInvocationEffectGestureController.isPresent() && ((SqueezeEffectRepositoryImpl) defaultUiController.mOptionalInvocationEffectGestureController.get()).isGestureEffectEnabled()) {
                ((SqueezeEffectRepositoryImpl) defaultUiController.mOptionalInvocationEffectGestureController.get()).onGestureProgress(f);
                return;
            }
            boolean z = defaultUiController.mInvocationInProgress;
            if (f == 1.0f) {
                defaultUiController.animateInvocationCompletion();
            } else if (f == 0.0f) {
                defaultUiController.hide();
            } else {
                if (!z) {
                    if (!defaultUiController.mAttached) {
                        defaultUiController.mWindowManager.addView(defaultUiController.mRoot, defaultUiController.mLayoutParams);
                        defaultUiController.mAttached = true;
                    }
                    defaultUiController.mInvocationInProgress = true;
                }
                defaultUiController.setProgressInternal(f);
            }
            defaultUiController.mLastInvocationProgress = f;
            defaultUiController.logInvocationProgressMetrics(f, z);
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public /* bridge */ /* synthetic */ void setAssistantOverridesRequested(int[] iArr) {
            super.setAssistantOverridesRequested(iArr);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.assist.AssistManager$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass3 extends IVoiceInteractionSessionListener.Stub {
        public AnonymousClass3() {
        }

        public void onSetInvocationEffectEnabled(boolean z) {
            Optional optional = AssistManager.this.mOptionalInvocationEffectEnabler;
            AssistManager$3$$ExternalSyntheticLambda0 assistManager$3$$ExternalSyntheticLambda0 = new AssistManager$3$$ExternalSyntheticLambda0();
            assistManager$3$$ExternalSyntheticLambda0.f$0 = z;
            VarHandle.storeStoreFence();
            optional.ifPresent(assistManager$3$$ExternalSyntheticLambda0);
        }

        public void onSetUiHints(Bundle bundle) {
            String string = bundle.getString("action");
            if ("set_assist_gesture_constrained".equals(string)) {
                ((SysUiStateImpl) ((SysUiState) AssistManager.this.mSysUiState.get()).setFlag(8192L, bundle.getBoolean("should_constrain", false))).commitUpdate(AssistManager.this.mDisplayTracker.getDefaultDisplayId());
                return;
            }
            if ("show_global_actions".equals(string)) {
                Log.d("AssistManager", "global action for power off menu");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AssistManager assistManager = AssistManager.this;
                if (jElapsedRealtime - assistManager.mGlobalActionTime < 1000) {
                    Log.d("AssistManager", "global action repeat call");
                    AssistManager.this.mGlobalActionTime = SystemClock.elapsedRealtime();
                } else {
                    assistManager.mGlobalActionTime = SystemClock.elapsedRealtime();
                    try {
                        WindowManagerGlobal.getWindowManagerService().showGlobalActions();
                    } catch (RemoteException e) {
                        Log.e("AssistManager", "showGlobalActions failed", e);
                    }
                }
            }
        }

        public void onVoiceSessionHidden() {
            AssistManager.this.mAssistLogger.reportAssistantSessionEvent(AssistantSessionEvent.ASSISTANT_SESSION_CLOSE);
        }

        public void onVoiceSessionShown() {
            AssistManager.this.mAssistLogger.reportAssistantSessionEvent(AssistantSessionEvent.ASSISTANT_SESSION_UPDATE);
        }

        public void onVoiceSessionWindowVisibilityChanged(boolean z) {
            if (z && ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).mStatusBarKeyguardViewManager.isSecure()) {
                ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).refreshByAssist();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.assist.AssistManager$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ AssistManager this$0;
        public /* synthetic */ Context val$context;
        public /* synthetic */ Intent val$intent;
        public /* synthetic */ ActivityOptions val$opts;

        @Override // java.lang.Runnable
        public final void run() {
            this.val$context.startActivityAsUser(this.val$intent, this.val$opts.toBundle(), this.this$0.mUserTracker.getUserHandle());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.assist.AssistManager$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ AssistManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mAssistUtils.onLockscreenShown();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface VisualQueryAttentionListener {
    }

    /* renamed from: -$$Nest$mhandleVisualAttentionChanged, reason: not valid java name */
    public static void m5472$$Nest$mhandleVisualAttentionChanged(AssistManager assistManager, boolean z) {
        Consumer consumer;
        StatusBarManager statusBarManager = (StatusBarManager) assistManager.mContext.getSystemService(StatusBarManager.class);
        if (statusBarManager != null) {
            statusBarManager.setIconVisibility("assist_attention", z);
        }
        List list = assistManager.mVisualQueryAttentionListeners;
        if (z) {
            final int i = 0;
            consumer = new Consumer() { // from class: com.android.systemui.assist.AssistManager$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AssistantAttentionCondition$visualQueryAttentionListener$1 assistantAttentionCondition$visualQueryAttentionListener$1 = (AssistantAttentionCondition$visualQueryAttentionListener$1) ((AssistManager.VisualQueryAttentionListener) obj);
                    switch (i) {
                        case 0:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(true);
                            break;
                        default:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(false);
                            break;
                    }
                }
            };
        } else {
            final int i2 = 1;
            consumer = new Consumer() { // from class: com.android.systemui.assist.AssistManager$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AssistantAttentionCondition$visualQueryAttentionListener$1 assistantAttentionCondition$visualQueryAttentionListener$1 = (AssistantAttentionCondition$visualQueryAttentionListener$1) ((AssistManager.VisualQueryAttentionListener) obj);
                    switch (i2) {
                        case 0:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(true);
                            break;
                        default:
                            assistantAttentionCondition$visualQueryAttentionListener$1.this$0.updateCondition(false);
                            break;
                    }
                }
            };
        }
        ((ArrayList) list).forEach(consumer);
    }

    public AssistManager(DeviceProvisionedController deviceProvisionedController, Context context, AssistUtils assistUtils, CommandQueue commandQueue, PhoneStateMonitor phoneStateMonitor, LauncherProxyService launcherProxyService, Lazy lazy, DefaultUiController defaultUiController, AssistLogger assistLogger, Handler handler, Handler handler2, UserTracker userTracker, DisplayTracker displayTracker, SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor, ActivityManager activityManager, AssistInteractor assistInteractor, WindowManager windowManager, Optional<InvocationEffectEnabler> optional) {
        this.mContext = context;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mCommandQueue = commandQueue;
        this.mAssistUtils = assistUtils;
        AssistDisclosure assistDisclosure = new AssistDisclosure();
        AssistDisclosure.AnonymousClass1 anonymousClass1 = new AssistDisclosure.AnonymousClass1();
        anonymousClass1.this$0 = assistDisclosure;
        VarHandle.storeStoreFence();
        assistDisclosure.mShowRunnable = anonymousClass1;
        assistDisclosure.mContext = context;
        assistDisclosure.mHandler = handler;
        assistDisclosure.mWm = windowManager;
        VarHandle.storeStoreFence();
        this.mAssistDisclosure = assistDisclosure;
        this.mLauncherProxyService = launcherProxyService;
        this.mPhoneStateMonitor = phoneStateMonitor;
        this.mAssistLogger = assistLogger;
        this.mUserTracker = userTracker;
        this.mDisplayTracker = displayTracker;
        this.mSecureSettings = secureSettings;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mActivityManager = activityManager;
        this.mInteractor = assistInteractor;
        this.mBgHandler = handler2;
        this.mOptionalInvocationEffectEnabler = optional;
        assistUtils.registerVoiceInteractionSessionListener(new AnonymousClass3());
        if (context.getResources().getBoolean(R.bool.config_enableVisualQueryAttentionDetection)) {
            assistUtils.subscribeVisualQueryRecognitionStatus(new IVisualQueryRecognitionStatusListener.Stub() { // from class: com.android.systemui.assist.AssistManager.5
                public void onStartPerceiving() {
                    AssistManager assistManager = AssistManager.this;
                    assistManager.mAssistUtils.enableVisualQueryDetection(assistManager.mVisualQueryDetectionAttentionListener);
                    StatusBarManager statusBarManager = (StatusBarManager) AssistManager.this.mContext.getSystemService(StatusBarManager.class);
                    if (statusBarManager != null) {
                        statusBarManager.setIcon("assist_attention", R.drawable.ic_assistant_attention_indicator, 0, "Attention Icon for Assistant");
                        statusBarManager.setIconVisibility("assist_attention", false);
                    }
                }

                public void onStopPerceiving() {
                    AssistManager.m5472$$Nest$mhandleVisualAttentionChanged(AssistManager.this, false);
                    AssistManager.this.mAssistUtils.disableVisualQueryDetection();
                    StatusBarManager statusBarManager = (StatusBarManager) AssistManager.this.mContext.getSystemService(StatusBarManager.class);
                    if (statusBarManager != null) {
                        statusBarManager.removeIcon("assist_attention");
                    }
                }
            });
        }
        this.mUiController = defaultUiController;
        this.mSysUiState = lazy;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        launcherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) anonymousClass2);
    }

    @Nullable
    public ComponentName getAssistInfo() {
        return this.mAssistUtils.getAssistComponentForUser(this.mSelectedUserInteractor.getSelectedUserId());
    }

    public ComponentName getVoiceInteractorComponentName() {
        return this.mAssistUtils.getActiveServiceComponentName();
    }

    public final void hideAssist() {
        this.mAssistUtils.hideCurrentSession();
    }

    public void setAssistantOverridesRequested(int[] iArr) {
        this.mAssistOverrideInvocationTypes = iArr;
    }

    public final void startAssist$1(Bundle bundle) {
        ComponentName assistInfo;
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        if (this.mActivityManager.getLockTaskModeState() != 0) {
            return;
        }
        if (bundle != null && bundle.containsKey("invocation_type")) {
            int i = bundle.getInt("invocation_type");
            int[] iArr = this.mAssistOverrideInvocationTypes;
            if (iArr != null) {
                IntStream intStreamStream = Arrays.stream(iArr);
                AssistManager$$ExternalSyntheticLambda2 assistManager$$ExternalSyntheticLambda2 = new AssistManager$$ExternalSyntheticLambda2();
                assistManager$$ExternalSyntheticLambda2.f$0 = i;
                VarHandle.storeStoreFence();
                if (intStreamStream.anyMatch(assistManager$$ExternalSyntheticLambda2)) {
                    try {
                        if (launcherProxyService.getProxy() == null) {
                            Log.w("AssistManager", "No LauncherProxyService to invoke assistant override");
                            return;
                        } else {
                            launcherProxyService.getProxy().onAssistantOverrideInvoked(bundle.getInt("invocation_type"));
                            return;
                        }
                    } catch (RemoteException e) {
                        Log.w("AssistManager", "Unable to invoke assistant via LauncherProxyService override", e);
                        return;
                    }
                }
            }
        }
        FeatureOption.INSTANCE.getClass();
        if ((FeatureOption.isExpRegion() || OpUtils.sIsClosedSuperFirewall) && (assistInfo = getAssistInfo()) != null) {
            boolean zEquals = assistInfo.equals(getVoiceInteractorComponentName());
            if (bundle == null) {
                bundle = new Bundle();
            }
            int i2 = bundle.getInt("invocation_type", 0);
            int phoneState = this.mPhoneStateMonitor.getPhoneState();
            bundle.putInt("invocation_phone_state", phoneState);
            bundle.putLong("invocation_time_ms", SystemClock.elapsedRealtime());
            this.mAssistLogger.reportAssistantInvocationEventFromLegacy(i2, true, assistInfo, Integer.valueOf(phoneState));
            MetricsLogger.action(new LogMaker(1716).setType(1).setSubtype((phoneState << 4) | (i2 << 1)));
            this.mInteractor.onAssistantStarted(i2);
            ((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getAssistManagerEx().beforeStartAssistInternal(bundle, i2, assistInfo, zEquals);
        }
    }

    public final void startAssistInternal(Context context, Bundle bundle, ComponentName componentName, boolean z) {
        Intent assistIntent;
        if (z) {
            if (!bundle.containsKey("android.intent.extra.ASSIST_DISPLAY_ID")) {
                bundle.putInt("android.intent.extra.ASSIST_DISPLAY_ID", context.getDisplayId());
            }
            AssistManager$$ExternalSyntheticLambda3 assistManager$$ExternalSyntheticLambda3 = new AssistManager$$ExternalSyntheticLambda3();
            assistManager$$ExternalSyntheticLambda3.f$0 = this;
            assistManager$$ExternalSyntheticLambda3.f$1 = bundle;
            assistManager$$ExternalSyntheticLambda3.f$2 = context;
            VarHandle.storeStoreFence();
            this.mBgHandler.post(assistManager$$ExternalSyntheticLambda3);
            return;
        }
        if (((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned()) {
            this.mCommandQueue.animateCollapsePanels(3, false);
            boolean z2 = this.mSecureSettings.getIntForUser("assist_structure_enabled", 1, -2) != 0;
            SearchManager searchManager = (SearchManager) context.getSystemService("search");
            if (searchManager == null || (assistIntent = searchManager.getAssistIntent(z2)) == null) {
                return;
            }
            assistIntent.setComponent(componentName);
            assistIntent.putExtras(bundle);
            try {
                ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(context, R.anim.search_launch_enter, R.anim.search_launch_exit);
                activityOptionsMakeCustomAnimation.setLaunchDisplayId(context.getDisplayId());
                assistIntent.addFlags(268435456);
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.this$0 = this;
                anonymousClass4.val$context = context;
                anonymousClass4.val$intent = assistIntent;
                anonymousClass4.val$opts = activityOptionsMakeCustomAnimation;
                VarHandle.storeStoreFence();
                AsyncTask.execute(anonymousClass4);
            } catch (ActivityNotFoundException unused) {
                Log.w("AssistManager", "Activity not found for " + assistIntent.getAction());
            }
        }
    }
}
