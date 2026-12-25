package com.android.systemui.navigationbar.gestural;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.MathUtils;
import android.view.View;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.navigationbar.gestural.BackPanelController;
import com.android.systemui.navigationbar.gestural.EdgePanelParams;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BackPanel extends View {
    private final Set<AnimatedFloat> allAnimatedFloat;
    private AnimatedFloat arrowAlpha;
    private Paint arrowBackgroundPaint;
    private RectF arrowBackgroundRect;
    private AnimatedFloat arrowHeight;
    private AnimatedFloat arrowLength;
    private final Paint arrowPaint;
    private final Path arrowPath;
    public boolean arrowsPointLeft;
    private final AnimatedFloat backgroundAlpha;
    private final AnimatedFloat backgroundEdgeCornerRadius;
    private final AnimatedFloat backgroundFarCornerRadius;
    private final AnimatedFloat backgroundHeight;
    private final AnimatedFloat backgroundWidth;
    private Function1 drawDebugInfo;
    private AnimatedFloat horizontalTranslation;
    public boolean isLeftPanel;
    private final LatencyTracker latencyTracker;
    private AnimatedFloat scale;
    private final AnimatedFloat scalePivotX;
    public boolean trackingBackArrowLatency;
    private AnimatedFloat verticalTranslation;

    public BackPanel(Context context, LatencyTracker latencyTracker) {
        super(context);
        this.latencyTracker = latencyTracker;
        this.arrowPath = new Path();
        Paint paint = new Paint();
        this.arrowPaint = paint;
        this.arrowBackgroundRect = new RectF();
        this.arrowBackgroundPaint = new Paint();
        Float fValueOf = Float.valueOf(1.0f);
        Float f = null;
        int i = 12;
        this.arrowLength = new AnimatedFloat(this, "arrowLength", fValueOf, f, i);
        this.arrowHeight = new AnimatedFloat(this, "arrowHeight", Float.valueOf(0.1f), f, i);
        Float fValueOf2 = Float.valueOf(0.0f);
        int i2 = 8;
        AnimatedFloat animatedFloat = new AnimatedFloat(this, "backgroundWidth", fValueOf, fValueOf2, i2);
        this.backgroundWidth = animatedFloat;
        this.backgroundHeight = new AnimatedFloat(this, "backgroundHeight", fValueOf, fValueOf2, i2);
        Float f2 = null;
        int i3 = 14;
        Float f3 = null;
        AnimatedFloat animatedFloat2 = new AnimatedFloat(this, "backgroundEdgeCornerRadius", f3, f2, i3);
        this.backgroundEdgeCornerRadius = animatedFloat2;
        AnimatedFloat animatedFloat3 = new AnimatedFloat(this, "backgroundFarCornerRadius", f3, f2, i3);
        this.backgroundFarCornerRadius = animatedFloat3;
        int i4 = 8;
        this.scale = new AnimatedFloat(this, SurfaceAnimValueHolder.PROPERTY_SCALE, Float.valueOf(0.002f), fValueOf2, i4);
        AnimatedFloat animatedFloat4 = new AnimatedFloat(this, "scalePivotX", fValueOf, Float.valueOf(animatedFloat.getPos() / 2.0f), i4);
        this.scalePivotX = animatedFloat4;
        this.horizontalTranslation = new AnimatedFloat(this, "horizontalTranslation", (Float) null, (Float) null, 14);
        Float fValueOf3 = Float.valueOf(0.00390625f);
        this.arrowAlpha = new AnimatedFloat("arrowAlpha", fValueOf3, fValueOf2, fValueOf);
        AnimatedFloat animatedFloat5 = new AnimatedFloat("backgroundAlpha", fValueOf3, fValueOf2, fValueOf);
        this.backgroundAlpha = animatedFloat5;
        this.allAnimatedFloat = SetsKt__SetsKt.setOf((Object[]) new AnimatedFloat[]{this.arrowLength, this.arrowHeight, animatedFloat, animatedFloat2, animatedFloat3, animatedFloat4, this.scale, this.horizontalTranslation, this.arrowAlpha, animatedFloat5});
        this.verticalTranslation = new AnimatedFloat(this, "verticalTranslation", (Float) null, (Float) null, 14);
        setVisibility(8);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint2 = this.arrowBackgroundPaint;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public static /* synthetic */ void setSpring$default(BackPanel backPanel, SpringForce springForce, SpringForce springForce2, SpringForce springForce3, SpringForce springForce4, SpringForce springForce5, SpringForce springForce6, SpringForce springForce7, SpringForce springForce8, SpringForce springForce9, SpringForce springForce10, int i) {
        if ((i & 1) != 0) {
            springForce = null;
        }
        if ((i & 2) != 0) {
            springForce2 = null;
        }
        if ((i & 4) != 0) {
            springForce3 = null;
        }
        if ((i & 8) != 0) {
            springForce4 = null;
        }
        if ((i & 16) != 0) {
            springForce5 = null;
        }
        if ((i & 64) != 0) {
            springForce6 = null;
        }
        if ((i & 128) != 0) {
            springForce7 = null;
        }
        if ((i & 256) != 0) {
            springForce8 = null;
        }
        if ((i & 512) != 0) {
            springForce9 = null;
        }
        SpringForce springForce11 = (i & 1024) != 0 ? null : springForce10;
        backPanel.setSpring(springForce, springForce2, springForce3, springForce4, springForce5, null, springForce6, springForce7, springForce8, springForce9, springForce11);
    }

    public final boolean addAnimationEndListener(AnimatedFloat animatedFloat, BackPanelController.DelayedOnAnimationEndListener delayedOnAnimationEndListener) {
        if (animatedFloat.isRunning()) {
            animatedFloat.addEndListener(delayedOnAnimationEndListener);
            return true;
        }
        delayedOnAnimationEndListener.run$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        return false;
    }

    public final void animateVertically(float f) {
        AnimatedFloat.stretchTo$default(this.verticalTranslation, f, null, 6);
    }

    public final void cancelAnimations() {
        Iterator<T> it = this.allAnimatedFloat.iterator();
        while (it.hasNext()) {
            ((AnimatedFloat) it.next()).cancel();
        }
    }

    public final AnimatedFloat getArrowAlpha() {
        return this.arrowAlpha;
    }

    public final AnimatedFloat getArrowHeight() {
        return this.arrowHeight;
    }

    public final boolean getArrowsPointLeft() {
        return this.arrowsPointLeft;
    }

    public final AnimatedFloat getBackgroundAlpha() {
        return this.backgroundAlpha;
    }

    public final AnimatedFloat getBackgroundEdgeCornerRadius() {
        return this.backgroundEdgeCornerRadius;
    }

    public final AnimatedFloat getBackgroundFarCornerRadius() {
        return this.backgroundFarCornerRadius;
    }

    public final AnimatedFloat getBackgroundHeight() {
        return this.backgroundHeight;
    }

    public final AnimatedFloat getBackgroundWidth() {
        return this.backgroundWidth;
    }

    public final Function1 getDrawDebugInfo() {
        return this.drawDebugInfo;
    }

    public final AnimatedFloat getHorizontalTranslation() {
        return this.horizontalTranslation;
    }

    public final AnimatedFloat getScale() {
        return this.scale;
    }

    public final AnimatedFloat getScalePivotX() {
        return this.scalePivotX;
    }

    public final AnimatedFloat getVerticalTranslation() {
        return this.verticalTranslation;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float pos = this.backgroundEdgeCornerRadius.getPos();
        float pos2 = this.backgroundFarCornerRadius.getPos();
        float pos3 = this.backgroundHeight.getPos() / 2.0f;
        int width = getWidth();
        float pos4 = this.backgroundWidth.getPos();
        float pos5 = this.scalePivotX.getPos();
        canvas.save();
        if (!this.isLeftPanel) {
            canvas.scale(-1.0f, 1.0f, width / 2.0f, 0.0f);
        }
        canvas.translate(this.horizontalTranslation.getPos(), this.verticalTranslation.getPos() + (getHeight() * 0.5f));
        canvas.scale(this.scale.getPos(), this.scale.getPos(), pos5, 0.0f);
        RectF rectF = this.arrowBackgroundRect;
        rectF.left = 0.0f;
        rectF.top = -pos3;
        rectF.right = pos4;
        rectF.bottom = pos3;
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{pos, pos, pos2, pos2, pos2, pos2, pos, pos}, Path.Direction.CW);
        Paint paint = this.arrowBackgroundPaint;
        paint.setAlpha((int) (this.backgroundAlpha.getPos() * 255.0f));
        canvas.drawPath(path, paint);
        float pos6 = this.arrowLength.getPos();
        float pos7 = this.arrowHeight.getPos();
        canvas.translate((pos4 - pos6) / 2.0f, 0.0f);
        if (!(this.arrowsPointLeft ^ this.isLeftPanel)) {
            canvas.scale(-1.0f, 1.0f, 0.0f, 0.0f);
            canvas.translate(-pos6, 0.0f);
        }
        this.arrowPath.reset();
        float f = -pos7;
        this.arrowPath.moveTo(pos6, f);
        this.arrowPath.lineTo(0.0f, 0.0f);
        this.arrowPath.lineTo(pos6, pos7);
        this.arrowPath.moveTo(pos6, f);
        Path path2 = this.arrowPath;
        Paint paint2 = this.arrowPaint;
        paint2.setAlpha((int) (MathUtils.min(this.arrowAlpha.getPos(), this.backgroundAlpha.getPos()) * 255.0f));
        canvas.drawPath(path2, paint2);
        canvas.restore();
        if (this.trackingBackArrowLatency) {
            this.latencyTracker.onActionEnd(15);
            this.trackingBackArrowLatency = false;
        }
    }

    public final void popArrowAlpha(float f, SpringForce springForce) {
        this.arrowAlpha.stretchTo(0.0f, Float.valueOf(f), springForce);
    }

    public final void popOffEdge(float f) {
        AnimatedFloat.stretchTo$default(this.scale, 0.0f, Float.valueOf((-0.8f) * f), 4);
        AnimatedFloat.stretchTo$default(this.horizontalTranslation, 0.0f, Float.valueOf(f * 200.0f), 4);
    }

    public final void popScale(float f) {
        this.scalePivotX.snapTo(this.backgroundWidth.getPos() / 2.0f);
        AnimatedFloat.stretchTo$default(this.scale, 0.0f, Float.valueOf(f), 4);
    }

    public final void resetStretch() {
        this.backgroundAlpha.snapTo(1.0f);
        this.verticalTranslation.snapTo(0.0f);
        this.scale.snapTo(1.0f);
        this.horizontalTranslation.snapToRestingPosition();
        this.arrowLength.snapToRestingPosition();
        this.arrowHeight.snapToRestingPosition();
        this.arrowAlpha.snapToRestingPosition();
        this.backgroundWidth.snapToRestingPosition();
        this.backgroundHeight.snapToRestingPosition();
        this.backgroundEdgeCornerRadius.snapToRestingPosition();
        this.backgroundFarCornerRadius.snapToRestingPosition();
    }

    public final void setArrowAlpha(AnimatedFloat animatedFloat) {
        this.arrowAlpha = animatedFloat;
    }

    public final void setArrowHeight(AnimatedFloat animatedFloat) {
        this.arrowHeight = animatedFloat;
    }

    public final void setArrowsPointLeft(boolean z) {
        if (this.arrowsPointLeft != z) {
            invalidate();
            this.arrowsPointLeft = z;
        }
    }

    public final void setDrawDebugInfo(Function1 function1) {
    }

    public final void setHorizontalTranslation(AnimatedFloat animatedFloat) {
        this.horizontalTranslation = animatedFloat;
    }

    public final void setLeftPanel(boolean z) {
        this.isLeftPanel = z;
    }

    public final void setRestingDimens$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(EdgePanelParams.BackIndicatorDimens backIndicatorDimens, boolean z) {
        this.horizontalTranslation.updateRestingPosition(backIndicatorDimens.getHorizontalTranslation(), true);
        this.scale.updateRestingPosition(Float.valueOf(backIndicatorDimens.getScale()), true);
        this.backgroundAlpha.updateRestingPosition(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getAlpha()), true);
        this.arrowAlpha.updateRestingPosition(Float.valueOf(backIndicatorDimens.getArrowDimens().getAlpha()), z);
        this.arrowLength.updateRestingPosition(backIndicatorDimens.getArrowDimens().getLength(), z);
        this.arrowHeight.updateRestingPosition(backIndicatorDimens.getArrowDimens().getHeight(), z);
        this.scalePivotX.updateRestingPosition(backIndicatorDimens.getScalePivotX(), z);
        this.backgroundWidth.updateRestingPosition(backIndicatorDimens.getBackgroundDimens().getWidth(), z);
        this.backgroundHeight.updateRestingPosition(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getHeight()), z);
        this.backgroundEdgeCornerRadius.updateRestingPosition(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getEdgeCornerRadius()), z);
        this.backgroundFarCornerRadius.updateRestingPosition(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getFarCornerRadius()), z);
    }

    public final void setScale(AnimatedFloat animatedFloat) {
        this.scale = animatedFloat;
    }

    public final void setSpring(SpringForce springForce, SpringForce springForce2, SpringForce springForce3, SpringForce springForce4, SpringForce springForce5, SpringForce springForce6, SpringForce springForce7, SpringForce springForce8, SpringForce springForce9, SpringForce springForce10, SpringForce springForce11) {
        if (springForce4 != null) {
            this.arrowLength.setSpring(springForce4);
        }
        if (springForce5 != null) {
            this.arrowHeight.setSpring(springForce5);
        }
        if (springForce6 != null) {
            this.arrowAlpha.setSpring(springForce6);
        }
        if (springForce7 != null) {
            this.backgroundAlpha.setSpring(springForce7);
        }
        if (springForce8 != null) {
            this.backgroundFarCornerRadius.setSpring(springForce8);
        }
        if (springForce9 != null) {
            this.backgroundEdgeCornerRadius.setSpring(springForce9);
        }
        if (springForce3 != null) {
            this.scale.setSpring(springForce3);
        }
        if (springForce10 != null) {
            this.backgroundWidth.setSpring(springForce10);
        }
        if (springForce11 != null) {
            this.backgroundHeight.setSpring(springForce11);
        }
        if (springForce != null) {
            this.horizontalTranslation.setSpring(springForce);
        }
        if (springForce2 != null) {
            this.verticalTranslation.setSpring(springForce2);
        }
    }

    public final void setStretch(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, EdgePanelParams.BackIndicatorDimens backIndicatorDimens) {
        this.horizontalTranslation.stretchBy(backIndicatorDimens.getHorizontalTranslation(), f);
        this.arrowLength.stretchBy(backIndicatorDimens.getArrowDimens().getLength(), f2);
        this.arrowHeight.stretchBy(backIndicatorDimens.getArrowDimens().getHeight(), f2);
        this.arrowAlpha.stretchBy(Float.valueOf(backIndicatorDimens.getArrowDimens().getAlpha()), f3);
        this.backgroundAlpha.stretchBy(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getAlpha()), f4);
        this.backgroundWidth.stretchBy(backIndicatorDimens.getBackgroundDimens().getWidth(), f5);
        this.backgroundHeight.stretchBy(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getHeight()), f6);
        this.backgroundEdgeCornerRadius.stretchBy(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getEdgeCornerRadius()), f7);
        this.backgroundFarCornerRadius.stretchBy(Float.valueOf(backIndicatorDimens.getBackgroundDimens().getFarCornerRadius()), f8);
    }

    public final void setVerticalTranslation(AnimatedFloat animatedFloat) {
        this.verticalTranslation = animatedFloat;
    }

    public final void startTrackingShowBackArrowLatency() {
        this.latencyTracker.onActionStart(15);
        this.trackingBackArrowLatency = true;
    }

    public final void updateArrowPaint$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(float f) {
        this.arrowPaint.setStrokeWidth(f);
        boolean z = (getResources().getConfiguration().uiMode & 48) == 32;
        this.arrowPaint.setColor(getContext().getColor(z ? R.color.primary_text_disable_only_material_light : R.color.primary_text_focused_holo_dark));
        this.arrowBackgroundPaint.setColor(getContext().getColor(z ? R.color.red : R.color.resolver_profile_tab_selected_bg));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimatedFloat {
        private final SpringAnimation animation;
        private final Float maximumValue;
        private final Float minimumValue;
        private final Float minimumVisibleChange;
        public float pos;
        public float restingPosition;

        public AnimatedFloat(String str, Float f, Float f2, Float f3) {
            this.minimumVisibleChange = f;
            this.minimumValue = f2;
            this.maximumValue = f3;
            SpringAnimation springAnimation = new SpringAnimation(new BackPanel$AnimatedFloat$floatProp$1(str), this);
            springAnimation.setSpring(new SpringForce());
            if (f2 != null) {
            }
            if (f3 != null) {
            }
            if (f != null) {
                springAnimation.setMinimumVisibleChange(f.floatValue());
            }
            this.animation = springAnimation;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setPos(float f) {
            if (this.pos == f) {
                return;
            }
            this.pos = f;
            BackPanel.this.invalidate();
        }

        public static /* synthetic */ void stretchTo$default(AnimatedFloat animatedFloat, float f, Float f2, int i) {
            if ((i & 2) != 0) {
                f2 = null;
            }
            animatedFloat.stretchTo(f, f2, null);
        }

        public final void addEndListener(BackPanelController.DelayedOnAnimationEndListener delayedOnAnimationEndListener) {
            this.animation.addEndListener(delayedOnAnimationEndListener);
        }

        public final void cancel() {
            this.animation.cancel();
        }

        public final float getPos() {
            return this.pos;
        }

        public final SpringForce getSpring() {
            return this.animation.getSpring();
        }

        public final boolean isRunning() {
            return this.animation.mRunning;
        }

        public final void setSpring(SpringForce springForce) {
            this.animation.cancel();
            this.animation.setSpring(springForce);
        }

        public final void snapTo(float f) {
            this.animation.cancel();
            this.restingPosition = f;
            this.animation.getSpring().setFinalPosition(f);
            setPos(f);
        }

        public final void snapToRestingPosition() {
            snapTo(this.restingPosition);
        }

        public final void stretchBy(Float f, float f2) {
            float fFloatValue = f != null ? f.floatValue() : 0.0f;
            float f3 = this.restingPosition;
            this.animation.animateToFinalPosition(f3 + ((fFloatValue - f3) * f2));
        }

        public final void stretchTo(float f, Float f2, SpringForce springForce) {
            SpringAnimation springAnimation = this.animation;
            if (f2 != null) {
                float fFloatValue = f2.floatValue();
                springAnimation.cancel();
            }
            if (springForce != null) {
                springAnimation.setSpring(springForce);
            }
            springAnimation.animateToFinalPosition(this.restingPosition + f);
        }

        public final void updateRestingPosition(Float f, boolean z) {
            if (f == null) {
                return;
            }
            float fFloatValue = f.floatValue();
            this.restingPosition = fFloatValue;
            if (z) {
                this.animation.animateToFinalPosition(fFloatValue);
            } else {
                snapTo(fFloatValue);
            }
        }

        public /* synthetic */ AnimatedFloat(BackPanel backPanel, String str, Float f, Float f2, int i) {
            this(str, (i & 2) != 0 ? null : f, (i & 4) != 0 ? null : f2, (Float) null);
        }
    }
}
