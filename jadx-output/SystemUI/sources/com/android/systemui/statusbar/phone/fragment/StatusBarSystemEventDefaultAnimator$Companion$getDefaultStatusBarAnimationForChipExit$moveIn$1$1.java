package com.android.systemui.statusbar.phone.fragment;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarSystemEventDefaultAnimator$Companion$getDefaultStatusBarAnimationForChipExit$moveIn$1$1 implements Animator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 $setX;
    public /* synthetic */ int $targetTranslation;
    public /* synthetic */ ValueAnimator $this_apply;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.$setX.invoke(Float.valueOf(((Float) this.$this_apply.getAnimatedValue()).floatValue() * this.$targetTranslation));
                break;
            default:
                this.$setX.invoke(Float.valueOf(-(((Float) this.$this_apply.getAnimatedValue()).floatValue() * this.$targetTranslation)));
                break;
        }
    }
}
