package com.android.wm.shell.shared.animation;

import android.util.ArrayMap;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PhysicsAnimator<T> {
    public static final Companion Companion = new Companion(null);
    private static Function2 onAnimatorCreated = new PhysicsAnimator$$ExternalSyntheticLambda1();
    private Function1 cancelAction;
    private FlingConfig defaultFling;
    private SpringConfig defaultSpring;
    private final ArrayList<Function0> endActions;
    private final ArrayList<EndListener<T>> endListeners;
    private final ArrayList<Function0> endOrCancelActions;
    private final ArrayMap<FloatPropertyCompat, FlingAnimation> flingAnimations;
    private final ArrayMap<FloatPropertyCompat, FlingConfig> flingConfigs;
    private ArrayList<InternalListener> internalListeners;
    private final ArrayMap<FloatPropertyCompat, SpringAnimation> springAnimations;
    private final ArrayMap<FloatPropertyCompat, SpringConfig> springConfigs;
    private Function0 startAction;
    private final ArrayList<UpdateListener<T>> updateListeners;
    private final WeakReference<T> weakTarget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class AnimationUpdate {
        private final float value;
        private final float velocity;

        public AnimationUpdate(float f, float f2) {
            this.value = f;
            this.velocity = f2;
        }

        public static /* synthetic */ AnimationUpdate copy$default(AnimationUpdate animationUpdate, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = animationUpdate.value;
            }
            if ((i & 2) != 0) {
                f2 = animationUpdate.velocity;
            }
            return animationUpdate.copy(f, f2);
        }

        public final float component1() {
            return this.value;
        }

        public final float component2() {
            return this.velocity;
        }

        public final AnimationUpdate copy(float f, float f2) {
            return new AnimationUpdate(f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimationUpdate)) {
                return false;
            }
            AnimationUpdate animationUpdate = (AnimationUpdate) obj;
            return Float.compare(this.value, animationUpdate.value) == 0 && Float.compare(this.velocity, animationUpdate.velocity) == 0;
        }

        public final float getValue() {
            return this.value;
        }

        public final float getVelocity() {
            return this.velocity;
        }

        public int hashCode() {
            return Float.hashCode(this.velocity) + (Float.hashCode(this.value) * 31);
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m("AnimationUpdate(value=", this.value, ", velocity=", this.velocity, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface EndListener<T> {
        void onAnimationEnd(T t, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2, boolean z3);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class InternalListener {
        private List<? extends Function0> endActions;
        private List<? extends EndListener<Object>> endListeners;
        private List<? extends Function0> endOrCancelActions;
        private int numPropertiesAnimating;
        private Set<? extends FloatPropertyCompat> properties;
        private final Object target;
        private final ArrayMap<FloatPropertyCompat, AnimationUpdate> undispatchedUpdates = new ArrayMap<>();
        private List<? extends UpdateListener<Object>> updateListeners;

        public InternalListener(Object obj, Set<? extends FloatPropertyCompat> set, List<? extends UpdateListener<Object>> list, List<? extends EndListener<Object>> list2, List<? extends Function0> list3, List<? extends Function0> list4) {
            this.target = obj;
            this.properties = set;
            this.updateListeners = list;
            this.endListeners = list2;
            this.endActions = list3;
            this.endOrCancelActions = list4;
            this.numPropertiesAnimating = set.size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void maybeDispatchUpdates() {
            if (this.undispatchedUpdates.size() < this.numPropertiesAnimating || this.undispatchedUpdates.size() <= 0) {
                return;
            }
            Iterator<T> it = this.updateListeners.iterator();
            while (it.hasNext()) {
                ((UpdateListener) it.next()).onAnimationUpdateForProperty(this.target, new ArrayMap(this.undispatchedUpdates));
            }
            this.undispatchedUpdates.clear();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean onInternalAnimationEnd$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(FloatPropertyCompat floatPropertyCompat, boolean z, float f, float f2, boolean z2) {
            if (!this.properties.contains(floatPropertyCompat)) {
                return false;
            }
            this.numPropertiesAnimating--;
            maybeDispatchUpdates();
            if (this.undispatchedUpdates.containsKey(floatPropertyCompat)) {
                Iterator<T> it = this.updateListeners.iterator();
                while (it.hasNext()) {
                    UpdateListener updateListener = (UpdateListener) it.next();
                    Object obj = this.target;
                    ArrayMap arrayMap = new ArrayMap();
                    arrayMap.put(floatPropertyCompat, this.undispatchedUpdates.get(floatPropertyCompat));
                    updateListener.onAnimationUpdateForProperty(obj, arrayMap);
                }
                this.undispatchedUpdates.remove(floatPropertyCompat);
            }
            boolean zArePropertiesAnimating = PhysicsAnimator.this.arePropertiesAnimating(this.properties);
            boolean z3 = !zArePropertiesAnimating;
            List<? extends EndListener<Object>> list = this.endListeners;
            PhysicsAnimator<Object> physicsAnimator = PhysicsAnimator.this;
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((EndListener) it2.next()).onAnimationEnd(this.target, floatPropertyCompat, z2, z, f, f2, z3);
                if (physicsAnimator.isPropertyAnimating(floatPropertyCompat)) {
                    return false;
                }
            }
            if (!zArePropertiesAnimating) {
                if (!z) {
                    Iterator<T> it3 = this.endActions.iterator();
                    while (it3.hasNext()) {
                        ((Function0) it3.next()).invoke();
                    }
                }
                Iterator<T> it4 = this.endOrCancelActions.iterator();
                while (it4.hasNext()) {
                    ((Function0) it4.next()).invoke();
                }
            }
            return z3;
        }

        public final void onInternalAnimationUpdate$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(FloatPropertyCompat floatPropertyCompat, float f, float f2) {
            if (this.properties.contains(floatPropertyCompat)) {
                this.undispatchedUpdates.put(floatPropertyCompat, new AnimationUpdate(f, f2));
                maybeDispatchUpdates();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface UpdateListener<T> {
        void onAnimationUpdateForProperty(T t, ArrayMap<FloatPropertyCompat, AnimationUpdate> arrayMap);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.shared.animation.PhysicsAnimator$configureDynamicAnimation$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 implements DynamicAnimation.OnAnimationEndListener {
        final /* synthetic */ DynamicAnimation $anim;
        final /* synthetic */ FloatPropertyCompat $property;
        final /* synthetic */ PhysicsAnimator<Object> this$0;

        public AnonymousClass2(PhysicsAnimator<Object> physicsAnimator, FloatPropertyCompat floatPropertyCompat, DynamicAnimation dynamicAnimation) {
            this.this$0 = physicsAnimator;
            this.$property = floatPropertyCompat;
            this.$anim = dynamicAnimation;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onAnimationEnd$lambda$0(FloatPropertyCompat floatPropertyCompat, boolean z, float f, float f2, DynamicAnimation dynamicAnimation, InternalListener internalListener) {
            return internalListener.onInternalAnimationEnd$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(floatPropertyCompat, z, f, f2, dynamicAnimation instanceof FlingAnimation);
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            try {
                ArrayList<InternalListener> internalListeners$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared = this.this$0.getInternalListeners$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
                FloatPropertyCompat floatPropertyCompat = this.$property;
                DynamicAnimation dynamicAnimation2 = this.$anim;
                PhysicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0 physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0 = new PhysicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0();
                physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$0 = floatPropertyCompat;
                physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$1 = z;
                physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$2 = f;
                physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$3 = f2;
                physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0.f$4 = dynamicAnimation2;
                VarHandle.storeStoreFence();
                CollectionsKt__MutableCollectionsKt.removeAll((List) internalListeners$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared, (Function1) physicsAnimator$configureDynamicAnimation$2$$ExternalSyntheticLambda0);
            } catch (IndexOutOfBoundsException e) {
                Log.d("PhysicsAnimator", "remove outOfBounds ex ", e);
            }
            if (Intrinsics.areEqual(((PhysicsAnimator) this.this$0).springAnimations.get(this.$property), this.$anim)) {
                ((PhysicsAnimator) this.this$0).springAnimations.remove(this.$property);
            }
            if (Intrinsics.areEqual(((PhysicsAnimator) this.this$0).flingAnimations.get(this.$property), this.$anim)) {
                ((PhysicsAnimator) this.this$0).flingAnimations.remove(this.$property);
            }
        }
    }

    private PhysicsAnimator(T t) {
        this.weakTarget = new WeakReference<>(t);
        this.springAnimations = new ArrayMap<>();
        this.flingAnimations = new ArrayMap<>();
        this.springConfigs = new ArrayMap<>();
        this.flingConfigs = new ArrayMap<>();
        this.updateListeners = new ArrayList<>();
        this.endListeners = new ArrayList<>();
        this.endActions = new ArrayList<>();
        this.endOrCancelActions = new ArrayList<>();
        this.defaultSpring = PhysicsAnimatorKt.globalDefaultSpring;
        this.defaultFling = PhysicsAnimatorKt.globalDefaultFling;
        this.internalListeners = new ArrayList<>();
        this.startAction = new PhysicsAnimator$startAction$1(this);
        this.cancelAction = new PhysicsAnimator$cancelAction$1(this);
    }

    private final void clearAnimator() {
        this.springConfigs.clear();
        this.flingConfigs.clear();
        this.updateListeners.clear();
        this.endListeners.clear();
        this.endActions.clear();
        this.endOrCancelActions.clear();
    }

    private final DynamicAnimation configureDynamicAnimation(DynamicAnimation dynamicAnimation, final FloatPropertyCompat floatPropertyCompat) {
        dynamicAnimation.addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener(this) { // from class: com.android.wm.shell.shared.animation.PhysicsAnimator.configureDynamicAnimation.1
            final /* synthetic */ PhysicsAnimator<Object> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation2, float f, float f2) {
                int size = this.this$0.getInternalListeners$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared().size();
                for (int i = 0; i < size; i++) {
                    this.this$0.getInternalListeners$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared().get(i).onInternalAnimationUpdate$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(floatPropertyCompat, f, f2);
                }
            }
        });
        dynamicAnimation.addEndListener(new AnonymousClass2(this, floatPropertyCompat, dynamicAnimation));
        return dynamicAnimation;
    }

    public static final float estimateFlingEndValue(float f, float f2, FlingConfig flingConfig) {
        return Companion.estimateFlingEndValue(f, f2, flingConfig);
    }

    public static /* synthetic */ PhysicsAnimator fling$default(PhysicsAnimator physicsAnimator, FloatPropertyCompat floatPropertyCompat, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = physicsAnimator.defaultFling.getFriction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
        }
        float f5 = f2;
        if ((i & 8) != 0) {
            f3 = physicsAnimator.defaultFling.getMin();
        }
        float f6 = f3;
        if ((i & 16) != 0) {
            f4 = physicsAnimator.defaultFling.getMax();
        }
        return physicsAnimator.fling(floatPropertyCompat, f, f5, f6, f4);
    }

    public static /* synthetic */ PhysicsAnimator flingThenSpring$default(PhysicsAnimator physicsAnimator, FloatPropertyCompat floatPropertyCompat, float f, FlingConfig flingConfig, SpringConfig springConfig, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return physicsAnimator.flingThenSpring(floatPropertyCompat, f, flingConfig, springConfig, z);
    }

    private final FlingAnimation getFlingAnimation(FloatPropertyCompat floatPropertyCompat, T t) {
        ArrayMap<FloatPropertyCompat, FlingAnimation> arrayMap = this.flingAnimations;
        FlingAnimation flingAnimation = arrayMap.get(floatPropertyCompat);
        if (flingAnimation == null) {
            flingAnimation = (FlingAnimation) configureDynamicAnimation(new FlingAnimation(floatPropertyCompat, t), floatPropertyCompat);
            arrayMap.put(floatPropertyCompat, flingAnimation);
        }
        return flingAnimation;
    }

    public static final <T> PhysicsAnimator<T> getInstance(T t) {
        return Companion.getInstance(t);
    }

    public static final <T> PhysicsAnimator<T> getInstanceIfExists(T t) {
        return Companion.getInstanceIfExists(t);
    }

    public static final String getReadablePropertyName(FloatPropertyCompat floatPropertyCompat) {
        return Companion.getReadablePropertyName(floatPropertyCompat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpringAnimation getSpringAnimation(FloatPropertyCompat floatPropertyCompat, T t) {
        ArrayMap<FloatPropertyCompat, SpringAnimation> arrayMap = this.springAnimations;
        SpringAnimation springAnimation = arrayMap.get(floatPropertyCompat);
        if (springAnimation == null) {
            springAnimation = (SpringAnimation) configureDynamicAnimation(new SpringAnimation(floatPropertyCompat, t), floatPropertyCompat);
            arrayMap.put(floatPropertyCompat, springAnimation);
        }
        return springAnimation;
    }

    private final boolean isValidValue(float f) {
        return f < Float.MAX_VALUE && f > -3.4028235E38f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAnimatorCreated$lambda$9(PhysicsAnimator physicsAnimator, Object obj) {
        return Unit.INSTANCE;
    }

    public static final void setVerboseLogging(boolean z) {
        Companion.setVerboseLogging(z);
    }

    public static /* synthetic */ PhysicsAnimator spring$default(PhysicsAnimator physicsAnimator, FloatPropertyCompat floatPropertyCompat, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        float f5 = f2;
        if ((i & 8) != 0) {
            f3 = physicsAnimator.defaultSpring.getStiffness();
        }
        float f6 = f3;
        if ((i & 16) != 0) {
            f4 = physicsAnimator.defaultSpring.getDampingRatio$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
        }
        return physicsAnimator.spring(floatPropertyCompat, f, f5, f6, f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startInternal$lambda$4(FlingConfig flingConfig, PhysicsAnimator physicsAnimator, FloatPropertyCompat floatPropertyCompat, Object obj, float f) {
        flingConfig.setMin(Math.min(f, flingConfig.getMin()));
        flingConfig.setMax(Math.max(f, flingConfig.getMax()));
        physicsAnimator.cancel(floatPropertyCompat);
        FlingAnimation flingAnimation = physicsAnimator.getFlingAnimation(floatPropertyCompat, obj);
        flingConfig.applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(flingAnimation);
        flingAnimation.start();
        return Unit.INSTANCE;
    }

    public final PhysicsAnimator<T> addEndListener(EndListener<T> endListener) {
        this.endListeners.add(endListener);
        return this;
    }

    public final PhysicsAnimator<T> addUpdateListener(UpdateListener<T> updateListener) {
        this.updateListeners.add(updateListener);
        return this;
    }

    public final boolean arePropertiesAnimating(Set<? extends FloatPropertyCompat> set) {
        Set<? extends FloatPropertyCompat> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            if (isPropertyAnimating((FloatPropertyCompat) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final void cancel() {
        if (this.flingAnimations.size() > 0) {
            this.cancelAction.invoke(this.flingAnimations.keySet());
        }
        if (this.springAnimations.size() > 0) {
            this.cancelAction.invoke(this.springAnimations.keySet());
        }
    }

    public final void cancelInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(Set<? extends FloatPropertyCompat> set) {
        for (FloatPropertyCompat floatPropertyCompat : CollectionsKt___CollectionsKt.toSet(set)) {
            FlingAnimation flingAnimation = this.flingAnimations.get(floatPropertyCompat);
            if (flingAnimation != null) {
                flingAnimation.cancel();
            }
            SpringAnimation springAnimation = this.springAnimations.get(floatPropertyCompat);
            if (springAnimation != null) {
                springAnimation.cancel();
            }
        }
    }

    public final PhysicsAnimator<T> fling(FloatPropertyCompat floatPropertyCompat, float f, float f2, float f3, float f4) {
        if (PhysicsAnimatorKt.verboseLogging) {
            Log.d("PhysicsAnimator", "Flinging " + Companion.getReadablePropertyName(floatPropertyCompat) + " with velocity " + f + ".");
        }
        this.flingConfigs.put(floatPropertyCompat, new FlingConfig(f2, f3, f4, f));
        return this;
    }

    public final PhysicsAnimator<T> flingThenSpring(FloatPropertyCompat floatPropertyCompat, float f, FlingConfig flingConfig, SpringConfig springConfig, boolean z) {
        T t = this.weakTarget.get();
        if (t == null) {
            Log.w("PhysicsAnimator", "Trying to animate a GC-ed target.");
            return this;
        }
        FlingConfig flingConfigCopy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default = FlingConfig.copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default(flingConfig, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        SpringConfig springConfigCopy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default = SpringConfig.copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default(springConfig, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        float min = f < 0.0f ? flingConfig.getMin() : flingConfig.getMax();
        if (z && isValidValue(min)) {
            float friction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared = (f / (flingConfig.getFriction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() * 4.2f)) + floatPropertyCompat.getValue(t);
            float max = (flingConfig.getMax() + flingConfig.getMin()) / 2.0f;
            if ((f < 0.0f && friction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared > max) || (f > 0.0f && friction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared < max)) {
                float min2 = friction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared < max ? flingConfig.getMin() : flingConfig.getMax();
                if (isValidValue(min2)) {
                    return spring(floatPropertyCompat, min2, f, springConfig);
                }
            }
            float value = min - floatPropertyCompat.getValue(t);
            float friction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared2 = flingConfig.getFriction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() * 4.2f * value;
            if (value > 0.0f && f >= 0.0f) {
                f = Math.max(friction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared2, f);
            } else if (value < 0.0f && f <= 0.0f) {
                f = Math.min(friction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared2, f);
            }
            flingConfigCopy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default.setStartVelocity$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(f);
            springConfigCopy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default.setFinalPosition$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(min);
        } else {
            flingConfigCopy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default.setStartVelocity$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(f);
        }
        this.flingConfigs.put(floatPropertyCompat, flingConfigCopy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default);
        this.springConfigs.put(floatPropertyCompat, springConfigCopy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default);
        return this;
    }

    public final Set<FloatPropertyCompat> getAnimatedProperties$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        return CollectionsKt___CollectionsKt.union(this.springConfigs.keySet(), this.flingConfigs.keySet());
    }

    public final Function1 getCancelAction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        return this.cancelAction;
    }

    public final ArrayList<InternalListener> getInternalListeners$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        return this.internalListeners;
    }

    public final Function0 getStartAction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        return this.startAction;
    }

    public final WeakReference<T> getWeakTarget() {
        return this.weakTarget;
    }

    public final boolean isPropertyAnimating(FloatPropertyCompat floatPropertyCompat) {
        SpringAnimation springAnimation = this.springAnimations.get(floatPropertyCompat);
        if (springAnimation != null ? springAnimation.mRunning : false) {
            return true;
        }
        FlingAnimation flingAnimation = this.flingAnimations.get(floatPropertyCompat);
        return flingAnimation != null ? flingAnimation.mRunning : false;
    }

    public final boolean isRunning() {
        return arePropertiesAnimating(CollectionsKt___CollectionsKt.union(this.springAnimations.keySet(), this.flingAnimations.keySet()));
    }

    public final void setCancelAction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(Function1 function1) {
        this.cancelAction = function1;
    }

    public final void setDefaultFlingConfig(FlingConfig flingConfig) {
        this.defaultFling = flingConfig;
    }

    public final void setDefaultSpringConfig(SpringConfig springConfig) {
        this.defaultSpring = springConfig;
    }

    public final void setInternalListeners$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(ArrayList<InternalListener> arrayList) {
        this.internalListeners = arrayList;
    }

    public final void setStartAction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(Function0 function0) {
        this.startAction = function0;
    }

    public final PhysicsAnimator<T> spring(FloatPropertyCompat floatPropertyCompat, float f, float f2, float f3, float f4) {
        if (PhysicsAnimatorKt.verboseLogging) {
            Log.d("PhysicsAnimator", "Springing " + Companion.getReadablePropertyName(floatPropertyCompat) + " to " + f + ".");
        }
        this.springConfigs.put(floatPropertyCompat, new SpringConfig(f3, f4, f2, f));
        return this;
    }

    public final void start() {
        this.startAction.invoke();
    }

    public final void startInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
        int i;
        T t = this.weakTarget.get();
        if (t == null) {
            Log.w("PhysicsAnimator", "Trying to animate a GC-ed object.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<FloatPropertyCompat> it = getAnimatedProperties$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            final FloatPropertyCompat next = it.next();
            FlingConfig flingConfig = this.flingConfigs.get(next);
            final SpringConfig springConfig = this.springConfigs.get(next);
            float value = next.getValue(t);
            if (flingConfig != null) {
                PhysicsAnimator$$ExternalSyntheticLambda0 physicsAnimator$$ExternalSyntheticLambda0 = new PhysicsAnimator$$ExternalSyntheticLambda0();
                physicsAnimator$$ExternalSyntheticLambda0.f$0 = flingConfig;
                physicsAnimator$$ExternalSyntheticLambda0.f$1 = this;
                physicsAnimator$$ExternalSyntheticLambda0.f$2 = next;
                physicsAnimator$$ExternalSyntheticLambda0.f$3 = t;
                physicsAnimator$$ExternalSyntheticLambda0.f$4 = value;
                VarHandle.storeStoreFence();
                arrayList.add(physicsAnimator$$ExternalSyntheticLambda0);
            }
            if (springConfig != null) {
                if (flingConfig == null) {
                    SpringAnimation springAnimation = getSpringAnimation(next, t);
                    springConfig.applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(springAnimation);
                    arrayList.add(new PhysicsAnimator$startInternal$2(springAnimation));
                } else {
                    final float min = flingConfig.getMin();
                    final float max = flingConfig.getMax();
                    this.endListeners.add(0, new EndListener<Object>() { // from class: com.android.wm.shell.shared.animation.PhysicsAnimator$startInternal$3
                        @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.EndListener
                        public void onAnimationEnd(Object obj, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2, boolean z3) {
                            if (Intrinsics.areEqual(floatPropertyCompat, next) && z && !z2) {
                                boolean z4 = Math.abs(f2) > 0.0f;
                                boolean z5 = min <= f && f <= max;
                                if (z4 || !z5) {
                                    springConfig.setStartVelocity$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(f2);
                                    if (springConfig.getFinalPosition$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() == PhysicsAnimatorKt.UNSET) {
                                        if (z4) {
                                            springConfig.setFinalPosition$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(f2 < 0.0f ? min : max);
                                        } else if (!z5) {
                                            PhysicsAnimator.SpringConfig springConfig2 = springConfig;
                                            float f3 = min;
                                            if (f >= f3) {
                                                f3 = max;
                                            }
                                            springConfig2.setFinalPosition$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(f3);
                                        }
                                    }
                                    SpringAnimation springAnimation2 = this.getSpringAnimation(next, obj);
                                    springConfig.applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(springAnimation2);
                                    springAnimation2.start();
                                }
                            }
                        }
                    });
                }
            }
        }
        this.internalListeners.add(new InternalListener(t, getAnimatedProperties$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(), new ArrayList(this.updateListeners), new ArrayList(this.endListeners), new ArrayList(this.endActions), new ArrayList(this.endOrCancelActions)));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Function0) obj).invoke();
        }
        clearAnimator();
    }

    public final PhysicsAnimator<T> withEndActions(Runnable... runnableArr) {
        ArrayList<Function0> arrayList = this.endActions;
        List listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(runnableArr);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator<T> it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList2.add(new PhysicsAnimator$withEndActions$1$1((Runnable) it.next()));
        }
        arrayList.addAll(arrayList2);
        return this;
    }

    public final PhysicsAnimator<T> withEndOrCancelActions(Runnable... runnableArr) {
        ArrayList<Function0> arrayList = this.endOrCancelActions;
        List listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(runnableArr);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator<T> it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList2.add(new PhysicsAnimator$withEndOrCancelActions$1$1((Runnable) it.next()));
        }
        arrayList.addAll(arrayList2);
        return this;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float estimateFlingEndValue(float f, float f2, FlingConfig flingConfig) {
            return Math.min(flingConfig.getMax(), Math.max(flingConfig.getMin(), f + (f2 / (flingConfig.getFriction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() * 4.2f))));
        }

        public final <T> PhysicsAnimator<T> getInstance(T t) {
            if (!PhysicsAnimatorKt.getAnimators().containsKey(t)) {
                PhysicsAnimator<?> physicsAnimator = new PhysicsAnimator<>(t, null);
                getOnAnimatorCreated$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared().invoke(physicsAnimator, t);
                PhysicsAnimatorKt.getAnimators().put(t, physicsAnimator);
            }
            return (PhysicsAnimator) PhysicsAnimatorKt.getAnimators().get(t);
        }

        public final <T> PhysicsAnimator<T> getInstanceIfExists(T t) {
            return (PhysicsAnimator) PhysicsAnimatorKt.getAnimators().get(t);
        }

        public final Function2 getOnAnimatorCreated$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return PhysicsAnimator.onAnimatorCreated;
        }

        public final String getReadablePropertyName(FloatPropertyCompat floatPropertyCompat) {
            return Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.TRANSLATION_X) ? MultiAnimViewDelegate.PROPERTY_TRANSLATION_X : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.TRANSLATION_Y) ? MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.TRANSLATION_Z) ? "translationZ" : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.SCALE_X) ? MultiAnimViewDelegate.PROPERTY_SCALE_X : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.SCALE_Y) ? MultiAnimViewDelegate.PROPERTY_SCALE_Y : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.ROTATION) ? "rotation" : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.ROTATION_X) ? "rotationX" : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.ROTATION_Y) ? "rotationY" : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.SCROLL_X) ? "scrollX" : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.SCROLL_Y) ? "scrollY" : Intrinsics.areEqual(floatPropertyCompat, DynamicAnimation.ALPHA) ? "alpha" : "Custom FloatPropertyCompat instance";
        }

        public final void setOnAnimatorCreated$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(Function2 function2) {
            PhysicsAnimator.onAnimatorCreated = function2;
        }

        public final void setVerboseLogging(boolean z) {
            PhysicsAnimatorKt.verboseLogging = z;
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class FlingConfig {
        private float friction;
        private float max;
        private float min;
        private float startVelocity;

        public FlingConfig(float f) {
            this(f, PhysicsAnimatorKt.globalDefaultFling.min, PhysicsAnimatorKt.globalDefaultFling.max);
        }

        public static /* synthetic */ FlingConfig copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default(FlingConfig flingConfig, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = flingConfig.friction;
            }
            if ((i & 2) != 0) {
                f2 = flingConfig.min;
            }
            if ((i & 4) != 0) {
                f3 = flingConfig.max;
            }
            if ((i & 8) != 0) {
                f4 = flingConfig.startVelocity;
            }
            return flingConfig.copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(f, f2, f3, f4);
        }

        public final void applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(FlingAnimation flingAnimation) {
            flingAnimation.setFriction(this.friction);
            flingAnimation.setMinValue(this.min);
            flingAnimation.setMaxValue(this.max);
            flingAnimation.setStartVelocity(this.startVelocity);
        }

        public final float component1$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.friction;
        }

        public final float component2() {
            return this.min;
        }

        public final float component3() {
            return this.max;
        }

        public final float component4$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.startVelocity;
        }

        public final FlingConfig copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(float f, float f2, float f3, float f4) {
            return new FlingConfig(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlingConfig)) {
                return false;
            }
            FlingConfig flingConfig = (FlingConfig) obj;
            return Float.compare(this.friction, flingConfig.friction) == 0 && Float.compare(this.min, flingConfig.min) == 0 && Float.compare(this.max, flingConfig.max) == 0 && Float.compare(this.startVelocity, flingConfig.startVelocity) == 0;
        }

        public final float getFriction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.friction;
        }

        public final float getMax() {
            return this.max;
        }

        public final float getMin() {
            return this.min;
        }

        public final float getStartVelocity$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.startVelocity;
        }

        public int hashCode() {
            return Float.hashCode(this.startVelocity) + ChangeSize$$ExternalSyntheticOutline0.m(this.max, ChangeSize$$ExternalSyntheticOutline0.m(this.min, Float.hashCode(this.friction) * 31, 31), 31);
        }

        public final void setFriction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(float f) {
            this.friction = f;
        }

        public final void setMax(float f) {
            this.max = f;
        }

        public final void setMin(float f) {
            this.min = f;
        }

        public final void setStartVelocity$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(float f) {
            this.startVelocity = f;
        }

        public String toString() {
            float f = this.friction;
            float f2 = this.min;
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("FlingConfig(friction=", f, ", min=", f2, ", max="), this.max, ", startVelocity=", this.startVelocity, ")");
        }

        public FlingConfig() {
            this(PhysicsAnimatorKt.globalDefaultFling.friction);
        }

        public FlingConfig(float f, float f2, float f3, float f4) {
            this.friction = f;
            this.min = f2;
            this.max = f3;
            this.startVelocity = f4;
        }

        public FlingConfig(float f, float f2, float f3) {
            this(f, f2, f3, 0.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SpringConfig {
        private float dampingRatio;
        private float finalPosition;
        private float startVelocity;
        private float stiffness;

        public /* synthetic */ SpringConfig(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? PhysicsAnimatorKt.UNSET : f4);
        }

        public static /* synthetic */ SpringConfig copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared$default(SpringConfig springConfig, float f, float f2, float f3, float f4, int i, Object obj) {
            if ((i & 1) != 0) {
                f = springConfig.stiffness;
            }
            if ((i & 2) != 0) {
                f2 = springConfig.dampingRatio;
            }
            if ((i & 4) != 0) {
                f3 = springConfig.startVelocity;
            }
            if ((i & 8) != 0) {
                f4 = springConfig.finalPosition;
            }
            return springConfig.copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(f, f2, f3, f4);
        }

        public final void applyToAnimation$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(SpringAnimation springAnimation) {
            SpringForce spring = springAnimation.getSpring();
            if (spring == null) {
                spring = new SpringForce();
            }
            spring.setStiffness(this.stiffness);
            spring.setDampingRatio(this.dampingRatio);
            spring.setFinalPosition(this.finalPosition);
            springAnimation.setSpring(spring);
            float f = this.startVelocity;
            if (f == 0.0f) {
                return;
            }
            springAnimation.setStartVelocity(f);
        }

        public final float component1() {
            return this.stiffness;
        }

        public final float component2$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.dampingRatio;
        }

        public final float component3$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.startVelocity;
        }

        public final float component4$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.finalPosition;
        }

        public final SpringConfig copy$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(float f, float f2, float f3, float f4) {
            return new SpringConfig(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpringConfig)) {
                return false;
            }
            SpringConfig springConfig = (SpringConfig) obj;
            return Float.compare(this.stiffness, springConfig.stiffness) == 0 && Float.compare(this.dampingRatio, springConfig.dampingRatio) == 0 && Float.compare(this.startVelocity, springConfig.startVelocity) == 0 && Float.compare(this.finalPosition, springConfig.finalPosition) == 0;
        }

        public final float getDampingRatio$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.dampingRatio;
        }

        public final float getFinalPosition$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.finalPosition;
        }

        public final float getStartVelocity$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.startVelocity;
        }

        public final float getStiffness() {
            return this.stiffness;
        }

        public int hashCode() {
            return Float.hashCode(this.finalPosition) + ChangeSize$$ExternalSyntheticOutline0.m(this.startVelocity, ChangeSize$$ExternalSyntheticOutline0.m(this.dampingRatio, Float.hashCode(this.stiffness) * 31, 31), 31);
        }

        public final void setDampingRatio$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(float f) {
            this.dampingRatio = f;
        }

        public final void setFinalPosition$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(float f) {
            this.finalPosition = f;
        }

        public final void setStartVelocity$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(float f) {
            this.startVelocity = f;
        }

        public final void setStiffness(float f) {
            this.stiffness = f;
        }

        public String toString() {
            float f = this.stiffness;
            float f2 = this.dampingRatio;
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("SpringConfig(stiffness=", f, ", dampingRatio=", f2, ", startVelocity="), this.startVelocity, ", finalPosition=", this.finalPosition, ")");
        }

        public SpringConfig(float f, float f2, float f3, float f4) {
            this.stiffness = f;
            this.dampingRatio = f2;
            this.startVelocity = f3;
            this.finalPosition = f4;
        }

        public SpringConfig() {
            this(PhysicsAnimatorKt.globalDefaultSpring.stiffness, PhysicsAnimatorKt.globalDefaultSpring.dampingRatio);
        }

        public SpringConfig(float f, float f2) {
            this(f, f2, 0.0f, 0.0f, 8, null);
        }
    }

    public static /* synthetic */ PhysicsAnimator spring$default(PhysicsAnimator physicsAnimator, FloatPropertyCompat floatPropertyCompat, float f, float f2, SpringConfig springConfig, int i, Object obj) {
        if ((i & 8) != 0) {
            springConfig = physicsAnimator.defaultSpring;
        }
        return physicsAnimator.spring(floatPropertyCompat, f, f2, springConfig);
    }

    public static /* synthetic */ PhysicsAnimator spring$default(PhysicsAnimator physicsAnimator, FloatPropertyCompat floatPropertyCompat, float f, SpringConfig springConfig, int i, Object obj) {
        if ((i & 4) != 0) {
            springConfig = physicsAnimator.defaultSpring;
        }
        return physicsAnimator.spring(floatPropertyCompat, f, springConfig);
    }

    public final void cancel(FloatPropertyCompat... floatPropertyCompatArr) {
        this.cancelAction.invoke(ArraysKt___ArraysKt.toSet(floatPropertyCompatArr));
    }

    public static /* synthetic */ PhysicsAnimator fling$default(PhysicsAnimator physicsAnimator, FloatPropertyCompat floatPropertyCompat, float f, FlingConfig flingConfig, int i, Object obj) {
        if ((i & 4) != 0) {
            flingConfig = physicsAnimator.defaultFling;
        }
        return physicsAnimator.fling(floatPropertyCompat, f, flingConfig);
    }

    public final PhysicsAnimator<T> withEndActions(Function0... function0Arr) {
        this.endActions.addAll(ArraysKt___ArraysKt.filterNotNull(function0Arr));
        return this;
    }

    public final PhysicsAnimator<T> fling(FloatPropertyCompat floatPropertyCompat, float f, FlingConfig flingConfig) {
        return fling(floatPropertyCompat, f, flingConfig.getFriction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(), flingConfig.getMin(), flingConfig.getMax());
    }

    public final PhysicsAnimator<T> spring(FloatPropertyCompat floatPropertyCompat, float f, float f2, SpringConfig springConfig) {
        return spring(floatPropertyCompat, f, f2, springConfig.getStiffness(), springConfig.getDampingRatio$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared());
    }

    public final PhysicsAnimator<T> spring(FloatPropertyCompat floatPropertyCompat, float f, SpringConfig springConfig) {
        return spring(floatPropertyCompat, f, 0.0f, springConfig);
    }

    public final PhysicsAnimator<T> spring(FloatPropertyCompat floatPropertyCompat, float f) {
        return spring$default(this, floatPropertyCompat, f, 0.0f, null, 8, null);
    }

    public /* synthetic */ PhysicsAnimator(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    public final PhysicsAnimator<T> flingThenSpring(FloatPropertyCompat floatPropertyCompat, float f, FlingConfig flingConfig, SpringConfig springConfig) {
        return flingThenSpring$default(this, floatPropertyCompat, f, flingConfig, springConfig, false, 16, null);
    }
}
