package com.android.systemui.animation;

import android.content.ComponentName;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionSource$Companion$fromView$1 implements TransitionSource {
    public /* synthetic */ View $view;
    public boolean isSourceVisible;
    public Function1 onSourceVisibilityChanged;

    @Override // com.android.systemui.animation.TransitionSource
    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z) {
        return ActivityTransitionAnimator.Controller.Companion.fromView(this.$view, num, transitionCookie, componentName, num2, z);
    }

    @Override // com.android.systemui.animation.TransitionSource
    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        return DialogTransitionAnimator.Controller.Companion.fromView(this.$view, dialogCuj);
    }

    @Override // com.android.systemui.animation.TransitionSource
    public Function1 getOnSourceVisibilityChanged() {
        return this.onSourceVisibilityChanged;
    }

    @Override // com.android.systemui.animation.TransitionSource
    public final boolean isSourceVisible() {
        return this.isSourceVisible;
    }

    @Override // com.android.systemui.animation.TransitionSource
    public void setOnSourceVisibilityChanged(Function1 function1) {
        this.onSourceVisibilityChanged = function1;
    }

    @Override // com.android.systemui.animation.TransitionSource
    public void setSourceVisible(boolean z) {
        this.isSourceVisible = z;
    }
}
