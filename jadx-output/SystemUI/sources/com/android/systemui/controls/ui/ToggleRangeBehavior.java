package com.android.systemui.controls.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.RangeTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.service.controls.templates.ToggleRangeTemplate;
import android.util.Log;
import android.util.MathUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import com.android.systemui.controls.ui.ControlViewHolder;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.IllegalFormatException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ToggleRangeBehavior implements Behavior {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_FORMAT = "%.1f";
    public Drawable clipLayer;
    public int colorOffset;
    public Context context;
    public Control control;
    public ControlViewHolder cvh;
    public boolean isChecked;
    public boolean isToggleable;
    private ValueAnimator rangeAnimator;
    public RangeTemplate rangeTemplate;
    public String templateId;
    private CharSequence currentStatusText = "";
    private String currentRangeValue = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ToggleRangeGestureListener extends GestureDetector.SimpleOnGestureListener {
        public boolean isDragging;
        private final View v;

        public ToggleRangeGestureListener(View view) {
            this.v = view;
        }

        public final View getV() {
            return this.v;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (this.isDragging) {
                return;
            }
            ToggleRangeBehavior.this.getCvh().getControlActionCoordinator().longPress(ToggleRangeBehavior.this.getCvh());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) throws Resources.NotFoundException {
            if (!this.isDragging) {
                this.v.getParent().requestDisallowInterceptTouchEvent(true);
                ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
                toggleRangeBehavior.getCvh().setUserInteractionInProgress(true);
                toggleRangeBehavior.getCvh().setStatusTextSize(toggleRangeBehavior.getContext().getResources().getDimensionPixelSize(R.dimen.control_status_expanded));
                this.isDragging = true;
            }
            int width = (int) (((-f) / this.v.getWidth()) * 10000.0f);
            ToggleRangeBehavior toggleRangeBehavior2 = ToggleRangeBehavior.this;
            toggleRangeBehavior2.updateRange(toggleRangeBehavior2.getClipLayer().getLevel() + width, true, true);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
            if (!toggleRangeBehavior.isToggleable) {
                return false;
            }
            toggleRangeBehavior.getCvh().getControlActionCoordinator().toggle(ToggleRangeBehavior.this.getCvh(), ToggleRangeBehavior.this.getTemplateId(), ToggleRangeBehavior.this.isChecked);
            return true;
        }

        public final void setDragging(boolean z) {
            this.isDragging = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ToggleRangeBehavior$initialize$1, reason: invalid class name and case insensitive filesystem */
    public final class ViewOnTouchListenerC13111 implements View.OnTouchListener {
        public /* synthetic */ GestureDetector $gestureDetector;
        public /* synthetic */ ToggleRangeGestureListener $gestureListener;
        public /* synthetic */ ToggleRangeBehavior this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (!this.$gestureDetector.onTouchEvent(motionEvent) && motionEvent.getAction() == 1 && this.$gestureListener.isDragging) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.$gestureListener.setDragging(false);
                this.this$0.endUpdateRange();
            }
            return false;
        }
    }

    private final void setup(RangeTemplate rangeTemplate) {
        setRangeTemplate(rangeTemplate);
        this.isChecked = !(getRangeTemplate().getCurrentValue() == getRangeTemplate().getMinValue());
    }

    private final boolean setupTemplate(ControlTemplate controlTemplate) {
        if (controlTemplate instanceof ToggleRangeTemplate) {
            setup((ToggleRangeTemplate) controlTemplate);
            return true;
        }
        if (controlTemplate instanceof RangeTemplate) {
            setup((RangeTemplate) controlTemplate);
            return true;
        }
        if (controlTemplate instanceof TemperatureControlTemplate) {
            return setupTemplate(((TemperatureControlTemplate) controlTemplate).getTemplate());
        }
        Log.e("ControlsUiController", "Unsupported template type: " + controlTemplate);
        return false;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void bind(ControlWithState controlWithState, int i) throws Resources.NotFoundException {
        Control control = controlWithState.getControl();
        control.getClass();
        setControl(control);
        this.colorOffset = i;
        this.currentStatusText = getControl().getStatusText();
        getCvh().getLayout().setOnLongClickListener(null);
        setClipLayer(((LayerDrawable) getCvh().getLayout().getBackground()).findDrawableByLayerId(R.id.clip_layer));
        ControlTemplate controlTemplate = getControl().getControlTemplate();
        if (setupTemplate(controlTemplate)) {
            setTemplateId(controlTemplate.getTemplateId());
            updateRange((int) MathUtils.constrainedMap(0.0f, 10000.0f, getRangeTemplate().getMinValue(), getRangeTemplate().getMaxValue(), getRangeTemplate().getCurrentValue()), this.isChecked, false);
            getCvh().applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(i, this.isChecked, true);
            getCvh().getLayout().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.controls.ui.ToggleRangeBehavior.bind.1
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    float fLevelToRangeValue = ToggleRangeBehavior.this.levelToRangeValue(0);
                    ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
                    float fLevelToRangeValue2 = toggleRangeBehavior.levelToRangeValue(toggleRangeBehavior.getClipLayer().getLevel());
                    float fLevelToRangeValue3 = ToggleRangeBehavior.this.levelToRangeValue(StageCoordinatorExt.MIRAGE_ID_BASE);
                    double stepValue = ToggleRangeBehavior.this.getRangeTemplate().getStepValue();
                    int i2 = (stepValue == Math.floor(stepValue) ? 1 : 0) ^ 1;
                    if (ToggleRangeBehavior.this.isChecked) {
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(i2, fLevelToRangeValue, fLevelToRangeValue3, fLevelToRangeValue2));
                    }
                    accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
                }

                @Override // android.view.View.AccessibilityDelegate
                public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                    return true;
                }

                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) throws Resources.NotFoundException {
                    if (i2 == 16) {
                        ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
                        if (toggleRangeBehavior.isToggleable) {
                            toggleRangeBehavior.getCvh().getControlActionCoordinator().toggle(ToggleRangeBehavior.this.getCvh(), ToggleRangeBehavior.this.getTemplateId(), ToggleRangeBehavior.this.isChecked);
                            return true;
                        }
                    } else {
                        if (i2 == 32) {
                            ToggleRangeBehavior.this.getCvh().getControlActionCoordinator().longPress(ToggleRangeBehavior.this.getCvh());
                            return true;
                        }
                        if (i2 == AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS.getId() && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                            float f = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                            ToggleRangeBehavior toggleRangeBehavior2 = ToggleRangeBehavior.this;
                            int iConstrainedMap = (int) MathUtils.constrainedMap(0.0f, 10000.0f, toggleRangeBehavior2.getRangeTemplate().getMinValue(), toggleRangeBehavior2.getRangeTemplate().getMaxValue(), f);
                            ToggleRangeBehavior toggleRangeBehavior3 = ToggleRangeBehavior.this;
                            toggleRangeBehavior3.updateRange(iConstrainedMap, toggleRangeBehavior3.isChecked, true);
                            ToggleRangeBehavior.this.endUpdateRange();
                            return true;
                        }
                    }
                    return super.performAccessibilityAction(view, i2, bundle);
                }
            });
        }
    }

    public final void endUpdateRange() {
        getCvh().setStatusTextSize(getContext().getResources().getDimensionPixelSize(R.dimen.control_status_normal));
        ControlViewHolder cvh = getCvh();
        CharSequence charSequence = this.currentStatusText;
        cvh.setStatusText(((Object) charSequence) + " " + this.currentRangeValue, true);
        getCvh().getControlActionCoordinator().setValue(getCvh(), getRangeTemplate().getTemplateId(), findNearestStep(levelToRangeValue(getClipLayer().getLevel())));
        getCvh().setUserInteractionInProgress(false);
    }

    public final float findNearestStep(float f) {
        float minValue = getRangeTemplate().getMinValue();
        float f2 = Float.MAX_VALUE;
        while (minValue <= getRangeTemplate().getMaxValue()) {
            float fAbs = Math.abs(f - minValue);
            if (fAbs >= f2) {
                return minValue - getRangeTemplate().getStepValue();
            }
            minValue += getRangeTemplate().getStepValue();
            f2 = fAbs;
        }
        return getRangeTemplate().getMaxValue();
    }

    public final String format(float f, String str, String str2) {
        try {
            return String.format(str, Arrays.copyOf(new Object[]{Float.valueOf(findNearestStep(f))}, 1));
        } catch (IllegalFormatException e) {
            Log.w("ControlsUiController", "Illegal format in range template", e);
            return str2.equals("") ? "" : this.format(f, str2, "");
        }
    }

    public final Drawable getClipLayer() {
        Drawable drawable = this.clipLayer;
        if (drawable != null) {
            return drawable;
        }
        return null;
    }

    public final int getColorOffset() {
        return this.colorOffset;
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        return null;
    }

    public final Control getControl() {
        Control control = this.control;
        if (control != null) {
            return control;
        }
        return null;
    }

    public final String getCurrentRangeValue() {
        return this.currentRangeValue;
    }

    public final CharSequence getCurrentStatusText() {
        return this.currentStatusText;
    }

    public final ControlViewHolder getCvh() {
        ControlViewHolder controlViewHolder = this.cvh;
        if (controlViewHolder != null) {
            return controlViewHolder;
        }
        return null;
    }

    public final RangeTemplate getRangeTemplate() {
        RangeTemplate rangeTemplate = this.rangeTemplate;
        if (rangeTemplate != null) {
            return rangeTemplate;
        }
        return null;
    }

    public final String getTemplateId() {
        String str = this.templateId;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public void initialize(ControlViewHolder controlViewHolder) {
        setCvh(controlViewHolder);
        setContext(controlViewHolder.getContext());
        ToggleRangeGestureListener toggleRangeGestureListener = new ToggleRangeGestureListener(controlViewHolder.getLayout());
        GestureDetector gestureDetector = new GestureDetector(getContext(), toggleRangeGestureListener);
        ViewGroup layout = controlViewHolder.getLayout();
        ViewOnTouchListenerC13111 viewOnTouchListenerC13111 = new ViewOnTouchListenerC13111();
        viewOnTouchListenerC13111.$gestureDetector = gestureDetector;
        viewOnTouchListenerC13111.$gestureListener = toggleRangeGestureListener;
        viewOnTouchListenerC13111.this$0 = this;
        VarHandle.storeStoreFence();
        layout.setOnTouchListener(viewOnTouchListenerC13111);
    }

    public final float levelToRangeValue(int i) {
        return MathUtils.constrainedMap(getRangeTemplate().getMinValue(), getRangeTemplate().getMaxValue(), 0.0f, 10000.0f, i);
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void setClipLayer(Drawable drawable) {
        this.clipLayer = drawable;
    }

    public final void setColorOffset(int i) {
        this.colorOffset = i;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setControl(Control control) {
        this.control = control;
    }

    public final void setCurrentRangeValue(String str) {
        this.currentRangeValue = str;
    }

    public final void setCurrentStatusText(CharSequence charSequence) {
        this.currentStatusText = charSequence;
    }

    public final void setCvh(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
    }

    public final void setRangeTemplate(RangeTemplate rangeTemplate) {
        this.rangeTemplate = rangeTemplate;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setToggleable(boolean z) {
        this.isToggleable = z;
    }

    public final void updateRange(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        int iMax = Math.max(0, Math.min(StageCoordinatorExt.MIRAGE_ID_BASE, i));
        if (getClipLayer().getLevel() == 0 && iMax > 0) {
            getCvh().applyRenderInfo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.colorOffset, z, false);
        }
        ValueAnimator valueAnimator = this.rangeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            boolean z3 = iMax == 0 || iMax == 10000;
            if (getClipLayer().getLevel() != iMax) {
                getCvh().getControlActionCoordinator().drag(getCvh(), z3);
                getClipLayer().setLevel(iMax);
            }
        } else if (iMax != getClipLayer().getLevel()) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getCvh().getClipLayer().getLevel(), iMax);
            ToggleRangeBehavior$updateRange$1$1 toggleRangeBehavior$updateRange$1$1 = new ToggleRangeBehavior$updateRange$1$1();
            toggleRangeBehavior$updateRange$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(toggleRangeBehavior$updateRange$1$1);
            valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.controls.ui.ToggleRangeBehavior$updateRange$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.this$0.rangeAnimator = null;
                }
            });
            valueAnimatorOfInt.setDuration(700L);
            valueAnimatorOfInt.setInterpolator(Interpolators.CONTROL_STATE);
            valueAnimatorOfInt.start();
            this.rangeAnimator = valueAnimatorOfInt;
        }
        if (!z) {
            ControlViewHolder cvh = getCvh();
            CharSequence charSequence = this.currentStatusText;
            ControlViewHolder.Companion companion = ControlViewHolder.Companion;
            cvh.setStatusText(charSequence, false);
            return;
        }
        this.currentRangeValue = format(levelToRangeValue(iMax), getRangeTemplate().getFormatString().toString(), DEFAULT_FORMAT);
        if (z2) {
            getCvh().setStatusText(this.currentRangeValue, true);
            return;
        }
        ControlViewHolder cvh2 = getCvh();
        CharSequence charSequence2 = this.currentStatusText;
        String str = ((Object) charSequence2) + " " + this.currentRangeValue;
        ControlViewHolder.Companion companion2 = ControlViewHolder.Companion;
        cvh2.setStatusText(str, false);
    }

    private final void setup(ToggleRangeTemplate toggleRangeTemplate) {
        setRangeTemplate(toggleRangeTemplate.getRange());
        this.isToggleable = true;
        this.isChecked = toggleRangeTemplate.isChecked();
    }
}
