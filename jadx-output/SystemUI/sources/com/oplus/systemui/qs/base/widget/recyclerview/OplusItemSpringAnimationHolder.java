package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.View;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusItemSpringAnimationHolder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusItemSpringAnimationHolder";
    private InnerOnAnimationEndListener endListener;
    private OplusSpringAnimationListenerWrapper listenerWrapper;
    private ConcurrentHashMap<String, OplusMultiSpringAnimation> springAnimationMap = new ConcurrentHashMap<>();
    private final Runnable startAnimationAction;
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void clearSpringAnimationHolder(View view) {
            view.setTag(R.id.oplus_separate_item_spring_animation_holder, null);
        }

        public final OplusItemSpringAnimationHolder createSpringAnimationHolder(View view) {
            OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderSpringAnimationHolder = springAnimationHolder(view);
            if (oplusItemSpringAnimationHolderSpringAnimationHolder != null) {
                return oplusItemSpringAnimationHolderSpringAnimationHolder;
            }
            OplusItemSpringAnimationHolder oplusItemSpringAnimationHolder = new OplusItemSpringAnimationHolder(view);
            view.setTag(R.id.oplus_separate_item_spring_animation_holder, oplusItemSpringAnimationHolder);
            return oplusItemSpringAnimationHolder;
        }

        public final OplusItemSpringAnimationHolder springAnimationHolder(View view) {
            Object tag = view.getTag(R.id.oplus_separate_item_spring_animation_holder);
            if (tag instanceof OplusItemSpringAnimationHolder) {
                return (OplusItemSpringAnimationHolder) tag;
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InnerOnAnimationEndListener implements COUIDynamicAnimation.OnAnimationEndListener {
        private final OplusSpringAnimationListenerWrapper listener;

        public InnerOnAnimationEndListener(OplusSpringAnimationListenerWrapper oplusSpringAnimationListenerWrapper) {
            this.listener = oplusSpringAnimationListenerWrapper;
        }

        public final OplusSpringAnimationListenerWrapper getListener() {
            return this.listener;
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            OplusItemSpringAnimationHolder oplusItemSpringAnimationHolder = OplusItemSpringAnimationHolder.this;
            Collection collectionValues = oplusItemSpringAnimationHolder.springAnimationMap.values();
            if (!collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((OplusMultiSpringAnimation) it.next()).isRunning()) {
                        return;
                    }
                }
            }
            LogUtil.i$default(LogUtil.TAG_QS, OplusItemSpringAnimationHolder.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("onAnimationEnd : canceled= ", z), null, 8);
            this.listener.onAnimationEnd(z);
            OplusItemSpringAnimationHolder.access$removeAnimation(oplusItemSpringAnimationHolder);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class OplusSpringAnimationListenerWrapper implements COUIDynamicAnimation.OnAnimationEndListener {
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        }

        public abstract void onAnimationEnd(boolean z);

        public abstract void onAnimationStart();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder$createFloatAnimation$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
        public /* synthetic */ Function1 $action;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
        public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
            this.$action.invoke(Float.valueOf(f));
        }
    }

    public OplusItemSpringAnimationHolder(View view) {
        this.view = view;
        OplusItemSpringAnimationHolder$startAnimationAction$1 oplusItemSpringAnimationHolder$startAnimationAction$1 = new OplusItemSpringAnimationHolder$startAnimationAction$1();
        oplusItemSpringAnimationHolder$startAnimationAction$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startAnimationAction = oplusItemSpringAnimationHolder$startAnimationAction$1;
    }

    public static final void access$removeAnimation(OplusItemSpringAnimationHolder oplusItemSpringAnimationHolder) {
        oplusItemSpringAnimationHolder.springAnimationMap.clear();
    }

    public static final void access$startAnimation(OplusItemSpringAnimationHolder oplusItemSpringAnimationHolder) {
        Iterator<T> it = oplusItemSpringAnimationHolder.springAnimationMap.values().iterator();
        while (it.hasNext()) {
            ((OplusMultiSpringAnimation) it.next()).start();
        }
        OplusSpringAnimationListenerWrapper oplusSpringAnimationListenerWrapper = oplusItemSpringAnimationHolder.listenerWrapper;
        if (oplusSpringAnimationListenerWrapper != null) {
            oplusSpringAnimationListenerWrapper.onAnimationStart();
        }
    }

    public final void cancel() {
        OplusSpringAnimationListenerWrapper oplusSpringAnimationListenerWrapper;
        this.view.removeCallbacks(this.startAnimationAction);
        for (OplusMultiSpringAnimation oplusMultiSpringAnimation : this.springAnimationMap.values()) {
            if (!oplusMultiSpringAnimation.isRunning() && (oplusSpringAnimationListenerWrapper = this.listenerWrapper) != null) {
                oplusSpringAnimationListenerWrapper.onAnimationEnd(true);
            }
            oplusMultiSpringAnimation.cancel();
        }
        this.springAnimationMap.clear();
    }

    public final void createAlphaAnimation(AnimationConfig... animationConfigArr) {
        createAnimation("ALPHA", COUIDynamicAnimation.ALPHA, (AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
    }

    public final OplusMultiSpringAnimation createAnimation(String str, COUIDynamicAnimation.AnonymousClass1 anonymousClass1, AnimationConfig... animationConfigArr) {
        OplusMultiSpringAnimation oplusMultiSpringAnimation = this.springAnimationMap.get(str);
        if (oplusMultiSpringAnimation != null) {
            oplusMultiSpringAnimation.setAnimationConfig((AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
            return oplusMultiSpringAnimation;
        }
        OplusMultiSpringAnimation oplusMultiSpringAnimation2 = anonymousClass1 != null ? new OplusMultiSpringAnimation(new Pair(this.view, anonymousClass1)) : new OplusMultiSpringAnimation(null);
        oplusMultiSpringAnimation2.setAnimationConfig((AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
        this.springAnimationMap.put(str, oplusMultiSpringAnimation2);
        return oplusMultiSpringAnimation2;
    }

    public final OplusMultiSpringAnimation createFloatAnimation(String str, Function1 function1, AnimationConfig... animationConfigArr) {
        OplusMultiSpringAnimation oplusMultiSpringAnimationCreateAnimation = createAnimation(str, null, (AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$action = function1;
        VarHandle.storeStoreFence();
        oplusMultiSpringAnimationCreateAnimation.addUpdateListener(anonymousClass1);
        return oplusMultiSpringAnimationCreateAnimation;
    }

    public final void createScaleXAnimation(AnimationConfig... animationConfigArr) {
        createAnimation("SCALE_X", COUIDynamicAnimation.SCALE_X, (AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
    }

    public final void createScaleYAnimation(AnimationConfig... animationConfigArr) {
        createAnimation("SCALE_Y", COUIDynamicAnimation.SCALE_Y, (AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
    }

    public final void createTranslationXAnimation(AnimationConfig... animationConfigArr) {
        createAnimation("TRANSLATION_X", COUIDynamicAnimation.TRANSLATION_X, (AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
    }

    public final void createTranslationYAnimation(AnimationConfig... animationConfigArr) {
        createAnimation("TRANSLATION_Y", COUIDynamicAnimation.TRANSLATION_Y, (AnimationConfig[]) Arrays.copyOf(animationConfigArr, animationConfigArr.length));
    }

    public final void removeListener() {
        InnerOnAnimationEndListener innerOnAnimationEndListener = this.endListener;
        if (innerOnAnimationEndListener != null) {
            Iterator<T> it = this.springAnimationMap.values().iterator();
            while (it.hasNext()) {
                ((OplusMultiSpringAnimation) it.next()).removeEndListener(innerOnAnimationEndListener);
            }
        }
        this.endListener = null;
        this.listenerWrapper = null;
    }

    public final void setListener(OplusSpringAnimationListenerWrapper oplusSpringAnimationListenerWrapper) {
        InnerOnAnimationEndListener innerOnAnimationEndListener = this.endListener;
        if (innerOnAnimationEndListener != null) {
            Iterator<T> it = this.springAnimationMap.values().iterator();
            while (it.hasNext()) {
                ((OplusMultiSpringAnimation) it.next()).removeEndListener(innerOnAnimationEndListener);
            }
        }
        this.endListener = new InnerOnAnimationEndListener(oplusSpringAnimationListenerWrapper);
        this.listenerWrapper = oplusSpringAnimationListenerWrapper;
        Iterator<T> it2 = this.springAnimationMap.values().iterator();
        while (it2.hasNext()) {
            ((OplusMultiSpringAnimation) it2.next()).addEndListener(this.endListener);
        }
    }

    public final void startSpringAnimation(long j) {
        this.view.postOnAnimationDelayed(this.startAnimationAction, j);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class AnimationConfig {
        public float finalPosition;
        private Spring springConfig;
        private Float startValue;

        public AnimationConfig(Float f, float f2, Spring spring) {
            this.startValue = f;
            this.finalPosition = f2;
            this.springConfig = spring;
        }

        public final Float component1() {
            return this.startValue;
        }

        public final Spring component3() {
            return this.springConfig;
        }

        public final AnimationConfig copy(Float f, float f2, Spring spring) {
            return new AnimationConfig(f, f2, spring);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimationConfig)) {
                return false;
            }
            AnimationConfig animationConfig = (AnimationConfig) obj;
            return Intrinsics.areEqual((Object) this.startValue, (Object) animationConfig.startValue) && Float.compare(this.finalPosition, animationConfig.finalPosition) == 0 && Intrinsics.areEqual(this.springConfig, animationConfig.springConfig);
        }

        public final float getFinalPosition() {
            return this.finalPosition;
        }

        public final Spring getSpringConfig() {
            return this.springConfig;
        }

        public final Float getStartValue() {
            return this.startValue;
        }

        public final int hashCode() {
            Float f = this.startValue;
            return this.springConfig.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.finalPosition, (f == null ? 0 : f.hashCode()) * 31, 31);
        }

        public final void setFinalPosition(float f) {
            this.finalPosition = f;
        }

        public final void setSpringConfig(Spring spring) {
            this.springConfig = spring;
        }

        public final void setStartValue(Float f) {
            this.startValue = f;
        }

        public String toString() {
            return "AnimationConfig(startValue=" + this.startValue + ", finalPosition=" + this.finalPosition + ", springConfig=" + this.springConfig + ")";
        }

        public /* synthetic */ AnimationConfig(Spring spring) {
            this(null, 0.0f, spring);
        }
    }
}
