package com.android.mechanics;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import com.android.mechanics.spec.InputDirection;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionValueCollection {
    private InputDirection currentDirection;
    public float currentGestureDragOffset;
    public float currentInput;
    public int frameCount;
    private final GestureContext gestureContext;
    private final Function0 input;
    public boolean isActive;
    public boolean isAnimating;
    private final String label;
    private InputDirection lastDirection;
    public long lastFrameTimeNanos;
    public float lastGestureDragOffset;
    public float lastInput;
    public final float stableThreshold;
    private final SnapshotStateSet managedComputations = SnapshotStateKt.mutableStateSetOf();
    public long currentAnimationTimeNanos = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.MotionValueCollection$keepRunning$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.mechanics.MotionValueCollection$keepRunning$2$6, reason: invalid class name */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(2, continuation);
                anonymousClass6.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass6;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass6) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(z);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MotionValueCollection.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0114, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.first(r7, r8, r9) == r0) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00b4 A[Catch: all -> 0x0022, PHI: r1 r10
  0x00b4: PHI (r1v13 kotlin.jvm.internal.Ref$BooleanRef) = (r1v17 kotlin.jvm.internal.Ref$BooleanRef), (r1v22 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:24:0x00b1, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]
  0x00b4: PHI (r10v11 kotlin.jvm.internal.Ref$BooleanRef) = (r10v12 kotlin.jvm.internal.Ref$BooleanRef), (r10v14 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:24:0x00b1, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0022, blocks: (B:7:0x001c, B:38:0x0117, B:39:0x0123, B:23:0x0090, B:26:0x00b4, B:29:0x00bd, B:30:0x00c9, B:32:0x00cf, B:34:0x00db, B:35:0x00df, B:41:0x0129, B:43:0x0135, B:14:0x0033, B:22:0x0087), top: B:52:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00bd A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x001c, B:38:0x0117, B:39:0x0123, B:23:0x0090, B:26:0x00b4, B:29:0x00bd, B:30:0x00c9, B:32:0x00cf, B:34:0x00db, B:35:0x00df, B:41:0x0129, B:43:0x0135, B:14:0x0033, B:22:0x0087), top: B:52:0x000a }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00bc -> B:23:0x0090). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0114 -> B:38:0x0117). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 358
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.MotionValueCollection.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MotionValueCollection(Function0 function0, GestureContext gestureContext, float f, String str) {
        this.input = function0;
        this.gestureContext = gestureContext;
        this.stableThreshold = f;
        this.label = str;
        this.currentInput = ((Number) function0.invoke()).floatValue();
        this.currentDirection = gestureContext.getDirection();
        float dragOffset = gestureContext.getDragOffset();
        this.currentGestureDragOffset = dragOffset;
        this.lastFrameTimeNanos = -1L;
        this.lastInput = this.currentInput;
        this.lastGestureDragOffset = dragOffset;
        this.lastDirection = this.currentDirection;
    }

    public static /* synthetic */ void getCurrentDirection$annotations() {
    }

    public static /* synthetic */ void getCurrentGestureDragOffset$annotations() {
    }

    public static /* synthetic */ void getCurrentInput$annotations() {
    }

    public static /* synthetic */ void getFrameCount$annotations() {
    }

    public static /* synthetic */ void getManagedMotionValues$annotations() {
    }

    public static /* synthetic */ void isActive$annotations() {
    }

    public static /* synthetic */ void isAnimating$annotations() {
    }

    public final ManagedMotionValue create(Function0 function0, String str) {
        ManagedMotionComputation managedMotionComputation = new ManagedMotionComputation(this, function0, str);
        if (this.isActive) {
            managedMotionComputation.onActivate();
        }
        this.managedComputations.add(managedMotionComputation);
        return managedMotionComputation;
    }

    public final long getCurrentAnimationTimeNanos$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.currentAnimationTimeNanos;
    }

    public final InputDirection getCurrentDirection() {
        return this.currentDirection;
    }

    public final float getCurrentGestureDragOffset() {
        return this.currentGestureDragOffset;
    }

    public final float getCurrentInput() {
        return this.currentInput;
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    public final GestureContext getGestureContext$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.gestureContext;
    }

    public final Function0 getInput$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.input;
    }

    public final String getLabel() {
        return this.label;
    }

    public final InputDirection getLastDirection$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.lastDirection;
    }

    public final long getLastFrameTimeNanos$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.lastFrameTimeNanos;
    }

    public final float getLastGestureDragOffset$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.lastGestureDragOffset;
    }

    public final float getLastInput$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.lastInput;
    }

    public final Set<ManagedMotionValue> getManagedMotionValues() {
        return this.managedComputations;
    }

    public final float getStableThreshold$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.stableThreshold;
    }

    public final Object keepRunning(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(new CoroutineName(Bundler$$ExternalSyntheticOutline0.m("MotionValueCollection(", this.label, ")")), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void onDispose$frameworks__libs__systemui__mechanics__android_common__mechanics(ManagedMotionComputation managedMotionComputation) {
        this.managedComputations.remove(managedMotionComputation);
        managedMotionComputation.onDeactivate();
    }

    public final void setLastDirection$frameworks__libs__systemui__mechanics__android_common__mechanics(InputDirection inputDirection) {
        this.lastDirection = inputDirection;
    }

    public final void setLastFrameTimeNanos$frameworks__libs__systemui__mechanics__android_common__mechanics(long j) {
        this.lastFrameTimeNanos = j;
    }

    public final void setLastGestureDragOffset$frameworks__libs__systemui__mechanics__android_common__mechanics(float f) {
        this.lastGestureDragOffset = f;
    }

    public final void setLastInput$frameworks__libs__systemui__mechanics__android_common__mechanics(float f) {
        this.lastInput = f;
    }
}
