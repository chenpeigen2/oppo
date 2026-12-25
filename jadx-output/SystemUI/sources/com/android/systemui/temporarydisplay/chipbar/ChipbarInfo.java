package com.android.systemui.temporarydisplay.chipbar;

import android.os.VibrationEffect;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.systemui.R;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.temporarydisplay.TemporaryViewInfo;
import com.android.systemui.temporarydisplay.ViewPriority;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ChipbarInfo extends TemporaryViewInfo {
    public static final Companion Companion = new Companion();
    public final boolean allowSwipeToDismiss;
    private final ChipbarEndItem endItem;
    private final String id;
    private final InstanceId instanceId;
    private final ViewPriority priority;
    private final TintedIcon startIcon;
    private final Text text;
    public final int timeoutMs;
    private final VibrationEffect vibrationEffect;
    private final String wakeReason;
    private final String windowTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getDEFAULT_ICON_TINT() {
            return R.color.materialColorOnSecondaryFixed;
        }
    }

    public ChipbarInfo(TintedIcon tintedIcon, Text text, ChipbarEndItem chipbarEndItem, VibrationEffect vibrationEffect, boolean z, String str, String str2, int i, String str3, ViewPriority viewPriority, InstanceId instanceId) {
        this.startIcon = tintedIcon;
        this.text = text;
        this.endItem = chipbarEndItem;
        this.vibrationEffect = vibrationEffect;
        this.allowSwipeToDismiss = z;
        this.windowTitle = str;
        this.wakeReason = str2;
        this.timeoutMs = i;
        this.id = str3;
        this.priority = viewPriority;
        this.instanceId = instanceId;
    }

    public final TintedIcon component1() {
        return this.startIcon;
    }

    public final ViewPriority component10() {
        return this.priority;
    }

    public final InstanceId component11() {
        return this.instanceId;
    }

    public final Text component2() {
        return this.text;
    }

    public final ChipbarEndItem component3() {
        return this.endItem;
    }

    public final VibrationEffect component4() {
        return this.vibrationEffect;
    }

    public final String component6() {
        return this.windowTitle;
    }

    public final String component7() {
        return this.wakeReason;
    }

    public final String component9() {
        return this.id;
    }

    public final ChipbarInfo copy(TintedIcon tintedIcon, Text text, ChipbarEndItem chipbarEndItem, VibrationEffect vibrationEffect, boolean z, String str, String str2, int i, String str3, ViewPriority viewPriority, InstanceId instanceId) {
        return new ChipbarInfo(tintedIcon, text, chipbarEndItem, vibrationEffect, z, str, str2, i, str3, viewPriority, instanceId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChipbarInfo)) {
            return false;
        }
        ChipbarInfo chipbarInfo = (ChipbarInfo) obj;
        return Intrinsics.areEqual(this.startIcon, chipbarInfo.startIcon) && Intrinsics.areEqual(this.text, chipbarInfo.text) && Intrinsics.areEqual(this.endItem, chipbarInfo.endItem) && Intrinsics.areEqual(this.vibrationEffect, chipbarInfo.vibrationEffect) && this.allowSwipeToDismiss == chipbarInfo.allowSwipeToDismiss && Intrinsics.areEqual(this.windowTitle, chipbarInfo.windowTitle) && Intrinsics.areEqual(this.wakeReason, chipbarInfo.wakeReason) && this.timeoutMs == chipbarInfo.timeoutMs && Intrinsics.areEqual(this.id, chipbarInfo.id) && this.priority == chipbarInfo.priority && Intrinsics.areEqual(this.instanceId, chipbarInfo.instanceId);
    }

    public final boolean getAllowSwipeToDismiss() {
        return this.allowSwipeToDismiss;
    }

    public final ChipbarEndItem getEndItem() {
        return this.endItem;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewInfo
    public String getId() {
        return this.id;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewInfo
    public InstanceId getInstanceId() {
        return this.instanceId;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewInfo
    public ViewPriority getPriority() {
        return this.priority;
    }

    public final TintedIcon getStartIcon() {
        return this.startIcon;
    }

    public final Text getText() {
        return this.text;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewInfo
    public int getTimeoutMs() {
        return this.timeoutMs;
    }

    public final VibrationEffect getVibrationEffect() {
        return this.vibrationEffect;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewInfo
    public String getWakeReason() {
        return this.wakeReason;
    }

    @Override // com.android.systemui.temporarydisplay.TemporaryViewInfo
    public String getWindowTitle() {
        return this.windowTitle;
    }

    public final int hashCode() {
        int iHashCode = (this.text.hashCode() + (this.startIcon.hashCode() * 31)) * 31;
        ChipbarEndItem chipbarEndItem = this.endItem;
        int iHashCode2 = (iHashCode + (chipbarEndItem == null ? 0 : chipbarEndItem.hashCode())) * 31;
        VibrationEffect vibrationEffect = this.vibrationEffect;
        int iHashCode3 = (this.priority.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.timeoutMs, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (vibrationEffect == null ? 0 : vibrationEffect.hashCode())) * 31, 31, this.allowSwipeToDismiss), 31, this.windowTitle), 31, this.wakeReason), 31), 31, this.id)) * 31;
        InstanceId instanceId = this.instanceId;
        return iHashCode3 + (instanceId != null ? instanceId.hashCode() : 0);
    }

    public String toString() {
        TintedIcon tintedIcon = this.startIcon;
        Text text = this.text;
        ChipbarEndItem chipbarEndItem = this.endItem;
        VibrationEffect vibrationEffect = this.vibrationEffect;
        String str = this.windowTitle;
        String str2 = this.wakeReason;
        String str3 = this.id;
        ViewPriority viewPriority = this.priority;
        InstanceId instanceId = this.instanceId;
        StringBuilder sb = new StringBuilder("ChipbarInfo(startIcon=");
        sb.append(tintedIcon);
        sb.append(", text=");
        sb.append(text);
        sb.append(", endItem=");
        sb.append(chipbarEndItem);
        sb.append(", vibrationEffect=");
        sb.append(vibrationEffect);
        sb.append(", allowSwipeToDismiss=");
        DeviceItem$$ExternalSyntheticOutline0.m(", windowTitle=", str, ", wakeReason=", sb, this.allowSwipeToDismiss);
        ConstraintWidget$$ExternalSyntheticOutline0.m(this.timeoutMs, str2, ", timeoutMs=", ", id=", sb);
        sb.append(str3);
        sb.append(", priority=");
        sb.append(viewPriority);
        sb.append(", instanceId=");
        sb.append(instanceId);
        sb.append(")");
        return sb.toString();
    }
}
