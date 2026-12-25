package com.android.systemui.statusbar.notification.stack;

import android.util.Property;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AnimationProperties$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Consumer f$0;
    public /* synthetic */ Property f$1;
    public /* synthetic */ Consumer f$2;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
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
