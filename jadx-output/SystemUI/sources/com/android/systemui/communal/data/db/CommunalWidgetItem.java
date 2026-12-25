package com.android.systemui.communal.data.db;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalWidgetItem {
    public static final Companion Companion = new Companion();
    private final String componentName;
    public final long itemId;
    public final int spanY;
    public final int spanYNew;
    public final long uid;
    public final int userSerialNumber;
    public final int widgetId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CommunalWidgetItem(long j, int i, String str, long j2, int i2, int i3, int i4) {
        this.uid = j;
        this.widgetId = i;
        this.componentName = str;
        this.itemId = j2;
        this.userSerialNumber = i2;
        this.spanY = i3;
        this.spanYNew = i4;
    }

    @Deprecated
    public static /* synthetic */ void getSpanY$annotations() {
    }

    public final String component3() {
        return this.componentName;
    }

    /* renamed from: copy-UmUAVi0, reason: not valid java name */
    public final CommunalWidgetItem m5578copyUmUAVi0(long j, int i, String str, long j2, int i2, int i3, int i4) {
        return new CommunalWidgetItem(j, i, str, j2, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommunalWidgetItem)) {
            return false;
        }
        CommunalWidgetItem communalWidgetItem = (CommunalWidgetItem) obj;
        return this.uid == communalWidgetItem.uid && this.widgetId == communalWidgetItem.widgetId && Intrinsics.areEqual(this.componentName, communalWidgetItem.componentName) && this.itemId == communalWidgetItem.itemId && this.userSerialNumber == communalWidgetItem.userSerialNumber && this.spanY == communalWidgetItem.spanY && this.spanYNew == communalWidgetItem.spanYNew;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final long getItemId() {
        return this.itemId;
    }

    public final int getSpanY() {
        return this.spanY;
    }

    public final int getSpanYNew() {
        return this.spanYNew;
    }

    public final long getUid() {
        return this.uid;
    }

    public final int getUserSerialNumber() {
        return this.userSerialNumber;
    }

    /* renamed from: getWidgetId-tEVn-Vg, reason: not valid java name */
    public final int m5579getWidgetIdtEVnVg() {
        return this.widgetId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.spanYNew) + MonoSpline$$ExternalSyntheticOutline0.m(this.spanY, MonoSpline$$ExternalSyntheticOutline0.m(this.userSerialNumber, ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.widgetId, Long.hashCode(this.uid) * 31, 31), 31, this.componentName), 31, this.itemId), 31), 31);
    }

    public String toString() {
        String strM = ActionsConstraints$$ExternalSyntheticOutline0.m(this.widgetId, "CommunalWidgetId(value=", ")");
        String str = this.componentName;
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(this.uid, "CommunalWidgetItem(uid=", ", widgetId=", strM);
        sbM.append(", componentName=");
        sbM.append(str);
        sbM.append(", itemId=");
        sbM.append(this.itemId);
        sbM.append(", userSerialNumber=");
        sbM.append(this.userSerialNumber);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(this.spanY, this.spanYNew, ", spanY=", ", spanYNew=", sbM);
        sbM.append(")");
        return sbM.toString();
    }
}
