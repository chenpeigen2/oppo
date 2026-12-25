package com.oplus.systemui.shade;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        COUISpringAnimation cOUISpringAnimation = (COUISpringAnimation) obj;
        switch (this.$r8$classId) {
            case 0:
                if (cOUISpringAnimation != null) {
                    if (cOUISpringAnimation.mRunning) {
                        cOUISpringAnimation = null;
                    }
                    if (cOUISpringAnimation != null) {
                        cOUISpringAnimation.animateToFinalPosition(1.0f);
                        break;
                    }
                }
                break;
            default:
                if (cOUISpringAnimation != null) {
                    if (cOUISpringAnimation.mRunning) {
                        cOUISpringAnimation = null;
                    }
                    if (cOUISpringAnimation != null) {
                        cOUISpringAnimation.animateToFinalPosition(1.0f);
                        break;
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
