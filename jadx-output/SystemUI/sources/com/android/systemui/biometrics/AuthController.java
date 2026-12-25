package com.android.systemui.biometrics;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityTaskManager;
import android.app.KeyguardManager;
import android.app.TaskStackListener;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.SensorPrivacyManager;
import android.hardware.biometrics.BiometricStateListener;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.biometrics.IBiometricSysuiReceiver;
import android.hardware.biometrics.PromptInfo;
import android.hardware.display.DisplayManager;
import android.hardware.face.FaceManager;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.face.IFaceAuthenticatorsRegisteredCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.hardware.fingerprint.IFingerprintAuthenticatorsRegisteredCallback;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Handler;
import android.os.Process;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.util.DisplayUtils;
import android.util.Log;
import android.util.RotationUtils;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.os.SomeArgs;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.BiometricDisplayListener;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.biometrics.domain.interactor.LogContextInteractor;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.doze.DozeReceiver;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.data.repository.BiometricType;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import dagger.Lazy;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AuthController implements CoreStartable, ConfigurationController.ConfigurationListener, CommandQueue.Callbacks, DozeReceiver {
    public final ActivityTaskManager mActivityTaskManager;
    public boolean mAllFingerprintAuthenticatorsRegistered;
    public final CoroutineScope mApplicationCoroutineScope;
    public final DelayableExecutor mBackgroundExecutor;

    @VisibleForTesting
    final BroadcastReceiver mBroadcastReceiver;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final CredentialViewModel.Factory mCredentialViewModelFactory;

    @VisibleForTesting
    AuthContainerView mCurrentDialog;
    public SomeArgs mCurrentDialogArgs;
    public final Display mDisplay;
    public final DisplayManager mDisplayManager;
    public final Execution mExecution;
    public final SparseBooleanArray mFaceEnrolledForUser;
    public final FaceManager mFaceManager;
    public List mFaceProps;
    public final FingerprintManager mFingerprintManager;
    public Point mFingerprintSensorLocation;
    public final FocusedDisplayRepository mFocusedDisplayRepository;
    public List mFpProps;
    public final Handler mHandler;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public final LockPatternUtils mLockPatternUtils;
    public final Lazy mLogContextInteractor;
    public final MSDLPlayer mMSDLPlayer;
    public final OplusAuthControllerEx mOplusAuthController;

    @NonNull
    @VisibleForTesting
    final BiometricDisplayListener mOrientationListener;
    public final AuthDialogPanelInteractionDetector mPanelInteractionDetector;
    public final PromptFallbackViewModel.Factory mPromptFallbackViewModelFactory;
    public final Provider mPromptSelectorInteractor;
    public final Provider mPromptViewModelProvider;

    @VisibleForTesting
    IBiometricSysuiReceiver mReceiver;
    public Toast mSecondaryDisplayToast;
    public final SensorPrivacyManager mSensorPrivacyManager;
    public final SparseBooleanArray mSfpsEnrolledForUser;
    public List mSidefpsProps;
    public Rect mUdfpsBounds;
    public UdfpsController mUdfpsController;
    public final Provider mUdfpsControllerFactory;
    public final SparseBooleanArray mUdfpsEnrolledForUser;
    public final Lazy mUdfpsLogger;
    public UdfpsOverlayParams mUdfpsOverlayParams;
    public List mUdfpsProps;
    public IUdfpsRefreshRateRequestCallback mUdfpsRefreshRateRequestCallback;
    public final UdfpsUtils mUdfpsUtils;
    public final UserManager mUserManager;
    public final VibratorHelper mVibratorHelper;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final WindowManager mWindowManager;
    public final WindowManagerProvider mWindowManagerProvider;
    public Job mBiometricContextListenerJob = null;
    public float mScaleFactor = 1.0f;
    public final Set mCallbacks = new HashSet();
    public final Map mFpEnrolledForUser = new HashMap();
    public final DisplayInfo mCachedDisplayInfo = new DisplayInfo();
    public int mOrientation = -1;

    @VisibleForTesting
    final TaskStackListener mTaskStackListener = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthController$1, reason: invalid class name */
    class AnonymousClass1 extends TaskStackListener {
        public static final /* synthetic */ int $r8$clinit = 0;

        public AnonymousClass1() {
        }

        public void onTaskStackChanged() {
            if (AuthController.this.isOwnerInBackground()) {
                AuthController authController = AuthController.this;
                Handler handler = authController.mHandler;
                AuthController$$ExternalSyntheticLambda2 authController$$ExternalSyntheticLambda2 = new AuthController$$ExternalSyntheticLambda2(1);
                authController$$ExternalSyntheticLambda2.f$0 = authController;
                VarHandle.storeStoreFence();
                handler.post(authController$$ExternalSyntheticLambda2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthController$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements UdfpsController.Callback {
        public /* synthetic */ AuthController this$0;

        @Override // com.android.systemui.biometrics.UdfpsController.Callback
        public final void onFingerDown() {
            AuthContainerView authContainerView = this.this$0.mCurrentDialog;
            if (authContainerView != null) {
                if (authContainerView.mBiometricView == null) {
                    Log.e("AuthContainerView", "onPointerDown(): mBiometricView is null");
                } else if (authContainerView.mFailedModalities.contains(8)) {
                    Log.d("AuthContainerView", "retrying failed modalities (pointer down)");
                    authContainerView.mFailedModalities.remove(8);
                    authContainerView.mBiometricCallback.onButtonTryAgain();
                }
            }
        }

        @Override // com.android.systemui.biometrics.UdfpsController.Callback
        public final void onFingerUp() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthController$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass4 extends BiometricStateListener {
        public AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEnrollmentsChanged$0(int i, int i2, boolean z) {
            AuthController.m5484$$Nest$mhandleEnrollmentsChanged(AuthController.this, 2, i, i2, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStateChanged$1(int i) {
            AuthController authController = AuthController.this;
            authController.mOplusAuthController.onStateChanged(i, authController.mHandler);
        }

        public void onEnrollmentsChanged(int i, int i2, boolean z) {
            Handler handler = AuthController.this.mHandler;
            AuthController$4$$ExternalSyntheticLambda1 authController$4$$ExternalSyntheticLambda1 = new AuthController$4$$ExternalSyntheticLambda1(0);
            authController$4$$ExternalSyntheticLambda1.f$0 = this;
            authController$4$$ExternalSyntheticLambda1.f$1 = i;
            authController$4$$ExternalSyntheticLambda1.f$2 = i2;
            authController$4$$ExternalSyntheticLambda1.f$3 = z;
            VarHandle.storeStoreFence();
            handler.post(authController$4$$ExternalSyntheticLambda1);
        }

        public void onStateChanged(int i) {
            Handler handler = AuthController.this.mHandler;
            AuthController$$ExternalSyntheticLambda3 authController$$ExternalSyntheticLambda3 = new AuthController$$ExternalSyntheticLambda3(1);
            authController$$ExternalSyntheticLambda3.f$0 = this;
            authController$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(authController$$ExternalSyntheticLambda3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthController$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass5 extends BiometricStateListener {
        public AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEnrollmentsChanged$0(int i, int i2, boolean z) {
            AuthController.m5484$$Nest$mhandleEnrollmentsChanged(AuthController.this, 8, i, i2, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStateChanged$1(int i) {
            AuthController authController = AuthController.this;
            authController.mOplusAuthController.onFaceStateChanged(i, authController.mFaceEnrolledForUser);
            Iterator it = ((HashSet) AuthController.this.mCallbacks).iterator();
            while (it.hasNext()) {
                Callback callback = (Callback) it.next();
                BiometricType biometricType = BiometricType.UNKNOWN;
                callback.onEnrollStateChanged();
            }
        }

        public void onEnrollmentsChanged(int i, int i2, boolean z) {
            Handler handler = AuthController.this.mHandler;
            AuthController$4$$ExternalSyntheticLambda1 authController$4$$ExternalSyntheticLambda1 = new AuthController$4$$ExternalSyntheticLambda1(1);
            authController$4$$ExternalSyntheticLambda1.f$0 = this;
            authController$4$$ExternalSyntheticLambda1.f$1 = i;
            authController$4$$ExternalSyntheticLambda1.f$2 = i2;
            authController$4$$ExternalSyntheticLambda1.f$3 = z;
            VarHandle.storeStoreFence();
            handler.post(authController$4$$ExternalSyntheticLambda1);
        }

        public void onStateChanged(int i) {
            Handler handler = AuthController.this.mHandler;
            AuthController$$ExternalSyntheticLambda3 authController$$ExternalSyntheticLambda3 = new AuthController$$ExternalSyntheticLambda3(2);
            authController$$ExternalSyntheticLambda3.f$0 = this;
            authController$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(authController$$ExternalSyntheticLambda3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthController$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass6 extends IFingerprintAuthenticatorsRegisteredCallback.Stub {
        public AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAllAuthenticatorsRegistered$0(List list) throws Resources.NotFoundException {
            AuthController authController = AuthController.this;
            Execution execution = authController.mExecution;
            ((ExecutionImpl) execution).assertIsMainThread();
            authController.mAllFingerprintAuthenticatorsRegistered = true;
            authController.mFpProps = list;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal : authController.mFpProps) {
                if (fingerprintSensorPropertiesInternal.isAnyUdfpsType()) {
                    arrayList.add(fingerprintSensorPropertiesInternal);
                }
                if (fingerprintSensorPropertiesInternal.isAnySidefpsType()) {
                    arrayList2.add(fingerprintSensorPropertiesInternal);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            authController.mUdfpsProps = arrayList;
            if (arrayList != null) {
                UdfpsController udfpsController = (UdfpsController) authController.mUdfpsControllerFactory.get();
                authController.mUdfpsController = udfpsController;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = authController;
                VarHandle.storeStoreFence();
                udfpsController.mCallbacks.add(anonymousClass3);
                UdfpsController udfpsController2 = authController.mUdfpsController;
                AuthController$$ExternalSyntheticLambda2 authController$$ExternalSyntheticLambda2 = new AuthController$$ExternalSyntheticLambda2(0);
                authController$$ExternalSyntheticLambda2.f$0 = authController;
                VarHandle.storeStoreFence();
                udfpsController2.setAuthControllerUpdateUdfpsLocation(authController$$ExternalSyntheticLambda2);
                authController.mUdfpsController.setUdfpsDisplayMode(new UdfpsDisplayMode(authController.mContext, execution, authController, (UdfpsLogger) authController.mUdfpsLogger.get()));
                authController.mUdfpsBounds = ((FingerprintSensorPropertiesInternal) authController.mUdfpsProps.get(0)).getLocation().getRect();
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            authController.mSidefpsProps = arrayList2;
            authController.mFingerprintManager.registerBiometricStateListener(authController.new AnonymousClass4());
            authController.updateSensorLocations();
            Iterator it = ((HashSet) authController.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onAllAuthenticatorsRegistered(2);
            }
        }

        public void onAllAuthenticatorsRegistered(List<FingerprintSensorPropertiesInternal> list) {
            Handler handler = AuthController.this.mHandler;
            AuthController$6$$ExternalSyntheticLambda0 authController$6$$ExternalSyntheticLambda0 = new AuthController$6$$ExternalSyntheticLambda0(0);
            authController$6$$ExternalSyntheticLambda0.f$0 = this;
            authController$6$$ExternalSyntheticLambda0.f$1 = list;
            VarHandle.storeStoreFence();
            handler.post(authController$6$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthController$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass7 extends IFaceAuthenticatorsRegisteredCallback.Stub {
        public AnonymousClass7() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAllAuthenticatorsRegistered$0(List list) {
            AuthController authController = AuthController.this;
            ((ExecutionImpl) authController.mExecution).assertIsMainThread();
            authController.mFaceProps = list;
            authController.mFaceManager.registerBiometricStateListener(authController.new AnonymousClass5());
            Iterator it = ((HashSet) authController.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onAllAuthenticatorsRegistered(8);
            }
        }

        public void onAllAuthenticatorsRegistered(List<FaceSensorPropertiesInternal> list) {
            Handler handler = AuthController.this.mHandler;
            AuthController$6$$ExternalSyntheticLambda0 authController$6$$ExternalSyntheticLambda0 = new AuthController$6$$ExternalSyntheticLambda0(1);
            authController$6$$ExternalSyntheticLambda0.f$0 = this;
            authController$6$$ExternalSyntheticLambda0.f$1 = list;
            VarHandle.storeStoreFence();
            handler.post(authController$6$$ExternalSyntheticLambda0);
        }
    }

    /* renamed from: -$$Nest$mhandleEnrollmentsChanged, reason: not valid java name */
    public static void m5484$$Nest$mhandleEnrollmentsChanged(AuthController authController, int i, int i2, int i3, boolean z) {
        ((ExecutionImpl) authController.mExecution).assertIsMainThread();
        Log.d("AuthController", "handleEnrollmentsChanged, userId: " + i2 + ", sensorId: " + i3 + ", hasEnrollments: " + z);
        BiometricType biometricType = BiometricType.UNKNOWN;
        List list = authController.mFpProps;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal = (FingerprintSensorPropertiesInternal) it.next();
                if (fingerprintSensorPropertiesInternal.sensorId == i3) {
                    authController.mFpEnrolledForUser.put(Integer.valueOf(i2), Boolean.valueOf(z));
                    if (fingerprintSensorPropertiesInternal.isAnyUdfpsType()) {
                        biometricType = BiometricType.UNDER_DISPLAY_FINGERPRINT;
                        authController.mUdfpsEnrolledForUser.put(i2, z);
                    } else if (fingerprintSensorPropertiesInternal.isAnySidefpsType()) {
                        biometricType = BiometricType.SIDE_FINGERPRINT;
                        authController.mSfpsEnrolledForUser.put(i2, z);
                    } else {
                        biometricType = fingerprintSensorPropertiesInternal.sensorType == 1 ? BiometricType.REAR_FINGERPRINT : BiometricType.OTHER_FINGERPRINT;
                    }
                }
            }
        }
        List list2 = authController.mFaceProps;
        if (list2 == null) {
            Log.d("AuthController", "handleEnrollmentsChanged, mFaceProps is null");
        } else {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((FaceSensorPropertiesInternal) it2.next()).sensorId == i3) {
                    FlavorOneFeatureOption.INSTANCE.getClass();
                    if (FlavorOneFeatureOption.isSupportPalmUnlock()) {
                        authController.mOplusAuthController.handleFaceEnrollmentsChanged(i2, i3, authController.mFaceEnrolledForUser);
                    } else {
                        authController.mFaceEnrolledForUser.put(i2, z);
                    }
                    biometricType = BiometricType.FACE;
                }
            }
        }
        Iterator it3 = ((HashSet) authController.mCallbacks).iterator();
        while (it3.hasNext()) {
            Callback callback = (Callback) it3.next();
            callback.onEnrollmentsChanged(i);
            callback.onEnrollmentsChanged(biometricType, i2, z);
        }
    }

    public AuthController(Context context, CoroutineScope coroutineScope, Execution execution, CommandQueue commandQueue, ActivityTaskManager activityTaskManager, @NonNull WindowManager windowManager, @Nullable FingerprintManager fingerprintManager, @Nullable FaceManager faceManager, Optional<AuthContextPlugins> optional, Provider provider, @NonNull DisplayManager displayManager, @NonNull WakefulnessLifecycle wakefulnessLifecycle, @NonNull AuthDialogPanelInteractionDetector authDialogPanelInteractionDetector, @NonNull UserManager userManager, @NonNull LockPatternUtils lockPatternUtils, @NonNull Lazy lazy, @NonNull Lazy lazy2, @NonNull Provider provider2, @NonNull CredentialViewModel.Factory factory, @NonNull Provider provider3, @NonNull InteractionJankMonitor interactionJankMonitor, Handler handler, DelayableExecutor delayableExecutor, @NonNull UdfpsUtils udfpsUtils, OplusAuthControllerEx oplusAuthControllerEx, @NonNull VibratorHelper vibratorHelper, @NonNull KeyguardManager keyguardManager, @NonNull MSDLPlayer mSDLPlayer, WindowManagerProvider windowManagerProvider, @NonNull PromptFallbackViewModel.Factory factory2, @NonNull FocusedDisplayRepository focusedDisplayRepository) throws Resources.NotFoundException {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.biometrics.AuthController.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                    String stringExtra = intent.getStringExtra("reason");
                    if (stringExtra == null) {
                        stringExtra = "unknown";
                    }
                    AuthController.this.closeDialog(3, stringExtra);
                }
            }
        };
        this.mBroadcastReceiver = broadcastReceiver;
        this.mContext = context;
        this.mExecution = execution;
        this.mUserManager = userManager;
        this.mLockPatternUtils = lockPatternUtils;
        this.mHandler = handler;
        this.mCommandQueue = commandQueue;
        this.mActivityTaskManager = activityTaskManager;
        this.mFingerprintManager = fingerprintManager;
        this.mFaceManager = faceManager;
        if (optional.orElse(null) != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            throw null;
        }
        this.mUdfpsControllerFactory = provider;
        this.mUdfpsLogger = lazy;
        this.mDisplayManager = displayManager;
        this.mWindowManager = windowManager;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mUdfpsEnrolledForUser = new SparseBooleanArray();
        this.mSfpsEnrolledForUser = new SparseBooleanArray();
        this.mFaceEnrolledForUser = new SparseBooleanArray();
        this.mUdfpsUtils = udfpsUtils;
        this.mApplicationCoroutineScope = coroutineScope;
        this.mVibratorHelper = vibratorHelper;
        this.mMSDLPlayer = mSDLPlayer;
        this.mPromptFallbackViewModelFactory = factory2;
        this.mLogContextInteractor = lazy2;
        this.mPromptSelectorInteractor = provider2;
        this.mPromptViewModelProvider = provider3;
        this.mCredentialViewModelFactory = factory;
        this.mOplusAuthController = oplusAuthControllerEx;
        Executor mainExecutor = context.getMainExecutor();
        AuthController$$ExternalSyntheticLambda0 authController$$ExternalSyntheticLambda0 = new AuthController$$ExternalSyntheticLambda0();
        authController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        keyguardManager.addKeyguardLockedStateListener(mainExecutor, authController$$ExternalSyntheticLambda0);
        BiometricDisplayListener.SensorType.Generic generic = BiometricDisplayListener.SensorType.Generic.INSTANCE;
        AuthController$$ExternalSyntheticLambda1 authController$$ExternalSyntheticLambda1 = new AuthController$$ExternalSyntheticLambda1();
        authController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrientationListener = new BiometricDisplayListener(context, displayManager, handler, generic, authController$$ExternalSyntheticLambda1);
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mPanelInteractionDetector = authDialogPanelInteractionDetector;
        this.mDisplay = context.getDisplay();
        updateSensorLocations();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).registerReceiver(broadcastReceiver, intentFilter, null, null, 2);
        this.mSensorPrivacyManager = (SensorPrivacyManager) context.getSystemService(SensorPrivacyManager.class);
        this.mWindowManagerProvider = windowManagerProvider;
        this.mFocusedDisplayRepository = focusedDisplayRepository;
    }

    private int getCredentialType() {
        SomeArgs someArgs = this.mCurrentDialogArgs;
        if (someArgs == null) {
            return -1;
        }
        return someArgs.argi2;
    }

    @Nullable
    private Point getFingerprintSensorLocationInNaturalOrientation() throws Resources.NotFoundException {
        if (getUdfpsLocation() != null) {
            return getUdfpsLocation();
        }
        int naturalWidth = this.mCachedDisplayInfo.getNaturalWidth() / 2;
        try {
            naturalWidth = this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_fingerprint_sensor_center_screen_location_x);
        } catch (Resources.NotFoundException unused) {
        }
        return new Point((int) (naturalWidth * this.mScaleFactor), (int) (this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_fingerprint_sensor_center_screen_location_y) * this.mScaleFactor));
    }

    public final void addCallback(Callback callback) {
        this.mCallbacks.add(callback);
    }

    public final void cancelSecondaryDisplayToast() {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        Toast toast = this.mSecondaryDisplayToast;
        if (toast != null) {
            toast.cancel();
            this.mSecondaryDisplayToast = null;
        }
    }

    public final void closeDialog(int i, String str) {
        if (isShowing()) {
            Log.i("AuthController", "Close BP, reason :".concat(str));
            this.mCurrentDialog.animateAway(0, false);
            this.mCurrentDialog = null;
            Iterator it = ((HashSet) this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onBiometricPromptDismissed(i, getCredentialType());
            }
            try {
                IBiometricSysuiReceiver iBiometricSysuiReceiver = this.mReceiver;
                if (iBiometricSysuiReceiver != null) {
                    iBiometricSysuiReceiver.onDialogDismissed(i, (byte[]) null);
                    this.mReceiver = null;
                }
            } catch (RemoteException e) {
                Log.e("AuthController", "Remote exception", e);
            }
            cancelSecondaryDisplayToast();
        }
    }

    @Override // com.android.systemui.doze.DozeReceiver
    public final void dozeTimeTick() {
        UdfpsController udfpsController = this.mUdfpsController;
        if (udfpsController != null) {
            udfpsController.getClass();
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        printWriter.println("  mCachedDisplayInfo=" + this.mCachedDisplayInfo);
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mScaleFactor="), this.mScaleFactor, printWriter, "  fingerprintSensorLocationInNaturalOrientation=");
        sbM.append(getFingerprintSensorLocationInNaturalOrientation());
        printWriter.println(sbM.toString());
        printWriter.println("  fingerprintSensorLocation=" + getFingerprintSensorLocation());
        printWriter.println("  udfpsBounds=" + this.mUdfpsBounds);
        printWriter.println("  allFingerprintAuthenticatorsRegistered=" + this.mAllFingerprintAuthenticatorsRegistered);
        printWriter.println("  currentDialog=" + authContainerView);
        if (authContainerView != null) {
            printWriter.println("    isAttachedToWindow=" + authContainerView.isAttachedToWindow());
            StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    containerState="), authContainerView.mContainerState, printWriter, "    pendingCallbackReason=");
            sbM2.append(authContainerView.mPendingCallbackReason);
            printWriter.println(sbM2.toString());
            OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    config exist="), authContainerView.mConfig != null, printWriter);
            if (authContainerView.mConfig != null) {
                OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    config.sensorIds exist="), authContainerView.mConfig.mSensorIds != null, printWriter);
            }
        }
    }

    public final IBiometricSysuiReceiver getCurrentReceiver(long j) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            Log.w("AuthController", "shouldNotifyReceiver: dialog already gone");
            return null;
        }
        if (j != authContainerView.getRequestId()) {
            Log.w("AuthController", "shouldNotifyReceiver: requestId doesn't match");
            return null;
        }
        if (this.mReceiver == null) {
            Log.w("AuthController", "getCurrentReceiver: Receiver is null");
        }
        return this.mReceiver;
    }

    public final String getErrorString(int i, int i2, int i3) {
        return i != 2 ? i != 8 ? "" : FaceManager.getErrorString(this.mContext, i2, i3) : FingerprintManager.getErrorString(this.mContext, i2, i3);
    }

    @Nullable
    public List<FingerprintSensorPropertiesInternal> getFingerprintProperties() {
        return this.mFpProps;
    }

    @Nullable
    public Point getFingerprintSensorLocation() {
        return this.mFingerprintSensorLocation;
    }

    public float getScaleFactor() {
        return this.mScaleFactor;
    }

    @Nullable
    public List<FingerprintSensorPropertiesInternal> getSfpsProps() {
        return this.mSidefpsProps;
    }

    @Nullable
    public Point getUdfpsLocation() {
        if (this.mUdfpsController != null && this.mUdfpsBounds != null) {
            return new Point(this.mUdfpsBounds.centerX(), this.mUdfpsBounds.centerY());
        }
        Log.d("AuthController", "getUdfpsLocation is null");
        return null;
    }

    @Nullable
    public List<FingerprintSensorPropertiesInternal> getUdfpsProps() {
        return this.mUdfpsProps;
    }

    public float getUdfpsRadius() {
        Rect rect;
        if (this.mUdfpsController != null && (rect = this.mUdfpsBounds) != null) {
            return rect.height() / 2.0f;
        }
        Log.d("AuthController", "not get udfpsRadius");
        return -1.0f;
    }

    @Nullable
    public IUdfpsRefreshRateRequestCallback getUdfpsRefreshRateCallback() {
        return this.mUdfpsRefreshRateRequestCallback;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleShowOrHideGlobalActionsMenu() {
        closeDialog(3, "PowerMenu shown");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleSystemKey(KeyEvent keyEvent) {
        this.mOplusAuthController.handleSystemKey(keyEvent, this.mCurrentDialog, this.mContext, this.mHandler);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void hideAuthenticationDialog(long j) {
        cancelSecondaryDisplayToast();
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            return;
        }
        if (j != authContainerView.getRequestId()) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "ignore - ids do not match: ", " current: ");
            sbM.append(this.mCurrentDialog.getRequestId());
            Log.w("AuthController", sbM.toString());
        } else {
            this.mCurrentDialog.animateAway(0, false);
            Iterator it = ((HashSet) this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onBiometricPromptDismissed(6, getCredentialType());
            }
            this.mCurrentDialog = null;
        }
    }

    public final boolean isFaceAuthEnrolled(int i) {
        if (this.mFaceProps == null) {
            return false;
        }
        return this.mFaceEnrolledForUser.get(i);
    }

    public final boolean isFingerprintEnrolled(int i) {
        return ((Boolean) ((HashMap) this.mFpEnrolledForUser).getOrDefault(Integer.valueOf(i), Boolean.FALSE)).booleanValue();
    }

    public final boolean isOpticalUdfpsEnrolled(int i) {
        List list;
        return isUdfpsEnrolled(i) && (list = this.mUdfpsProps) != null && ((FingerprintSensorPropertiesInternal) list.get(0)).sensorType == 3;
    }

    public final boolean isOwnerInBackground() {
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            return false;
        }
        String opPackageName = authContainerView.getOpPackageName();
        boolean zIsSystemAppOrInBackground = Utils.isSystemAppOrInBackground(this.mActivityTaskManager, this.mContext, opPackageName, this.mCurrentDialog.getClassNameIfItIsConfirmDeviceCredentialActivity());
        if (zIsSystemAppOrInBackground) {
            MotionLayout$$ExternalSyntheticOutline0.m("Evicting client due to top activity is not : ", opPackageName, "AuthController");
        }
        return zIsSystemAppOrInBackground;
    }

    public final boolean isSfpsSupported() {
        return (getSfpsProps() == null || getSfpsProps().isEmpty()) ? false : true;
    }

    public final boolean isShowing() {
        return this.mCurrentDialog != null;
    }

    public final boolean isUdfpsEnrolled(int i) {
        if (this.mUdfpsController == null) {
            return false;
        }
        return this.mUdfpsEnrolledForUser.get(i);
    }

    public final boolean isUdfpsSupported() {
        return (getUdfpsProps() == null || getUdfpsProps().isEmpty()) ? false : true;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onBiometricAuthenticated(int i) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (!this.mOplusAuthController.handleVibrateSuccess(authContainerView != null ? authContainerView.getOpPackageName() : null)) {
            String str = getClass().getSimpleName() + ", modality = " + i + "BP::success";
            VibratorHelper vibratorHelper = this.mVibratorHelper;
            vibratorHelper.getClass();
            vibratorHelper.vibrate(Process.myUid(), "com.android.systemui", VibratorHelper.BIOMETRIC_SUCCESS_VIBRATION_EFFECT, str, VibratorHelper.COMMUNICATION_REQUEST_VIBRATION_ATTRIBUTES);
        }
        AuthContainerView authContainerView2 = this.mCurrentDialog;
        if (authContainerView2 == null) {
            Log.w("AuthController", "onBiometricAuthenticated callback but dialog gone");
        } else if (authContainerView2.mBiometricView == null) {
            Log.e("AuthContainerView", "onAuthenticationSucceeded(): mBiometricView is null");
        } else {
            authContainerView2.hideSideFpTipView();
            authContainerView2.mBiometricView.onAuthenticationSucceeded(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onBiometricError(int i, int i2, int i3) {
        String string;
        AuthContainerView authContainerView = this.mCurrentDialog;
        String opPackageName = authContainerView != null ? authContainerView.getOpPackageName() : null;
        OplusAuthControllerEx oplusAuthControllerEx = this.mOplusAuthController;
        if (!oplusAuthControllerEx.handleVibrateError(opPackageName)) {
            String str = getClass().getSimpleName() + ", modality = " + i + "BP::error";
            VibratorHelper vibratorHelper = this.mVibratorHelper;
            vibratorHelper.getClass();
            vibratorHelper.vibrate(Process.myUid(), "com.android.systemui", VibratorHelper.BIOMETRIC_ERROR_VIBRATION_EFFECT, str, VibratorHelper.COMMUNICATION_REQUEST_VIBRATION_ATTRIBUTES);
        }
        boolean z = false;
        z = false;
        Object[] objArr = i2 == 7 || i2 == 9;
        Object[] objArr2 = i2 == 1 && this.mSensorPrivacyManager.isSensorPrivacyEnabled(1, 2);
        Object[] objArr3 = i2 == 100 || i2 == 3 || i2 == 16 || i2 == 2 || objArr2 == true;
        AuthContainerView authContainerView2 = this.mCurrentDialog;
        if (authContainerView2 == null) {
            Log.w("AuthController", "onBiometricError callback but dialog is gone");
            return;
        }
        if (objArr == true) {
            if (!Utils.isIdentityCheck(authContainerView2.mConfig.mPromptInfo)) {
                this.mCurrentDialog.animateToCredentialUI();
                return;
            }
            String errorString = getErrorString(i, i2, i3);
            Fragment$5$$ExternalSyntheticOutline0.m("onBiometricError, lockout and identityCheck: ", errorString, "AuthController");
            Spaghetti spaghetti = this.mCurrentDialog.mBiometricView;
            if (spaghetti != null) {
                spaghetti.onError(i, errorString);
                return;
            } else {
                Log.e("AuthContainerView", "onError(): mBiometricView is null");
                return;
            }
        }
        if (objArr3 == true) {
            if (i2 == 100 || i2 == 3 || i2 == 2) {
                int i4 = this.mCurrentDialogArgs.argi1;
                string = this.mContext.getString((isFaceAuthEnrolled(i4) && isFingerprintEnrolled(i4)) ? i == 8 ? ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().getUseFingerPrintInsteadStr() : ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPromptIconViewBinder().getFingerprintErrorNotMatchStr() : android.R.string.config_chooserActivity);
            } else {
                string = getErrorString(i, i2, i3);
            }
            if (objArr2 != true) {
                this.mCurrentDialog.onAuthenticationFailed(i, string);
                return;
            }
            AuthController$$ExternalSyntheticLambda3 authController$$ExternalSyntheticLambda3 = new AuthController$$ExternalSyntheticLambda3(z ? 1 : 0);
            authController$$ExternalSyntheticLambda3.f$0 = this;
            authController$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            this.mHandler.postDelayed(authController$$ExternalSyntheticLambda3, 500L);
            return;
        }
        String errorString2 = getErrorString(i, i2, i3);
        if (i == 8) {
            AuthContainerView authContainerView3 = this.mCurrentDialog;
            List list = this.mFaceProps;
            if (list != null && !list.isEmpty()) {
                z = true;
            }
            if (oplusAuthControllerEx.handleOnBiometricError(authContainerView3, i2, errorString2, z)) {
                return;
            }
        }
        Spaghetti spaghetti2 = this.mCurrentDialog.mBiometricView;
        if (spaghetti2 != null) {
            spaghetti2.onError(i, errorString2);
        } else {
            Log.e("AuthContainerView", "onError(): mBiometricView is null");
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onBiometricHelp(int i, String str) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            Log.w("AuthController", "onBiometricHelp callback but dialog gone");
            return;
        }
        Spaghetti spaghetti = authContainerView.mBiometricView;
        if (spaghetti != null) {
            spaghetti.onHelp(i, str);
        } else {
            Log.e("AuthContainerView", "onHelp(): mBiometricView is null");
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        updateSensorLocations();
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() || (FeatureOption.isLargeScreenFolding() && DeviceStateController.getInstance().isOpenOrHalfOpen())) {
            int i = this.mOrientation;
            int i2 = configuration.orientation;
            if (i != i2) {
                this.mOrientation = i2;
                AuthContainerView authContainerView = this.mCurrentDialog;
                if (authContainerView != null) {
                    authContainerView.onCredentialViewOrientationChanged(configuration);
                    return;
                }
                return;
            }
        }
        AuthContainerView authContainerView2 = this.mCurrentDialog;
        if (authContainerView2 != null) {
            PromptViewModel viewModel = authContainerView2.getViewModel();
            this.mCurrentDialog.dismissWithoutCallback();
            this.mCurrentDialog = null;
            showDialog(this.mCurrentDialogArgs, false, viewModel);
        }
    }

    public final void onDismissed(long j, int i, byte[] bArr) {
        cancelSecondaryDisplayToast();
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView != null && j != authContainerView.getRequestId()) {
            Log.w("AuthController", "requestId doesn't match, skip onDismissed");
            return;
        }
        IBiometricSysuiReceiver iBiometricSysuiReceiver = this.mReceiver;
        if (iBiometricSysuiReceiver == null) {
            Log.e("AuthController", "sendResultAndCleanUp: Receiver is null");
            return;
        }
        try {
            iBiometricSysuiReceiver.onDialogDismissed(i, bArr);
        } catch (RemoteException e) {
            Log.w("AuthController", "Remote exception", e);
        }
        if (this.mCurrentDialog == null) {
            Log.w("AuthController", "Dialog already dismissed");
        }
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onBiometricPromptDismissed(i, getCredentialType());
        }
        this.mReceiver = null;
        this.mCurrentDialog = null;
    }

    public final void removeCallback(Callback callback) {
        this.mCallbacks.remove(callback);
    }

    @VisibleForTesting
    public Point rotateToCurrentOrientation(Point point, DisplayInfo displayInfo) {
        RotationUtils.rotatePoint(point, displayInfo.rotation, displayInfo.getNaturalWidth(), displayInfo.getNaturalHeight());
        return point;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        Job job = this.mBiometricContextListenerJob;
        if (job != null) {
            job.cancel(null);
        }
        this.mBiometricContextListenerJob = ((LogContextInteractor) this.mLogContextInteractor.get()).addBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        this.mUdfpsRefreshRateRequestCallback = iUdfpsRefreshRateRequestCallback;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showAuthenticationDialog(PromptInfo promptInfo, IBiometricSysuiReceiver iBiometricSysuiReceiver, int[] iArr, boolean z, boolean z2, int i, long j, String str, long j2) throws Resources.NotFoundException {
        boolean z3;
        promptInfo.getAuthenticators();
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = promptInfo;
        someArgsObtain.arg2 = iBiometricSysuiReceiver;
        someArgsObtain.arg3 = iArr;
        someArgsObtain.arg4 = Boolean.valueOf(z);
        someArgsObtain.arg5 = Boolean.valueOf(z2);
        someArgsObtain.argi1 = i;
        someArgsObtain.argi2 = this.mLockPatternUtils.getCredentialTypeForUser(i);
        someArgsObtain.arg6 = str;
        someArgsObtain.argl1 = j;
        someArgsObtain.argl2 = j2;
        if (this.mCurrentDialog != null) {
            Log.w("AuthController", "mCurrentDialog: " + this.mCurrentDialog);
            z3 = true;
        } else {
            z3 = false;
        }
        showDialog(someArgsObtain, z3, (PromptViewModel) this.mPromptViewModelProvider.get());
    }

    public final void showDialog(SomeArgs someArgs, boolean z, PromptViewModel promptViewModel) throws Resources.NotFoundException {
        WindowManager windowManager;
        Display display;
        Execution execution = this.mExecution;
        ((ExecutionImpl) execution).assertIsMainThread();
        this.mCurrentDialogArgs = someArgs;
        PromptInfo promptInfo = (PromptInfo) someArgs.arg1;
        int[] iArr = (int[]) someArgs.arg3;
        ((Boolean) someArgs.arg4).getClass();
        boolean zBooleanValue = ((Boolean) someArgs.arg5).booleanValue();
        int i = someArgs.argi1;
        String str = (String) someArgs.arg6;
        long j = someArgs.argl1;
        long j2 = someArgs.argl2;
        cancelSecondaryDisplayToast();
        UserManager userManager = this.mUserManager;
        LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
        AuthContainerView.Config config = new AuthContainerView.Config();
        config.mRequestId = -1L;
        config.mContext = this.mOplusAuthController.createDialogContext(this.mContext);
        config.mCallback = this;
        config.mPromptInfo = promptInfo;
        config.mRequireConfirmation = zBooleanValue;
        config.mUserId = i;
        config.mOpPackageName = str;
        config.mSkipIntro = z;
        config.mOperationId = j;
        config.mRequestId = j2;
        config.mSensorIds = iArr;
        AuthContainerView authContainerView = new AuthContainerView(config, this.mApplicationCoroutineScope, this.mFpProps, this.mFaceProps, this.mWakefulnessLifecycle, userManager, lockPatternUtils, this.mInteractionJankMonitor, this.mPromptSelectorInteractor, promptViewModel, this.mCredentialViewModelFactory, this.mVibratorHelper, this.mMSDLPlayer, this.mPanelInteractionDetector, this.mPromptFallbackViewModelFactory);
        AuthContainerView authContainerView2 = this.mCurrentDialog;
        if (authContainerView2 != null) {
            authContainerView2.dismissWithoutCallback();
        }
        this.mReceiver = (IBiometricSysuiReceiver) someArgs.arg2;
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onBiometricPromptShown(promptInfo);
        }
        this.mCurrentDialog = authContainerView;
        if (promptInfo.isAllowBackgroundAuthentication() || !isOwnerInBackground()) {
            if (this.mUserManager.isVisibleBackgroundUsersSupported()) {
                UserManager userManager2 = (UserManager) this.mContext.createContextAsUser(UserHandle.of(i), 0).getSystemService(UserManager.class);
                if (userManager2 == null) {
                    WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "unable to get UserManager for user=", "AuthController");
                } else if (userManager2.isUserVisible()) {
                    int mainDisplayIdAssignedToUser = userManager2.getMainDisplayIdAssignedToUser();
                    if (mainDisplayIdAssignedToUser == -1) {
                        WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "unable to get display assigned to user=", "AuthController");
                    } else {
                        Display display2 = this.mDisplayManager.getDisplay(mainDisplayIdAssignedToUser);
                        if (display2 == null) {
                            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "unable to get Display for user=", "AuthController");
                        } else {
                            windowManager = ((WindowManagerProviderImpl) this.mWindowManagerProvider).getWindowManager(this.mContext.createDisplayContext(display2));
                        }
                    }
                } else {
                    windowManager = this.mWindowManager;
                }
                windowManager = null;
            } else {
                windowManager = this.mWindowManager;
            }
            if (windowManager != null) {
                Log.i("AuthController", "show dialog");
                this.mCurrentDialog.show(windowManager);
                int iIntValue = ((Integer) this.mFocusedDisplayRepository.getFocusedDisplayId().getValue()).intValue();
                if (iIntValue != 0 && (display = this.mDisplayManager.getDisplay(iIntValue)) != null) {
                    Toast toastMakeText = Toast.makeText(this.mContext.createDisplayContext(display), android.R.string.config_bodyFontFamilyMedium, 1);
                    this.mSecondaryDisplayToast = toastMakeText;
                    toastMakeText.show();
                }
            } else {
                closeDialog(9, "unable to get WM instance for user");
            }
        } else {
            ((ExecutionImpl) execution).assertIsMainThread();
            closeDialog(3, "owner not in foreground");
        }
        this.mOrientation = this.mContext.getResources().getConfiguration().orientation;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws Resources.NotFoundException {
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        FingerprintManager fingerprintManager = this.mFingerprintManager;
        if (fingerprintManager != null) {
            fingerprintManager.addAuthenticatorsRegisteredCallback(new AnonymousClass6());
        }
        FaceManager faceManager = this.mFaceManager;
        if (faceManager != null) {
            faceManager.addAuthenticatorsRegisteredCallback(new AnonymousClass7());
        }
        this.mActivityTaskManager.registerTaskStackListener(this.mTaskStackListener);
        this.mOrientationListener.enable();
        updateSensorLocations();
        Settings.Global.putInt(this.mContext.getContentResolver(), "scene_container_enabled", 0);
    }

    public final void updateSensorLocations() throws Resources.NotFoundException {
        this.mDisplay.getDisplayInfo(this.mCachedDisplayInfo);
        DisplayInfo displayInfo = this.mCachedDisplayInfo;
        this.mUdfpsUtils.getClass();
        Display.Mode maximumResolutionDisplayMode = DisplayUtils.getMaximumResolutionDisplayMode(displayInfo.supportedModes);
        float f = 1.0f;
        if (maximumResolutionDisplayMode != null) {
            float physicalPixelDisplaySizeRatio = DisplayUtils.getPhysicalPixelDisplaySizeRatio(maximumResolutionDisplayMode.getPhysicalWidth(), maximumResolutionDisplayMode.getPhysicalHeight(), displayInfo.getNaturalWidth(), displayInfo.getNaturalHeight());
            if (physicalPixelDisplaySizeRatio != Float.POSITIVE_INFINITY) {
                f = physicalPixelDisplaySizeRatio;
            }
        }
        this.mScaleFactor = f;
        updateUdfpsLocation();
        if (this.mFpProps == null) {
            this.mFingerprintSensorLocation = null;
        } else {
            this.mFingerprintSensorLocation = rotateToCurrentOrientation(getFingerprintSensorLocationInNaturalOrientation(), this.mCachedDisplayInfo);
        }
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onFingerprintLocationChanged();
        }
    }

    public final void updateUdfpsLocation() {
        List list;
        if (this.mUdfpsController == null || (list = this.mUdfpsProps) == null) {
            return;
        }
        FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal = (FingerprintSensorPropertiesInternal) list.get(0);
        Rect rect = this.mUdfpsBounds;
        UdfpsOverlayParams udfpsOverlayParams = this.mUdfpsOverlayParams;
        Rect rect2 = fingerprintSensorPropertiesInternal.getLocation().getRect();
        this.mUdfpsBounds = rect2;
        rect2.scale(this.mScaleFactor);
        UdfpsOverlayParams udfpsOverlayParams2 = new UdfpsOverlayParams(this.mUdfpsBounds, new Rect(0, this.mCachedDisplayInfo.getNaturalHeight() / 2, this.mCachedDisplayInfo.getNaturalWidth(), this.mCachedDisplayInfo.getNaturalHeight()), this.mCachedDisplayInfo.getNaturalWidth(), this.mCachedDisplayInfo.getNaturalHeight(), this.mScaleFactor, this.mCachedDisplayInfo.rotation, fingerprintSensorPropertiesInternal.sensorType);
        this.mUdfpsOverlayParams = udfpsOverlayParams2;
        UdfpsController udfpsController = this.mUdfpsController;
        if (udfpsController.mSensorProps.sensorId != fingerprintSensorPropertiesInternal.sensorId) {
            udfpsController.mSensorProps = fingerprintSensorPropertiesInternal;
            Log.w("UdfpsController", "updateUdfpsParams | sensorId has changed");
        }
        if (!udfpsController.mOverlayParams.equals(udfpsOverlayParams2)) {
            udfpsController.mOverlayParams = udfpsOverlayParams2;
            UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
            if (udfpsControllerOverlay == null || udfpsControllerOverlay.getRequestReason() != 4) {
                UdfpsControllerOverlay udfpsControllerOverlay2 = udfpsController.mOverlay;
                if (udfpsControllerOverlay2 != null) {
                    udfpsController.hideUdfpsOverlay();
                    udfpsController.showUdfpsOverlay(udfpsControllerOverlay2);
                }
            } else {
                udfpsController.mOverlay.updateOverlayParams(udfpsController.mOverlayParams);
            }
        }
        if (Objects.equals(rect, this.mUdfpsBounds) && Objects.equals(udfpsOverlayParams, this.mUdfpsOverlayParams)) {
            return;
        }
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onUdfpsLocationChanged(this.mUdfpsOverlayParams);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        default void onAllAuthenticatorsRegistered(int i) {
        }

        default void onBiometricPromptDismissed(int i, int i2) {
            onBiometricPromptDismissed();
        }

        default void onBiometricPromptShown(PromptInfo promptInfo) {
            onBiometricPromptShown();
        }

        default void onEnrollStateChanged() {
        }

        default void onEnrollmentsChanged(int i) {
        }

        default void onEnrollmentsChanged(BiometricType biometricType, int i, boolean z) {
        }

        default void onFingerprintLocationChanged() {
        }

        default void onUdfpsLocationChanged(UdfpsOverlayParams udfpsOverlayParams) {
        }

        default void onBiometricPromptDismissed() {
        }

        default void onBiometricPromptShown() {
        }
    }
}
