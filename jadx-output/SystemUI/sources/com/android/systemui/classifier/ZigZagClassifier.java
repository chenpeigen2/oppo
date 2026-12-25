package com.android.systemui.classifier;

import android.graphics.Point;
import android.provider.DeviceConfig;
import android.view.MotionEvent;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.util.DeviceConfigProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ZigZagClassifier extends FalsingClassifier {
    public float mLastDevianceX;
    public float mLastDevianceY;
    public float mLastMaxXDeviance;
    public float mLastMaxYDeviance;
    public final float mMaxXPrimaryDeviance;
    public final float mMaxXSecondaryDeviance;
    public final float mMaxYPrimaryDeviance;
    public final float mMaxYSecondaryDeviance;

    public ZigZagClassifier(FalsingDataProvider falsingDataProvider, DeviceConfigProxy deviceConfigProxy) {
        super(falsingDataProvider);
        deviceConfigProxy.getClass();
        this.mMaxXPrimaryDeviance = DeviceConfig.getFloat("systemui", "brightline_falsing_zigzag_x_primary_deviance", 0.05f);
        this.mMaxYPrimaryDeviance = DeviceConfig.getFloat("systemui", "brightline_falsing_zigzag_y_primary_deviance", 0.15f);
        this.mMaxXSecondaryDeviance = DeviceConfig.getFloat("systemui", "brightline_falsing_zigzag_x_secondary_deviance", 0.4f);
        this.mMaxYSecondaryDeviance = DeviceConfig.getFloat("systemui", "brightline_falsing_zigzag_y_secondary_deviance", 0.3f);
    }

    private float getAtan2LastPoint() {
        MotionEvent firstMotionEvent = getFirstMotionEvent();
        MotionEvent lastMotionEvent = getLastMotionEvent();
        float x = firstMotionEvent.getX();
        return (float) Math.atan2(lastMotionEvent.getY() - firstMotionEvent.getY(), lastMotionEvent.getX() - x);
    }

    private String getReason() {
        return String.format(null, "{devianceX=%f, maxDevianceX=%s, devianceY=%s, maxDevianceY=%s}", Float.valueOf(this.mLastDevianceX), Float.valueOf(this.mLastMaxXDeviance), Float.valueOf(this.mLastDevianceY), Float.valueOf(this.mLastMaxYDeviance));
    }

    public static List rotateMotionEvents(List list, double d) {
        ArrayList arrayList = new ArrayList();
        double dCos = Math.cos(d);
        double dSin = Math.sin(d);
        MotionEvent motionEvent = (MotionEvent) list.get(0);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MotionEvent motionEvent2 = (MotionEvent) it.next();
            double x2 = motionEvent2.getX() - x;
            double y2 = motionEvent2.getY() - y;
            double d2 = dCos;
            arrayList.add(new Point((int) ((dSin * y2) + (dCos * x2) + x), (int) ((y2 * d2) + ((-dSin) * x2) + y)));
            motionEvent = motionEvent;
            dCos = d2;
        }
        MotionEvent motionEvent3 = motionEvent;
        MotionEvent motionEvent4 = (MotionEvent) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, list);
        Point point = (Point) arrayList.get(0);
        Point point2 = (Point) OpaqueKey$$ExternalSyntheticOutline0.m(arrayList, 1);
        BrightLineFalsingManager.logDebug("Before: (" + motionEvent3.getX() + "," + motionEvent3.getY() + "), (" + motionEvent4.getX() + "," + motionEvent4.getY() + ")");
        BrightLineFalsingManager.logDebug("After: (" + point.x + "," + point.y + "), (" + point2.x + "," + point2.y + ")");
        return arrayList;
    }

    @Override // com.android.systemui.classifier.FalsingClassifier
    public final FalsingClassifier.Result calculateFalsingResult(int i) {
        List<Point> listRotateMotionEvents;
        float xdpi;
        float f;
        float ydpi;
        if (i == 10 || i == 18 || i == 21 || i == 11) {
            return FalsingClassifier.Result.passed(0.0d);
        }
        if (getRecentMotionEvents().size() < 3) {
            return FalsingClassifier.Result.passed(0.0d);
        }
        if (this.mDataProvider.isHorizontal()) {
            double atan2LastPoint = getAtan2LastPoint();
            BrightLineFalsingManager.logDebug("Rotating to horizontal by: " + atan2LastPoint);
            listRotateMotionEvents = rotateMotionEvents(getRecentMotionEvents(), atan2LastPoint);
        } else {
            double atan2LastPoint2 = 1.5707963267948966d - getAtan2LastPoint();
            BrightLineFalsingManager.logDebug("Rotating to vertical by: " + atan2LastPoint2);
            listRotateMotionEvents = rotateMotionEvents(getRecentMotionEvents(), -atan2LastPoint2);
        }
        boolean z = true;
        float fAbs = Math.abs(((Point) listRotateMotionEvents.get(0)).x - ((Point) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, listRotateMotionEvents)).x);
        float fAbs2 = Math.abs(((Point) listRotateMotionEvents.get(0)).y - ((Point) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, listRotateMotionEvents)).y);
        BrightLineFalsingManager.logDebug("Actual: (" + fAbs + "," + fAbs2 + ")");
        float fAbs3 = 0.0f;
        float fAbs4 = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (Point point : listRotateMotionEvents) {
            if (z) {
                f2 = point.x;
                f3 = point.y;
                z = false;
            } else {
                fAbs3 += Math.abs(point.x - f2);
                fAbs4 += Math.abs(point.y - f3);
                f2 = point.x;
                f3 = point.y;
                boolean z2 = BrightLineFalsingManager.DEBUG;
            }
        }
        float f4 = fAbs3 - fAbs;
        float f5 = fAbs4 - fAbs2;
        float xdpi2 = fAbs / getXdpi();
        float ydpi2 = fAbs2 / getYdpi();
        float fSqrt = (float) Math.sqrt((ydpi2 * ydpi2) + (xdpi2 * xdpi2));
        if (fAbs > fAbs2) {
            xdpi = getXdpi() * this.mMaxXPrimaryDeviance * fSqrt;
            f = this.mMaxYSecondaryDeviance * fSqrt;
            ydpi = getYdpi();
        } else {
            xdpi = getXdpi() * this.mMaxXSecondaryDeviance * fSqrt;
            f = this.mMaxYPrimaryDeviance * fSqrt;
            ydpi = getYdpi();
        }
        float f6 = ydpi * f;
        this.mLastDevianceX = f4;
        this.mLastDevianceY = f5;
        this.mLastMaxXDeviance = xdpi;
        this.mLastMaxYDeviance = f6;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("Straightness Deviance: (", f4, ",", f5, ") vs (");
        sbM.append(xdpi);
        sbM.append(",");
        sbM.append(f6);
        sbM.append(")");
        BrightLineFalsingManager.logDebug(sbM.toString());
        return (f4 > xdpi || f5 > f6) ? falsed(getReason(), 0.5d) : FalsingClassifier.Result.passed(0.5d);
    }
}
