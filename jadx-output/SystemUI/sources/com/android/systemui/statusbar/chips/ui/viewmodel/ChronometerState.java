package com.android.systemui.statusbar.chips.ui.viewmodel;

import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotMutableLongStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.statusbar.chips.ui.model.Chronometer;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChronometerState {
    private final Chronometer chronometer;
    private final State currentTimeText$delegate;
    private final MutableLongState elapsedRealtimeMillis$delegate;
    private final Formatter formatter;
    private final SystemClock timeSource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChronometerState.this.run(null, this);
        }
    }

    public static String $r8$lambda$TPh4WsKgNiz69U03hYSCtLJpCwU(ChronometerState chronometerState) {
        Chronometer chronometer = chronometerState.chronometer;
        if (chronometer instanceof Chronometer.Running) {
            Chronometer.Running running = (Chronometer.Running) chronometer;
            long millis = chronometerState.currentValue().toMillis();
            if (millis >= 0) {
                if (running.isCountdown) {
                    millis -= 499;
                }
                return chronometerState.formatter.format(Duration.ofSeconds(MathKt.roundToLong(millis / 1000.0f)));
            }
        } else {
            if (!(chronometer instanceof Chronometer.Paused)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Chronometer.Paused paused = (Chronometer.Paused) chronometer;
            if (!paused.getAtDuration().isNegative()) {
                return chronometerState.formatter.format(paused.getAtDuration());
            }
        }
        return null;
    }

    public ChronometerState(SystemClock systemClock, Formatter formatter, Chronometer chronometer) {
        this.timeSource = systemClock;
        this.formatter = formatter;
        this.chronometer = chronometer;
        ((SystemClockImpl) systemClock).getClass();
        this.elapsedRealtimeMillis$delegate = SnapshotLongStateKt.mutableLongStateOf(android.os.SystemClock.elapsedRealtime());
        ChronometerState$$ExternalSyntheticLambda0 chronometerState$$ExternalSyntheticLambda0 = new ChronometerState$$ExternalSyntheticLambda0();
        chronometerState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.currentTimeText$delegate = SnapshotStateKt.derivedStateOf(chronometerState$$ExternalSyntheticLambda0);
    }

    private final long getElapsedRealtimeMillis() {
        return ((SnapshotMutableLongStateImpl) this.elapsedRealtimeMillis$delegate).getLongValue();
    }

    private final void setElapsedRealtimeMillis(long j) {
        ((SnapshotMutableLongStateImpl) this.elapsedRealtimeMillis$delegate).setLongValue(j);
    }

    public final Duration currentValue() {
        Chronometer chronometer = this.chronometer;
        if (!(chronometer instanceof Chronometer.Running)) {
            Gson$$ExternalSyntheticBUOutline0.m$1(chronometer, "Unknown Chronometer type: ");
            return null;
        }
        long elapsedRealtimeMillis = getElapsedRealtimeMillis();
        long jAsElapsedRealtime = ((Chronometer.Running) this.chronometer).getEventTime().asElapsedRealtime(this.timeSource);
        if (((Chronometer.Running) this.chronometer).isCountdown) {
            Duration durationOfMillis = Duration.ofMillis(jAsElapsedRealtime - elapsedRealtimeMillis);
            durationOfMillis.getClass();
            return durationOfMillis;
        }
        Duration durationOfMillis2 = Duration.ofMillis(elapsedRealtimeMillis - jAsElapsedRealtime);
        durationOfMillis2.getClass();
        return durationOfMillis2;
    }

    public final Chronometer getChronometer() {
        return this.chronometer;
    }

    public final String getCurrentTimeText() {
        return (String) this.currentTimeText$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object run(com.android.systemui.statusbar.chips.ui.model.Chronometer.Running r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1 r0 = (com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1 r0 = new com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState$run$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r11 = r0.L$1
            java.time.Duration r11 = (java.time.Duration) r11
            java.lang.Object r11 = r0.L$0
            com.android.systemui.statusbar.chips.ui.model.Chronometer$Running r11 = (com.android.systemui.statusbar.chips.ui.model.Chronometer.Running) r11
            goto L35
        L2e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L35:
            kotlin.ResultKt.throwOnFailure(r12)
        L38:
            com.android.systemui.util.time.SystemClock r12 = r10.timeSource
            com.android.systemui.util.time.SystemClockImpl r12 = (com.android.systemui.util.time.SystemClockImpl) r12
            r12.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            r10.setElapsedRealtimeMillis(r4)
            java.time.Duration r12 = r10.currentValue()
            com.android.systemui.statusbar.chips.ui.viewmodel.Formatter r2 = r10.formatter
            java.time.Duration r2 = r2.updatePeriod(r12)
            long r4 = r2.toMillis()
            boolean r2 = r11.isCountdown
            if (r2 == 0) goto L65
            long r6 = r12.toMillis()
            long r6 = r6 % r4
            r8 = 0
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 > 0) goto L70
            long r6 = r6 + r4
            goto L70
        L65:
            long r6 = r12.toMillis()
            long r6 = java.lang.Math.abs(r6)
            long r6 = r6 % r4
            long r6 = r4 - r6
        L70:
            r8 = 3
            long r8 = r8 + r6
            r0.L$0 = r11
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$1 = r12
            r0.J$0 = r4
            r0.J$1 = r6
            r0.label = r3
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r8, r0)
            if (r12 != r1) goto L38
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.ChronometerState.run(com.android.systemui.statusbar.chips.ui.model.Chronometer$Running, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
