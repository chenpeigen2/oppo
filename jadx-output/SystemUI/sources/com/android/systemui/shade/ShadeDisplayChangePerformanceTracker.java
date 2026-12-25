package com.android.systemui.shade;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysWaitInteractor;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeDisplayChangePerformanceTracker {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "ShadeDisplayLatency";
    public static final long TIMEOUT;
    private final CoroutineScope bgScope;
    private final InteractionJankMonitor jankMonitor;
    private final LatencyTracker latencyTracker;
    private Job previousJob;
    private final WindowRootView shadeRootView;
    private final ShadeDisplaysWaitInteractor waitInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getTIMEOUT-UwyO8pc, reason: not valid java name */
        public final long m6665getTIMEOUTUwyO8pc() {
            return ShadeDisplayChangePerformanceTracker.TIMEOUT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeDisplayChangePerformanceTracker$onShadeDisplayChanging$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeDisplayChangePerformanceTracker.this.new AnonymousClass1(this.$displayId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShadeDisplayChangePerformanceTracker shadeDisplayChangePerformanceTracker = ShadeDisplayChangePerformanceTracker.this;
                int i2 = this.$displayId;
                this.label = 1;
                if (ShadeDisplayChangePerformanceTracker.access$onShadeDisplayChangingAsync(shadeDisplayChangePerformanceTracker, i2, this) == coroutine_suspended) {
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

    static {
        Duration.Companion companion = Duration.Companion;
        TIMEOUT = DurationKt.toDuration(3, DurationUnit.SECONDS);
    }

    public ShadeDisplayChangePerformanceTracker(LatencyTracker latencyTracker, WindowRootView windowRootView, CoroutineScope coroutineScope, InteractionJankMonitor interactionJankMonitor, ShadeDisplaysWaitInteractor shadeDisplaysWaitInteractor) {
        this.latencyTracker = latencyTracker;
        this.shadeRootView = windowRootView;
        this.bgScope = coroutineScope;
        this.jankMonitor = interactionJankMonitor;
        this.waitInteractor = shadeDisplaysWaitInteractor;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ad, code lost:
    
        if (r13 != r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:14:0x0037, B:45:0x00b0, B:21:0x0047, B:39:0x0092, B:42:0x00ab, B:24:0x004d, B:33:0x0079, B:36:0x008d, B:27:0x0054, B:30:0x0074), top: B:54:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$onShadeDisplayChangingAsync(com.android.systemui.shade.ShadeDisplayChangePerformanceTracker r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ShadeDisplayChangePerformanceTracker.access$onShadeDisplayChangingAsync(com.android.systemui.shade.ShadeDisplayChangePerformanceTracker, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final synchronized void onShadeDisplayChanging(int i) {
        try {
            Job job = this.previousJob;
            if (job != null) {
                job.cancel(new CancellationException("New shade move in progress to " + i));
            }
            this.previousJob = BuildersKt.launch$default(this.bgScope, null, null, new AnonymousClass1(i, null), 3);
        } catch (Throwable th) {
            throw th;
        }
    }
}
