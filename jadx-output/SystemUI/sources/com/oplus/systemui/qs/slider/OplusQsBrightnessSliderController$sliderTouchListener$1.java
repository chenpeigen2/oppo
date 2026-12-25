package com.oplus.systemui.qs.slider;

import android.view.MotionEvent;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.qs.brightness.MirrorController;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.statusbar.policy.OplusQsBrightnessSliderMirrorController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBrightnessSliderController$sliderTouchListener$1 implements View.OnTouchListener {
    public /* synthetic */ OplusQsBrightnessSliderController this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MirrorController mirrorController;
        if (OplusQsBrightnessSliderController.access$enforceAdminBlocked(this.this$0)) {
            return true;
        }
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController = this.this$0;
        if (!((OplusQsBaseToggleSliderLayout) oplusQsBrightnessSliderController.mView).isTouchDelegate) {
            MirrorController mirrorController2 = oplusQsBrightnessSliderController.mMirrorController;
            OplusQsBrightnessSliderMirrorController oplusQsBrightnessSliderMirrorController = mirrorController2 instanceof OplusQsBrightnessSliderMirrorController ? (OplusQsBrightnessSliderMirrorController) mirrorController2 : null;
            if (oplusQsBrightnessSliderMirrorController != null) {
                motionEvent.getClass();
                oplusQsBrightnessSliderMirrorController.onSliderTouchEvent(motionEvent);
            }
        }
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            return false;
        }
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController2 = this.this$0;
        String str = oplusQsBrightnessSliderController2.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            AodClockLayout$3$$ExternalSyntheticOutline0.m("onTouchEventFinished, mTracking=", "SystemUi--QuickSettings", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR), oplusQsBrightnessSliderController2.getMTracking());
        }
        if (!this.this$0.getMTracking() || (mirrorController = this.this$0.mMirrorController) == null) {
            return false;
        }
        mirrorController.hideMirror();
        return false;
    }
}
