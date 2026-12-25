package com.oplus.systemui.statusbar.clock;

import android.os.Handler;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository;
import com.oplus.systemui.statusbar.SysUiStateControllerImpl;
import com.oplus.systemui.statusbar.clock.data.ClockSecondsRepository;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ClockSecondsController implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClockSecondsController";
    private final DumpManager dumpManager;
    private final Runnable expiryRunnable;
    public volatile boolean expiryScheduled;
    public volatile int lastAppliedMode;
    private final ClockSecondsRepository repository;
    private final CoroutineScope scope;
    private final ScreenLifecycle screenLifecycle;
    private final ClockSecondsController$screenObserver$1 screenObserver;
    private final StateFlow showSeconds;
    private final ClockSecondsStatisticsUtil statisticsUtil;
    private final SuperPowerSaveRepository superPowerSaveRepository;
    private final SysUiStateControllerImpl sysUiStateController;
    private final ClockSecondsTipHelper tipHelper;
    public boolean tipObservationEnabled;
    private final Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
    public volatile int lastAppliedUserId = -10000;
    public volatile int scheduledExpiryUserId = -10000;
    private String pendingTrackSource = ClockSecondsStatisticsUtil.SOURCE_SETTINGS;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.clock.ClockSecondsController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ClockSecondsController.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Triple triple = (Triple) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) triple.component1()).intValue();
            int iIntValue2 = ((Number) triple.component2()).intValue();
            long jLongValue = ((Number) triple.component3()).longValue();
            ClockSecondsController clockSecondsController = ClockSecondsController.this;
            ClockSecondsController$2$$ExternalSyntheticLambda0 clockSecondsController$2$$ExternalSyntheticLambda0 = new ClockSecondsController$2$$ExternalSyntheticLambda0();
            clockSecondsController$2$$ExternalSyntheticLambda0.f$0 = clockSecondsController;
            clockSecondsController$2$$ExternalSyntheticLambda0.f$1 = iIntValue;
            clockSecondsController$2$$ExternalSyntheticLambda0.f$2 = iIntValue2;
            clockSecondsController$2$$ExternalSyntheticLambda0.f$3 = jLongValue;
            VarHandle.storeStoreFence();
            clockSecondsController.runOnWorkHandler(clockSecondsController$2$$ExternalSyntheticLambda0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.clock.ClockSecondsController$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = ClockSecondsController.this.new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ClockSecondsController clockSecondsController = ClockSecondsController.this;
            ClockSecondsController$3$$ExternalSyntheticLambda0 clockSecondsController$3$$ExternalSyntheticLambda0 = new ClockSecondsController$3$$ExternalSyntheticLambda0();
            clockSecondsController$3$$ExternalSyntheticLambda0.f$0 = clockSecondsController;
            clockSecondsController$3$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            clockSecondsController.runOnWorkHandler(clockSecondsController$3$$ExternalSyntheticLambda0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$UMh00MMzJluGR-UNoQysTHzxSSI, reason: not valid java name */
    public static Unit m10488$r8$lambda$UMh00MMzJluGRUNoQysTHzxSSI(ClockSecondsController clockSecondsController, String str) {
        if (clockSecondsController.repository.getMode(clockSecondsController.repository.currentUserId()) == 1) {
            clockSecondsController.requireWorkThread();
            clockSecondsController.pendingTrackSource = str;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("stopShowingSeconds source=", str, "ClockSecondsController-->", "SystemUi--Statusbar");
            }
            ClockSecondsRepository.setModeAndDeadline$default(clockSecondsController.repository, 0, 0L, 0, 6);
        } else {
            clockSecondsController.requireWorkThread();
            clockSecondsController.pendingTrackSource = str;
            long jCurrentTimeMillis = System.currentTimeMillis() + 300000;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(clockSecondsController.repository.currentUserId(), "startFiveMinutes source=", str, " user=", " deadline=");
                sbM4621m.append(jCurrentTimeMillis);
                Log.d("SystemUi--Statusbar", "ClockSecondsController-->".concat(sbM4621m.toString()));
            }
            ClockSecondsRepository.setModeAndDeadline$default(clockSecondsController.repository, 1, jCurrentTimeMillis, 0, 4);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$ZZhl5DDOKtNIa5GZuO6Wm1QA-0Y, reason: not valid java name */
    public static Unit m10489$r8$lambda$ZZhl5DDOKtNIa5GZuO6Wm1QA0Y(ClockSecondsController clockSecondsController) {
        clockSecondsController.requireWorkThread();
        int iCurrentUserId = clockSecondsController.repository.currentUserId();
        clockSecondsController.onUserOrModeChanged(iCurrentUserId, clockSecondsController.repository.getMode(iCurrentUserId), clockSecondsController.repository.getDeadline(iCurrentUserId));
        clockSecondsController.tipObservationEnabled = true;
        return Unit.INSTANCE;
    }

    public ClockSecondsController(ClockSecondsRepository clockSecondsRepository, SuperPowerSaveRepository superPowerSaveRepository, ClockSecondsStatisticsUtil clockSecondsStatisticsUtil, ClockSecondsTipHelper clockSecondsTipHelper, DumpManager dumpManager, ScreenLifecycle screenLifecycle, SysUiStateControllerImpl sysUiStateControllerImpl, CoroutineScope coroutineScope) {
        this.repository = clockSecondsRepository;
        this.superPowerSaveRepository = superPowerSaveRepository;
        this.statisticsUtil = clockSecondsStatisticsUtil;
        this.tipHelper = clockSecondsTipHelper;
        this.dumpManager = dumpManager;
        this.screenLifecycle = screenLifecycle;
        this.sysUiStateController = sysUiStateControllerImpl;
        this.scope = coroutineScope;
        int i = 0;
        ClockSecondsController$expiryRunnable$1 clockSecondsController$expiryRunnable$1 = new ClockSecondsController$expiryRunnable$1(i);
        clockSecondsController$expiryRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.expiryRunnable = clockSecondsController$expiryRunnable$1;
        ClockSecondsController$screenObserver$1 clockSecondsController$screenObserver$1 = new ClockSecondsController$screenObserver$1();
        clockSecondsController$screenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenObserver = clockSecondsController$screenObserver$1;
        this.showSeconds = FlowKt.stateIn(FlowKt.filterNotNull(FlowKt.combine(clockSecondsRepository.getModeAndDeadline(), clockSecondsRepository.getLegacyClockSeconds(), superPowerSaveRepository.getSuperPowerSaveMode(), sysUiStateControllerImpl.isPanelExpanding(), new ClockSecondsController$showSeconds$1(this, null))), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        dumpManager.registerDumpable(this);
        screenLifecycle.addObserver(clockSecondsController$screenObserver$1);
        ClockSecondsController$$ExternalSyntheticLambda1 clockSecondsController$$ExternalSyntheticLambda1 = new ClockSecondsController$$ExternalSyntheticLambda1(i);
        clockSecondsController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        runOnWorkHandler(clockSecondsController$$ExternalSyntheticLambda1);
        FlowKt.launchIn(FlowKt.onEach(clockSecondsRepository.getUserAndModeAndDeadline(), new AnonymousClass2(null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(superPowerSaveRepository.getSuperPowerSaveMode(), new AnonymousClass3(null)), coroutineScope);
    }

    public static final void access$onExpiryLocked(ClockSecondsController clockSecondsController) {
        clockSecondsController.requireWorkThread();
        if (clockSecondsController.expiryScheduled) {
            int i = clockSecondsController.scheduledExpiryUserId;
            if (i == -10000) {
                clockSecondsController.cancelExpiryLocked();
                return;
            }
            long deadline = clockSecondsController.repository.getDeadline(i);
            long jCurrentTimeMillis = deadline > 0 ? deadline - System.currentTimeMillis() : 0L;
            if (jCurrentTimeMillis <= 0) {
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "deadline reached, turn off user="), null, 8);
                clockSecondsController.applyOffWithoutTrackLocked(i);
                return;
            }
            if (jCurrentTimeMillis > 300000) {
                jCurrentTimeMillis = 300000;
            }
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "expiry before deadline, reschedule user=" + i + " remaining=" + jCurrentTimeMillis, null, 8);
            clockSecondsController.scheduleExpiryLocked(i, jCurrentTimeMillis);
        }
    }

    public static final void access$onSuperPowerSaveChangedLocked(ClockSecondsController clockSecondsController, boolean z) {
        clockSecondsController.requireWorkThread();
        if (z) {
            return;
        }
        int iCurrentUserId = clockSecondsController.repository.currentUserId();
        if (clockSecondsController.repository.getMode(iCurrentUserId) != 1) {
            return;
        }
        long deadline = clockSecondsController.repository.getDeadline(iCurrentUserId);
        if (!isOplusFiveMinutesActive(deadline)) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(iCurrentUserId, "exit super-save but deadline expired, turn off user="), null, 8);
            clockSecondsController.applyOffWithoutTrackLocked(iCurrentUserId);
        } else {
            if (clockSecondsController.expiryScheduled) {
                return;
            }
            clockSecondsController.scheduleExpiryLocked(iCurrentUserId, RangesKt___RangesKt.coerceIn(deadline - System.currentTimeMillis(), 1L, 300000L));
        }
    }

    public static final void access$syncDeadlineOnScreenOnLocked(ClockSecondsController clockSecondsController) {
        clockSecondsController.requireWorkThread();
        int iCurrentUserId = clockSecondsController.repository.currentUserId();
        if (clockSecondsController.repository.getMode(iCurrentUserId) != 1) {
            return;
        }
        long deadline = clockSecondsController.repository.getDeadline(iCurrentUserId);
        if (!isOplusFiveMinutesActive(deadline)) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(iCurrentUserId, "screen on but deadline expired, turn off user="), null, 8);
            clockSecondsController.applyOffWithoutTrackLocked(iCurrentUserId);
            return;
        }
        if (deadline <= 0) {
            return;
        }
        long jCoerceIn = RangesKt___RangesKt.coerceIn(deadline - System.currentTimeMillis(), 1L, 300000L);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "ClockSecondsController-->".concat("screen on reschedule user=" + iCurrentUserId + " delayMs=" + jCoerceIn));
        }
        clockSecondsController.scheduleExpiryLocked(iCurrentUserId, jCoerceIn);
    }

    public static boolean isOplusFiveMinutesActive(long j) {
        return j <= 0 || System.currentTimeMillis() < j;
    }

    public final void applyOffWithoutTrackLocked(int i) {
        requireWorkThread();
        this.repository.syncLegacyClockSeconds(i, false);
        cancelExpiryLocked();
        this.lastAppliedUserId = i;
        this.lastAppliedMode = 0;
        this.pendingTrackSource = ClockSecondsStatisticsUtil.SOURCE_SETTINGS;
        ClockSecondsRepository.setModeAndDeadline$default(this.repository, 0, 0L, i, 2);
    }

    public final void cancelExpiryLocked() {
        requireWorkThread();
        this.scheduledExpiryUserId = -10000;
        this.workHandler.removeCallbacks(this.expiryRunnable);
        this.expiryScheduled = false;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        Object value = this.showSeconds.getValue();
        int i = this.lastAppliedUserId;
        int i2 = this.lastAppliedMode;
        long deadline = this.repository.getDeadline(this.lastAppliedUserId);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean legacyClockSeconds = this.repository.getLegacyClockSeconds(this.lastAppliedUserId);
        int i3 = this.scheduledExpiryUserId;
        boolean z = this.expiryScheduled;
        StringBuilder sb = new StringBuilder("ClockSecondsController showSeconds=");
        sb.append(value);
        sb.append(" user=");
        sb.append(i);
        sb.append(" mode=");
        sb.append(i2);
        sb.append(" deadline=");
        sb.append(deadline);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, " now=", jCurrentTimeMillis, " legacy=");
        PromptIconState$$ExternalSyntheticOutline0.m(i3, " expiryUser=", " scheduled=", sb, legacyClockSeconds);
        OplusLockIconView$$ExternalSyntheticOutline0.m(sb, z, printWriter);
    }

    public final StateFlow getShowSeconds() {
        return this.showSeconds;
    }

    public final void onUserOrModeChanged(int i, int i2, long j) {
        requireWorkThread();
        if (i == this.lastAppliedUserId && i2 == this.lastAppliedMode) {
            return;
        }
        boolean z = (this.lastAppliedUserId == -10000 || i == this.lastAppliedUserId) ? false : true;
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            int i3 = this.lastAppliedUserId;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("apply user=", i, i2, " mode=", " deadline=");
            sbM.append(j);
            sbM.append(" prevUser=");
            sbM.append(i3);
            Log.d("SystemUi--Statusbar", "ClockSecondsController-->".concat(sbM.toString()));
        }
        this.lastAppliedUserId = i;
        this.lastAppliedMode = i2;
        if (i2 == 1) {
            long jCoerceIn = j > 0 ? RangesKt___RangesKt.coerceIn(j - System.currentTimeMillis(), 0L, 300000L) : 300000L;
            if (jCoerceIn <= 0 || !isOplusFiveMinutesActive(j)) {
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "deadline expired, turn off user="), null, 8);
                applyOffWithoutTrackLocked(i);
                return;
            } else {
                this.repository.syncLegacyClockSeconds(i, true);
                scheduleExpiryLocked(i, jCoerceIn);
                if (this.tipObservationEnabled && !z) {
                    this.tipHelper.maybeShowFirstTimeDialog(this.pendingTrackSource);
                }
            }
        } else if (i2 != 0) {
            applyOffWithoutTrackLocked(i);
            return;
        } else {
            this.repository.syncLegacyClockSeconds(i, false);
            cancelExpiryLocked();
        }
        if (this.tipObservationEnabled && !z) {
            this.statisticsUtil.trackModeChange(i2 == 1, this.pendingTrackSource);
        }
        this.pendingTrackSource = ClockSecondsStatisticsUtil.SOURCE_SETTINGS;
    }

    public final void requireWorkThread() {
        if (this.workHandler.getLooper().isCurrentThread()) {
            return;
        }
        LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("expect work thread, actual=", Thread.currentThread().getName()), null, 8);
    }

    public final void runOnWorkHandler(Function0 function0) {
        if (this.workHandler.getLooper().isCurrentThread()) {
            function0.invoke();
            return;
        }
        Handler handler = this.workHandler;
        ClockSecondsController$expiryRunnable$1 clockSecondsController$expiryRunnable$1 = new ClockSecondsController$expiryRunnable$1(1);
        clockSecondsController$expiryRunnable$1.this$0 = function0;
        VarHandle.storeStoreFence();
        handler.post(clockSecondsController$expiryRunnable$1);
    }

    public final void scheduleExpiryLocked(int i, long j) {
        requireWorkThread();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "ClockSecondsController-->".concat("scheduleExpiry user=" + i + " delayMs=" + j));
        }
        cancelExpiryLocked();
        this.scheduledExpiryUserId = i;
        this.expiryScheduled = true;
        this.workHandler.postDelayed(this.expiryRunnable, j);
    }

    public final void toggleByLongPress(String str) {
        if (((Boolean) this.superPowerSaveRepository.getSuperPowerSaveMode().getValue()).booleanValue()) {
            return;
        }
        ClockSecondsController$$ExternalSyntheticLambda0 clockSecondsController$$ExternalSyntheticLambda0 = new ClockSecondsController$$ExternalSyntheticLambda0();
        clockSecondsController$$ExternalSyntheticLambda0.f$0 = this;
        clockSecondsController$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        runOnWorkHandler(clockSecondsController$$ExternalSyntheticLambda0);
    }
}
