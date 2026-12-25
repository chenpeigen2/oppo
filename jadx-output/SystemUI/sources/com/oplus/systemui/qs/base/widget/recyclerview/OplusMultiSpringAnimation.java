package com.oplus.systemui.qs.base.widget.recyclerview;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMultiSpringAnimation {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMultiSpringAnimation";
    private List<OplusItemSpringAnimationHolder.AnimationConfig> animationConfig;
    private OplusItemSpringAnimationHolder.AnimationConfig currentConfig;
    private COUIDynamicAnimation.OnAnimationEndListener endListener;
    private COUIDynamicAnimation.OnAnimationEndListener endListenerWrapper;
    private final Lazy springAnimation$delegate;
    private COUIDynamicAnimation.OnAnimationUpdateListener updateListener;
    private final COUIDynamicAnimation.OnAnimationUpdateListener updateListenerWrapper;
    private final Pair<View, COUIDynamicAnimation.AnonymousClass1> viewInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static COUISpringAnimation $r8$lambda$bZIpj1Jvjb9pbPdCZTxXKdFOJks(OplusMultiSpringAnimation oplusMultiSpringAnimation) {
        COUISpringAnimation cOUISpringAnimation;
        Pair<View, COUIDynamicAnimation.AnonymousClass1> pair = oplusMultiSpringAnimation.viewInfo;
        if (pair != null) {
            cOUISpringAnimation = new COUISpringAnimation(pair.getSecond(), pair.getFirst());
        } else {
            cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        }
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        return cOUISpringAnimation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusMultiSpringAnimation(Pair<? extends View, ? extends COUIDynamicAnimation.AnonymousClass1> pair) {
        this.viewInfo = pair;
        OplusMultiSpringAnimation$$ExternalSyntheticLambda0 oplusMultiSpringAnimation$$ExternalSyntheticLambda0 = new OplusMultiSpringAnimation$$ExternalSyntheticLambda0();
        oplusMultiSpringAnimation$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.springAnimation$delegate = LazyKt__LazyJVMKt.lazy(oplusMultiSpringAnimation$$ExternalSyntheticLambda0);
        this.animationConfig = new ArrayList();
        OplusMultiSpringAnimation$endListenerWrapper$1 oplusMultiSpringAnimation$endListenerWrapper$1 = new OplusMultiSpringAnimation$endListenerWrapper$1();
        oplusMultiSpringAnimation$endListenerWrapper$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.endListenerWrapper = oplusMultiSpringAnimation$endListenerWrapper$1;
        OplusMultiSpringAnimation$updateListenerWrapper$1 oplusMultiSpringAnimation$updateListenerWrapper$1 = new OplusMultiSpringAnimation$updateListenerWrapper$1();
        oplusMultiSpringAnimation$updateListenerWrapper$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateListenerWrapper = oplusMultiSpringAnimation$updateListenerWrapper$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUISpringAnimation getSpringAnimation() {
        return (COUISpringAnimation) this.springAnimation$delegate.getValue();
    }

    public static void setAnimationParams(COUISpringAnimation cOUISpringAnimation, OplusItemSpringAnimationHolder.AnimationConfig animationConfig) {
        Float startValue = animationConfig.getStartValue();
        if (startValue != null) {
        }
        cOUISpringAnimation.setStartVelocity(animationConfig.getSpringConfig().velocity());
        COUISpringForce spring = cOUISpringAnimation.getSpring();
        spring.setFinalPosition(animationConfig.getFinalPosition());
        spring.setBounce(animationConfig.getSpringConfig().bounce());
        spring.setResponse(animationConfig.getSpringConfig().response());
    }

    public final void addEndListener(COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        if (onAnimationEndListener != null) {
            this.endListener = onAnimationEndListener;
            getSpringAnimation().addEndListener(this.endListenerWrapper);
        }
    }

    public final void addUpdateListener(COUIDynamicAnimation.OnAnimationUpdateListener onAnimationUpdateListener) {
        if (onAnimationUpdateListener != null) {
            this.updateListener = onAnimationUpdateListener;
        }
        getSpringAnimation().addUpdateListener(this.updateListenerWrapper);
    }

    public final void cancel() {
        this.animationConfig.clear();
        getSpringAnimation().cancel();
    }

    public final boolean isRunning() {
        return getSpringAnimation().mRunning;
    }

    public final void removeEndListener(COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        getSpringAnimation().removeEndListener(this.endListenerWrapper);
        this.endListener = null;
    }

    public final void removeUpdateListener() {
        getSpringAnimation().removeUpdateListener(this.updateListenerWrapper);
        this.updateListener = null;
    }

    public final void setAnimationConfig(OplusItemSpringAnimationHolder.AnimationConfig... animationConfigArr) {
        this.animationConfig.clear();
        this.animationConfig.addAll(ArraysKt___ArraysKt.filterNotNull(animationConfigArr));
        if (this.animationConfig.isEmpty()) {
            return;
        }
        OplusItemSpringAnimationHolder.AnimationConfig animationConfig = (OplusItemSpringAnimationHolder.AnimationConfig) CollectionsKt__MutableCollectionsKt.removeFirst(this.animationConfig);
        setAnimationParams(getSpringAnimation(), animationConfig);
        this.currentConfig = animationConfig;
    }

    public final void start() {
        getSpringAnimation().start();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.animationConfig.size(), "start, ", "OplusMultiSpringAnimation-->", "SystemUi--QuickSettings");
        }
    }
}
