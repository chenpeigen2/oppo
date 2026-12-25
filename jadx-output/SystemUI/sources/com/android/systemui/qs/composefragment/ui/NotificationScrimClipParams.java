package com.android.systemui.qs.composefragment.ui;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationScrimClipParams implements Diffable {
    public final int bottom;
    public final int leftInset;
    public final int radius;
    public final int rightInset;
    public final int top;

    public NotificationScrimClipParams(int i, int i2, int i3, int i4, int i5) {
        this.top = i;
        this.bottom = i2;
        this.leftInset = i3;
        this.rightInset = i4;
        this.radius = i5;
    }

    public final NotificationScrimClipParams copy(int i, int i2, int i3, int i4, int i5) {
        return new NotificationScrimClipParams(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotificationScrimClipParams)) {
            return false;
        }
        NotificationScrimClipParams notificationScrimClipParams = (NotificationScrimClipParams) obj;
        return this.top == notificationScrimClipParams.top && this.bottom == notificationScrimClipParams.bottom && this.leftInset == notificationScrimClipParams.leftInset && this.rightInset == notificationScrimClipParams.rightInset && this.radius == notificationScrimClipParams.radius;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getLeftInset() {
        return this.leftInset;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getRightInset() {
        return this.rightInset;
    }

    public final int getTop() {
        return this.top;
    }

    public final int hashCode() {
        return Integer.hashCode(this.radius) + MonoSpline$$ExternalSyntheticOutline0.m(this.rightInset, MonoSpline$$ExternalSyntheticOutline0.m(this.leftInset, MonoSpline$$ExternalSyntheticOutline0.m(this.bottom, Integer.hashCode(this.top) * 31, 31), 31), 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(NotificationScrimClipParams notificationScrimClipParams, TableRowLogger tableRowLogger) {
        int i = notificationScrimClipParams.top;
        int i2 = this.top;
        if (i2 != i) {
            tableRowLogger.logChange("top", i2);
        }
        int i3 = notificationScrimClipParams.bottom;
        int i4 = this.bottom;
        if (i4 != i3) {
            tableRowLogger.logChange("bottom", i4);
        }
        int i5 = notificationScrimClipParams.leftInset;
        int i6 = this.leftInset;
        if (i6 != i5) {
            tableRowLogger.logChange("left_inset", i6);
        }
        int i7 = notificationScrimClipParams.rightInset;
        int i8 = this.rightInset;
        if (i8 != i7) {
            tableRowLogger.logChange("right_inset", i8);
        }
        int i9 = notificationScrimClipParams.radius;
        int i10 = this.radius;
        if (i10 != i9) {
            tableRowLogger.logChange("radius", i10);
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("top", this.top);
        tableRowLogger.logChange("bottom", this.bottom);
        tableRowLogger.logChange("left_inset", this.leftInset);
        tableRowLogger.logChange("right_inset", this.rightInset);
        tableRowLogger.logChange("radius", this.radius);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("NotificationScrimClipParams(top=", this.top, this.bottom, ", bottom=", ", leftInset=");
        RectList$$ExternalSyntheticOutline0.m(this.leftInset, this.rightInset, ", rightInset=", ", radius=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.radius, ")", sbM);
    }

    public /* synthetic */ NotificationScrimClipParams() {
        this(0, 0, 0, 0, 0);
    }
}
