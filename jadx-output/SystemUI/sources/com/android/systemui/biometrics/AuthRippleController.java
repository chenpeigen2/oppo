package com.android.systemui.biometrics;

import android.content.Context;
import android.graphics.Point;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.DisplayMetrics;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.deviceentry.domain.interactor.AuthRippleInteractor;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.CircleReveal;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.ViewController;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthRippleController extends ViewController implements CoreStartable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AuthRippleController";
    private final AuthController authController;
    private final AuthRippleController$authControllerCallback$1 authControllerCallback;
    private final AuthRippleInteractor authRippleInteractor;
    private LightRevealEffect circleReveal;
    private final CommandRegistry commandRegistry;
    private final AuthRippleController$configurationChangedListener$1 configurationChangedListener;
    private final ConfigurationController configurationController;
    private final DisplayMetrics displayMetrics;
    private final FacePropertyRepository facePropertyRepository;
    private Point faceSensorLocation;
    private Point fingerprintSensorLocation;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final AuthRippleController$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    private final KeyguardLogger logger;
    private final NotificationShadeWindowController notificationShadeWindowController;
    private final StatusBarStateController statusBarStateController;
    private final Context sysuiContext;
    private UdfpsController udfpsController;
    private final AuthRippleController$udfpsControllerCallback$1 udfpsControllerCallback;
    private final Provider udfpsControllerProvider;
    public float udfpsRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthRippleController$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.AuthRippleController$1$1, reason: invalid class name and collision with other inner class name */
        final class C00841 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AuthRippleController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.AuthRippleController$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C00851 implements FlowCollector {
                public /* synthetic */ AuthRippleController this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    BiometricUnlockSource biometricUnlockSource = (BiometricUnlockSource) obj;
                    BiometricUnlockSource biometricUnlockSource2 = BiometricUnlockSource.FINGERPRINT_SENSOR;
                    AuthRippleController authRippleController = this.this$0;
                    if (biometricUnlockSource == biometricUnlockSource2) {
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FINGERPRINT);
                    } else {
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FACE);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00841(AuthRippleController authRippleController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = authRippleController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00841(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00841) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow showUnlockRipple = this.this$0.authRippleInteractor.getShowUnlockRipple();
                    AuthRippleController authRippleController = this.this$0;
                    C00851 c00851 = new C00851();
                    c00851.this$0 = authRippleController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (showUnlockRipple.collect(c00851, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = AuthRippleController.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C00841 c00841 = new C00841(AuthRippleController.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c00841, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class AuthRippleCommand implements Command {
        public /* synthetic */ AuthRippleController this$0;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            AuthRippleController authRippleController = this.this$0;
            if (list.isEmpty()) {
                printWriter.println("invalid command");
                help(printWriter);
                return;
            }
            String str = list.get(0);
            switch (str.hashCode()) {
                case -1375934236:
                    if (str.equals("fingerprint")) {
                        printWriter.println("fingerprint ripple sensorLocation=" + authRippleController.getFingerprintSensorLocation());
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FINGERPRINT);
                        return;
                    }
                    break;
                case -1349088399:
                    if (str.equals("custom")) {
                        if (list.size() != 3 || StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(list.get(1)) == null || StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(list.get(2)) == null) {
                            printWriter.println("invalid command");
                            help(printWriter);
                            return;
                        }
                        printWriter.println("custom ripple sensorLocation=" + ((Object) list.get(1)) + ", " + ((Object) list.get(2)));
                        ((AuthRippleView) authRippleController.mView).setSensorLocation(new Point(Integer.parseInt(list.get(1)), Integer.parseInt(list.get(2))));
                        authRippleController.showUnlockedRipple();
                        return;
                    }
                    break;
                case 3135069:
                    if (str.equals(KeyguardSecurityStatistic.FACE_TYPE)) {
                        printWriter.println("face ripple sensorLocation=" + authRippleController.faceSensorLocation);
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FACE);
                        return;
                    }
                    break;
                case 95997746:
                    if (str.equals("dwell")) {
                        AuthRippleController.access$showDwellRipple(authRippleController);
                        printWriter.println("lock screen dwell ripple: \n\tsensorLocation=" + authRippleController.getFingerprintSensorLocation() + "\n\tudfpsRadius=" + authRippleController.udfpsRadius);
                        return;
                    }
                    break;
            }
            printWriter.println("invalid command");
            help(printWriter);
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar auth-ripple <command>", "Available commands:", "  dwell", "  fingerprint");
            printWriter.println("  face");
            printWriter.println("  custom <x-location: int> <y-location: int>");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthRippleController$showUnlockedRipple$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class RunnableC12071 implements Runnable {
        public /* synthetic */ AuthRippleController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ((NotificationShadeWindowControllerImpl) this.this$0.notificationShadeWindowController).setForcePluginOpen(this.this$0, false);
        }
    }

    public AuthRippleController(Context context, AuthController authController, ConfigurationController configurationController, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, CommandRegistry commandRegistry, NotificationShadeWindowController notificationShadeWindowController, Provider provider, StatusBarStateController statusBarStateController, DisplayMetrics displayMetrics, KeyguardLogger keyguardLogger, AuthRippleInteractor authRippleInteractor, FacePropertyRepository facePropertyRepository, AuthRippleView authRippleView) {
        super(authRippleView);
        this.sysuiContext = context;
        this.authController = authController;
        this.configurationController = configurationController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.commandRegistry = commandRegistry;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.udfpsControllerProvider = provider;
        this.statusBarStateController = statusBarStateController;
        this.displayMetrics = displayMetrics;
        this.logger = keyguardLogger;
        this.authRippleInteractor = authRippleInteractor;
        this.facePropertyRepository = facePropertyRepository;
        this.udfpsRadius = -1.0f;
        if (!keyguardUpdateMonitor.useOplusBiometricUnlock() && authRippleView != null) {
            RepeatWhenAttachedKt.repeatWhenAttached$default(authRippleView, null, new AnonymousClass1(null), 3);
        }
        AuthRippleController$keyguardUpdateMonitorCallback$1 authRippleController$keyguardUpdateMonitorCallback$1 = new AuthRippleController$keyguardUpdateMonitorCallback$1();
        authRippleController$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = authRippleController$keyguardUpdateMonitorCallback$1;
        AuthRippleController$configurationChangedListener$1 authRippleController$configurationChangedListener$1 = new AuthRippleController$configurationChangedListener$1();
        authRippleController$configurationChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationChangedListener = authRippleController$configurationChangedListener$1;
        AuthRippleController$udfpsControllerCallback$1 authRippleController$udfpsControllerCallback$1 = new AuthRippleController$udfpsControllerCallback$1();
        authRippleController$udfpsControllerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.udfpsControllerCallback = authRippleController$udfpsControllerCallback$1;
        AuthRippleController$authControllerCallback$1 authRippleController$authControllerCallback$1 = new AuthRippleController$authControllerCallback$1();
        authRippleController$authControllerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.authControllerCallback = authRippleController$authControllerCallback$1;
    }

    public static final void access$showDwellRipple(AuthRippleController authRippleController) {
        authRippleController.fingerprintSensorLocation = authRippleController.authController.getFingerprintSensorLocation();
        authRippleController.faceSensorLocation = (Point) authRippleController.facePropertyRepository.getSensorLocation().getValue();
        Point point = authRippleController.fingerprintSensorLocation;
        if (point != null) {
            ((AuthRippleView) authRippleController.mView).setFingerprintSensorLocation(point, authRippleController.udfpsRadius);
            ((AuthRippleView) authRippleController.mView).startDwellRipple(authRippleController.statusBarStateController.isDozing());
        }
    }

    public static final void access$showUnlockRippleInternal(AuthRippleController authRippleController, BiometricSourceType biometricSourceType) {
        boolean z = ((KeyguardStateControllerImpl) authRippleController.keyguardStateController).mShowing;
        boolean z2 = !z;
        boolean zIsUnlockingWithBiometricAllowed = authRippleController.keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(biometricSourceType);
        boolean z3 = !zIsUnlockingWithBiometricAllowed;
        if (!z || !zIsUnlockingWithBiometricAllowed) {
            authRippleController.logger.notShowingUnlockRipple(z2, z3);
            return;
        }
        authRippleController.fingerprintSensorLocation = authRippleController.authController.getFingerprintSensorLocation();
        Point point = (Point) authRippleController.facePropertyRepository.getSensorLocation().getValue();
        authRippleController.faceSensorLocation = point;
        if (biometricSourceType != BiometricSourceType.FINGERPRINT) {
            if (biometricSourceType != BiometricSourceType.FACE || point == null) {
                return;
            }
            ((AuthRippleView) authRippleController.mView).setSensorLocation(point);
            int i = point.x;
            int i2 = point.y;
            int iMax = Math.max(i, authRippleController.displayMetrics.widthPixels - i);
            int i3 = point.y;
            authRippleController.circleReveal = new CircleReveal(i, i2, 0, Math.max(iMax, Math.max(i3, authRippleController.displayMetrics.heightPixels - i3)));
            authRippleController.logger.showingUnlockRippleAt(point.x, point.y, "Face unlock ripple");
            authRippleController.showUnlockedRipple();
            return;
        }
        Point point2 = authRippleController.fingerprintSensorLocation;
        if (point2 != null) {
            ((AuthRippleView) authRippleController.mView).setFingerprintSensorLocation(point2, authRippleController.udfpsRadius);
            int i4 = point2.x;
            int i5 = point2.y;
            int iMax2 = Math.max(i4, authRippleController.displayMetrics.widthPixels - i4);
            int i6 = point2.y;
            authRippleController.circleReveal = new CircleReveal(i4, i5, 0, Math.max(iMax2, Math.max(i6, authRippleController.displayMetrics.heightPixels - i6)));
            authRippleController.logger.showingUnlockRippleAt(point2.x, point2.y, "FP sensor radius: " + authRippleController.udfpsRadius);
            authRippleController.showUnlockedRipple();
        }
    }

    public final Point getFingerprintSensorLocation() {
        return this.fingerprintSensorLocation;
    }

    @Override // com.android.systemui.util.ViewController
    public final void init() {
        if (this.keyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        super.init();
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        this.authController.addCallback(this.authControllerCallback);
        updateRippleColor();
        updateUdfpsDependentParams();
        UdfpsController udfpsController = this.udfpsController;
        if (udfpsController != null) {
            udfpsController.mCallbacks.add(this.udfpsControllerCallback);
        }
        this.configurationController.addCallback(this.configurationChangedListener);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
        CommandRegistry commandRegistry = this.commandRegistry;
        AuthRippleController$$ExternalSyntheticLambda0 authRippleController$$ExternalSyntheticLambda0 = new AuthRippleController$$ExternalSyntheticLambda0();
        authRippleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("auth-ripple", authRippleController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        UdfpsController udfpsController = this.udfpsController;
        if (udfpsController != null) {
            udfpsController.mCallbacks.remove(this.udfpsControllerCallback);
        }
        this.authController.removeCallback(this.authControllerCallback);
        this.keyguardUpdateMonitor.removeCallback(this.keyguardUpdateMonitorCallback);
        this.configurationController.removeCallback(this.configurationChangedListener);
        this.commandRegistry.unregisterCommand("auth-ripple");
        ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController).setForcePluginOpen(this, false);
    }

    public final void setFingerprintSensorLocation(Point point) {
        this.fingerprintSensorLocation = point;
    }

    public final void showUnlockedRipple() {
        ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController).setForcePluginOpen(this, true);
        AuthRippleView authRippleView = (AuthRippleView) this.mView;
        RunnableC12071 runnableC12071 = new RunnableC12071();
        runnableC12071.this$0 = this;
        VarHandle.storeStoreFence();
        authRippleView.startUnlockedRipple(runnableC12071);
    }

    public final void updateRippleColor() {
        ((AuthRippleView) this.mView).setLockScreenColor(com.android.settingslib.Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, this.sysuiContext));
    }

    public final void updateUdfpsDependentParams() {
        UdfpsController udfpsController;
        List<FingerprintSensorPropertiesInternal> udfpsProps = this.authController.getUdfpsProps();
        if (udfpsProps == null || udfpsProps.size() <= 0) {
            return;
        }
        this.udfpsController = (UdfpsController) this.udfpsControllerProvider.get();
        this.udfpsRadius = this.authController.getUdfpsRadius();
        if (!((AuthRippleView) this.mView).isAttachedToWindow() || (udfpsController = this.udfpsController) == null) {
            return;
        }
        udfpsController.mCallbacks.add(this.udfpsControllerCallback);
    }
}
