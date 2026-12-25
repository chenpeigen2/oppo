package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.graphics.Region;
import android.util.Log;
import android.view.MotionEvent;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchContainer;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.GraphicsUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchContainer$callbacks$1 implements InputEventHelper.IQuickLaunchEventCallback {
    public /* synthetic */ QuickLaunchContainer this$0;

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.IQuickLaunchEventCallback
    public final void onTouchCancel(MotionEvent motionEvent) {
        QuickLaunchContainer.access$dispatchCancelEvent(this.this$0);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.IQuickLaunchEventCallback
    public final void onTouchDown(MotionEvent motionEvent) {
        QuickLaunchContainer quickLaunchContainer = this.this$0;
        QuickLaunchContainer.Companion companion = QuickLaunchContainer.Companion;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 5) {
            int actionIndex = motionEvent.getActionIndex();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                float x = motionEvent.getX(actionIndex);
                float y = motionEvent.getY(actionIndex);
                Region fpValidArea = QuickLaunchData.INSTANCE.getFpValidArea();
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("isInFpClickRegion，point (", x, ",", y, "),fpValidArea:");
                sbM.append(fpValidArea);
                Log.d("SystemUi--Keyguard", "QuickLaunchContainer-->".concat(sbM.toString()));
            }
            if (quickLaunchContainer.primaryPointerId == -1) {
                GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                graphicsUtils.getClass();
                Region fpValidArea2 = QuickLaunchData.INSTANCE.getFpValidArea();
                if (fpValidArea2 != null ? fpValidArea2.contains((int) x2, (int) y2) : false) {
                    quickLaunchContainer.primaryPointerId = motionEvent.getPointerId(actionIndex);
                    quickLaunchContainer.eventDownX = (int) motionEvent.getX(actionIndex);
                    quickLaunchContainer.eventDownY = (int) motionEvent.getY(actionIndex);
                    if (quickLaunchContainer.removeSoon() || quickLaunchContainer.getTouchUp()) {
                        return;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        KeyguardService$$ExternalSyntheticOutline0.m(quickLaunchContainer.primaryPointerId, "dispatchDownEvent primaryPointerId = ", "QuickLaunchContainer-->", "SystemUi--Keyguard");
                    }
                    quickLaunchContainer.setTouchDownOrMove(true);
                }
            }
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.IQuickLaunchEventCallback
    public final void onTouchMove(MotionEvent motionEvent) {
        QuickLaunchContainer.access$dispatchMoveEvent(this.this$0, motionEvent);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.IQuickLaunchEventCallback
    public final void onTouchUp(MotionEvent motionEvent) {
        QuickLaunchContainer quickLaunchContainer = this.this$0;
        QuickLaunchContainer.Companion companion = QuickLaunchContainer.Companion;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            quickLaunchContainer.doDispatchUpEvent(motionEvent);
            quickLaunchContainer.primaryPointerId = -1;
        } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == quickLaunchContainer.primaryPointerId) {
            quickLaunchContainer.doDispatchUpEvent(motionEvent);
            quickLaunchContainer.primaryPointerId = -1;
        }
    }
}
