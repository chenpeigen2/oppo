package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.R;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TimeRemainingState {
    private final MutableState durationRemaining$delegate;
    public final long futureTimeMillis;
    public long startTimeMillis;
    private final State timeRemainingData$delegate;
    private final SystemClock timeSource;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState$run$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeRemainingState.this.run(this);
        }
    }

    public static Pair $r8$lambda$MU10jFCZndLK0YJbxdNNvHj_VDw(TimeRemainingState timeRemainingState) {
        long jM6734getDurationRemainingUwyO8pc = timeRemainingState.m6734getDurationRemainingUwyO8pc();
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MINUTES;
        if (Duration.m11104toLongimpl(jM6734getDurationRemainingUwyO8pc, durationUnit) > -1) {
            if (Duration.m11104toLongimpl(jM6734getDurationRemainingUwyO8pc, durationUnit) < 1) {
                return new Pair(Integer.valueOf(R.string.permlab_bindCarrierMessagingService), null);
            }
            DurationUnit durationUnit2 = DurationUnit.HOURS;
            if (Duration.m11104toLongimpl(jM6734getDurationRemainingUwyO8pc, durationUnit2) < 1) {
                return new Pair(Integer.valueOf(R.string.fingerprint_error_bad_calibration), Long.valueOf(Duration.m11104toLongimpl(jM6734getDurationRemainingUwyO8pc, durationUnit)));
            }
            if (Duration.m11104toLongimpl(jM6734getDurationRemainingUwyO8pc, DurationUnit.DAYS) < 1) {
                return new Pair(Integer.valueOf(R.string.fingerprint_dangling_notification_msg_all_deleted_1), Long.valueOf(Duration.m11104toLongimpl(jM6734getDurationRemainingUwyO8pc, durationUnit2)));
            }
        }
        return null;
    }

    public TimeRemainingState(SystemClock systemClock, long j) {
        this.timeSource = systemClock;
        this.futureTimeMillis = j;
        ((SystemClockImpl) systemClock).getClass();
        this.durationRemaining$delegate = SnapshotStateKt.mutableStateOf(Duration.m11079boximpl(DurationKt.toDuration(j - System.currentTimeMillis(), DurationUnit.MILLISECONDS)), SnapshotStateKt.structuralEqualityPolicy());
        TimeRemainingState$$ExternalSyntheticLambda0 timeRemainingState$$ExternalSyntheticLambda0 = new TimeRemainingState$$ExternalSyntheticLambda0();
        timeRemainingState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.timeRemainingData$delegate = SnapshotStateKt.derivedStateOf(timeRemainingState$$ExternalSyntheticLambda0);
    }

    /* renamed from: getDurationRemaining-UwyO8pc, reason: not valid java name */
    private final long m6734getDurationRemainingUwyO8pc() {
        return ((Duration) this.durationRemaining$delegate.getValue()).rawValue;
    }

    /* renamed from: setDurationRemaining-LRDsOJo, reason: not valid java name */
    private final void m6735setDurationRemainingLRDsOJo(long j) {
        this.durationRemaining$delegate.setValue(Duration.m11079boximpl(j));
    }

    public final Pair<Integer, Long> getTimeRemainingData() {
        return (Pair) this.timeRemainingData$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object run(kotlin.coroutines.Continuation r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r1
            com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState$run$1 r2 = (com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState$run$1 r2 = new com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState$run$1
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L34
            if (r4 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r1)
            goto L44
        L2d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L34:
            kotlin.ResultKt.throwOnFailure(r1)
            com.android.systemui.util.time.SystemClock r1 = r0.timeSource
            com.android.systemui.util.time.SystemClockImpl r1 = (com.android.systemui.util.time.SystemClockImpl) r1
            r1.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            r0.startTimeMillis = r6
        L44:
            com.android.systemui.util.time.SystemClock r1 = r0.timeSource
            com.android.systemui.util.time.SystemClockImpl r1 = (com.android.systemui.util.time.SystemClockImpl) r1
            r1.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            long r8 = r0.futureTimeMillis
            long r8 = r8 - r6
            kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.MILLISECONDS
            long r8 = kotlin.time.DurationKt.toDuration(r8, r1)
            r0.m6735setDurationRemainingLRDsOJo(r8)
            long r8 = r0.m6734getDurationRemainingUwyO8pc()
            long r8 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r8)
            kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.MINUTES
            long r10 = kotlin.time.DurationKt.toDuration(r5, r1)
            long r10 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r10)
            long r10 = -r10
            int r4 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r4 >= 0) goto L75
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L75:
            long r8 = r0.startTimeMillis
            long r8 = r6 - r8
            r10 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 % r10
            long r12 = r0.m6734getDurationRemainingUwyO8pc()
            boolean r4 = kotlin.time.Duration.m11091isNegativeimpl(r12)
            if (r4 == 0) goto L8a
            long r12 = kotlin.time.Duration.m11108unaryMinusUwyO8pc(r12)
        L8a:
            kotlin.time.DurationUnit r4 = kotlin.time.DurationUnit.HOURS
            long r14 = kotlin.time.Duration.m11104toLongimpl(r12, r4)
            r16 = 1
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto La5
            long r12 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r12)
            long r14 = kotlin.time.DurationKt.toDuration(r5, r1)
            long r14 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r14)
            long r12 = r12 % r14
        La3:
            long r12 = r12 + r10
            goto Lcd
        La5:
            long r14 = kotlin.time.Duration.m11104toLongimpl(r12, r4)
            r16 = 24
            int r1 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r1 >= 0) goto Lbd
            long r12 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r12)
            long r14 = kotlin.time.DurationKt.toDuration(r5, r4)
            long r14 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r14)
            long r12 = r12 % r14
            goto La3
        Lbd:
            long r12 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r12)
            r1 = 24
            long r14 = kotlin.time.DurationKt.toDuration(r1, r4)
            long r14 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r14)
            long r12 = r12 % r14
            goto La3
        Lcd:
            long r12 = r12 - r8
            r2.J$0 = r6
            r2.J$1 = r8
            r2.label = r5
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r12, r2)
            if (r1 != r3) goto L44
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.TimeRemainingState.run(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
