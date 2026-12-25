package com.android.mechanics;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MotionValueCollection$keepRunning$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MotionValueCollection f$0;
    public /* synthetic */ Ref$BooleanRef f$1;
    public /* synthetic */ Ref$BooleanRef f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MotionValueCollection motionValueCollection = this.f$0;
        Ref$BooleanRef ref$BooleanRef = this.f$1;
        Ref$BooleanRef ref$BooleanRef2 = this.f$2;
        long jLongValue = ((Long) obj).longValue();
        motionValueCollection.frameCount = motionValueCollection.getFrameCount() + 1;
        motionValueCollection.setLastFrameTimeNanos$frameworks__libs__systemui__mechanics__android_common__mechanics(motionValueCollection.getCurrentAnimationTimeNanos$frameworks__libs__systemui__mechanics__android_common__mechanics());
        motionValueCollection.setLastInput$frameworks__libs__systemui__mechanics__android_common__mechanics(motionValueCollection.getCurrentInput());
        motionValueCollection.setLastDirection$frameworks__libs__systemui__mechanics__android_common__mechanics(motionValueCollection.getCurrentDirection());
        motionValueCollection.setLastGestureDragOffset$frameworks__libs__systemui__mechanics__android_common__mechanics(motionValueCollection.getCurrentGestureDragOffset());
        motionValueCollection.currentAnimationTimeNanos = jLongValue;
        motionValueCollection.currentInput = ((Number) motionValueCollection.getInput$frameworks__libs__systemui__mechanics__android_common__mechanics().invoke()).floatValue();
        motionValueCollection.currentDirection = motionValueCollection.getGestureContext$frameworks__libs__systemui__mechanics__android_common__mechanics().getDirection();
        motionValueCollection.currentGestureDragOffset = motionValueCollection.getGestureContext$frameworks__libs__systemui__mechanics__android_common__mechanics().getDragOffset();
        if (motionValueCollection.getLastInput$frameworks__libs__systemui__mechanics__android_common__mechanics() != motionValueCollection.getCurrentInput() || motionValueCollection.getLastDirection$frameworks__libs__systemui__mechanics__android_common__mechanics() != motionValueCollection.getCurrentDirection() || motionValueCollection.getLastGestureDragOffset$frameworks__libs__systemui__mechanics__android_common__mechanics() != motionValueCollection.getCurrentGestureDragOffset()) {
            ref$BooleanRef.element = true;
        }
        Iterator<E> it = motionValueCollection.managedComputations.iterator();
        while (it.hasNext()) {
            if (((ManagedMotionComputation) it.next()).onFrameStart(ref$BooleanRef2.element)) {
                ref$BooleanRef.element = true;
            }
        }
        return Unit.INSTANCE;
    }
}
