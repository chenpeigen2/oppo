package com.android.compose.animation;

import android.content.ComponentName;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionSource;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransitionDelegate$transitionSource$2$1 implements TransitionSource {
    public boolean isSourceVisible;
    public Function1 onSourceVisibilityChanged;
    public /* synthetic */ TransitionDelegate this$0;

    @Override // com.android.systemui.animation.TransitionSource
    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z) {
        TransitionDelegate transitionDelegate = this.this$0;
        if (!((Boolean) transitionDelegate.isComposed.invoke()).booleanValue()) {
            return null;
        }
        ActivityTransitionAnimator.Controller controllerActivityController = transitionDelegate.activityController(num, transitionCookie, componentName, num2);
        if (z) {
            ActivityTransitionAnimator.Controller activityControllerForDisposal = transitionDelegate.mutableTransitionState.getActivityControllerForDisposal();
            if (activityControllerForDisposal != null) {
                activityControllerForDisposal.onDispose();
            }
            transitionDelegate.mutableTransitionState.setActivityControllerForDisposal(controllerActivityController);
        }
        return controllerActivityController;
    }

    @Override // com.android.systemui.animation.TransitionSource
    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        TransitionDelegate transitionDelegate = this.this$0;
        if (((Boolean) transitionDelegate.isComposed.invoke()).booleanValue()) {
            return transitionDelegate.dialogController(dialogCuj);
        }
        return null;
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
