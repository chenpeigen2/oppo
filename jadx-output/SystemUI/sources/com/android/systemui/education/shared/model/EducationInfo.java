package com.android.systemui.education.shared.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EducationInfo {
    private final EducationUiType educationUiType;
    private final GestureType gestureType;
    public final int userId;

    public EducationInfo(GestureType gestureType, EducationUiType educationUiType, int i) {
        this.gestureType = gestureType;
        this.educationUiType = educationUiType;
        this.userId = i;
    }

    public final GestureType component1() {
        return this.gestureType;
    }

    public final EducationUiType component2() {
        return this.educationUiType;
    }

    public final EducationInfo copy(GestureType gestureType, EducationUiType educationUiType, int i) {
        return new EducationInfo(gestureType, educationUiType, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EducationInfo)) {
            return false;
        }
        EducationInfo educationInfo = (EducationInfo) obj;
        return this.gestureType == educationInfo.gestureType && this.educationUiType == educationInfo.educationUiType && this.userId == educationInfo.userId;
    }

    public final EducationUiType getEducationUiType() {
        return this.educationUiType;
    }

    public final GestureType getGestureType() {
        return this.gestureType;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + ((this.educationUiType.hashCode() + (this.gestureType.hashCode() * 31)) * 31);
    }

    public String toString() {
        GestureType gestureType = this.gestureType;
        EducationUiType educationUiType = this.educationUiType;
        StringBuilder sb = new StringBuilder("EducationInfo(gestureType=");
        sb.append(gestureType);
        sb.append(", educationUiType=");
        sb.append(educationUiType);
        sb.append(", userId=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.userId, ")", sb);
    }
}
