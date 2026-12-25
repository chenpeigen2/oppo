package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.UserHandle;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.inputdevice.data.repository.PointerDeviceRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shade.PulsingGestureListener;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import dagger.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardTouchHandlingInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardTouchHandlingInteractor";
    private final StateFlow _isAnyPointerDeviceConnected;
    private final MutableStateFlow _isMenuVisible;
    private final MutableStateFlow _shouldOpenSettings;
    private final MutableStateFlow _udfpsAccessibilityOverlayBounds;
    private final AccessibilityManagerWrapper accessibilityManager;
    private final Context context;
    private Job delayedHideMenuJob;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceEntryFaceAuthInteractor faceAuthInteractor;
    private final StateFlow isDoubleTapHandlingEnabled;
    private final StateFlow isLongPressHandlingEnabled;
    private final StateFlow isMenuVisible;
    private final UiEventLogger logger;
    private final PointerDeviceRepository pointerDeviceRepository;
    private final PowerInteractor powerInteractor;
    private final PowerManager powerManager;
    private final PulsingGestureListener pulsingGestureListener;
    private final KeyguardRepository repository;
    private final CoroutineScope scope;
    private final SecureSettingsRepository secureSettingsRepository;
    private final StateFlow shouldOpenSettings;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final SystemClock systemClock;
    private final Flow udfpsAccessibilityOverlayBounds;
    private final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTouchHandlingInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardTouchHandlingInteractor.this.hideMenu();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static /* synthetic */ void getDEFAULT_POPUP_AUTO_HIDE_TIMEOUT_MS$annotations() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LogEvents implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LogEvents[] $VALUES;
        public static final LogEvents LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED;
        public static final LogEvents LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN;
        private final int _id;

        static {
            LogEvents logEvents = new LogEvents("LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN", 0, 1292);
            LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN = logEvents;
            LogEvents logEvents2 = new LogEvents("LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED", 1, 1293);
            LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED = logEvents2;
            LogEvents[] logEventsArr = {logEvents, logEvents2};
            $VALUES = logEventsArr;
            $ENTRIES = EnumEntriesKt.enumEntries(logEventsArr);
        }

        public LogEvents(String str, int i, int i2) {
            this._id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LogEvents valueOf(String str) {
            return (LogEvents) Enum.valueOf(LogEvents.class, str);
        }

        public static LogEvents[] values() {
            return (LogEvents[]) $VALUES.clone();
        }

        public int getId() {
            return this._id;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor$isLongPressHandlingEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14091 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C14091 c14091 = new C14091(4, (Continuation) obj4);
            c14091.Z$0 = zBooleanValue;
            c14091.Z$1 = zBooleanValue2;
            c14091.Z$2 = zBooleanValue3;
            return c14091.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((!z || z2 || z3) ? false : true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public KeyguardTouchHandlingInteractor(Context context, CoroutineScope coroutineScope, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardRepository keyguardRepository, UiEventLogger uiEventLogger, BroadcastDispatcher broadcastDispatcher, AccessibilityManagerWrapper accessibilityManagerWrapper, StatusBarKeyguardViewManager statusBarKeyguardViewManager, PulsingGestureListener pulsingGestureListener, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryInteractor deviceEntryInteractor, PowerInteractor powerInteractor, SecureSettingsRepository secureSettingsRepository, PowerManager powerManager, SystemClock systemClock, PointerDeviceRepository pointerDeviceRepository, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, Lazy lazy) {
        this.context = context;
        this.scope = coroutineScope;
        this.repository = keyguardRepository;
        this.logger = uiEventLogger;
        this.accessibilityManager = accessibilityManagerWrapper;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.pulsingGestureListener = pulsingGestureListener;
        this.faceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.powerInteractor = powerInteractor;
        this.secureSettingsRepository = secureSettingsRepository;
        this.powerManager = powerManager;
        this.systemClock = systemClock;
        this.pointerDeviceRepository = pointerDeviceRepository;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._udfpsAccessibilityOverlayBounds = MutableStateFlow;
        this.udfpsAccessibilityOverlayBounds = FlowKt.asStateFlow(MutableStateFlow);
        Flow flowCombine = context.getResources().getBoolean(R.bool.long_press_keyguard_customize_lockscreen_enabled) ? FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(KeyguardState.LOCKSCREEN), keyguardRepository.isQuickSettingsVisible(), ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled(), new C14091(4, null)) : FlowKt.flowOf(Boolean.FALSE);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.isLongPressHandlingEnabled = stateFlowStateIn;
        this.isDoubleTapHandlingEnabled = FlowKt.stateIn(FlowKt.flowOf(bool), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this._isAnyPointerDeviceConnected = FlowKt.stateIn(pointerDeviceRepository.isAnyPointerDeviceConnected(), coroutineScope, companion.getEagerly(), bool);
        this._isMenuVisible = StateFlowKt.MutableStateFlow(bool);
        this.isMenuVisible = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn, new KeyguardTouchHandlingInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._shouldOpenSettings = MutableStateFlow2;
        this.shouldOpenSettings = FlowKt.asStateFlow(MutableStateFlow2);
        if (context.getResources().getBoolean(R.bool.long_press_keyguard_customize_lockscreen_enabled)) {
            FlowKt.launchIn(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), (UserHandle) null, 0, (String) null, 14), new AnonymousClass1(null)), coroutineScope);
        }
    }

    public final void cancelAutomaticMenuHiding() {
        Job job = this.delayedHideMenuJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.delayedHideMenuJob = null;
    }

    public final StateFlow getShouldOpenSettings() {
        return this.shouldOpenSettings;
    }

    public final Flow getUdfpsAccessibilityOverlayBounds() {
        return this.udfpsAccessibilityOverlayBounds;
    }

    public final void hideMenu() {
        cancelAutomaticMenuHiding();
        this._isMenuVisible.setValue(Boolean.FALSE);
    }

    public final StateFlow isDoubleTapHandlingEnabled() {
        return this.isDoubleTapHandlingEnabled;
    }

    public final StateFlow isLongPressHandlingEnabled() {
        return this.isLongPressHandlingEnabled;
    }

    public final StateFlow isMenuVisible() {
        return this.isMenuVisible;
    }

    public final void onClick(float f, float f2) {
        this.pulsingGestureListener.onSingleTapUp(f, f2);
        if (this.faceAuthInteractor.canFaceAuthRun()) {
            this.faceAuthInteractor.onNotificationPanelClicked();
        } else if (((Boolean) this._isAnyPointerDeviceConnected.getValue()).booleanValue() && ((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).isAwake()) {
            this.statusBarKeyguardViewManager.showPrimaryBouncer("KeyguardTouchHandlingInteractor#attemptDeviceEntry", true);
        }
        if (((Boolean) this.wallpaperFocalAreaInteractor.getHasFocalArea().getValue()).booleanValue()) {
            this.wallpaperFocalAreaInteractor.sendTapPosition(f, f2);
        }
    }

    public final void onDoubleClick() {
        if (!((Boolean) this.isDoubleTapHandlingEnabled.getValue()).booleanValue()) {
            this.pulsingGestureListener.onDoubleTapEvent();
            return;
        }
        Log.d(TAG, "going to sleep due to double tap");
        PowerManager powerManager = this.powerManager;
        ((SystemClockImpl) this.systemClock).getClass();
        powerManager.goToSleep(android.os.SystemClock.uptimeMillis());
    }

    public final void onLongPress() {
        if (((Boolean) this.isLongPressHandlingEnabled.getValue()).booleanValue()) {
            this._isMenuVisible.setValue(Boolean.TRUE);
            cancelAutomaticMenuHiding();
            this.delayedHideMenuJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1(this, null), 7);
            this.logger.log(LogEvents.LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN);
        }
    }

    public final void onMenuTouchGestureEnded(boolean z) {
        if (!z) {
            cancelAutomaticMenuHiding();
            this.delayedHideMenuJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1(this, null), 7);
        } else {
            hideMenu();
            this.logger.log(LogEvents.LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED);
            this._shouldOpenSettings.setValue(Boolean.TRUE);
        }
    }

    public final void onSettingsShown() {
        this._shouldOpenSettings.setValue(Boolean.FALSE);
    }

    public final void setUdfpsAccessibilityOverlayBounds(Rect rect) {
        this._udfpsAccessibilityOverlayBounds.setValue(rect);
    }
}
