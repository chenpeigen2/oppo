package com.android.systemui.animation;

import android.content.ComponentName;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface TransitionSource {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final TransitionSource fromView(View view) {
            TransitionSource$Companion$fromView$1 transitionSource$Companion$fromView$1 = new TransitionSource$Companion$fromView$1();
            transitionSource$Companion$fromView$1.$view = view;
            transitionSource$Companion$fromView$1.onSourceVisibilityChanged = new TransitionSource$Companion$fromView$1$$ExternalSyntheticLambda0();
            transitionSource$Companion$fromView$1.isSourceVisible = true;
            VarHandle.storeStoreFence();
            return transitionSource$Companion$fromView$1;
        }
    }

    static TransitionSource fromView(View view) {
        return Companion.fromView(view);
    }

    ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2, boolean z);

    DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj);

    Function1 getOnSourceVisibilityChanged();

    boolean isSourceVisible();

    void setOnSourceVisibilityChanged(Function1 function1);

    void setSourceVisible(boolean z);
}
