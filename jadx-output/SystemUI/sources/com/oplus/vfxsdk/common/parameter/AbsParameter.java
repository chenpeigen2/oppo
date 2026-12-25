package com.oplus.vfxsdk.common.parameter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AbsParameter implements IParameter {
    private Function0 endCb;
    private ObjectAnimator objectAnimator;
    private final Param param;
    private Function0 startCb;
    private final IUpdate update;
    public Object value;

    public AbsParameter(Param param, IUpdate iUpdate) {
        this.param = param;
        this.update = iUpdate;
        this.value = param.getDefaultValue();
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public AbsParameter animate(Object obj) {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            ObjectAnimator objectAnimator2 = this.objectAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            this.objectAnimator = null;
        }
        ObjectAnimator objectAnimatorCreateAnimator = createAnimator(obj);
        this.objectAnimator = objectAnimatorCreateAnimator;
        if (objectAnimatorCreateAnimator != null) {
            objectAnimatorCreateAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.vfxsdk.common.parameter.AbsParameter.animate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    Function0 function0 = AbsParameter.this.endCb;
                    if (function0 != null) {
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    Function0 function0 = AbsParameter.this.startCb;
                    if (function0 != null) {
                    }
                }
            });
        }
        return this;
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public abstract /* synthetic */ ObjectAnimator createAnimator(Object obj);

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public ObjectAnimator getAnimator() {
        return this.objectAnimator;
    }

    public final Param getParam() {
        return this.param;
    }

    public final IUpdate getUpdate() {
        return this.update;
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public Object getValue() {
        return this.value;
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public AbsParameter reset() {
        this.update.updateValue(this.param.getName(), this.param.getDefaultValue());
        return this;
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public void setAnimEndListener(Function0 function0) {
        this.endCb = function0;
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public void setAnimStartListener(Function0 function0) {
        this.startCb = function0;
    }

    @Override // com.oplus.vfxsdk.common.parameter.IParameter
    public void setValue(Object obj) {
        this.value = obj;
    }

    public final void start$1() {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.setInterpolator(this.param.getInterpolator());
        }
        long duration = this.param.getDuration();
        ObjectAnimator objectAnimator2 = this.objectAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.setDuration(duration);
        }
        ObjectAnimator objectAnimator3 = this.objectAnimator;
        if (objectAnimator3 != null) {
            objectAnimator3.setStartDelay(this.param.getDelay());
        }
        ObjectAnimator objectAnimator4 = this.objectAnimator;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
    }

    public final void updateValue(Object obj) {
        if (Intrinsics.areEqual(getValue(), obj)) {
            return;
        }
        setValue(obj);
        this.update.updateValue(this.param.getName(), obj);
    }
}
