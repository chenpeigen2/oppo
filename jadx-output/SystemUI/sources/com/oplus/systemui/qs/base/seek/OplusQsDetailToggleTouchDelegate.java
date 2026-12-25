package com.oplus.systemui.qs.base.seek;

import android.util.Log;
import android.view.MotionEvent;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailToggleTouchDelegate implements COUIVerticalSeekBar.OnSeekBarChangeListener {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusQsDetailToggleTouchDelegate";
    private final OplusQsBaseToggleSliderLayout detailSlider;
    private final OplusQsBaseToggleSliderLayout slider;
    public float delegateY = Float.NaN;
    public float lastY = Float.NaN;
    public float scale = Float.NaN;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsDetailToggleTouchDelegate(OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout, OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2) {
        this.slider = oplusQsBaseToggleSliderLayout;
        this.detailSlider = oplusQsBaseToggleSliderLayout2;
        oplusQsBaseToggleSliderLayout.addOnSeekBarChangeListener(this);
        oplusQsBaseToggleSliderLayout2.addOnSeekBarChangeListener(this);
        oplusQsBaseToggleSliderLayout2.setMin(oplusQsBaseToggleSliderLayout.getMin());
        oplusQsBaseToggleSliderLayout2.setMax(oplusQsBaseToggleSliderLayout.getMax());
        OplusQsVerticalSeekBar slider = oplusQsBaseToggleSliderLayout2.getSlider();
        if (slider != null) {
            OplusQsVerticalSeekBar slider2 = oplusQsBaseToggleSliderLayout.getSlider();
            slider.setProgress(slider2 != null ? slider2.getProgress() : 0);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusQsVerticalSeekBar slider3 = oplusQsBaseToggleSliderLayout.getSlider();
            Log.d("SystemUi--QuickSettings", "OplusQsDetailToggleTouchDelegate-->".concat("init: progress = " + (slider3 != null ? Integer.valueOf(slider3.getProgress()) : null)));
        }
    }

    public final void destroy() {
        this.slider.setTouchDelegate(false);
        this.detailSlider.setTouchDelegate(false);
        Function0 touchDelegateEnd = this.detailSlider.getTouchDelegateEnd();
        if (touchDelegateEnd != null) {
            touchDelegateEnd.invoke();
        }
        this.slider.removeOnSeekBarChangeListener(this);
        this.detailSlider.removeOnSeekBarChangeListener(this);
    }

    public final MotionEvent dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
        Float seekbarHeight = this.slider.getSeekbarHeight();
        float fFloatValue = seekbarHeight != null ? seekbarHeight.floatValue() : 0.0f;
        Float seekbarHeight2 = this.detailSlider.getSeekbarHeight();
        float fFloatValue2 = seekbarHeight2 != null ? seekbarHeight2.floatValue() : 0.0f;
        if (fFloatValue > 0.0f && fFloatValue2 > 0.0f) {
            this.scale = fFloatValue / fFloatValue2;
        }
        if (Float.isNaN(this.delegateY) || Float.isNaN(this.scale)) {
            this.delegateY = motionEvent.getY();
            this.lastY = motionEvent.getY();
            if (z) {
                return null;
            }
            this.slider.setTouchDelegate(true);
            this.detailSlider.setTouchDelegate(true);
            return null;
        }
        float y = motionEvent.getY();
        float f = (this.lastY - y) * this.scale;
        motionEvent.offsetLocation(0.0f, ((-y) + this.delegateY) - f);
        this.lastY = y;
        this.delegateY -= f;
        if (z) {
            this.slider.setTouchDelegate(false);
            this.detailSlider.setTouchDelegate(false);
            Function0 touchDelegateEnd = this.detailSlider.getTouchDelegateEnd();
            if (touchDelegateEnd != null) {
                touchDelegateEnd.invoke();
            }
        }
        return motionEvent;
    }

    public final boolean getRequestDisallowInterceptTouchEvent() {
        return true;
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z) {
        if (z && Intrinsics.areEqual(cOUIVerticalSeekBar, this.slider.getSlider())) {
            syncProgress(cOUIVerticalSeekBar);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        if (Intrinsics.areEqual(cOUIVerticalSeekBar, this.detailSlider.getSlider())) {
            this.slider.stopPhysicsMove();
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQsDetailToggleTouchDelegate-->".concat("onStopTrackingTouch: progress = " + (cOUIVerticalSeekBar != null ? Integer.valueOf(cOUIVerticalSeekBar.getProgress()) : null)));
        }
        if (Intrinsics.areEqual(cOUIVerticalSeekBar, this.detailSlider.getSlider())) {
            syncProgress(cOUIVerticalSeekBar);
        }
    }

    public final void syncProgress(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        OplusQsVerticalSeekBar slider;
        boolean zAreEqual = Intrinsics.areEqual(this.detailSlider.getSlider(), cOUIVerticalSeekBar);
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.slider;
        if (zAreEqual) {
            OplusQsVerticalSeekBar slider2 = oplusQsBaseToggleSliderLayout.getSlider();
            if (slider2 != null) {
                slider2.setProgress(cOUIVerticalSeekBar != null ? cOUIVerticalSeekBar.getProgress() : 0);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(oplusQsBaseToggleSliderLayout.getSlider(), cOUIVerticalSeekBar) || (slider = this.detailSlider.getSlider()) == null) {
            return;
        }
        slider.setProgress(cOUIVerticalSeekBar != null ? cOUIVerticalSeekBar.getProgress() : 0);
    }
}
