package com.android.systemui.media.taptotransfer.receiver;

import android.graphics.drawable.Drawable;
import android.media.MediaRoute2Info;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.taptotransfer.common.MediaTttUtils;
import com.android.systemui.temporarydisplay.TemporaryViewInfo;
import com.android.systemui.temporarydisplay.ViewPriority;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChipReceiverInfo extends TemporaryViewInfo {
    private final Drawable appIconDrawableOverride;
    private final CharSequence appNameOverride;
    private final String id;
    private final InstanceId instanceId;
    private final ViewPriority priority;
    private final MediaRoute2Info routeInfo;
    private final String wakeReason;
    private final String windowTitle;

    public ChipReceiverInfo(MediaRoute2Info mediaRoute2Info, Drawable drawable, CharSequence charSequence, String str, String str2, String str3, ViewPriority viewPriority, InstanceId instanceId) {
        this.routeInfo = mediaRoute2Info;
        this.appIconDrawableOverride = drawable;
        this.appNameOverride = charSequence;
        this.windowTitle = str;
        this.wakeReason = str2;
        this.id = str3;
        this.priority = viewPriority;
        this.instanceId = instanceId;
    }

    public final MediaRoute2Info component1() {
        return this.routeInfo;
    }

    public final Drawable component2() {
        return this.appIconDrawableOverride;
    }

    public final CharSequence component3() {
        return this.appNameOverride;
    }

    public final String component4() {
        return this.windowTitle;
    }

    public final String component5() {
        return this.wakeReason;
    }

    public final String component6() {
        return this.id;
    }

    public final ViewPriority component7() {
        return this.priority;
    }

    public final InstanceId component8() {
        return this.instanceId;
    }

    public final ChipReceiverInfo copy(MediaRoute2Info mediaRoute2Info, Drawable drawable, CharSequence charSequence, String str, String str2, String str3, ViewPriority viewPriority, InstanceId instanceId) {
        return new ChipReceiverInfo(mediaRoute2Info, drawable, charSequence, str, str2, str3, viewPriority, instanceId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChipReceiverInfo)) {
            return false;
        }
        ChipReceiverInfo chipReceiverInfo = (ChipReceiverInfo) obj;
        return Intrinsics.areEqual(this.routeInfo, chipReceiverInfo.routeInfo) && Intrinsics.areEqual(this.appIconDrawableOverride, chipReceiverInfo.appIconDrawableOverride) && Intrinsics.areEqual(this.appNameOverride, chipReceiverInfo.appNameOverride) && Intrinsics.areEqual(this.windowTitle, chipReceiverInfo.windowTitle) && Intrinsics.areEqual(this.wakeReason, chipReceiverInfo.wakeReason) && Intrinsics.areEqual(this.id, chipReceiverInfo.id) && this.priority == chipReceiverInfo.priority && Intrinsics.areEqual(this.instanceId, chipReceiverInfo.instanceId);
    }

    public final Drawable getAppIconDrawableOverride() {
        return this.appIconDrawableOverride;
    }

    public final CharSequence getAppNameOverride() {
        return this.appNameOverride;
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

    public final MediaRoute2Info getRouteInfo() {
        return this.routeInfo;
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
        int iHashCode = this.routeInfo.hashCode() * 31;
        Drawable drawable = this.appIconDrawableOverride;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        CharSequence charSequence = this.appNameOverride;
        return this.instanceId.hashCode() + ((this.priority.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0)) * 31, 31, this.windowTitle), 31, this.wakeReason), 31, this.id)) * 31);
    }

    public String toString() {
        MediaRoute2Info mediaRoute2Info = this.routeInfo;
        Drawable drawable = this.appIconDrawableOverride;
        CharSequence charSequence = this.appNameOverride;
        String str = this.windowTitle;
        String str2 = this.wakeReason;
        String str3 = this.id;
        ViewPriority viewPriority = this.priority;
        InstanceId instanceId = this.instanceId;
        StringBuilder sb = new StringBuilder("ChipReceiverInfo(routeInfo=");
        sb.append(mediaRoute2Info);
        sb.append(", appIconDrawableOverride=");
        sb.append(drawable);
        sb.append(", appNameOverride=");
        sb.append((Object) charSequence);
        sb.append(", windowTitle=");
        sb.append(str);
        sb.append(", wakeReason=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str2, ", id=", str3, ", priority=");
        sb.append(viewPriority);
        sb.append(", instanceId=");
        sb.append(instanceId);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ChipReceiverInfo(MediaRoute2Info mediaRoute2Info, Drawable drawable, CharSequence charSequence, String str, InstanceId instanceId) {
        this(mediaRoute2Info, drawable, charSequence, MediaTttUtils.WINDOW_TITLE_RECEIVER, MediaTttUtils.WAKE_REASON_RECEIVER, str, ViewPriority.NORMAL, instanceId);
    }
}
