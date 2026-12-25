package com.android.systemui.haptics.msdl.qs;

import android.content.ComponentName;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionSource;
import com.android.systemui.haptics.msdl.qs.StateAwareExpandableKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateAwareExpandableKt$stateAwareTransitionSource$1 implements TransitionSource {
    public /* synthetic */ Function0 $onActivityLaunchTransitionEnd;
    public /* synthetic */ Function0 $onActivityLaunchTransitionStart;
    public /* synthetic */ Function0 $onDialogDrawingEnd;
    public /* synthetic */ Function0 $onDialogDrawingStart;
    public /* synthetic */ TransitionSource $source;
    public boolean isSourceVisible;
    public Function1 onSourceVisibilityChanged;

    @Override // com.android.systemui.animation.TransitionSource
    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z) {
        ActivityTransitionAnimator.Controller controllerActivityTransitionController = this.$source.activityTransitionController(num, transitionCookie, componentName, num2, z);
        if (controllerActivityTransitionController == null) {
            return null;
        }
        Function0 function0 = this.$onActivityLaunchTransitionStart;
        Function0 function02 = this.$onActivityLaunchTransitionEnd;
        StateAwareExpandableKt.AnonymousClass1 anonymousClass1 = new StateAwareExpandableKt.AnonymousClass1();
        anonymousClass1.$delegate = controllerActivityTransitionController;
        anonymousClass1.$onActivityLaunchTransitionStart = function0;
        anonymousClass1.$onActivityLaunchTransitionEnd = function02;
        anonymousClass1.$$delegate_0 = controllerActivityTransitionController;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // com.android.systemui.animation.TransitionSource
    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        DialogTransitionAnimator.Controller controllerDialogTransitionController = this.$source.dialogTransitionController(dialogCuj);
        if (controllerDialogTransitionController == null) {
            return null;
        }
        Function0 function0 = this.$onDialogDrawingStart;
        Function0 function02 = this.$onDialogDrawingEnd;
        StateAwareExpandableKt.AnonymousClass2 anonymousClass2 = new StateAwareExpandableKt.AnonymousClass2();
        anonymousClass2.$delegate = controllerDialogTransitionController;
        anonymousClass2.$onDialogDrawingStart = function0;
        anonymousClass2.$onDialogDrawingEnd = function02;
        anonymousClass2.$$delegate_0 = controllerDialogTransitionController;
        VarHandle.storeStoreFence();
        return anonymousClass2;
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
