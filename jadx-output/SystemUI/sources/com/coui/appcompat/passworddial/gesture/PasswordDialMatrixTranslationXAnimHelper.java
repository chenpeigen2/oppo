package com.coui.appcompat.passworddial.gesture;

import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.animatekit.core.AnimExtensionKt;
import com.coui.animatekit.core.dsl.DefaultAnimationBuilder;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.manager.AnimationRegistry;
import com.coui.animatekit.core.property.SingleProperty;
import com.coui.animatekit.curve.Curves;
import com.coui.animatekit.curve.IAnimCurve;
import com.coui.animatekit.progressive.HorizontalProgressiveConfig;
import com.coui.appcompat.passworddial.gesture.PasswordDialMatrixTranslationXAnimHelper;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialMatrixTranslationXAnimHelper {
    private static final Companion Companion = new Companion();
    private final HorizontalProgressiveConfig config;
    public int flingGeneration;
    private Function2 onTranslationChanged;
    private Function1 resolveAnimStartAbsolute;
    private final LinkedHashMap<View, Integer> progressiveOrder = new LinkedHashMap<>();
    private final IdentityHashMap<View, View> memberToPrimary = new IdentityHashMap<>();
    private final ArrayList<OplusAnimator> runningAnimators = new ArrayList<>();
    private final IdentityHashMap<View, ViewAnimHolder> animHolders = new IdentityHashMap<>();
    public float catchUpGain = 0.12f;
    public float catchUpBoostMax = 0.28f;
    public float minCatchUpResponse = 0.12f;
    public float convergeResponse = 0.28f;
    public float errorReferencePx = 48.0f;
    private final PasswordDialMatrixTranslationXAnimHelper$viewTranslationXProperty$1 viewTranslationXProperty = new SingleProperty() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialMatrixTranslationXAnimHelper$viewTranslationXProperty$1
        {
            super(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X);
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public void setValue(PasswordDialMatrixTranslationXAnimHelper.ViewAnimHolder viewAnimHolder, float f) {
            viewAnimHolder.setAnimatedAbsolute(f);
            Function2 function2 = this.this$0.onTranslationChanged;
            if (function2 != null) {
                function2.invoke(viewAnimHolder.getView(), Float.valueOf(f));
            }
        }

        @Override // com.coui.animatekit.core.property.SingleProperty
        public float getValue(PasswordDialMatrixTranslationXAnimHelper.ViewAnimHolder viewAnimHolder) {
            return viewAnimHolder.getAnimatedAbsolute();
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class AnimItem {
        public final float endTranslationX;
        public final int logicIndex;
        private final View view;

        public AnimItem(View view, int i, float f) {
            this.view = view;
            this.logicIndex = i;
            this.endTranslationX = f;
        }

        public final View component1() {
            return this.view;
        }

        public final AnimItem copy(View view, int i, float f) {
            return new AnimItem(view, i, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimItem)) {
                return false;
            }
            AnimItem animItem = (AnimItem) obj;
            return Intrinsics.areEqual(this.view, animItem.view) && this.logicIndex == animItem.logicIndex && Float.compare(this.endTranslationX, animItem.endTranslationX) == 0;
        }

        public final float getEndTranslationX() {
            return this.endTranslationX;
        }

        public final int getLogicIndex() {
            return this.logicIndex;
        }

        public final View getView() {
            return this.view;
        }

        public final int hashCode() {
            return Float.hashCode(this.endTranslationX) + MonoSpline$$ExternalSyntheticOutline0.m(this.logicIndex, this.view.hashCode() * 31, 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AnimItem(view=");
            sb.append(this.view);
            sb.append(", logicIndex=");
            sb.append(this.logicIndex);
            sb.append(", endTranslationX=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.endTranslationX, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class ViewAnimHolder {
        public float animatedAbsolute;
        private final View view;

        public ViewAnimHolder(View view, float f) {
            this.view = view;
            this.animatedAbsolute = f;
        }

        public final float getAnimatedAbsolute() {
            return this.animatedAbsolute;
        }

        public final View getView() {
            return this.view;
        }

        public final void setAnimatedAbsolute(float f) {
            this.animatedAbsolute = f;
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.coui.appcompat.passworddial.gesture.PasswordDialMatrixTranslationXAnimHelper$viewTranslationXProperty$1] */
    public PasswordDialMatrixTranslationXAnimHelper(HorizontalProgressiveConfig horizontalProgressiveConfig) {
        this.config = horizontalProgressiveConfig;
    }

    public final void addGroup(View view, View... viewArr) {
        if (viewArr.length == 0) {
            Path$$ExternalSyntheticBUOutline0.m("addGroup requires at least one member besides primary");
            return;
        }
        for (View view2 : viewArr) {
            if (view2 != view) {
                this.memberToPrimary.put(view2, view);
            }
        }
    }

    public final void animateToTarget(float f, boolean z, boolean z2, final Function1 function1) {
        Pair pair;
        final int i = this.flingGeneration + 1;
        this.flingGeneration = i;
        cancelRunningAnimators();
        this.animHolders.clear();
        ArrayList arrayList = new ArrayList(this.progressiveOrder.size());
        for (Map.Entry<View, Integer> entry : this.progressiveOrder.entrySet()) {
            View key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            if (key.getWidth() > 0 && key.getHeight() > 0 && !this.memberToPrimary.containsKey(key)) {
                arrayList.add(new AnimItem(key, iIntValue, f));
            }
        }
        if (arrayList.isEmpty()) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        final int size = arrayList.size();
        Function1 function12 = new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialMatrixTranslationXAnimHelper$animateToTarget$itemEndCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i2 = i;
                PasswordDialMatrixTranslationXAnimHelper passwordDialMatrixTranslationXAnimHelper = this;
                if (i2 == passwordDialMatrixTranslationXAnimHelper.flingGeneration) {
                    Ref$IntRef ref$IntRef2 = ref$IntRef;
                    boolean z3 = true;
                    int i3 = ref$IntRef2.element + 1;
                    ref$IntRef2.element = i3;
                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                    if (!ref$BooleanRef2.element && !zBooleanValue) {
                        z3 = false;
                    }
                    ref$BooleanRef2.element = z3;
                    if (i3 == size) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) passwordDialMatrixTranslationXAnimHelper.runningAnimators, (Function1) new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialMatrixTranslationXAnimHelper$animateToTarget$itemEndCallback$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public final Boolean invoke(OplusAnimator oplusAnimator) {
                                return Boolean.valueOf(!oplusAnimator.isRunning());
                            }
                        });
                        function1.invoke(Boolean.valueOf(ref$BooleanRef.element));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            AnimItem animItem = (AnimItem) obj;
            Function1 function13 = this.resolveAnimStartAbsolute;
            float fFloatValue = function13 != null ? ((Number) function13.invoke(animItem.getView())).floatValue() : animItem.getView().getTranslationX();
            float endTranslationX = animItem.getEndTranslationX();
            if (Math.abs(fFloatValue - endTranslationX) < 0.5f) {
                function12.invoke(Boolean.FALSE);
            } else {
                float fAbs = Math.abs(endTranslationX - fFloatValue);
                if (z2) {
                    pair = new Pair(Float.valueOf(this.convergeResponse), Float.valueOf(this.config.getReleaseBounce()));
                } else {
                    int logicIndex = animItem.getLogicIndex() - 1;
                    float releaseResponse = this.config.getReleaseResponse();
                    if (logicIndex < 0) {
                        logicIndex = 0;
                    }
                    float releaseResponseStep = (this.config.getReleaseResponseStep() * logicIndex) + releaseResponse;
                    if (z && fAbs > 0.5f) {
                        float f2 = this.errorReferencePx;
                        if (f2 < 1.0f) {
                            f2 = 1.0f;
                        }
                        releaseResponseStep -= Math.min(this.catchUpBoostMax, (this.catchUpGain * fAbs) / f2);
                        float f3 = this.minCatchUpResponse;
                        if (releaseResponseStep < f3) {
                            releaseResponseStep = f3;
                        }
                    }
                    pair = new Pair(Float.valueOf(releaseResponseStep), Float.valueOf(this.config.getReleaseBounce()));
                }
                IAnimCurve.Spring spring = Curves.spring(((Number) pair.component1()).floatValue(), ((Number) pair.component2()).floatValue(), 0L);
                ViewAnimHolder viewAnimHolder = new ViewAnimHolder(animItem.getView(), fFloatValue);
                this.animHolders.put(animItem.getView(), viewAnimHolder);
                DefaultAnimationBuilder defaultAnimationBuilderCreateBuilder = AnimExtensionKt.createBuilder(viewAnimHolder);
                defaultAnimationBuilderCreateBuilder.property(this.viewTranslationXProperty, Float.valueOf(fFloatValue), endTranslationX, spring, (Function1) null);
                defaultAnimationBuilderCreateBuilder.setOnEnd(function12);
                OplusAnimator oplusAnimatorStart = defaultAnimationBuilderCreateBuilder.start(AnimationRegistry.Companion.getDEFAULT());
                if (oplusAnimatorStart == null || !oplusAnimatorStart.isRunning()) {
                    function12.invoke(Boolean.FALSE);
                } else {
                    this.runningAnimators.add(oplusAnimatorStart);
                }
            }
        }
    }

    public final void applyCatchUpParams(PasswordDialMediumFoldAlignParams passwordDialMediumFoldAlignParams) {
        this.catchUpGain = passwordDialMediumFoldAlignParams.getCatchUpGain();
        this.catchUpBoostMax = passwordDialMediumFoldAlignParams.getCatchUpBoostMax();
        this.minCatchUpResponse = passwordDialMediumFoldAlignParams.getMinCatchUpResponse();
        this.convergeResponse = passwordDialMediumFoldAlignParams.getConvergeResponse();
        this.errorReferencePx = passwordDialMediumFoldAlignParams.getErrorReferencePx();
    }

    public final void cancel() {
        this.flingGeneration++;
        cancelRunningAnimators();
        this.animHolders.clear();
    }

    public final void cancelRunningAnimators() {
        for (OplusAnimator oplusAnimator : CollectionsKt___CollectionsKt.toList(this.runningAnimators)) {
            if (oplusAnimator.isRunning()) {
                oplusAnimator.cancel(1);
            }
        }
        this.runningAnimators.clear();
    }

    public final void clearProgressiveOrder() {
        this.progressiveOrder.clear();
        this.memberToPrimary.clear();
        this.animHolders.clear();
    }

    public final void convergeTo(int i, Function1 function1) {
        animateToTarget(i, false, true, function1);
    }

    public final void flingTo(int i, boolean z, Function1 function1) {
        animateToTarget(i, z, false, function1);
    }

    public final boolean isRunning() {
        ArrayList<OplusAnimator> arrayList = this.runningAnimators;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                OplusAnimator oplusAnimator = arrayList.get(i);
                i++;
                if (oplusAnimator.isRunning()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void release() {
        cancel();
        this.progressiveOrder.clear();
        this.memberToPrimary.clear();
        this.onTranslationChanged = null;
        this.resolveAnimStartAbsolute = null;
    }

    public final void removeGroup(final View view) {
        CollectionsKt__MutableCollectionsKt.removeAll(this.memberToPrimary.entrySet(), new Function1() { // from class: com.coui.appcompat.passworddial.gesture.PasswordDialMatrixTranslationXAnimHelper.removeGroup.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Map.Entry<View, View> entry) {
                return Boolean.valueOf(entry.getValue() == view);
            }
        });
    }

    public final void setOnTranslationChangedCallback(Function2 function2) {
        this.onTranslationChanged = function2;
    }

    public final void setProgressiveOrder(Map<View, Integer> map) {
        this.progressiveOrder.clear();
        for (Map.Entry<View, Integer> entry : map.entrySet()) {
            View key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            LinkedHashMap<View, Integer> linkedHashMap = this.progressiveOrder;
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            linkedHashMap.put(key, Integer.valueOf(iIntValue));
        }
    }

    public final void setResolveAnimStartAbsolute(Function1 function1) {
        this.resolveAnimStartAbsolute = function1;
    }
}
