package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.OplusPropertyData;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.PropertyAnimator;
import com.android.systemui.statusbar.notification.PropertyData;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.base.RowAnimatorExt;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.statusbar.notification.stack.OplusNotificationHeadsupAnimationExImpl;
import com.oplusos.systemui.common.BaseBinder;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ViewState implements Dumpable {
    public static final AnonymousClass1 NO_NEW_ANIMATIONS;
    public static final AnonymousClass2 SCALE_X_PROPERTY;
    public static final AnonymousClass3 SCALE_Y_PROPERTY;
    public static final int TAG_ANIMATOR_ALPHA;
    public static final int TAG_ANIMATOR_TRANSLATION_X;
    public static final int TAG_ANIMATOR_TRANSLATION_Z;
    public static final int TAG_END_ALPHA;
    public static final int TAG_END_TRANSLATION_X;
    public static final int TAG_END_TRANSLATION_Y;
    public static final int TAG_END_TRANSLATION_Z;
    public static final int TAG_START_ALPHA;
    public static final int TAG_START_TRANSLATION_X;
    public static final int TAG_START_TRANSLATION_Y;
    public static final int TAG_START_TRANSLATION_Z;
    public boolean gone;
    public boolean hidden;
    public float mAlpha;
    public String mAlphaReason;
    public float mXTranslation;
    public float mYTranslation;
    public String mYTranslationSource;
    public float mZTranslation;
    public OplusViewStateEx mViewStateEx = (OplusViewStateEx) makeEx();
    public final RowAnimatorExt rowAnimatorExt = (RowAnimatorExt) DependencyEx.sDependency.getDependency(RowAnimatorExt.class);
    public float mScaleX = 1.0f;
    public float mScaleY = 1.0f;
    public boolean mUsePhysicsForMovement = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ViewState$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ViewState$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 extends AnimatableProperty {
        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationEndTag() {
            return R.id.scale_x_animator_end_value_tag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationStartTag() {
            return R.id.scale_x_animator_start_value_tag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimatorTag() {
            return R.id.scale_x_animator_tag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public Property getProperty() {
            return View.SCALE_X;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ViewState$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 extends AnimatableProperty {
        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationEndTag() {
            return R.id.scale_y_animator_end_value_tag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationStartTag() {
            return R.id.scale_y_animator_start_value_tag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimatorTag() {
            return R.id.scale_y_animator_tag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public Property getProperty() {
            return View.SCALE_Y;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ViewState$5, reason: invalid class name */
    public final class AnonymousClass5 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ View val$child;

        public /* synthetic */ AnonymousClass5(View view, int i) {
            this.$r8$classId = i;
            this.val$child = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.val$child.setTag(ViewState.TAG_ANIMATOR_TRANSLATION_Z, null);
                    this.val$child.setTag(ViewState.TAG_START_TRANSLATION_Z, null);
                    this.val$child.setTag(ViewState.TAG_END_TRANSLATION_Z, null);
                    break;
                default:
                    this.val$child.setTag(ViewState.TAG_ANIMATOR_TRANSLATION_X, null);
                    this.val$child.setTag(ViewState.TAG_START_TRANSLATION_X, null);
                    this.val$child.setTag(ViewState.TAG_END_TRANSLATION_X, null);
                    break;
            }
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.mAnimationFilter = new AnimationFilter();
        NO_NEW_ANIMATIONS = anonymousClass1;
        TAG_ANIMATOR_TRANSLATION_X = R.id.translation_x_animator_tag;
        TAG_ANIMATOR_TRANSLATION_Z = R.id.translation_z_animator_tag;
        TAG_ANIMATOR_ALPHA = R.id.alpha_animator_tag;
        TAG_END_TRANSLATION_X = R.id.translation_x_animator_end_value_tag;
        TAG_END_TRANSLATION_Y = R.id.translation_y_animator_end_value_tag;
        TAG_END_TRANSLATION_Z = R.id.translation_z_animator_end_value_tag;
        TAG_END_ALPHA = R.id.alpha_animator_end_value_tag;
        TAG_START_TRANSLATION_X = R.id.translation_x_animator_start_value_tag;
        TAG_START_TRANSLATION_Y = R.id.translation_y_animator_start_value_tag;
        TAG_START_TRANSLATION_Z = R.id.translation_z_animator_start_value_tag;
        TAG_START_ALPHA = R.id.alpha_animator_start_value_tag;
        SCALE_X_PROPERTY = new AnonymousClass2();
        SCALE_Y_PROPERTY = new AnonymousClass3();
    }

    public ViewState(boolean z) {
        setUsePhysicsForMovement(z);
    }

    public static void abortAnimation(View view, int i) {
        Function1 endedBeforeStartingCleanupHandler;
        Object tag = view.getTag(i);
        if (tag != null) {
            if (tag instanceof Animator) {
                ((Animator) tag).cancel();
                return;
            }
            if (!(tag instanceof PropertyData)) {
                if (tag instanceof OplusPropertyData) {
                    OplusPhysicsPropertyAnimator.abortAnimation(view, i);
                    return;
                }
                return;
            }
            PropertyData propertyData = (PropertyData) tag;
            Runnable delayRunnable = propertyData.getDelayRunnable();
            view.removeCallbacks(delayRunnable);
            SpringAnimation animator = propertyData.getAnimator();
            if (animator != null) {
                boolean zIsRunning = animator.isRunning();
                if (delayRunnable != null && !animator.isRunning()) {
                    animator.start();
                }
                animator.cancel();
                if (zIsRunning || (endedBeforeStartingCleanupHandler = propertyData.getEndedBeforeStartingCleanupHandler()) == null) {
                    return;
                }
                endedBeforeStartingCleanupHandler.invoke(Boolean.TRUE);
            }
        }
    }

    public static long cancelAnimatorAndGetNewDuration(ValueAnimator valueAnimator, long j) {
        if (valueAnimator == null) {
            return j;
        }
        long jMax = Math.max(valueAnimator.getDuration() - valueAnimator.getCurrentPlayTime(), j);
        valueAnimator.cancel();
        return jMax;
    }

    public static boolean isAnimating(View view) {
        if (isAnimating(view, TAG_ANIMATOR_TRANSLATION_X)) {
            return true;
        }
        PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
        return isAnimating(view, R.id.translation_y_animator_tag) || isAnimating(view, TAG_ANIMATOR_TRANSLATION_Z) || isAnimating(view, TAG_ANIMATOR_ALPHA) || isAnimating(view, SCALE_X_PROPERTY) || isAnimating(view, SCALE_Y_PROPERTY);
    }

    public static boolean isAnimatingY(View view) {
        PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
        return isAnimating(view, R.id.translation_y_animator_tag);
    }

    public static boolean isValidFloat(float f, String str) {
        if (!Float.isNaN(f)) {
            return true;
        }
        Log.wtf("StackViewState", "Cannot set property " + str + " to NaN");
        return false;
    }

    public static void startAnimator(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animator);
        }
        animator.start();
    }

    public static void updateAnimation(View view, AnimatableProperty animatableProperty, float f) {
        if (!NotificationExtFlag.USE_OPLUS_PHYSICAL || OplusPhysicsPropertyAnimator.isMiddleOrHighAnimLevel) {
            PropertyAnimator.startAnimation(view, animatableProperty, f, NO_NEW_ANIMATIONS);
        } else {
            OplusPhysicsPropertyAnimator.setProperty(view, animatableProperty == SCALE_X_PROPERTY ? OplusPhysicsPropertyAnimator.X_SCALE : OplusPhysicsPropertyAnimator.Y_SCALE, f);
        }
    }

    public void animateTo(View view, AnimationProperties animationProperties) {
        boolean z = view.getVisibility() == 0;
        float f = this.mAlpha;
        if (!z && ((f != 0.0f || view.getAlpha() != 0.0f) && !this.gone && !this.hidden)) {
            view.setVisibility(0);
        }
        boolean z2 = this.mAlpha != view.getAlpha();
        if (view instanceof ExpandableView) {
            z2 &= !((ExpandableView) view).mWillBeGone;
        }
        if (view.getTranslationX() != this.mXTranslation) {
            startXTranslationAnimation(view, animationProperties);
        } else {
            abortAnimation(view, TAG_ANIMATOR_TRANSLATION_X);
        }
        if (view.getTranslationY() != this.mYTranslation) {
            startYTranslationAnimation(view, animationProperties);
        } else {
            PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
            abortAnimation(view, R.id.translation_y_animator_tag);
        }
        if (view.getTranslationZ() != this.mZTranslation) {
            startZTranslationAnimation(view, animationProperties);
        } else {
            abortAnimation(view, TAG_ANIMATOR_TRANSLATION_Z);
        }
        float scaleX = view.getScaleX();
        float f2 = this.mScaleX;
        AnonymousClass2 anonymousClass2 = SCALE_X_PROPERTY;
        if (scaleX == f2) {
            abortAnimation(view, anonymousClass2.getAnimatorTag());
        } else if (!NotificationExtFlag.USE_OPLUS_PHYSICAL || OplusPhysicsPropertyAnimator.isMiddleOrHighAnimLevel) {
            PropertyAnimator.startAnimation(view, anonymousClass2, f2, animationProperties);
        } else {
            OplusPhysicsPropertyAnimator.setProperty(view, OplusPhysicsPropertyAnimator.X_SCALE, f2, animationProperties, animationProperties.getAnimationFilter().shouldAnimateProperty(View.SCALE_X));
        }
        float scaleY = view.getScaleY();
        float f3 = this.mScaleY;
        AnonymousClass3 anonymousClass3 = SCALE_Y_PROPERTY;
        if (scaleY == f3) {
            abortAnimation(view, anonymousClass3.getAnimatorTag());
        } else if (!NotificationExtFlag.USE_OPLUS_PHYSICAL || OplusPhysicsPropertyAnimator.isMiddleOrHighAnimLevel) {
            PropertyAnimator.startAnimation(view, anonymousClass3, f3, animationProperties);
        } else {
            OplusPhysicsPropertyAnimator.setProperty(view, OplusPhysicsPropertyAnimator.Y_SCALE, f3, animationProperties, animationProperties.getAnimationFilter().shouldAnimateProperty(View.SCALE_Y));
        }
        if (!z2) {
            abortAnimation(view, TAG_ANIMATOR_ALPHA);
        } else if (!NotificationExtFlag.USE_OPLUS_PHYSICAL || OplusPhysicsPropertyAnimator.isMiddleOrHighAnimLevel) {
            startAlphaAnimation(view, animationProperties);
        } else {
            OplusPhysicsPropertyAnimator.setProperty(view, OplusPhysicsPropertyAnimator.ALPHA, this.mAlpha, animationProperties, animationProperties.getAnimationFilter().animateAlpha);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void applyToView(View view) {
        if (this.gone) {
            return;
        }
        boolean zIsAnimating = isAnimating(view, TAG_ANIMATOR_TRANSLATION_X);
        AnonymousClass1 anonymousClass1 = NO_NEW_ANIMATIONS;
        if (zIsAnimating) {
            startXTranslationAnimation(view, anonymousClass1);
        } else {
            float translationX = view.getTranslationX();
            float f = this.mXTranslation;
            if (translationX != f) {
                view.setTranslationX(f);
            }
        }
        boolean z = NotificationExtFlag.USE_OPLUS_PHYSICAL;
        if (z) {
            OplusPhysicsPropertyAnimator.setProperty(view, OplusPhysicsPropertyAnimator.Y_TRANSLATION, this.mYTranslation);
        } else if (this.mUsePhysicsForMovement) {
            PhysicsPropertyAnimator.setProperty(view, PhysicsPropertyAnimator.Y_TRANSLATION, this.mYTranslation);
        } else {
            PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
            if (isAnimating(view, R.id.translation_y_animator_tag)) {
                startYTranslationAnimation(view, anonymousClass1);
            } else {
                float translationY = view.getTranslationY();
                float f2 = this.mYTranslation;
                if (translationY != f2) {
                    view.setTranslationY(f2);
                }
            }
        }
        boolean z2 = view instanceof ExpandableView;
        if (z2) {
            ((ExpandableView) view).setYTranslationSource(this.mYTranslationSource);
        }
        if (isAnimating(view, TAG_ANIMATOR_TRANSLATION_Z)) {
            startZTranslationAnimation(view, anonymousClass1);
        } else {
            float translationZ = view.getTranslationZ();
            float f3 = this.mZTranslation;
            if (translationZ != f3) {
                view.setTranslationZ(f3);
            }
        }
        AnonymousClass2 anonymousClass2 = SCALE_X_PROPERTY;
        if (isAnimating(view, anonymousClass2)) {
            updateAnimation(view, anonymousClass2, this.mScaleX);
        } else {
            float scaleX = view.getScaleX();
            float f4 = this.mScaleX;
            if (scaleX != f4) {
                view.setScaleX(f4);
            }
        }
        AnonymousClass3 anonymousClass3 = SCALE_Y_PROPERTY;
        if (isAnimating(view, anonymousClass3)) {
            updateAnimation(view, anonymousClass3, this.mScaleY);
        } else {
            float scaleY = view.getScaleY();
            float f5 = this.mScaleY;
            if (scaleY != f5) {
                view.setScaleY(f5);
            }
        }
        int visibility = view.getVisibility();
        boolean z3 = this.mAlpha == 0.0f || (this.hidden && !(isAnimating(view) && visibility == 0));
        if (!isAnimating(view, TAG_ANIMATOR_ALPHA)) {
            float alpha = view.getAlpha();
            float f6 = this.mAlpha;
            if (alpha != f6) {
                boolean z4 = (z3 || ((f6 > 1.0f ? 1 : (f6 == 1.0f ? 0 : -1)) == 0)) ? false : true;
                if (view instanceof NotificationFadeAware.FadeOptimizedNotification) {
                    NotificationFadeAware.FadeOptimizedNotification fadeOptimizedNotification = (NotificationFadeAware.FadeOptimizedNotification) view;
                    if (((ExpandableNotificationRow) fadeOptimizedNotification).mIsFaded != z4) {
                        fadeOptimizedNotification.setNotificationFaded(z4);
                    }
                } else {
                    boolean z5 = z4 && view.hasOverlappingRendering();
                    int layerType = view.getLayerType();
                    int i = z5 ? 2 : 0;
                    if (layerType != i) {
                        view.setLayerType(i, null);
                    }
                }
                if (!this.mViewStateEx.isSummaryHeader(view)) {
                    view.setAlpha(this.mAlpha);
                }
            }
        } else if (!z || OplusPhysicsPropertyAnimator.isMiddleOrHighAnimLevel) {
            startAlphaAnimation(view, anonymousClass1);
        } else {
            OplusPhysicsPropertyAnimator.setProperty(view, OplusPhysicsPropertyAnimator.ALPHA, this.mAlpha);
        }
        int i2 = z3 ? 4 : 0;
        if (i2 != visibility) {
            if (z2 && ((ExpandableView) view).mWillBeGone) {
                return;
            }
            view.setVisibility(i2);
        }
    }

    public void cancelAnimations(View view) {
        abortAnimation(view, TAG_ANIMATOR_TRANSLATION_X);
        PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
        abortAnimation(view, R.id.translation_y_animator_tag);
        abortAnimation(view, TAG_ANIMATOR_TRANSLATION_Z);
        abortAnimation(view, TAG_ANIMATOR_ALPHA);
    }

    public void copyFrom(ViewState viewState) {
        this.mAlpha = viewState.mAlpha;
        this.mAlphaReason = viewState.mAlphaReason;
        this.mXTranslation = viewState.mXTranslation;
        this.mYTranslation = viewState.mYTranslation;
        this.mYTranslationSource = viewState.mYTranslationSource;
        this.mZTranslation = viewState.mZTranslation;
        this.gone = viewState.gone;
        this.hidden = viewState.hidden;
        this.mScaleX = viewState.mScaleX;
        this.mScaleY = viewState.mScaleY;
        this.mUsePhysicsForMovement = viewState.mUsePhysicsForMovement;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m("ViewState { ");
        boolean z = true;
        for (Class<?> superclass = getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                int modifiers = field.getModifiers();
                if (!Modifier.isStatic(modifiers) && !field.isSynthetic() && !Modifier.isTransient(modifiers)) {
                    if (!z) {
                        sbM.append(", ");
                    }
                    try {
                        sbM.append(field.getName());
                        sbM.append(IssueRecordingState.TAG_TITLE_DELIMITER);
                        field.setAccessible(true);
                        sbM.append(field.get(this));
                    } catch (IllegalAccessException unused) {
                    }
                    z = false;
                }
            }
        }
        sbM.append(" }");
        printWriter.print(sbM);
    }

    public float getAlpha() {
        return this.mAlpha;
    }

    public String getAlphaReason() {
        return this.mAlphaReason;
    }

    public float getScaleX() {
        return this.mScaleX;
    }

    public float getScaleY() {
        return this.mScaleY;
    }

    public float getXTranslation() {
        return this.mXTranslation;
    }

    public float getYTranslation() {
        return this.mYTranslation;
    }

    public float getZTranslation() {
        return this.mZTranslation;
    }

    public void initFrom(View view) {
        this.mAlpha = view.getAlpha();
        this.mAlphaReason = "initFrom";
        this.mXTranslation = view.getTranslationX();
        this.mYTranslation = view.getTranslationY();
        this.mYTranslationSource = "ViewState.initFrom";
        this.mZTranslation = view.getTranslationZ();
        this.gone = view.getVisibility() == 8;
        this.hidden = view.getVisibility() == 4;
        this.mScaleX = view.getScaleX();
        this.mScaleY = view.getScaleY();
    }

    public BaseBinder makeEx() {
        if (this.mViewStateEx == null) {
            OplusViewStateEx oplusViewStateEx = (OplusViewStateEx) DependencyEx.sDependency.createNewInstance(OplusViewStateEx.class);
            this.mViewStateEx = oplusViewStateEx;
            oplusViewStateEx.setBase(this);
        }
        return this.mViewStateEx;
    }

    public void onYTranslationAnimationFinished(View view) {
        if (!this.hidden || this.gone) {
            return;
        }
        view.setVisibility(4);
    }

    public final void setAlpha(float f, String str) {
        if (isValidFloat(f, "alpha")) {
            this.mAlpha = f;
            this.mAlphaReason = str;
        }
    }

    public void setScaleX(float f) {
        if (isValidFloat(f, MultiAnimViewDelegate.PROPERTY_SCALE_X)) {
            this.mScaleX = f;
        }
    }

    public void setScaleY(float f) {
        if (isValidFloat(f, MultiAnimViewDelegate.PROPERTY_SCALE_Y)) {
            this.mScaleY = f;
        }
    }

    public void setUsePhysicsForMovement(boolean z) {
        this.mUsePhysicsForMovement = z;
    }

    public void setXTranslation(float f) {
        if (isValidFloat(f, "xTranslation")) {
            this.mXTranslation = f;
        }
    }

    public final void setYTranslation(float f, String str) {
        if (isValidFloat(f, "yTranslation")) {
            this.mYTranslation = f;
            this.mYTranslationSource = str;
        }
    }

    public void setZTranslation(float f) {
        if (isValidFloat(f, "zTranslation")) {
            this.mZTranslation = f;
        }
    }

    public final void startAlphaAnimation(final View view, AnimationProperties animationProperties) {
        int i = TAG_START_ALPHA;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_ALPHA;
        Float f2 = (Float) view.getTag(i2);
        final float f3 = this.mAlpha;
        if (f2 == null || f2.floatValue() != f3) {
            int i3 = TAG_ANIMATOR_ALPHA;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(i3);
            if (!animationProperties.getAnimationFilter().animateAlpha) {
                if (objectAnimator != null) {
                    PropertyValuesHolder[] values = objectAnimator.getValues();
                    float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                    values[0].setFloatValues(fFloatValue, f3);
                    view.setTag(i, Float.valueOf(fFloatValue));
                    view.setTag(i2, Float.valueOf(f3));
                    objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                    return;
                }
                view.setAlpha(f3);
                if (f3 == 0.0f) {
                    view.setVisibility(4);
                }
            }
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getAlpha(), f3);
            Interpolator customInterpolator = animationProperties.getCustomInterpolator(property);
            if (customInterpolator == null) {
                customInterpolator = Interpolators.FAST_OUT_SLOW_IN;
            }
            objectAnimatorOfFloat.setInterpolator(customInterpolator);
            view.setLayerType(2, null);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.ViewState.4
                public boolean mWasCancelled;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    this.mWasCancelled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    view.setLayerType(0, null);
                    View view2 = view;
                    int i4 = ViewState.TAG_END_ALPHA;
                    Float f4 = (Float) view2.getTag(i4);
                    if ((f4 != null ? f4.floatValue() : f3) == 0.0f && !this.mWasCancelled) {
                        view.setVisibility(4);
                    }
                    view.setTag(ViewState.TAG_ANIMATOR_ALPHA, null);
                    view.setTag(ViewState.TAG_START_ALPHA, null);
                    view.setTag(i4, null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.mWasCancelled = false;
                }
            });
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(objectAnimator, animationProperties.duration));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(i3, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getAlpha()));
            view.setTag(i2, Float.valueOf(f3));
            this.rowAnimatorExt.onAnimatorStart(view, objectAnimatorOfFloat, i3);
        }
    }

    public final void startXTranslationAnimation(View view, AnimationProperties animationProperties) {
        int i = TAG_START_TRANSLATION_X;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_TRANSLATION_X;
        Float f2 = (Float) view.getTag(i2);
        float f3 = this.mXTranslation;
        if (f2 == null || f2.floatValue() != f3) {
            int i3 = TAG_ANIMATOR_TRANSLATION_X;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(i3);
            int i4 = 1;
            if (!animationProperties.getAnimationFilter().animateX) {
                if (objectAnimator == null) {
                    view.setTranslationX(f3);
                    return;
                }
                PropertyValuesHolder[] values = objectAnimator.getValues();
                float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                values[0].setFloatValues(fFloatValue, f3);
                view.setTag(i, Float.valueOf(fFloatValue));
                view.setTag(i2, Float.valueOf(f3));
                objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                return;
            }
            Property property = View.TRANSLATION_X;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getTranslationX(), f3);
            Interpolator customInterpolator = animationProperties.getCustomInterpolator(property);
            if (customInterpolator == null) {
                customInterpolator = Interpolators.FAST_OUT_SLOW_IN;
            }
            objectAnimatorOfFloat.setInterpolator(customInterpolator);
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(objectAnimator, animationProperties.duration));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            objectAnimatorOfFloat.addListener(new AnonymousClass5(view, i4));
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(i3, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getTranslationX()));
            view.setTag(i2, Float.valueOf(f3));
            this.rowAnimatorExt.onAnimatorStart(view, objectAnimatorOfFloat, i3);
        }
    }

    public final void startYTranslationAnimation(final View view, AnimationProperties animationProperties) {
        ViewState$$ExternalSyntheticLambda1 viewState$$ExternalSyntheticLambda1 = null;
        viewState$$ExternalSyntheticLambda0 = null;
        ViewState$$ExternalSyntheticLambda0 viewState$$ExternalSyntheticLambda0 = null;
        if (NotificationExtFlag.USE_OPLUS_PHYSICAL) {
            if (!isAnimatingY(view) && animationProperties.getAnimationFilter().animateY) {
                viewState$$ExternalSyntheticLambda0 = new ViewState$$ExternalSyntheticLambda0();
                viewState$$ExternalSyntheticLambda0.f$0 = this;
                viewState$$ExternalSyntheticLambda0.f$1 = view;
                VarHandle.storeStoreFence();
            }
            OplusPhysicsPropertyAnimator.setProperty(view, OplusPhysicsPropertyAnimator.Y_TRANSLATION, this.mYTranslation, animationProperties, animationProperties.getAnimationFilter().animateY, viewState$$ExternalSyntheticLambda0);
            return;
        }
        if (this.mUsePhysicsForMovement) {
            if (!isAnimatingY(view)) {
                viewState$$ExternalSyntheticLambda1 = new ViewState$$ExternalSyntheticLambda1();
                viewState$$ExternalSyntheticLambda1.f$0 = this;
                viewState$$ExternalSyntheticLambda1.f$1 = view;
                VarHandle.storeStoreFence();
            }
            PhysicsPropertyAnimator.setProperty(view, PhysicsPropertyAnimator.Y_TRANSLATION, this.mYTranslation, animationProperties, animationProperties.getAnimationFilter().animateY, viewState$$ExternalSyntheticLambda1);
            return;
        }
        int i = TAG_START_TRANSLATION_Y;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_TRANSLATION_Y;
        Float f2 = (Float) view.getTag(i2);
        float f3 = this.mYTranslation;
        if (f2 == null || f2.floatValue() != f3) {
            PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(R.id.translation_y_animator_tag);
            if (!animationProperties.getAnimationFilter().animateY) {
                if (objectAnimator == null) {
                    view.setTranslationY(f3);
                    if (view instanceof ExpandableView) {
                        ((ExpandableView) view).setYTranslationSource(this.mYTranslationSource);
                        return;
                    }
                    return;
                }
                PropertyValuesHolder[] values = objectAnimator.getValues();
                float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                values[0].setFloatValues(fFloatValue, f3);
                view.setTag(i, Float.valueOf(fFloatValue));
                view.setTag(i2, Float.valueOf(f3));
                objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                return;
            }
            if (this.mViewStateEx.shouldFilterAnimateY(view, f3)) {
                view.setTranslationY(f3);
                return;
            }
            Property property = View.TRANSLATION_Y;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getTranslationY(), f3);
            Interpolator customInterpolator = animationProperties.getCustomInterpolator(property);
            if (customInterpolator == null) {
                customInterpolator = Interpolators.FAST_OUT_SLOW_IN;
            }
            objectAnimatorOfFloat.setInterpolator(customInterpolator);
            final NotificationHeadsUpAnimationEx notificationHeadsUpAnimationEx = (NotificationHeadsUpAnimationEx) DependencyEx.sDependency.getDependency(NotificationHeadsUpAnimationEx.class);
            if (notificationHeadsUpAnimationEx != null) {
                notificationHeadsUpAnimationEx.beforeCancelTranslationYAnimation(objectAnimator, view);
            }
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(objectAnimator, animationProperties.duration));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.ViewState.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    NotificationHeadsUpAnimationEx notificationHeadsUpAnimationEx2 = notificationHeadsUpAnimationEx;
                    if (notificationHeadsUpAnimationEx2 != null) {
                        boolean zIsAnimatingY = ViewState.isAnimatingY(view);
                        ((OplusNotificationHeadsupAnimationExImpl) notificationHeadsUpAnimationEx2).getClass();
                        if (!zIsAnimatingY) {
                            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusNotificationHeadsupAnimationExImpl", "shouldSkipAnimationEndForTranslationY, skip", null, 8);
                        }
                        if (!zIsAnimatingY) {
                            return;
                        }
                    }
                    view.setTag(R.id.is_clicked_heads_up_tag, null);
                    View view2 = view;
                    PhysicsPropertyAnimator.Companion companion2 = PhysicsPropertyAnimator.Companion;
                    view2.setTag(R.id.translation_y_animator_tag, null);
                    view.setTag(ViewState.TAG_START_TRANSLATION_Y, null);
                    view.setTag(ViewState.TAG_END_TRANSLATION_Y, null);
                    ViewState.this.onYTranslationAnimationFinished(view);
                }
            });
            this.mViewStateEx.onBeforeStartYTranslationAnimation(objectAnimatorOfFloat, animationProperties);
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(R.id.translation_y_animator_tag, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getTranslationY()));
            view.setTag(i2, Float.valueOf(f3));
            this.rowAnimatorExt.onAnimatorStart(view, objectAnimatorOfFloat, R.id.translation_y_animator_tag);
        }
    }

    public final void startZTranslationAnimation(View view, AnimationProperties animationProperties) {
        int i = TAG_START_TRANSLATION_Z;
        Float f = (Float) view.getTag(i);
        int i2 = TAG_END_TRANSLATION_Z;
        Float f2 = (Float) view.getTag(i2);
        float f3 = this.mZTranslation;
        if (f2 == null || f2.floatValue() != f3) {
            int i3 = TAG_ANIMATOR_TRANSLATION_Z;
            ObjectAnimator objectAnimator = (ObjectAnimator) view.getTag(i3);
            int i4 = 0;
            if (!animationProperties.getAnimationFilter().animateZ) {
                if (objectAnimator != null) {
                    PropertyValuesHolder[] values = objectAnimator.getValues();
                    float fFloatValue = f.floatValue() + (f3 - f2.floatValue());
                    values[0].setFloatValues(fFloatValue, f3);
                    view.setTag(i, Float.valueOf(fFloatValue));
                    view.setTag(i2, Float.valueOf(f3));
                    objectAnimator.setCurrentPlayTime(objectAnimator.getCurrentPlayTime());
                    return;
                }
                view.setTranslationZ(f3);
            }
            Property property = View.TRANSLATION_Z;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getTranslationZ(), f3);
            objectAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            objectAnimatorOfFloat.setDuration(cancelAnimatorAndGetNewDuration(objectAnimator, animationProperties.duration));
            if (animationProperties.delay > 0 && (objectAnimator == null || objectAnimator.getAnimatedFraction() == 0.0f)) {
                objectAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (animationFinishListener != null) {
                objectAnimatorOfFloat.addListener(animationFinishListener);
            }
            objectAnimatorOfFloat.addListener(new AnonymousClass5(view, i4));
            startAnimator(objectAnimatorOfFloat, animationFinishListener);
            view.setTag(i3, objectAnimatorOfFloat);
            view.setTag(i, Float.valueOf(view.getTranslationZ()));
            view.setTag(i2, Float.valueOf(f3));
            this.rowAnimatorExt.onAnimatorStart(view, objectAnimatorOfFloat, i3);
        }
    }

    public static boolean isAnimating(View view, AnimatableProperty animatableProperty) {
        Object tag = view.getTag(animatableProperty.getAnimatorTag());
        if (tag instanceof OplusPropertyData) {
            return ((OplusPropertyData) tag).isRunning();
        }
        return tag instanceof PropertyData ? ((PropertyData) tag).getAnimator() != null : tag != null;
    }

    public static boolean isAnimating(View view, PhysicsProperty physicsProperty) {
        Object tag = view.getTag(physicsProperty.getTag());
        if (tag instanceof OplusPropertyData) {
            return ((OplusPropertyData) tag).isRunning();
        }
        return tag instanceof PropertyData ? ((PropertyData) tag).getAnimator() != null : tag != null;
    }

    public static boolean isAnimating(View view, int i) {
        Object tag = view.getTag(i);
        if (tag instanceof OplusPropertyData) {
            return ((OplusPropertyData) tag).isRunning();
        }
        return tag instanceof PropertyData ? ((PropertyData) tag).getAnimator() != null : tag != null;
    }
}
