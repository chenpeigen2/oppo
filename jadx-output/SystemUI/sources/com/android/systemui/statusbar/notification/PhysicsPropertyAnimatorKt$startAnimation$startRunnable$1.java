package com.android.systemui.statusbar.notification;

import android.view.View;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.base.RowAnimatorExt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1 implements Runnable {
    public /* synthetic */ PhysicsProperty $animatableProperty;
    public /* synthetic */ Ref$ObjectRef $animator;
    public /* synthetic */ PropertyData $propertyData;
    public /* synthetic */ View $view;

    @Override // java.lang.Runnable
    public final void run() {
        ((SpringAnimation) this.$animator.element).animateToFinalPosition(0.0f);
        this.$propertyData.setDelayRunnable(null);
        ((RowAnimatorExt) DependencyEx.sDependency.getDependency(RowAnimatorExt.class)).onSpringAnimatorStart(this.$view, (SpringAnimation) this.$animator.element, this.$animatableProperty.getTag(), this.$propertyData);
        ((SpringAnimation) this.$animator.element).start();
        this.$propertyData.setEndedBeforeStartingCleanupHandler(null);
    }
}
