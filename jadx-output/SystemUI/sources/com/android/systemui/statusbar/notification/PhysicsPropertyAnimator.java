package com.android.systemui.statusbar.notification;

import android.util.Property;
import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PhysicsPropertyAnimator {
    public static final Companion Companion = new Companion();
    public static final PhysicsProperty Y_TRANSLATION = new PhysicsProperty(R.id.translation_y_animator_tag, View.TRANSLATION_Y, true);
    private static final String TAG = "PhysicsPropertyAnimator";

    public static final SpringForce createDefaultSpring() {
        return Companion.createDefaultSpring();
    }

    public static final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, Float f2) {
        Companion.setProperty(view, physicsProperty, f, animationProperties, z, onAnimationEndListener, f2);
    }

    public static final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties) {
        Companion.setProperty(view, physicsProperty, f, animationProperties);
    }

    public static final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z) {
        Companion.setProperty(view, physicsProperty, f, animationProperties, z);
    }

    public static final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        Companion.setProperty(view, physicsProperty, f, animationProperties, z, onAnimationEndListener);
    }

    public static final void setProperty(View view, PhysicsProperty physicsProperty, float f) {
        Companion.setProperty(view, physicsProperty, f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void setProperty$default(Companion companion, View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, int i) {
            if ((i & 8) != 0) {
                animationProperties = null;
            }
            if ((i & 16) != 0) {
                z = false;
            }
            if ((i & 32) != 0) {
                onAnimationEndListener = null;
            }
            companion.setProperty(view, physicsProperty, f, animationProperties, z, onAnimationEndListener, null);
        }

        public final SpringForce createDefaultSpring() {
            return new SpringForce().setStiffness(380.0f).setDampingRatio(0.68f);
        }

        public final String getTAG$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            return PhysicsPropertyAnimator.TAG;
        }

        public final boolean isAnimating(View view, PhysicsProperty physicsProperty) {
            SpringAnimation springAnimationComponent3 = PhysicsPropertyAnimatorKt.obtainPropertyData(view, physicsProperty).component3();
            if (springAnimationComponent3 != null) {
                return springAnimationComponent3.isRunning();
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [T, com.android.internal.dynamicanimation.animation.SpringAnimation] */
        /* JADX WARN: Type inference failed for: r2v13, types: [T, com.android.internal.dynamicanimation.animation.SpringAnimation] */
        public final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, Float f2) {
            if (!z) {
                physicsProperty.setFinalValue(view, f);
                return;
            }
            Property<View, Float> property = physicsProperty.getProperty();
            PropertyData propertyDataObtainPropertyData = PhysicsPropertyAnimatorKt.obtainPropertyData(view, physicsProperty);
            float finalValue = propertyDataObtainPropertyData.getFinalValue();
            if (finalValue == f) {
                return;
            }
            propertyDataObtainPropertyData.setFinalValue(f);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? animator = propertyDataObtainPropertyData.getAnimator();
            ref$ObjectRef.element = animator;
            if (animator == 0) {
                ?? springAnimation = new SpringAnimation(view, physicsProperty.getOffsetProperty());
                ref$ObjectRef.element = springAnimation;
                propertyDataObtainPropertyData.setAnimator(springAnimation);
                DynamicAnimation.OnAnimationEndListener animationEndListener = animationProperties != null ? animationProperties.getAnimationEndListener(physicsProperty.getProperty()) : null;
                if (animationEndListener != null) {
                    ((SpringAnimation) ref$ObjectRef.element).addEndListener(animationEndListener);
                }
                if (animationProperties != null) {
                    physicsProperty.getProperty();
                    Consumer animationStartListener = animationProperties.getAnimationStartListener();
                    if (animationStartListener != null) {
                        animationStartListener.accept(ref$ObjectRef.element);
                    }
                }
                SpringAnimation springAnimation2 = (SpringAnimation) ref$ObjectRef.element;
                PhysicsPropertyAnimatorKt$startAnimation$1 physicsPropertyAnimatorKt$startAnimation$1 = new PhysicsPropertyAnimatorKt$startAnimation$1();
                physicsPropertyAnimatorKt$startAnimation$1.$propertyData = propertyDataObtainPropertyData;
                VarHandle.storeStoreFence();
                springAnimation2.addEndListener(physicsPropertyAnimatorKt$startAnimation$1);
            }
            if (physicsProperty.getAvoidDoubleOvershoot() && propertyDataObtainPropertyData.getDoubleOvershootAvoidingListener() == null) {
                PhysicsPropertyAnimatorKt$startAnimation$2 physicsPropertyAnimatorKt$startAnimation$2 = new PhysicsPropertyAnimatorKt$startAnimation$2();
                physicsPropertyAnimatorKt$startAnimation$2.$propertyData = propertyDataObtainPropertyData;
                physicsPropertyAnimatorKt$startAnimation$2.$animator = ref$ObjectRef;
                VarHandle.storeStoreFence();
                propertyDataObtainPropertyData.setDoubleOvershootAvoidingListener(physicsPropertyAnimatorKt$startAnimation$2);
                ((SpringAnimation) ref$ObjectRef.element).addUpdateListener(propertyDataObtainPropertyData.getDoubleOvershootAvoidingListener());
            } else if (!physicsProperty.getAvoidDoubleOvershoot() && propertyDataObtainPropertyData.getDoubleOvershootAvoidingListener() != null) {
                ((SpringAnimation) ref$ObjectRef.element).removeUpdateListener(propertyDataObtainPropertyData.getDoubleOvershootAvoidingListener());
            }
            float offset = propertyDataObtainPropertyData.getOffset() + (finalValue - f);
            SpringForce finalPosition = PhysicsPropertyAnimator.Companion.createDefaultSpring().setFinalPosition(0.0f);
            if (f2 != null) {
                if (f2.floatValue() <= 0.0f) {
                    f2 = null;
                }
                if (f2 != null) {
                    float fFloatValue = f2.floatValue();
                    finalPosition.getClass();
                    PhysicsPropertyAnimatorKt.limitOvershoot(finalPosition, offset, fFloatValue);
                }
            }
            ((SpringAnimation) ref$ObjectRef.element).setSpring(finalPosition);
            if (onAnimationEndListener != null) {
                ((SpringAnimation) ref$ObjectRef.element).addEndListener(onAnimationEndListener);
            }
            propertyDataObtainPropertyData.setOffset(offset);
            propertyDataObtainPropertyData.setStartOffset(offset);
            property.set(view, Float.valueOf(f + offset));
            view.removeCallbacks(propertyDataObtainPropertyData.getDelayRunnable());
            ((SpringAnimation) ref$ObjectRef.element).setStartValue(offset);
            PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1 physicsPropertyAnimatorKt$startAnimation$startRunnable$1 = new PhysicsPropertyAnimatorKt$startAnimation$startRunnable$1();
            physicsPropertyAnimatorKt$startAnimation$startRunnable$1.$animator = ref$ObjectRef;
            physicsPropertyAnimatorKt$startAnimation$startRunnable$1.$propertyData = propertyDataObtainPropertyData;
            physicsPropertyAnimatorKt$startAnimation$startRunnable$1.$view = view;
            physicsPropertyAnimatorKt$startAnimation$startRunnable$1.$animatableProperty = physicsProperty;
            VarHandle.storeStoreFence();
            PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0 physicsPropertyAnimatorKt$$ExternalSyntheticLambda0 = new PhysicsPropertyAnimatorKt$$ExternalSyntheticLambda0();
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$0 = animationProperties;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$1 = physicsProperty;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$2 = propertyDataObtainPropertyData;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$3 = onAnimationEndListener;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$4 = property;
            physicsPropertyAnimatorKt$$ExternalSyntheticLambda0.f$5 = view;
            VarHandle.storeStoreFence();
            propertyDataObtainPropertyData.setEndedBeforeStartingCleanupHandler(physicsPropertyAnimatorKt$$ExternalSyntheticLambda0);
            if (animationProperties == null || animationProperties.delay <= 0 || ((SpringAnimation) ref$ObjectRef.element).isRunning()) {
                physicsPropertyAnimatorKt$startAnimation$startRunnable$1.run();
            } else {
                propertyDataObtainPropertyData.setDelayRunnable(physicsPropertyAnimatorKt$startAnimation$startRunnable$1);
                view.postDelayed(propertyDataObtainPropertyData.getDelayRunnable(), animationProperties.delay);
            }
        }

        public final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties) {
            setProperty$default(this, view, physicsProperty, f, animationProperties, false, null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }

        public final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z) {
            setProperty$default(this, view, physicsProperty, f, animationProperties, z, null, 96);
        }

        public final void setProperty(View view, PhysicsProperty physicsProperty, float f, AnimationProperties animationProperties, boolean z, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            setProperty$default(this, view, physicsProperty, f, animationProperties, z, onAnimationEndListener, 64);
        }

        public final void setProperty(View view, PhysicsProperty physicsProperty, float f) {
            setProperty$default(this, view, physicsProperty, f, null, false, null, 120);
        }
    }
}
