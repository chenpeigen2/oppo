package com.android.systemui.keyguard.ui.binder;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.systemui.common.ui.view.MotionEventExtKt;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardSettingsButtonOnTouchListener implements View.OnTouchListener {
    private final PointF downPositionDisplayCoords = new PointF();
    private final KeyguardSettingsMenuViewModel viewModel;

    public KeyguardSettingsButtonOnTouchListener(KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel) {
        this.viewModel = keyguardSettingsMenuViewModel;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            view.setPressed(true);
            this.downPositionDisplayCoords.set(motionEvent.getRawX(), motionEvent.getRawY());
            this.viewModel.onTouchGestureStarted();
            return true;
        }
        if (actionMasked == 1) {
            view.setPressed(false);
            PointF pointF = this.downPositionDisplayCoords;
            boolean z = MotionEventExtKt.rawDistanceFrom(motionEvent, pointF.x, pointF.y) < ((float) ViewConfiguration.getTouchSlop());
            this.viewModel.onTouchGestureEnded(z);
            if (z) {
                view.performClick();
            }
        } else if (actionMasked == 3) {
            view.setPressed(false);
            this.viewModel.onTouchGestureEnded(false);
            return true;
        }
        return true;
    }
}
