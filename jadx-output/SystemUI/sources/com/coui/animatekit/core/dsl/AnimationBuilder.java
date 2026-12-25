package com.coui.animatekit.core.dsl;

import android.graphics.Rect;
import android.util.Log;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.coui.animatekit.core.context.AnimationContext;
import com.coui.animatekit.core.context.IAnimationContext;
import com.coui.animatekit.core.dsl.AnimatorPlan;
import com.coui.animatekit.core.engine.OplusAnimator;
import com.coui.animatekit.core.engine.ParallelAnimator;
import com.coui.animatekit.core.engine.SequentialAnimator;
import com.coui.animatekit.core.log.AnimateKitLog;
import com.coui.animatekit.core.log.AnimationLogFormatterKt;
import com.coui.animatekit.core.manager.AnimationRegistry;
import com.coui.animatekit.core.property.AnimatedComboProperty;
import com.coui.animatekit.core.property.ComboProperties;
import com.coui.animatekit.core.property.ComboPropertiesKt;
import com.coui.animatekit.core.property.SingleProperty;
import com.coui.animatekit.core.property.SinglePropertyKt;
import com.coui.animatekit.curve.IAnimCurve;
import com.coui.animatekit.view.dsl.ViewDSLBuilder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class AnimationBuilder {
    private IAnimationContext animationContext;
    private IAnimCurve curve;
    public long delay;
    private Object inheritFromTarget;
    public boolean isBuilt;
    private Function1 onEnd;
    private String sceneName;
    private final Object target;
    private PlayMode playMode = PlayMode.PARALLEL;
    private final List<Function0> animatorPlans = new ArrayList();

    public AnimationBuilder(Object obj) {
        this.target = obj;
    }

    public static /* synthetic */ void option$default(ViewDSLBuilder viewDSLBuilder, SingleProperty singleProperty, float f, Float f2, IAnimCurve iAnimCurve, int i) {
        if ((i & 4) != 0) {
            f2 = null;
        }
        viewDSLBuilder.option(singleProperty, f, f2, iAnimCurve, (Function1) null);
    }

    public AnimationBuilder animateTo(final Function1 function1) {
        if (AnimateKitLog.INSTANCE.isDebug("AnimationBuilder")) {
            String str = this.sceneName;
            if (str == null) {
                str = "unknown";
            }
            Log.d("AnimationBuilder", AnimationLogFormatterKt.buildStructuredEvent("builderAnimateTo", TuplesKt.to("scene", str), TuplesKt.to("targetType", this.target.getClass().getSimpleName()), TuplesKt.to("builderClass", getClass().getSimpleName()), TuplesKt.to("builderId", Integer.toHexString(System.identityHashCode(this)))));
        }
        this.animatorPlans.add(new Function0() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder.animateTo.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnimatorPlan invoke() {
                AnimationBuilder animationBuilderCreateNew = AnimationBuilder.this.createNew();
                animationBuilderCreateNew.setAnimationContext(AnimationBuilder.this.getAnimationContext());
                function1.invoke(animationBuilderCreateNew);
                return new AnimatorPlan.Nested(animationBuilderCreateNew, null);
            }
        });
        return this;
    }

    public final OplusAnimator build() {
        OplusAnimator parallelAnimator = null;
        if (this.isBuilt) {
            Path$$ExternalSyntheticBUOutline0.m("AnimationBuilder has already been built. Each AnimationBuilder instance can only be built once.");
            return null;
        }
        this.isBuilt = true;
        List list = CollectionsKt___CollectionsKt.toList(this.animatorPlans);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OplusAnimator oplusAnimatorCreateAnimator = ((AnimatorPlan) ((Function0) it.next()).invoke()).createAnimator(this.curve);
            if (oplusAnimatorCreateAnimator != null) {
                arrayList.add(oplusAnimatorCreateAnimator);
            }
        }
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                int iOrdinal = this.playMode.ordinal();
                if (iOrdinal == 0) {
                    parallelAnimator = new ParallelAnimator(new ArrayList(arrayList));
                } else {
                    if (iOrdinal != 1) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    parallelAnimator = new SequentialAnimator(new ArrayList(arrayList));
                }
            } else {
                parallelAnimator = (OplusAnimator) CollectionsKt___CollectionsKt.single((List) arrayList);
            }
        }
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = hexString + "-" + System.nanoTime();
        if (parallelAnimator != null) {
            if (AnimateKitLog.INSTANCE.isDebug("AnimationBuilder")) {
                Pair[] pairArr = (Pair[]) AnimationLogFormatterKt.toCurveFields(this.curve).toArray(new Pair[0]);
                SpreadBuilder spreadBuilder = new SpreadBuilder(11);
                spreadBuilder.add(TuplesKt.to("buildId", str));
                String str2 = this.sceneName;
                if (str2 == null) {
                    str2 = "unknown";
                }
                spreadBuilder.add(TuplesKt.to("scene", str2));
                spreadBuilder.add(TuplesKt.to("targetType", this.target.getClass().getSimpleName()));
                spreadBuilder.add(TuplesKt.to("builderClass", getClass().getSimpleName()));
                spreadBuilder.add(TuplesKt.to("builderId", hexString));
                spreadBuilder.add(TuplesKt.to("animatorClass", parallelAnimator.getClass().getSimpleName()));
                spreadBuilder.add(TuplesKt.to("animatorId", Integer.valueOf(parallelAnimator.hashCode())));
                spreadBuilder.add(TuplesKt.to("subCount", Integer.valueOf(arrayList.size())));
                spreadBuilder.add(TuplesKt.to("playMode", this.playMode.name()));
                spreadBuilder.add(TuplesKt.to("delayMs", Long.valueOf(this.delay)));
                spreadBuilder.addSpread(pairArr);
                Log.d("AnimationBuilder", AnimationLogFormatterKt.buildStructuredEvent("builderBuild", (Pair[]) spreadBuilder.list.toArray(new Pair[spreadBuilder.list.size()])));
            }
            String simpleName = getClass().getSimpleName();
            String str3 = this.sceneName;
            parallelAnimator.attachDebugTrace(str, hexString, simpleName, str3 != null ? str3 : "unknown");
            Function1 function1 = this.onEnd;
            if (function1 != null) {
                AnimationContext animationContextCurrentThread = AnimationContext.Companion.currentThread();
                AnimationBuilder$attachConfiguredListeners$1$1 animationBuilder$attachConfiguredListeners$1$1 = new AnimationBuilder$attachConfiguredListeners$1$1();
                animationBuilder$attachConfiguredListeners$1$1.$context = animationContextCurrentThread;
                animationBuilder$attachConfiguredListeners$1$1.$cb = function1;
                VarHandle.storeStoreFence();
                parallelAnimator.addEndListener(animationBuilder$attachConfiguredListeners$1$1);
            }
        } else if (AnimateKitLog.INSTANCE.isDebug("AnimationBuilder")) {
            String str4 = this.sceneName;
            Log.d("AnimationBuilder", AnimationLogFormatterKt.buildStructuredEvent("builderBuildEmpty", TuplesKt.to("scene", str4 != null ? str4 : "unknown"), TuplesKt.to("targetType", this.target.getClass().getSimpleName()), TuplesKt.to("builderClass", getClass().getSimpleName()), TuplesKt.to("builderId", hexString), TuplesKt.to("planCount", Integer.valueOf(this.animatorPlans.size()))));
            return parallelAnimator;
        }
        return parallelAnimator;
    }

    public final OplusAnimator buildNestedRoot$core_release() {
        return build();
    }

    public final AnimationBuilder continueFrom(Object obj) {
        this.inheritFromTarget = obj;
        return this;
    }

    public abstract AnimationBuilder createNew();

    public final IAnimationContext getAnimationContext() {
        return this.animationContext;
    }

    public final List<Function0> getAnimatorPlans() {
        return this.animatorPlans;
    }

    public final IAnimCurve getCurve() {
        return this.curve;
    }

    public final long getDelay() {
        return this.delay;
    }

    public final Object getInheritFromTarget() {
        return this.inheritFromTarget;
    }

    public final Function1 getOnEnd() {
        return this.onEnd;
    }

    public final PlayMode getPlayMode() {
        return this.playMode;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final Object getTarget() {
        return this.target;
    }

    public AnimationBuilder option(final ComboProperties comboProperties, final float[] fArr, final float[] fArr2, final IAnimCurve iAnimCurve, final Function1 function1) {
        if (fArr2.length == comboProperties.getComponentCount()) {
            this.animatorPlans.add(new Function0() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder.option.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final AnimatorPlan invoke() {
                    AnimatedComboProperty animatedComboPropertyOn = ComboPropertiesKt.on(comboProperties, this.getTarget(), fArr);
                    float[] fArr3 = fArr;
                    float[] fArrCopyOf = fArr3 != null ? Arrays.copyOf(fArr3, fArr3.length) : null;
                    float[] fArr4 = fArr2;
                    return new AnimatorPlan.Combo(animatedComboPropertyOn, fArrCopyOf, Arrays.copyOf(fArr4, fArr4.length), iAnimCurve, function1);
                }
            });
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(fArr2.length, comboProperties.getComponentCount(), "finalValues.size ", " != comboProperty.componentCount "));
        return null;
    }

    public final AnimationBuilder playTogether(boolean z) {
        this.playMode = z ? PlayMode.PARALLEL : PlayMode.SEQUENTIAL;
        return this;
    }

    public final AnimationBuilder property(ComboProperties comboProperties, Rect rect, Rect rect2, IAnimCurve iAnimCurve, Function1 function1) {
        if (comboProperties.getComponentCount() == 4) {
            return option(comboProperties, new float[]{rect.left, rect.top, rect.right, rect.bottom}, new float[]{rect2.left, rect2.top, rect2.right, rect2.bottom}, iAnimCurve, function1);
        }
        Path$$ExternalSyntheticBUOutline0.m("property(start,end: Rect) 仅适用于 componentCount==4 的复合属性（如 clip 四元组）");
        return null;
    }

    public final void setAnimationContext(IAnimationContext iAnimationContext) {
        this.animationContext = iAnimationContext;
    }

    public final void setCurve(IAnimCurve iAnimCurve) {
        this.curve = iAnimCurve;
    }

    public final void setDelay(long j) {
        this.delay = j;
    }

    public final void setInheritFromTarget(Object obj) {
        this.inheritFromTarget = obj;
    }

    public final void setOnEnd(Function1 function1) {
        this.onEnd = function1;
    }

    public final void setPlayMode(PlayMode playMode) {
        this.playMode = playMode;
    }

    public final void setSceneName(String str) {
        this.sceneName = str;
    }

    public final OplusAnimator start(AnimationRegistry animationRegistry) {
        String str;
        OplusAnimator oplusAnimatorBuild = build();
        if (oplusAnimatorBuild == null) {
            Function1 function1 = this.onEnd;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            if (!AnimateKitLog.INSTANCE.isWarn("AnimationBuilder")) {
                return null;
            }
            MotionLayout$$ExternalSyntheticOutline0.m("start: skipped (build returned null) scene=", this.sceneName, "AnimationBuilder");
            return null;
        }
        AnimateKitLog animateKitLog = AnimateKitLog.INSTANCE;
        if (animateKitLog.isDebug("AnimationBuilder")) {
            Pair pair = TuplesKt.to("buildId", oplusAnimatorBuild.getDebugBuildId());
            String str2 = this.sceneName;
            if (str2 == null) {
                str2 = "unknown";
            }
            str = "unknown";
            Log.d("AnimationBuilder", AnimationLogFormatterKt.buildStructuredEvent("builderStartRegister", pair, TuplesKt.to("scene", str2), TuplesKt.to("targetType", this.target.getClass().getSimpleName()), TuplesKt.to("builderClass", getClass().getSimpleName()), TuplesKt.to("builderId", Integer.toHexString(System.identityHashCode(this))), TuplesKt.to("registryClass", animationRegistry.getClass().getSimpleName()), TuplesKt.to("animatorClass", oplusAnimatorBuild.getClass().getSimpleName()), TuplesKt.to("animatorId", Integer.valueOf(oplusAnimatorBuild.hashCode()))));
        } else {
            str = "unknown";
        }
        if (animateKitLog.isDebug("AnimationBuilder")) {
            Pair pair2 = TuplesKt.to("buildId", oplusAnimatorBuild.getDebugBuildId());
            String str3 = this.sceneName;
            Log.d("AnimationBuilder", AnimationLogFormatterKt.buildStructuredEvent("builderStart", pair2, TuplesKt.to("scene", str3 == null ? str : str3), TuplesKt.to("targetType", this.target.getClass().getSimpleName()), TuplesKt.to("builderClass", getClass().getSimpleName()), TuplesKt.to("builderId", Integer.toHexString(System.identityHashCode(this))), TuplesKt.to("animatorClass", oplusAnimatorBuild.getClass().getSimpleName()), TuplesKt.to("animatorId", Integer.valueOf(oplusAnimatorBuild.hashCode()))));
        }
        oplusAnimatorBuild.start(this.animationContext, animationRegistry, this.inheritFromTarget, new Function1() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder.start.4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                Function1 onEnd = AnimationBuilder.this.getOnEnd();
                if (onEnd != null) {
                    onEnd.invoke(Boolean.FALSE);
                }
                AnimateKitLog animateKitLog2 = AnimateKitLog.INSTANCE;
                AnimationBuilder animationBuilder = AnimationBuilder.this;
                if (animateKitLog2.isWarn("AnimationBuilder")) {
                    Log.w("AnimationBuilder", "start: skipped (timeout-" + iIntValue + ") scene=" + animationBuilder.getSceneName());
                }
                return Unit.INSTANCE;
            }
        });
        return oplusAnimatorBuild;
    }

    public AnimationBuilder option(final SingleProperty singleProperty, final float f, final Float f2, final IAnimCurve iAnimCurve, final Function1 function1) {
        this.animatorPlans.add(new Function0() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder.option.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnimatorPlan invoke() {
                return new AnimatorPlan.Single(SinglePropertyKt.on(singleProperty, this.getTarget()), f, f2, iAnimCurve, function1);
            }
        });
        return this;
    }

    public final AnimationBuilder property(SingleProperty singleProperty, Float f, float f2, IAnimCurve iAnimCurve, Function1 function1) {
        return option(singleProperty, f2, f, iAnimCurve, function1);
    }

    public final AnimationBuilder property(ComboProperties comboProperties, float[] fArr, float[] fArr2, IAnimCurve iAnimCurve, Function1 function1) {
        return option(comboProperties, fArr, Arrays.copyOf(fArr2, fArr2.length), iAnimCurve, function1);
    }

    public final AnimationBuilder property(ComboProperties comboProperties, float[] fArr, IAnimCurve iAnimCurve, Function1 function1) {
        return option(comboProperties, (float[]) null, Arrays.copyOf(fArr, fArr.length), iAnimCurve, function1);
    }

    public final AnimationBuilder property(SingleProperty singleProperty, float f, IAnimCurve iAnimCurve, Function1 function1) {
        return option(singleProperty, f, (Float) null, iAnimCurve, function1);
    }

    public <M, N extends AnimationBuilder> AnimationBuilder animateTo(N n, final Function1 function1) {
        this.animatorPlans.add(new Function0() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder.animateTo.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final AnimatorPlan invoke() {
                AnimationBuilder.this.setAnimationContext(this.getAnimationContext());
                function1.invoke(AnimationBuilder.this);
                return new AnimatorPlan.Nested(AnimationBuilder.this, null);
            }
        });
        return this;
    }
}
