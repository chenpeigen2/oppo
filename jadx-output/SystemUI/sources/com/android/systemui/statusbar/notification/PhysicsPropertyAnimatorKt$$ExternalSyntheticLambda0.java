package com.android.systemui.statusbar.notification;

import android.util.Property;
import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AnimationProperties f$0;
    public /* synthetic */ PhysicsProperty f$1;
    public /* synthetic */ PropertyData f$2;
    public /* synthetic */ DynamicAnimation.OnAnimationEndListener f$3;
    public /* synthetic */ Property f$4;
    public /* synthetic */ View f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnimationProperties animationProperties = this.f$0;
        PhysicsProperty physicsProperty = this.f$1;
        PropertyData propertyData = this.f$2;
        DynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.f$3;
        Property property = this.f$4;
        View view = this.f$5;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DynamicAnimation.OnAnimationEndListener animationEndListener = animationProperties != null ? animationProperties.getAnimationEndListener(physicsProperty.getProperty()) : null;
        if (animationEndListener != null) {
            animationEndListener.onAnimationEnd(propertyData.getAnimator(), zBooleanValue, 0.0f, 0.0f);
        }
        if (onAnimationEndListener != null) {
            onAnimationEndListener.onAnimationEnd(propertyData.getAnimator(), zBooleanValue, 0.0f, 0.0f);
        }
        propertyData.setAnimator(null);
        propertyData.setDoubleOvershootAvoidingListener(null);
        propertyData.setOffset(0.0f);
        property.set(view, Float.valueOf(propertyData.getFinalValue()));
        propertyData.setEndedBeforeStartingCleanupHandler(null);
        return Unit.INSTANCE;
    }
}
