package com.android.systemui.education.data.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;
import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GestureEduModel {
    public final int educationShownCount;
    private final GestureType gestureType;
    private final Instant lastEducationTime;
    private final Instant lastShortcutTriggeredTime;
    public final int signalCount;
    private final Instant usageSessionStartTime;
    public final int userId;

    public GestureEduModel(GestureType gestureType, int i, int i2, Instant instant, Instant instant2, Instant instant3, int i3) {
        this.gestureType = gestureType;
        this.signalCount = i;
        this.educationShownCount = i2;
        this.lastShortcutTriggeredTime = instant;
        this.usageSessionStartTime = instant2;
        this.lastEducationTime = instant3;
        this.userId = i3;
    }

    public static /* synthetic */ GestureEduModel copy$default(GestureEduModel gestureEduModel, int i, int i2, Instant instant, Instant instant2, Instant instant3, int i3) {
        GestureType gestureType = gestureEduModel.gestureType;
        if ((i3 & 2) != 0) {
            i = gestureEduModel.signalCount;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = gestureEduModel.educationShownCount;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            instant = gestureEduModel.lastShortcutTriggeredTime;
        }
        Instant instant4 = instant;
        if ((i3 & 16) != 0) {
            instant2 = gestureEduModel.usageSessionStartTime;
        }
        Instant instant5 = instant2;
        if ((i3 & 32) != 0) {
            instant3 = gestureEduModel.lastEducationTime;
        }
        return gestureEduModel.copy(gestureType, i4, i5, instant4, instant5, instant3, gestureEduModel.userId);
    }

    public final GestureType component1() {
        return this.gestureType;
    }

    public final Instant component4() {
        return this.lastShortcutTriggeredTime;
    }

    public final Instant component5() {
        return this.usageSessionStartTime;
    }

    public final Instant component6() {
        return this.lastEducationTime;
    }

    public final GestureEduModel copy(GestureType gestureType, int i, int i2, Instant instant, Instant instant2, Instant instant3, int i3) {
        return new GestureEduModel(gestureType, i, i2, instant, instant2, instant3, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GestureEduModel)) {
            return false;
        }
        GestureEduModel gestureEduModel = (GestureEduModel) obj;
        return this.gestureType == gestureEduModel.gestureType && this.signalCount == gestureEduModel.signalCount && this.educationShownCount == gestureEduModel.educationShownCount && Intrinsics.areEqual(this.lastShortcutTriggeredTime, gestureEduModel.lastShortcutTriggeredTime) && Intrinsics.areEqual(this.usageSessionStartTime, gestureEduModel.usageSessionStartTime) && Intrinsics.areEqual(this.lastEducationTime, gestureEduModel.lastEducationTime) && this.userId == gestureEduModel.userId;
    }

    public final int getEducationShownCount() {
        return this.educationShownCount;
    }

    public final GestureType getGestureType() {
        return this.gestureType;
    }

    public final Instant getLastEducationTime() {
        return this.lastEducationTime;
    }

    public final Instant getLastShortcutTriggeredTime() {
        return this.lastShortcutTriggeredTime;
    }

    public final int getSignalCount() {
        return this.signalCount;
    }

    public final Instant getUsageSessionStartTime() {
        return this.usageSessionStartTime;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.educationShownCount, MonoSpline$$ExternalSyntheticOutline0.m(this.signalCount, this.gestureType.hashCode() * 31, 31), 31);
        Instant instant = this.lastShortcutTriggeredTime;
        int iHashCode = (iM + (instant == null ? 0 : instant.hashCode())) * 31;
        Instant instant2 = this.usageSessionStartTime;
        int iHashCode2 = (iHashCode + (instant2 == null ? 0 : instant2.hashCode())) * 31;
        Instant instant3 = this.lastEducationTime;
        return Integer.hashCode(this.userId) + ((iHashCode2 + (instant3 != null ? instant3.hashCode() : 0)) * 31);
    }

    public String toString() {
        GestureType gestureType = this.gestureType;
        Instant instant = this.lastShortcutTriggeredTime;
        Instant instant2 = this.usageSessionStartTime;
        Instant instant3 = this.lastEducationTime;
        StringBuilder sb = new StringBuilder("GestureEduModel(gestureType=");
        sb.append(gestureType);
        sb.append(", signalCount=");
        sb.append(this.signalCount);
        sb.append(", educationShownCount=");
        sb.append(this.educationShownCount);
        sb.append(", lastShortcutTriggeredTime=");
        sb.append(instant);
        sb.append(", usageSessionStartTime=");
        sb.append(instant2);
        sb.append(", lastEducationTime=");
        sb.append(instant3);
        sb.append(", userId=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.userId, ")", sb);
    }
}
