package com.android.wm.shell.shared.animation;

import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PhysicsAnimatorTestUtils {
    private static boolean startBlocksUntilAnimationsEnd;
    public static final PhysicsAnimatorTestUtils INSTANCE = new PhysicsAnimatorTestUtils();
    private static long timeoutMs = 2000;
    private static final Handler animationThreadHandler = new Handler(Looper.getMainLooper());
    private static final HashSet<Object> allAnimatedObjects = new HashSet<>();
    private static final HashMap<PhysicsAnimator<?>, AnimatorTestHelper<?>> animatorTestHelpers = new HashMap<>();

    private PhysicsAnimatorTestUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void blockUntilAnimationsEnd(PhysicsAnimator<T> physicsAnimator, FloatPropertyCompat... floatPropertyCompatArr) throws InterruptedException {
        final HashSet hashSet = new HashSet();
        for (FloatPropertyCompat floatPropertyCompat : floatPropertyCompatArr) {
            if (physicsAnimator.isPropertyAnimating(floatPropertyCompat)) {
                hashSet.add(floatPropertyCompat);
            }
        }
        if (hashSet.size() > 0) {
            final CountDownLatch countDownLatch = new CountDownLatch(hashSet.size());
            INSTANCE.getAnimationTestHelper(physicsAnimator).addTestEndListener$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(new PhysicsAnimator.EndListener<Object>() { // from class: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils.blockUntilAnimationsEnd.1
                @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.EndListener
                public void onAnimationEnd(Object obj, FloatPropertyCompat floatPropertyCompat2, boolean z, boolean z2, float f, float f2, boolean z3) {
                    if (hashSet.contains(floatPropertyCompat2)) {
                        countDownLatch.countDown();
                    }
                }
            });
            countDownLatch.await(timeoutMs, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void blockUntilFirstAnimationFrameWhereTrue(PhysicsAnimator<T> physicsAnimator, final Function1 function1) throws InterruptedException {
        if (physicsAnimator.isRunning()) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            INSTANCE.getAnimationTestHelper(physicsAnimator).addTestUpdateListener$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(new PhysicsAnimator.UpdateListener<Object>() { // from class: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils.blockUntilFirstAnimationFrameWhereTrue.1
                @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
                public void onAnimationUpdateForProperty(Object obj, ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate> arrayMap) {
                    if (((Boolean) function1.invoke(obj)).booleanValue()) {
                        countDownLatch.countDown();
                    }
                }
            });
            countDownLatch.await(timeoutMs, TimeUnit.MILLISECONDS);
        }
    }

    private final <T> AnimatorTestHelper<T> getAnimationTestHelper(PhysicsAnimator<T> physicsAnimator) {
        return (AnimatorTestHelper) animatorTestHelpers.get(physicsAnimator);
    }

    public static final boolean isAnyAnimationRunning() {
        Iterator<Object> it = allAnimatedObjects.iterator();
        while (it.hasNext()) {
            if (PhysicsAnimator.Companion.getInstance(it.next()).isRunning()) {
                return true;
            }
        }
        return false;
    }

    public static final void prepareForTest() {
        PhysicsAnimator.Companion.setOnAnimatorCreated$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(new PhysicsAnimatorTestUtils$$ExternalSyntheticLambda0());
        timeoutMs = 2000L;
        startBlocksUntilAnimationsEnd = false;
        allAnimatedObjects.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepareForTest$lambda$0(PhysicsAnimator physicsAnimator, Object obj) {
        allAnimatedObjects.add(obj);
        animatorTestHelpers.put(physicsAnimator, new AnimatorTestHelper<>(physicsAnimator));
        return Unit.INSTANCE;
    }

    public static final void setAllAnimationsBlock(boolean z) {
        startBlocksUntilAnimationsEnd = z;
    }

    public static final void setBlockTimeout(long j) {
        timeoutMs = j;
    }

    public static final void tearDown() throws InterruptedException {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = animationThreadHandler;
        if (Intrinsics.areEqual(looperMyLooper, handler.getLooper())) {
            Iterator<T> it = animatorTestHelpers.keySet().iterator();
            while (it.hasNext()) {
                ((PhysicsAnimator) it.next()).cancel();
            }
        } else {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            handler.post(new Runnable() { // from class: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils.tearDown.2
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it2 = PhysicsAnimatorTestUtils.animatorTestHelpers.keySet().iterator();
                    while (it2.hasNext()) {
                        ((PhysicsAnimator) it2.next()).cancel();
                    }
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(5L, TimeUnit.SECONDS);
        }
        animatorTestHelpers.clear();
        PhysicsAnimatorKt.getAnimators().clear();
        allAnimatedObjects.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean verifyAnimationUpdateFrames$lambda$3(float f, PhysicsAnimator.AnimationUpdate animationUpdate) {
        return animationUpdate.getValue() >= f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean verifyAnimationUpdateFrames$lambda$4(float f, PhysicsAnimator.AnimationUpdate animationUpdate) {
        return animationUpdate.getValue() <= f;
    }

    public final <T> void clearAnimationUpdateFrames(PhysicsAnimator<T> physicsAnimator) {
        AnimatorTestHelper<?> animatorTestHelper = animatorTestHelpers.get(physicsAnimator);
        if (animatorTestHelper != null) {
            animatorTestHelper.clearUpdates$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
        }
    }

    public final <T> ArrayMap<FloatPropertyCompat, ArrayList<PhysicsAnimator.AnimationUpdate>> getAnimationUpdateFrames(PhysicsAnimator<T> physicsAnimator) {
        AnimatorTestHelper<?> animatorTestHelper = animatorTestHelpers.get(physicsAnimator);
        if (animatorTestHelper != null) {
            return animatorTestHelper.getUpdates$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
        }
        return null;
    }

    public final long getTimeoutMs() {
        return timeoutMs;
    }

    public final void setTimeoutMs(long j) {
        timeoutMs = j;
    }

    public final <T> void verifyAnimationUpdateFrames(PhysicsAnimator<T> physicsAnimator, FloatPropertyCompat floatPropertyCompat, Function1 function1, Function1... function1Arr) {
        ArrayMap<FloatPropertyCompat, ArrayList<PhysicsAnimator.AnimationUpdate>> animationUpdateFrames = getAnimationUpdateFrames(physicsAnimator);
        if (!animationUpdateFrames.containsKey(floatPropertyCompat)) {
            Path$$ExternalSyntheticBUOutline0.m$1("No frames for given target object and property.");
            return;
        }
        ArrayList<PhysicsAnimator.AnimationUpdate> arrayList = animationUpdateFrames.get(floatPropertyCompat);
        arrayList.getClass();
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayDeque arrayDeque = new ArrayDeque(ArraysKt___ArraysKt.toList(function1Arr));
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            PhysicsAnimator.AnimationUpdate animationUpdate = (PhysicsAnimator.AnimationUpdate) it.next();
            animationUpdate.getClass();
            if (!((Boolean) function1.invoke(animationUpdate)).booleanValue()) {
                sb.append(animationUpdate + OplusKeyguardSimInputViewController.LINE_BREAKS);
            } else {
                if (arrayDeque.size() == 0) {
                    getAnimationUpdateFrames(physicsAnimator).remove(floatPropertyCompat);
                    return;
                }
                sb.append(animationUpdate + "\t(satisfied matcher)\n");
                function1 = (Function1) arrayDeque.pop();
            }
        }
        String readablePropertyName = PhysicsAnimator.Companion.getReadablePropertyName(floatPropertyCompat);
        getAnimationUpdateFrames(physicsAnimator).remove(floatPropertyCompat);
        int length = function1Arr.length + 1;
        int size = arrayDeque.size() + 1;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(length, "Failed to verify animation frames for property ", readablePropertyName, ": Provided ", " matchers, however ");
        sbM4621m.append(size);
        sbM4621m.append(" remained unsatisfied.\n\nAll frames:\n");
        sbM4621m.append((Object) sb);
        throw new RuntimeException(sbM4621m.toString());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatorTestHelper<T> {
        private final PhysicsAnimator<T> animator;
        private boolean currentlyRunningStartInternal;
        private final ArrayMap<FloatPropertyCompat, ArrayList<PhysicsAnimator.AnimationUpdate>> allUpdates = new ArrayMap<>();
        private final ArrayList<PhysicsAnimator.EndListener<T>> testEndListeners = new ArrayList<>();
        private final ArrayList<PhysicsAnimator.UpdateListener<T>> testUpdateListeners = new ArrayList<>();

        public AnimatorTestHelper(PhysicsAnimator<T> physicsAnimator) {
            this.animator = physicsAnimator;
            physicsAnimator.setStartAction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(new AnonymousClass1(this));
            physicsAnimator.setCancelAction$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(new AnonymousClass2(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addTestStartListeners(final CountDownLatch countDownLatch) {
            this.animator.addUpdateListener(new PhysicsAnimator.UpdateListener(this) { // from class: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils$AnimatorTestHelper$addTestStartListeners$1
                final /* synthetic */ PhysicsAnimatorTestUtils.AnimatorTestHelper<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
                public final void onAnimationUpdateForProperty(T t, ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate> arrayMap) {
                    PhysicsAnimatorTestUtils.AnimatorTestHelper<T> animatorTestHelper = this.this$0;
                    for (Map.Entry<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate> entry : arrayMap.entrySet()) {
                        FloatPropertyCompat key = entry.getKey();
                        PhysicsAnimator.AnimationUpdate value = entry.getValue();
                        ArrayMap arrayMap2 = ((PhysicsAnimatorTestUtils.AnimatorTestHelper) animatorTestHelper).allUpdates;
                        Object arrayList = arrayMap2.get(key);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayMap2.put(key, arrayList);
                        }
                        ((ArrayList) arrayList).add(value);
                    }
                    Iterator it = ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).testUpdateListeners.iterator();
                    while (it.hasNext()) {
                        ((PhysicsAnimator.UpdateListener) it.next()).onAnimationUpdateForProperty(t, arrayMap);
                    }
                }
            });
            this.animator.addEndListener(new PhysicsAnimator.EndListener(this) { // from class: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils$AnimatorTestHelper$addTestStartListeners$2
                final /* synthetic */ PhysicsAnimatorTestUtils.AnimatorTestHelper<T> this$0;

                {
                    this.this$0 = this;
                }

                @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.EndListener
                public final void onAnimationEnd(T t, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2, boolean z3) {
                    CountDownLatch countDownLatch2;
                    Iterator it = ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).testEndListeners.iterator();
                    while (it.hasNext()) {
                        ((PhysicsAnimator.EndListener) it.next()).onAnimationEnd(t, floatPropertyCompat, z, z2, f, f2, z3);
                    }
                    if (z3) {
                        ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).testEndListeners.clear();
                        ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).testUpdateListeners.clear();
                        if (!PhysicsAnimatorTestUtils.startBlocksUntilAnimationsEnd || (countDownLatch2 = countDownLatch) == null) {
                            return;
                        }
                        countDownLatch2.countDown();
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void cancelForTest(final Set<? extends FloatPropertyCompat> set) throws InterruptedException {
            if (this.currentlyRunningStartInternal) {
                this.animator.cancelInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(set);
                return;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            PhysicsAnimatorTestUtils.animationThreadHandler.post(new Runnable(this) { // from class: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils$AnimatorTestHelper$cancelForTest$1
                final /* synthetic */ PhysicsAnimatorTestUtils.AnimatorTestHelper<Object> this$0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).animator.cancelInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(set);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(PhysicsAnimatorTestUtils.INSTANCE.getTimeoutMs(), TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void startForTest() throws InterruptedException {
            if (!Intrinsics.areEqual(Looper.myLooper(), PhysicsAnimatorTestUtils.animationThreadHandler.getLooper())) {
                final CountDownLatch countDownLatch = new CountDownLatch(PhysicsAnimatorTestUtils.startBlocksUntilAnimationsEnd ? 2 : 1);
                PhysicsAnimatorTestUtils.animationThreadHandler.post(new Runnable(this) { // from class: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils$AnimatorTestHelper$startForTest$1
                    final /* synthetic */ PhysicsAnimatorTestUtils.AnimatorTestHelper<Object> this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.this$0.addTestStartListeners(countDownLatch);
                        ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).currentlyRunningStartInternal = true;
                        ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).animator.startInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
                        ((PhysicsAnimatorTestUtils.AnimatorTestHelper) this.this$0).currentlyRunningStartInternal = false;
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await(PhysicsAnimatorTestUtils.INSTANCE.getTimeoutMs(), TimeUnit.MILLISECONDS);
            } else {
                addTestStartListeners(null);
                this.currentlyRunningStartInternal = true;
                this.animator.startInternal$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared();
                this.currentlyRunningStartInternal = false;
            }
        }

        public final void addTestEndListener$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(PhysicsAnimator.EndListener<T> endListener) {
            this.testEndListeners.add(endListener);
        }

        public final void addTestUpdateListener$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared(PhysicsAnimator.UpdateListener<T> updateListener) {
            this.testUpdateListeners.add(updateListener);
        }

        public final void clearUpdates$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            this.allUpdates.clear();
        }

        public final ArrayMap<FloatPropertyCompat, ArrayList<PhysicsAnimator.AnimationUpdate>> getUpdates$frameworks__base__libs__WindowManager__Shell__shared__android_common__WindowManager_Shell_shared() {
            return this.allUpdates;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils$AnimatorTestHelper$1, reason: invalid class name */
        final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
            public AnonymousClass1(Object obj) {
                super(0, obj, AnimatorTestHelper.class, "startForTest", "startForTest()V", 0);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m8239invoke() throws InterruptedException {
                ((AnimatorTestHelper) this.receiver).startForTest();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() throws InterruptedException {
                m8239invoke();
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.shared.animation.PhysicsAnimatorTestUtils$AnimatorTestHelper$2, reason: invalid class name */
        final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
            public AnonymousClass2(Object obj) {
                super(1, obj, AnimatorTestHelper.class, "cancelForTest", "cancelForTest(Ljava/util/Set;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
                invoke((Set<? extends FloatPropertyCompat>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Set<? extends FloatPropertyCompat> set) throws InterruptedException {
                ((AnimatorTestHelper) this.receiver).cancelForTest(set);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void blockUntilAnimationsEnd(FloatPropertyCompat... floatPropertyCompatArr) throws InterruptedException {
        Iterator<Object> it = allAnimatedObjects.iterator();
        while (it.hasNext()) {
            try {
                blockUntilAnimationsEnd(PhysicsAnimator.Companion.getInstance(it.next()), (FloatPropertyCompat[]) Arrays.copyOf(floatPropertyCompatArr, floatPropertyCompatArr.length));
            } catch (ClassCastException unused) {
            }
        }
    }

    public final <T> void verifyAnimationUpdateFrames(PhysicsAnimator<T> physicsAnimator, FloatPropertyCompat floatPropertyCompat, float f, float f2, float... fArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(f2));
        arrayList2.addAll(ArraysKt___ArraysKt.toList(fArr));
        Iterator it = arrayList2.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                Function1 function1 = (Function1) arrayList.get(0);
                Function1[] function1Arr = (Function1[]) CollectionsKt___CollectionsKt.drop(arrayList, 0).toArray(new Function1[0]);
                verifyAnimationUpdateFrames(physicsAnimator, floatPropertyCompat, function1, (Function1[]) Arrays.copyOf(function1Arr, function1Arr.length));
                return;
            }
            float fFloatValue = ((Number) it.next()).floatValue();
            if (fFloatValue > f) {
                PhysicsAnimatorTestUtils$$ExternalSyntheticLambda1 physicsAnimatorTestUtils$$ExternalSyntheticLambda1 = new PhysicsAnimatorTestUtils$$ExternalSyntheticLambda1(i);
                physicsAnimatorTestUtils$$ExternalSyntheticLambda1.f$0 = fFloatValue;
                VarHandle.storeStoreFence();
                arrayList.add(physicsAnimatorTestUtils$$ExternalSyntheticLambda1);
            } else {
                PhysicsAnimatorTestUtils$$ExternalSyntheticLambda1 physicsAnimatorTestUtils$$ExternalSyntheticLambda12 = new PhysicsAnimatorTestUtils$$ExternalSyntheticLambda1(1);
                physicsAnimatorTestUtils$$ExternalSyntheticLambda12.f$0 = fFloatValue;
                VarHandle.storeStoreFence();
                arrayList.add(physicsAnimatorTestUtils$$ExternalSyntheticLambda12);
            }
            f = fFloatValue;
        }
    }
}
