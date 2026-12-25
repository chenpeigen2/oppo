package com.coui.animatekit.core.engine;

import android.util.Log;
import com.coui.animatekit.core.context.AnimationContext;
import com.coui.animatekit.core.context.IAnimationContext;
import com.coui.animatekit.core.listener.OnEndListener;
import com.coui.animatekit.core.log.AnimateKitLog;
import com.coui.animatekit.core.log.AnimationLogFormatterKt;
import com.coui.animatekit.core.manager.AnimationRegistry;
import com.coui.animatekit.core.manager.AnimationRegistryKt;
import com.coui.animatekit.core.property.IAnimatedProperty;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusAnimator {
    public boolean blocked;
    private IAnimationContext context;
    public boolean continuePrevious;
    private String debugBuildId;
    private String debugBuilderClass;
    private String debugBuilderId;
    private volatile String debugContinuationKind;
    private String debugScene;
    private final List<OnEndListener> endListeners = new ArrayList();
    public boolean logicEndNotified;
    private OplusAnimator previousAnimator;

    public final OplusAnimator addEndListener(OnEndListener onEndListener) {
        this.endListeners.add(onEndListener);
        return this;
    }

    public Pair<String, Object>[] animatorEndStructuredExtras() {
        return new Pair[0];
    }

    public Pair<String, Object>[] animatorLogicEndStructuredExtras() {
        return new Pair[0];
    }

    public void attachContext(IAnimationContext iAnimationContext) {
        setContext(iAnimationContext);
    }

    public void attachDebugTrace(String str, String str2, String str3, String str4) {
        this.debugBuildId = str;
        this.debugBuilderId = str2;
        this.debugBuilderClass = str3;
        this.debugScene = str4;
    }

    public abstract void cancel(int i);

    public abstract IAnimatedProperty getAnimatedProperty();

    public final boolean getBlocked() {
        return this.blocked;
    }

    public IAnimationContext getContext() {
        return this.context;
    }

    public final boolean getContinuePrevious() {
        return this.continuePrevious;
    }

    public final String getDebugBuildId() {
        return this.debugBuildId;
    }

    public final String getDebugBuilderClass() {
        return this.debugBuilderClass;
    }

    public final String getDebugBuilderId() {
        return this.debugBuilderId;
    }

    public final String getDebugContinuationKind() {
        return this.debugContinuationKind;
    }

    public final String getDebugScene() {
        return this.debugScene;
    }

    public final boolean getLogicEndNotified() {
        return this.logicEndNotified;
    }

    public final OplusAnimator getPrevAnimator() {
        OplusAnimator oplusAnimator;
        OplusAnimator oplusAnimator2 = this.previousAnimator;
        if (oplusAnimator2 != null) {
            return (!oplusAnimator2.blocked || oplusAnimator2.continuePrevious || (oplusAnimator = oplusAnimator2.previousAnimator) == null) ? oplusAnimator2 : oplusAnimator;
        }
        return null;
    }

    public final OplusAnimator getPreviousAnimator() {
        return this.previousAnimator;
    }

    public abstract boolean isRunning();

    public final void notifyEnd(int i) {
        boolean z = i != 0;
        ArrayList arrayList = new ArrayList(this.endListeners);
        if (z) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((OnEndListener) obj).onCancel(this, i);
            }
        }
        notifyLogicEnd();
        if (this instanceof OplusAnimatorSet) {
            AnimateKitLog animateKitLog = AnimateKitLog.INSTANCE;
            String simpleName = getClass().getSimpleName();
            if (animateKitLog.isDebug(simpleName)) {
                Log.d(simpleName, AnimationLogFormatterKt.buildStructuredEvent("animatorEnd", TuplesKt.to("animatorClass", getClass().getSimpleName()), TuplesKt.to("animatorId", Integer.valueOf(hashCode())), TuplesKt.to("buildId", this.debugBuildId), TuplesKt.to("builderId", this.debugBuilderId), TuplesKt.to("builderClass", this.debugBuilderClass), TuplesKt.to("scene", this.debugScene), TuplesKt.to("reasonCode", Integer.valueOf(i)), TuplesKt.to("reasonName", AnimationLogFormatterKt.cancelReasonName(i))));
            }
        } else {
            IAnimatedProperty animatedProperty = getAnimatedProperty();
            AnimateKitLog animateKitLog2 = AnimateKitLog.INSTANCE;
            String simpleName2 = getClass().getSimpleName();
            if (animateKitLog2.isDebug(simpleName2)) {
                SpreadBuilder spreadBuilder = new SpreadBuilder(13);
                spreadBuilder.add(TuplesKt.to("animatorClass", getClass().getSimpleName()));
                spreadBuilder.add(TuplesKt.to("animatorId", Integer.valueOf(hashCode())));
                spreadBuilder.add(TuplesKt.to("buildId", this.debugBuildId));
                spreadBuilder.add(TuplesKt.to("builderId", this.debugBuilderId));
                spreadBuilder.add(TuplesKt.to("builderClass", this.debugBuilderClass));
                spreadBuilder.add(TuplesKt.to("scene", this.debugScene));
                spreadBuilder.add(TuplesKt.to("targetHash", Integer.valueOf(animatedProperty.getTarget().hashCode())));
                spreadBuilder.add(TuplesKt.to("targetLabel", AnimationLogFormatterKt.targetLabelOf(animatedProperty.getTarget())));
                spreadBuilder.add(TuplesKt.to("propertyName", animatedProperty.getName()));
                spreadBuilder.add(TuplesKt.to("reasonCode", Integer.valueOf(i)));
                spreadBuilder.add(TuplesKt.to("reasonName", AnimationLogFormatterKt.cancelReasonName(i)));
                spreadBuilder.add(TuplesKt.to("executionLane", AnimationLogFormatterKt.executionLaneForLog(getContext())));
                spreadBuilder.addSpread(animatorEndStructuredExtras());
                Log.d(simpleName2, AnimationLogFormatterKt.buildStructuredEvent("animatorEnd", (Pair[]) spreadBuilder.list.toArray(new Pair[spreadBuilder.list.size()])));
            }
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ((OnEndListener) obj2).onEnd(this, z);
        }
    }

    public final void notifyLogicEnd() {
        if (this.logicEndNotified) {
            return;
        }
        this.logicEndNotified = true;
        if (this instanceof OplusAnimatorSet) {
            AnimateKitLog animateKitLog = AnimateKitLog.INSTANCE;
            String simpleName = getClass().getSimpleName();
            if (animateKitLog.isDebug(simpleName)) {
                Log.d(simpleName, AnimationLogFormatterKt.buildStructuredEvent("logicEnd", TuplesKt.to("animatorClass", getClass().getSimpleName()), TuplesKt.to("animatorId", Integer.valueOf(hashCode())), TuplesKt.to("buildId", this.debugBuildId), TuplesKt.to("builderId", this.debugBuilderId), TuplesKt.to("builderClass", this.debugBuilderClass), TuplesKt.to("scene", this.debugScene)));
            }
        } else {
            IAnimatedProperty animatedProperty = getAnimatedProperty();
            AnimateKitLog animateKitLog2 = AnimateKitLog.INSTANCE;
            String simpleName2 = getClass().getSimpleName();
            if (animateKitLog2.isDebug(simpleName2)) {
                SpreadBuilder spreadBuilder = new SpreadBuilder(11);
                spreadBuilder.add(TuplesKt.to("animatorClass", getClass().getSimpleName()));
                spreadBuilder.add(TuplesKt.to("animatorId", Integer.valueOf(hashCode())));
                spreadBuilder.add(TuplesKt.to("buildId", this.debugBuildId));
                spreadBuilder.add(TuplesKt.to("builderId", this.debugBuilderId));
                spreadBuilder.add(TuplesKt.to("builderClass", this.debugBuilderClass));
                spreadBuilder.add(TuplesKt.to("scene", this.debugScene));
                spreadBuilder.add(TuplesKt.to("targetHash", Integer.valueOf(animatedProperty.getTarget().hashCode())));
                spreadBuilder.add(TuplesKt.to("targetLabel", AnimationLogFormatterKt.targetLabelOf(animatedProperty.getTarget())));
                spreadBuilder.add(TuplesKt.to("propertyName", animatedProperty.getName()));
                spreadBuilder.add(TuplesKt.to("executionLane", AnimationLogFormatterKt.executionLaneForLog(getContext())));
                spreadBuilder.addSpread(animatorLogicEndStructuredExtras());
                Log.d(simpleName2, AnimationLogFormatterKt.buildStructuredEvent("logicEnd", (Pair[]) spreadBuilder.list.toArray(new Pair[spreadBuilder.list.size()])));
            }
        }
        ArrayList arrayList = new ArrayList(this.endListeners);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((OnEndListener) obj).onLogicEnd(this);
        }
    }

    public final OplusAnimator removeEndListener(OnEndListener onEndListener) {
        this.endListeners.remove(onEndListener);
        return this;
    }

    public final void setBlocked(boolean z) {
        this.blocked = z;
    }

    public void setContext(IAnimationContext iAnimationContext) {
        this.context = iAnimationContext;
    }

    public final void setContinuePrevious(boolean z) {
        this.continuePrevious = z;
    }

    public final void setDebugBuildId(String str) {
        this.debugBuildId = str;
    }

    public final void setDebugBuilderClass(String str) {
        this.debugBuilderClass = str;
    }

    public final void setDebugBuilderId(String str) {
        this.debugBuilderId = str;
    }

    public final void setDebugContinuationKind(String str) {
        this.debugContinuationKind = str;
    }

    public final void setDebugScene(String str) {
        this.debugScene = str;
    }

    public final void setPreviousAnimator(OplusAnimator oplusAnimator) {
        this.previousAnimator = oplusAnimator;
    }

    public abstract void skipToEnd();

    public abstract void start();

    public final void start(IAnimationContext iAnimationContext, AnimationRegistry animationRegistry, Object obj, Function1 function1) {
        attachContext(iAnimationContext == null ? AnimationContext.Companion.currentThread() : iAnimationContext);
        AnimationRegistryKt.registerAll(this, animationRegistry, obj);
        if (iAnimationContext != null) {
            iAnimationContext.runOnContext(new Function0() { // from class: com.coui.animatekit.core.engine.OplusAnimator.start.1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    OplusAnimator.this.start();
                    return Unit.INSTANCE;
                }
            }, function1);
        } else {
            start();
        }
    }
}
