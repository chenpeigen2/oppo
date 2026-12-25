package com.android.systemui.statusbar.notification.mergeanimator;

import android.util.Log;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimatorKt;
import com.android.systemui.statusbar.notification.OplusPropertyData;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusMergedAnimator {
    private static final String TAG = "OplusMergedAnimator";
    private final Lazy animation$delegate;
    public final float bounce;
    public boolean collectingAnimation;
    public float currProgress;
    public final float response;
    private final Runnable startAction;
    public long startDelay;
    public float startValue;
    public static final Companion Companion = new Companion();
    private static final Lazy DEBUG$delegate = LazyKt__LazyJVMKt.lazy(new OplusMergedAnimator$$ExternalSyntheticLambda0(0));
    private static final Lazy allMergedAnimators$delegate = LazyKt__LazyJVMKt.lazy(new OplusMergedAnimator$$ExternalSyntheticLambda0(1));
    private static final Lazy PROGRESS_VALUE_HOLDER$delegate = LazyKt__LazyJVMKt.lazy(new OplusMergedAnimator$$ExternalSyntheticLambda0(2));
    public int animationType = -1;
    private final Lazy attachedProperties$delegate = LazyKt__LazyJVMKt.lazy(new OplusMergedAnimator$$ExternalSyntheticLambda0(3));
    public float endValue = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final SparseArray<OplusMergedAnimator> getAllMergedAnimators() {
            return (SparseArray) OplusMergedAnimator.allMergedAnimators$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getDEBUG() {
            return ((Boolean) OplusMergedAnimator.DEBUG$delegate.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1 getPROGRESS_VALUE_HOLDER() {
            return (OplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1) OplusMergedAnimator.PROGRESS_VALUE_HOLDER$delegate.getValue();
        }

        public final void clearAll(Function0 function0) {
            SparseArray<OplusMergedAnimator> allMergedAnimators = getAllMergedAnimators();
            int size = allMergedAnimators.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = allMergedAnimators.keyAt(i);
                OplusMergedAnimator oplusMergedAnimatorValueAt = allMergedAnimators.valueAt(i);
                if (oplusMergedAnimatorValueAt != null) {
                    if (oplusMergedAnimatorValueAt.getAnimation().mRunning) {
                        COUISpringAnimation animation = oplusMergedAnimatorValueAt.getAnimation();
                        OplusMergedAnimator$Companion$clearAll$1$1 oplusMergedAnimator$Companion$clearAll$1$1 = new OplusMergedAnimator$Companion$clearAll$1$1();
                        oplusMergedAnimator$Companion$clearAll$1$1.$isShadeShowing = function0;
                        oplusMergedAnimator$Companion$clearAll$1$1.$key = iKeyAt;
                        oplusMergedAnimator$Companion$clearAll$1$1.$value = oplusMergedAnimatorValueAt;
                        VarHandle.storeStoreFence();
                        animation.addEndListener(oplusMergedAnimator$Companion$clearAll$1$1);
                    } else {
                        OplusMergedAnimator.Companion.getAllMergedAnimators().set(iKeyAt, null);
                    }
                }
            }
        }

        public final OplusMergedAnimator ensureMergedAnimator(float f, float f2, long j) {
            int iHashCode = (Float.hashCode(f2) * 31) + Float.hashCode(f);
            OplusMergedAnimator oplusMergedAnimator = getAllMergedAnimators().get(iHashCode);
            if (oplusMergedAnimator != null) {
                oplusMergedAnimator.setStartDelay(j);
            } else {
                oplusMergedAnimator = new OplusMergedAnimator(f, f2, j);
                OplusMergedAnimator.Companion.getAllMergedAnimators().set(iHashCode, oplusMergedAnimator);
            }
            if (getDEBUG() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                boolean z = oplusMergedAnimator.getAnimation().mRunning;
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("[ensureMergedAnimator] bounce=", f, ", response=", f2, ", startDelay=");
                sbM.append(j);
                sbM.append(", isRunning=");
                sbM.append(z);
                Log.d("SystemUi--Notification", "OplusMergedAnimator-->".concat(sbM.toString()));
            }
            return oplusMergedAnimator;
        }

        public final boolean isMergedGroupRunning(float f, float f2) {
            OplusMergedAnimator oplusMergedAnimator = getAllMergedAnimators().get((Float.hashCode(f2) * 31) + Float.hashCode(f));
            return oplusMergedAnimator != null && oplusMergedAnimator.getAnimation().mRunning;
        }

        public final OplusMergedAnimator tryMergeAnimator(View view, OplusPhysicsProperty oplusPhysicsProperty, float f, float f2, long j) {
            OplusMergedAnimator oplusMergedAnimator = getAllMergedAnimators().get((Float.hashCode(f2) * 31) + Float.hashCode(f));
            if (oplusMergedAnimator != null && oplusMergedAnimator.isMatched(f, f2, j) && oplusMergedAnimator.tryMergeInto(view, oplusPhysicsProperty, f, f2, j)) {
                return oplusMergedAnimator;
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator$splitFrom$1, reason: invalid class name */
    public final class AnonymousClass1 implements Choreographer.FrameCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusMergedAnimator this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.getAttachedProperties().isEmpty()) {
                        this.this$0.getAnimation().cancelComplete();
                        break;
                    }
                    break;
                case 1:
                    if (this.this$0.getAttachedProperties().isEmpty()) {
                        this.this$0.animationType = -1;
                        break;
                    }
                    break;
                default:
                    this.this$0.collectingAnimation = false;
                    if (OplusMergedAnimator.Companion.getDEBUG()) {
                        Ref$IntRef ref$IntRef = new Ref$IntRef();
                        ArrayMap attachedProperties = this.this$0.getAttachedProperties();
                        OplusMergedAnimator$tryMergeInto$2$1 oplusMergedAnimator$tryMergeInto$2$1 = new OplusMergedAnimator$tryMergeInto$2$1();
                        oplusMergedAnimator$tryMergeInto$2$1.$count = ref$IntRef;
                        VarHandle.storeStoreFence();
                        attachedProperties.forEach(oplusMergedAnimator$tryMergeInto$2$1);
                        OplusMergedAnimator oplusMergedAnimator = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            Log.d("SystemUi--Notification", "OplusMergedAnimator-->".concat("[setValue] " + oplusMergedAnimator + " started, include " + ref$IntRef.element));
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public OplusMergedAnimator(float f, float f2, long j) {
        this.bounce = f;
        this.response = f2;
        this.startDelay = j;
        OplusMergedAnimator$$ExternalSyntheticLambda4 oplusMergedAnimator$$ExternalSyntheticLambda4 = new OplusMergedAnimator$$ExternalSyntheticLambda4();
        oplusMergedAnimator$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.animation$delegate = LazyKt__LazyJVMKt.lazy(oplusMergedAnimator$$ExternalSyntheticLambda4);
        OplusMergedAnimator$startAction$1 oplusMergedAnimator$startAction$1 = new OplusMergedAnimator$startAction$1();
        oplusMergedAnimator$startAction$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startAction = oplusMergedAnimator$startAction$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayMap getAttachedProperties() {
        return (ArrayMap) this.attachedProperties$delegate.getValue();
    }

    public final boolean contains(View view, OplusPhysicsProperty oplusPhysicsProperty) {
        ArraySet arraySet = (ArraySet) getAttachedProperties().get(oplusPhysicsProperty);
        return arraySet != null && arraySet.contains(view);
    }

    public final COUISpringAnimation getAnimation() {
        return (COUISpringAnimation) this.animation$delegate.getValue();
    }

    public final int getAnimationType() {
        if (getAnimation().mRunning) {
            return this.animationType;
        }
        return -1;
    }

    public final float getEndValue() {
        return this.endValue;
    }

    public final boolean isMatched(float f, float f2, long j) {
        if (this.bounce != f || this.response != f2) {
            return false;
        }
        if (getAnimation().mRunning && 0 == j) {
            return true;
        }
        return !getAnimation().mRunning && this.startDelay == j;
    }

    public final void setAnimationType(int i) {
        this.animationType = i;
        if (-1 != i) {
            Choreographer choreographer = Choreographer.getInstance();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            choreographer.postFrameCallback(anonymousClass1);
        }
    }

    public final void setStartDelay(long j) {
        if (this.startDelay == j || getAnimation().mRunning || !getAttachedProperties().isEmpty()) {
            return;
        }
        this.startDelay = j;
    }

    public final void splitFrom(View view, int i) {
        Map.Entry entry;
        Iterator it = getAttachedProperties().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                entry = null;
                break;
            }
            entry = (Map.Entry) it.next();
            if (((OplusPhysicsProperty) entry.getKey()).getTag() != i) {
                entry = null;
            }
            if (entry != null) {
                break;
            }
        }
        if (entry != null && ((ArraySet) entry.getValue()).remove(view)) {
            OplusPropertyData propertyData = OplusPhysicsPropertyAnimatorKt.getPropertyData(view, i);
            if (propertyData != null) {
                propertyData.setMergedAnimator(null);
            }
            if (((ArraySet) entry.getValue()).isEmpty()) {
                getAttachedProperties().remove(entry.getKey());
            }
            if (getAttachedProperties().isEmpty()) {
                view.getRootView().removeCallbacks(this.startAction);
                Choreographer choreographer = Choreographer.getInstance();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                choreographer.postFrameCallback(anonymousClass1);
            }
        }
    }

    public String toString() {
        return OplusPhysicsPropertyAnimatorKt.simpleNameAndHash(this);
    }

    public final boolean tryMergeInto(View view, OplusPhysicsProperty oplusPhysicsProperty, float f, float f2, long j) {
        if (this.bounce == f && this.response == f2 && this.startDelay == j) {
            boolean z = getAttachedProperties().isEmpty() && !getAnimation().mRunning;
            if (z || this.collectingAnimation) {
                OplusPropertyData propertyData = OplusPhysicsPropertyAnimatorKt.getPropertyData(view, oplusPhysicsProperty.getTag());
                if (propertyData != null) {
                    propertyData.setMergedAnimator(this);
                    propertyData.setStartValue(propertyData.getOffset() + propertyData.getFinalValue());
                    COUISpringAnimation animator = propertyData.getAnimator();
                    if (animator != null) {
                        animator.cancelComplete();
                    }
                    propertyData.setAnimator(null);
                    Runnable delayRunnable = propertyData.getDelayRunnable();
                    if (delayRunnable != null) {
                        view.removeCallbacks(delayRunnable);
                    }
                    propertyData.setDelayRunnable(null);
                }
                if (z) {
                    this.collectingAnimation = true;
                    Choreographer choreographer = Choreographer.getInstance();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    choreographer.postFrameCallback(anonymousClass1);
                    view.getRootView().removeCallbacks(this.startAction);
                    if (0 == j) {
                        this.startAction.run();
                    } else {
                        view.getRootView().postDelayed(this.startAction, j);
                    }
                }
                ArraySet arraySet = (ArraySet) getAttachedProperties().get(oplusPhysicsProperty);
                if (arraySet == null) {
                    arraySet = new ArraySet(0);
                    getAttachedProperties().put(oplusPhysicsProperty, arraySet);
                }
                arraySet.add(view);
                return true;
            }
        }
        return false;
    }

    public final void updateStartAndEndValue(float f, float f2) {
        if (Companion.getDEBUG() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusMergedAnimator-->".concat("[updateStartAndEndValue] " + this + " [" + f + ", " + f2 + "]"));
        }
        if (this.startValue == f && this.endValue == f2 && this.currProgress == f) {
            return;
        }
        this.startValue = f;
        this.endValue = f2;
        this.currProgress = f;
        getAnimation().setStartValue(f);
        getAnimation().getSpring().setFinalPosition(f2);
        for (Map.Entry entry : getAttachedProperties().entrySet()) {
            OplusPhysicsProperty oplusPhysicsProperty = (OplusPhysicsProperty) entry.getKey();
            Iterator it = ((Iterable) entry.getValue()).iterator();
            while (it.hasNext()) {
                OplusPropertyData propertyData = OplusPhysicsPropertyAnimatorKt.getPropertyData((View) it.next(), oplusPhysicsProperty.getTag());
                if (propertyData != null) {
                    propertyData.setStartValue(propertyData.getOffset() + propertyData.getFinalValue());
                }
            }
        }
    }
}
