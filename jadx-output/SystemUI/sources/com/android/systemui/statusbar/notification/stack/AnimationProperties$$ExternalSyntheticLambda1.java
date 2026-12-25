package com.android.systemui.statusbar.notification.stack;

import android.util.Property;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AnimationProperties$$ExternalSyntheticLambda1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Consumer f$0;
    public /* synthetic */ Property f$1;
    public /* synthetic */ Consumer f$2;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        Consumer consumer = this.f$0;
        Property property = this.f$1;
        Consumer consumer2 = this.f$2;
        if (z && consumer != null) {
            consumer.accept(property);
        } else {
            if (z || consumer2 == null) {
                return;
            }
            consumer2.accept(property);
        }
    }
}
