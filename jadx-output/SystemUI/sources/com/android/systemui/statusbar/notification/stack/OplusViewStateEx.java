package com.android.systemui.statusbar.notification.stack;

import android.animation.ObjectAnimator;
import android.view.View;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusViewStateEx extends BaseBinder {
    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    default boolean isSummaryHeader(View view) {
        return false;
    }

    default void onBeforeStartYTranslationAnimation(ObjectAnimator objectAnimator, AnimationProperties animationProperties) {
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    default boolean shouldFilterAnimateY(View view, float f) {
        return true;
    }

    default boolean shouldUsePhysicsForMovement(View view, PhysicsProperty physicsProperty) {
        return false;
    }
}
