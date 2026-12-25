package androidx.core.view;

import android.graphics.Point;
import android.view.Display;
import android.view.RoundedCorner;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DisplayCompat {
    public static RoundedCornerCompat getRoundedCorner(Display display, int i) {
        int i2;
        RoundedCorner roundedCorner = display.getRoundedCorner(i);
        if (roundedCorner == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        int radius = roundedCorner.getRadius();
        Point center = roundedCorner.getCenter();
        int i3 = center.x;
        int i4 = center.y;
        RoundedCornerCompat roundedCornerCompat = new RoundedCornerCompat();
        roundedCornerCompat.mPosition = i2;
        roundedCornerCompat.mRadius = radius;
        roundedCornerCompat.mCenter = new Point(i3, i4);
        VarHandle.storeStoreFence();
        return roundedCornerCompat;
    }
}
