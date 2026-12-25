package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.android.systemui.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ImageMatrixProperty;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FloatingActionButtonImpl {
    public int animState;
    public BorderDrawable borderDrawable;
    public Drawable contentBackground;
    public Animator currentAnimator;
    public float elevation;
    public boolean ensureMinTouchTargetSize;
    public ArrayList hideListeners;
    public MotionSpec hideMotionSpec;
    public float hoveredFocusedTranslationZ;
    public float imageMatrixScale;
    public int maxImageSize;
    public int minTouchTargetSize;
    public float pressedTranslationZ;
    public Drawable rippleDrawable;
    public boolean shadowPaddingEnabled;
    public FloatingActionButton.ShadowDelegateImpl shadowViewDelegate;
    public ShapeAppearanceModel shapeAppearance;
    public AlwaysStatefulMaterialShapeDrawable shapeDrawable;
    public ArrayList showListeners;
    public MotionSpec showMotionSpec;
    public StateListAnimator stateListAnimator;
    public Matrix tmpMatrix;
    public Rect tmpRect;
    public RectF tmpRectF1;
    public RectF tmpRectF2;
    public ArrayList transformationCallbacks;
    public FloatingActionButton view;
    public static final FastOutLinearInInterpolator ELEVATION_ANIM_INTERPOLATOR = AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
    public static final int SHOW_ANIM_DURATION_ATTR = R.attr.motionDurationLong2;
    public static final int SHOW_ANIM_EASING_ATTR = R.attr.motionEasingEmphasizedInterpolator;
    public static final int HIDE_ANIM_DURATION_ATTR = R.attr.motionDurationMedium1;
    public static final int HIDE_ANIM_EASING_ATTR = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] PRESSED_ENABLED_STATE_SET = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] HOVERED_FOCUSED_ENABLED_STATE_SET = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] FOCUSED_ENABLED_STATE_SET = {android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] HOVERED_ENABLED_STATE_SET = {android.R.attr.state_hovered, android.R.attr.state_enabled};
    public static final int[] ENABLED_STATE_SET = {android.R.attr.state_enabled};
    public static final int[] EMPTY_STATE_SET = new int[0];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$3, reason: invalid class name */
    public final class AnonymousClass3 implements TypeEvaluator {
        public float[] tempEndValues;
        public Matrix tempMatrix;
        public float[] tempStartValues;
        public /* synthetic */ FloatingActionButtonImpl this$0;

        @Override // android.animation.TypeEvaluator
        public final Object evaluate(float f, Object obj, Object obj2) {
            this.this$0.imageMatrixScale = f;
            ((Matrix) obj).getValues(this.tempStartValues);
            ((Matrix) obj2).getValues(this.tempEndValues);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.tempEndValues;
                float f2 = fArr[i];
                float f3 = this.tempStartValues[i];
                fArr[i] = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f3, f, f3);
            }
            this.tempMatrix.setValues(this.tempEndValues);
            return this.tempMatrix;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AlwaysStatefulMaterialShapeDrawable extends MaterialShapeDrawable {
        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    public final void calculateImageMatrixFromScale(float f, Matrix matrix) {
        matrix.reset();
        if (this.view.getDrawable() == null || this.maxImageSize == 0) {
            return;
        }
        RectF rectF = this.tmpRectF1;
        RectF rectF2 = this.tmpRectF2;
        rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        float f2 = this.maxImageSize;
        rectF2.set(0.0f, 0.0f, f2, f2);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f3 = this.maxImageSize / 2.0f;
        matrix.postScale(f, f, f3, f3);
    }

    public final AnimatorSet createAnimator(MotionSpec motionSpec, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        FloatingActionButton floatingActionButton = this.view;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.ALPHA, f);
        motionSpec.getTiming("opacity").apply(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f2);
        motionSpec.getTiming(SurfaceAnimValueHolder.PROPERTY_SCALE).apply(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f2);
        motionSpec.getTiming(SurfaceAnimValueHolder.PROPERTY_SCALE).apply(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        calculateImageMatrixFromScale(f3, this.tmpMatrix);
        ImageMatrixProperty imageMatrixProperty = new ImageMatrixProperty(Matrix.class, "imageMatrixProperty");
        imageMatrixProperty.matrix = new Matrix();
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.tempStartValues = new float[9];
        anonymousClass3.tempEndValues = new float[9];
        anonymousClass3.tempMatrix = new Matrix();
        VarHandle.storeStoreFence();
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, imageMatrixProperty, anonymousClass3, new Matrix(this.tmpMatrix));
        motionSpec.getTiming("iconScale").apply(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet createDefaultAnimator(int i, int i2, float f, float f2, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.view;
        float alpha = floatingActionButton.getAlpha();
        float scaleX = floatingActionButton.getScaleX();
        float scaleY = floatingActionButton.getScaleY();
        float f4 = this.imageMatrixScale;
        Matrix matrix = new Matrix(this.tmpMatrix);
        FloatingActionButtonImpl$$ExternalSyntheticLambda0 floatingActionButtonImpl$$ExternalSyntheticLambda0 = new FloatingActionButtonImpl$$ExternalSyntheticLambda0();
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$0 = this;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$1 = alpha;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$2 = f;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$3 = scaleX;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$4 = f2;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$5 = scaleY;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$6 = f4;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$7 = f3;
        floatingActionButtonImpl$$ExternalSyntheticLambda0.f$8 = matrix;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(floatingActionButtonImpl$$ExternalSyntheticLambda0);
        arrayList.add(valueAnimatorOfFloat);
        AnimatorSetCompat.playTogether(animatorSet, arrayList);
        animatorSet.setDuration(MotionUtils.resolveThemeDuration(i, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1), floatingActionButton.getContext()));
        animatorSet.setInterpolator(MotionUtils.resolveThemeInterpolator(floatingActionButton.getContext(), i2, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet;
    }

    public final Animator createElevationAnimator(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.view;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(ELEVATION_ANIM_INTERPOLATOR);
        return animatorSet;
    }

    public final Drawable getContentBackground() {
        return this.contentBackground;
    }

    public float getElevation() {
        return this.view.getElevation();
    }

    public boolean getEnsureMinTouchTargetSize() {
        return this.ensureMinTouchTargetSize;
    }

    public final MotionSpec getHideMotionSpec() {
        return this.hideMotionSpec;
    }

    public float getHoveredFocusedTranslationZ() {
        return this.hoveredFocusedTranslationZ;
    }

    public float getPressedTranslationZ() {
        return this.pressedTranslationZ;
    }

    public final ShapeAppearanceModel getShapeAppearance() {
        return this.shapeAppearance;
    }

    public final MotionSpec getShowMotionSpec() {
        return this.showMotionSpec;
    }

    public int getTouchTargetPadding() {
        if (this.ensureMinTouchTargetSize) {
            return Math.max((this.minTouchTargetSize - this.view.getSizeDimension()) / 2, 0);
        }
        return 0;
    }

    public final void onElevationsChanged(float f, float f2, float f3) {
        FloatingActionButton floatingActionButton = this.view;
        if (floatingActionButton.getStateListAnimator() == this.stateListAnimator) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(PRESSED_ENABLED_STATE_SET, createElevationAnimator(f, f3));
            stateListAnimator.addState(HOVERED_FOCUSED_ENABLED_STATE_SET, createElevationAnimator(f, f2));
            stateListAnimator.addState(FOCUSED_ENABLED_STATE_SET, createElevationAnimator(f, f2));
            stateListAnimator.addState(HOVERED_ENABLED_STATE_SET, createElevationAnimator(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f).setDuration(0L));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(ELEVATION_ANIM_INTERPOLATOR);
            stateListAnimator.addState(ENABLED_STATE_SET, animatorSet);
            stateListAnimator.addState(EMPTY_STATE_SET, createElevationAnimator(0.0f, 0.0f));
            this.stateListAnimator = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (this.shadowViewDelegate.this$0.compatPadding || (this.ensureMinTouchTargetSize && floatingActionButton.getSizeDimension() < this.minTouchTargetSize)) {
            updatePadding();
        }
    }

    public final void onScaleChanged() {
        ArrayList arrayList = this.transformationCallbacks;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                FloatingActionButton.TransformationCallbackWrapper transformationCallbackWrapper = (FloatingActionButton.TransformationCallbackWrapper) obj;
                BottomAppBar.AnonymousClass2 anonymousClass2 = transformationCallbackWrapper.listener;
                FloatingActionButton floatingActionButton = transformationCallbackWrapper.this$0;
                anonymousClass2.getClass();
                BottomAppBar bottomAppBar = anonymousClass2.this$0;
                bottomAppBar.materialShapeDrawable.setInterpolation((floatingActionButton.getVisibility() == 0 && bottomAppBar.fabAnchorMode == 1) ? floatingActionButton.getScaleY() : 0.0f);
            }
        }
    }

    public final void onTranslationChanged() {
        ArrayList arrayList = this.transformationCallbacks;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                FloatingActionButton.TransformationCallbackWrapper transformationCallbackWrapper = (FloatingActionButton.TransformationCallbackWrapper) obj;
                BottomAppBar.AnonymousClass2 anonymousClass2 = transformationCallbackWrapper.listener;
                FloatingActionButton floatingActionButton = transformationCallbackWrapper.this$0;
                anonymousClass2.getClass();
                BottomAppBar bottomAppBar = anonymousClass2.this$0;
                if (bottomAppBar.fabAnchorMode == 1) {
                    float translationX = floatingActionButton.getTranslationX();
                    if (bottomAppBar.getTopEdgeTreatment().getHorizontalOffset() != translationX) {
                        bottomAppBar.getTopEdgeTreatment().setHorizontalOffset(translationX);
                        bottomAppBar.materialShapeDrawable.invalidateSelf();
                    }
                    float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                    if (bottomAppBar.getTopEdgeTreatment().getCradleVerticalOffset() != fMax) {
                        bottomAppBar.getTopEdgeTreatment().setCradleVerticalOffset(fMax);
                        bottomAppBar.materialShapeDrawable.invalidateSelf();
                    }
                    bottomAppBar.materialShapeDrawable.setInterpolation(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
                }
            }
        }
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        AlwaysStatefulMaterialShapeDrawable alwaysStatefulMaterialShapeDrawable = this.shapeDrawable;
        if (alwaysStatefulMaterialShapeDrawable != null) {
            alwaysStatefulMaterialShapeDrawable.setTintList(colorStateList);
        }
        BorderDrawable borderDrawable = this.borderDrawable;
        if (borderDrawable != null) {
            borderDrawable.setBorderTint(colorStateList);
        }
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        AlwaysStatefulMaterialShapeDrawable alwaysStatefulMaterialShapeDrawable = this.shapeDrawable;
        if (alwaysStatefulMaterialShapeDrawable != null) {
            alwaysStatefulMaterialShapeDrawable.setTintMode(mode);
        }
    }

    public final void setElevation(float f) {
        if (this.elevation != f) {
            this.elevation = f;
            onElevationsChanged(f, this.hoveredFocusedTranslationZ, this.pressedTranslationZ);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.ensureMinTouchTargetSize = z;
    }

    public final void setHideMotionSpec(MotionSpec motionSpec) {
        this.hideMotionSpec = motionSpec;
    }

    public final void setHoveredFocusedTranslationZ(float f) {
        if (this.hoveredFocusedTranslationZ != f) {
            this.hoveredFocusedTranslationZ = f;
            onElevationsChanged(this.elevation, f, this.pressedTranslationZ);
        }
    }

    public final void setImageMatrixScale(float f) {
        this.imageMatrixScale = f;
        Matrix matrix = this.tmpMatrix;
        calculateImageMatrixFromScale(f, matrix);
        this.view.setImageMatrix(matrix);
    }

    public final void setMaxImageSize(int i) {
        if (this.maxImageSize != i) {
            this.maxImageSize = i;
            setImageMatrixScale(this.imageMatrixScale);
        }
    }

    public void setMinTouchTargetSize(int i) {
        this.minTouchTargetSize = i;
    }

    public final void setPressedTranslationZ(float f) {
        if (this.pressedTranslationZ != f) {
            this.pressedTranslationZ = f;
            onElevationsChanged(this.elevation, this.hoveredFocusedTranslationZ, f);
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        Drawable drawable = this.rippleDrawable;
        Drawable drawable2 = this.rippleDrawable;
        if (drawable != null) {
            ((RippleDrawable) drawable2).setColor(RippleUtils.sanitizeRippleDrawableColor(colorStateList));
        } else if (drawable2 != null) {
            drawable2.setTintList(RippleUtils.sanitizeRippleDrawableColor(colorStateList));
        }
    }

    public void setShadowPaddingEnabled(boolean z) {
        this.shadowPaddingEnabled = z;
        updatePadding();
    }

    public final void setShapeAppearance(ShapeAppearanceModel shapeAppearanceModel) {
        this.shapeAppearance = shapeAppearanceModel;
        AlwaysStatefulMaterialShapeDrawable alwaysStatefulMaterialShapeDrawable = this.shapeDrawable;
        if (alwaysStatefulMaterialShapeDrawable != null) {
            alwaysStatefulMaterialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        Object obj = this.rippleDrawable;
        if (obj instanceof Shapeable) {
            ((Shapeable) obj).setShapeAppearanceModel(shapeAppearanceModel);
        }
        BorderDrawable borderDrawable = this.borderDrawable;
        if (borderDrawable != null) {
            borderDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
    }

    public final void setShowMotionSpec(MotionSpec motionSpec) {
        this.showMotionSpec = motionSpec;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePadding() {
        /*
            r9 = this;
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r9.view
            android.graphics.Rect r1 = r9.tmpRect
            com.google.android.material.floatingactionbutton.FloatingActionButton$ShadowDelegateImpl r2 = r9.shadowViewDelegate
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = r2.this$0
            boolean r3 = r3.compatPadding
            if (r3 == 0) goto L38
            int r3 = r9.getTouchTargetPadding()
            boolean r4 = r9.shadowPaddingEnabled
            if (r4 == 0) goto L1c
            float r4 = r9.getElevation()
            float r5 = r9.pressedTranslationZ
            float r4 = r4 + r5
            goto L1d
        L1c:
            r4 = 0
        L1d:
            double r5 = (double) r4
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            int r5 = java.lang.Math.max(r3, r5)
            r6 = 1069547520(0x3fc00000, float:1.5)
            float r4 = r4 * r6
            double r6 = (double) r4
            double r6 = java.lang.Math.ceil(r6)
            int r4 = (int) r6
            int r3 = java.lang.Math.max(r3, r4)
            r1.set(r5, r3, r5, r3)
            goto L53
        L38:
            boolean r3 = r9.ensureMinTouchTargetSize
            if (r3 == 0) goto L4f
            int r3 = r0.getSizeDimension()
            int r4 = r9.minTouchTargetSize
            if (r3 >= r4) goto L4f
            int r3 = r0.getSizeDimension()
            int r4 = r4 - r3
            int r4 = r4 / 2
            r1.set(r4, r4, r4, r4)
            goto L53
        L4f:
            r3 = 0
            r1.set(r3, r3, r3, r3)
        L53:
            android.graphics.drawable.Drawable r3 = r9.contentBackground
            java.lang.String r4 = "Didn't initialize content background"
            androidx.core.util.Preconditions.checkNotNull(r3, r4)
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = r2.this$0
            boolean r3 = r3.compatPadding
            if (r3 != 0) goto L73
            boolean r3 = r9.ensureMinTouchTargetSize
            if (r3 == 0) goto L6d
            int r0 = r0.getSizeDimension()
            int r3 = r9.minTouchTargetSize
            if (r0 >= r3) goto L6d
            goto L73
        L6d:
            android.graphics.drawable.Drawable r9 = r9.contentBackground
            r2.setBackgroundDrawable(r9)
            goto L85
        L73:
            android.graphics.drawable.InsetDrawable r3 = new android.graphics.drawable.InsetDrawable
            android.graphics.drawable.Drawable r4 = r9.contentBackground
            int r5 = r1.left
            int r6 = r1.top
            int r7 = r1.right
            int r8 = r1.bottom
            r3.<init>(r4, r5, r6, r7, r8)
            r2.setBackgroundDrawable(r3)
        L85:
            int r9 = r1.left
            int r0 = r1.top
            int r3 = r1.right
            int r1 = r1.bottom
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = r2.this$0
            android.graphics.Rect r4 = r2.shadowPadding
            r4.set(r9, r0, r3, r1)
            int r4 = r2.imagePadding
            int r9 = r9 + r4
            int r0 = r0 + r4
            int r3 = r3 + r4
            int r1 = r1 + r4
            r2.setPadding(r9, r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.updatePadding():void");
    }
}
