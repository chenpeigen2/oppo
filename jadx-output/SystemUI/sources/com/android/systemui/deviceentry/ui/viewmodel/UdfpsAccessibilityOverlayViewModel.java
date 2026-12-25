package com.android.systemui.deviceentry.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.MotionEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.android.systemui.R;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class UdfpsAccessibilityOverlayViewModel extends ViewModel {
    private final Context applicationContext;
    private final StateFlow isListeningForUdfps;
    private final StateFlow udfpsOverlayParams;
    private final UdfpsUtils udfpsUtils;
    private final Flow visible;

    public UdfpsAccessibilityOverlayViewModel(Context context, UdfpsOverlayInteractor udfpsOverlayInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsUtils udfpsUtils, AccessibilityInteractor accessibilityInteractor) {
        this.applicationContext = context;
        this.udfpsUtils = udfpsUtils;
        this.isListeningForUdfps = FlowKt.stateIn(deviceEntryUdfpsInteractor.isListeningForUdfps(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.visible = FlowKt.transformLatest(accessibilityInteractor.isTouchExplorationEnabled(), new UdfpsAccessibilityOverlayViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.udfpsOverlayParams = udfpsOverlayInteractor.getUdfpsOverlayParams();
    }

    public final CharSequence getUdfpsDirectionalFeedbackOnHoverEnterOrMove(MotionEvent motionEvent) {
        if (!((Boolean) isListeningForUdfps().getValue()).booleanValue()) {
            return null;
        }
        UdfpsOverlayParams udfpsOverlayParams = (UdfpsOverlayParams) this.udfpsOverlayParams.getValue();
        UdfpsUtils udfpsUtils = this.udfpsUtils;
        int pointerId = motionEvent.getPointerId(0);
        udfpsUtils.getClass();
        Point point = new Point((int) motionEvent.getRawX(pointerId), (int) motionEvent.getRawY(pointerId));
        float scaleFactor = udfpsOverlayParams.getScaleFactor();
        point.x = (int) (point.x / scaleFactor);
        point.y = (int) (point.y / scaleFactor);
        UdfpsUtils udfpsUtils2 = this.udfpsUtils;
        int pointerId2 = motionEvent.getPointerId(0);
        udfpsUtils2.getClass();
        Point point2 = new Point((int) motionEvent.getRawX(pointerId2), (int) motionEvent.getRawY(pointerId2));
        if (udfpsOverlayParams.getSensorBounds().contains(point2.x, point2.y)) {
            return null;
        }
        UdfpsUtils udfpsUtils3 = this.udfpsUtils;
        Context context = this.applicationContext;
        int i = point.x;
        int i2 = point.y;
        udfpsUtils3.getClass();
        Resources resources = context.getResources();
        String[] strArr = {resources.getString(R.string.udfps_accessibility_touch_hints_left), resources.getString(R.string.udfps_accessibility_touch_hints_down), resources.getString(R.string.udfps_accessibility_touch_hints_right), resources.getString(R.string.udfps_accessibility_touch_hints_up)};
        float fCenterX = udfpsOverlayParams.getSensorBounds().centerX() / udfpsOverlayParams.getScaleFactor();
        udfpsOverlayParams.getRotation();
        double dAtan2 = Math.atan2((udfpsOverlayParams.getSensorBounds().centerY() / r7) - i2, i - fCenterX);
        if (dAtan2 < 0.0d) {
            dAtan2 += 6.283185307179586d;
        }
        return strArr[((int) (((Math.toDegrees(dAtan2) + 45.0d) % 360.0d) / 90.0d)) % 4];
    }

    public final Flow getVisible() {
        return this.visible;
    }

    public StateFlow isListeningForUdfps() {
        return this.isListeningForUdfps;
    }

    public abstract Flow isVisibleWhenTouchExplorationEnabled();

    public CharSequence getUdfpsDirectionalFeedbackOnHoverEnterOrMove(MotionEvent motionEvent, boolean z) {
        return getUdfpsDirectionalFeedbackOnHoverEnterOrMove(motionEvent);
    }
}
