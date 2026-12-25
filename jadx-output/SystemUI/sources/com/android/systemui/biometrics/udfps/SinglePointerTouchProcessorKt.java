package com.android.systemui.biometrics.udfps;

import android.graphics.PointF;
import android.util.RotationUtils;
import android.view.MotionEvent;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SinglePointerTouchProcessorKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Set<Integer> SUPPORTED_ROTATIONS = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 3, 2});

    public static final NormalizedTouchData access$normalize(MotionEvent motionEvent, int i, UdfpsOverlayParams udfpsOverlayParams) {
        PointF pointF = new PointF(motionEvent.getRawX(i), motionEvent.getRawY(i));
        int rotation = udfpsOverlayParams.getRotation();
        Set<Integer> set = SUPPORTED_ROTATIONS;
        if (set.contains(Integer.valueOf(rotation))) {
            RotationUtils.rotatePointF(pointF, RotationUtils.deltaRotation(rotation, 0), udfpsOverlayParams.getLogicalDisplayWidth(), udfpsOverlayParams.getLogicalDisplayHeight());
        }
        float scaleFactor = pointF.x / udfpsOverlayParams.getScaleFactor();
        float scaleFactor2 = pointF.y / udfpsOverlayParams.getScaleFactor();
        float touchMinor = motionEvent.getTouchMinor(i) / udfpsOverlayParams.getScaleFactor();
        float touchMajor = motionEvent.getTouchMajor(i) / udfpsOverlayParams.getScaleFactor();
        float orientation = motionEvent.getOrientation(i);
        if (set.contains(Integer.valueOf(udfpsOverlayParams.getRotation()))) {
            double d = ((orientation % 3.141592653589793d) + 1.5707963267948966d) % 3.141592653589793d;
            if (d >= 1.5707963267948966d) {
                d -= 3.141592653589793d;
            }
            orientation = (float) d;
        }
        return new NormalizedTouchData(motionEvent.getPointerId(i), scaleFactor, scaleFactor2, touchMinor, touchMajor, orientation, motionEvent.getEventTime(), motionEvent.getDownTime());
    }
}
