package com.android.systemui.accessibility.keygesture.shared.model;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyGestureConfirmInfo {
    public final int actionKeyIconResId;
    private final List<DialogContentSection> contentSections;
    private final CharSequence contentText;
    public final int displayId;
    public final int keyGestureType;
    private final String targetName;
    private final String title;
    private final CharSequence ttsText;

    public KeyGestureConfirmInfo(int i, String str, CharSequence charSequence, List<DialogContentSection> list, String str2, int i2, int i3, CharSequence charSequence2) {
        this.keyGestureType = i;
        this.title = str;
        this.contentText = charSequence;
        this.contentSections = list;
        this.targetName = str2;
        this.actionKeyIconResId = i2;
        this.displayId = i3;
        this.ttsText = charSequence2;
    }

    public final String component2() {
        return this.title;
    }

    public final CharSequence component3() {
        return this.contentText;
    }

    public final List<DialogContentSection> component4() {
        return this.contentSections;
    }

    public final String component5() {
        return this.targetName;
    }

    public final CharSequence component8() {
        return this.ttsText;
    }

    public final KeyGestureConfirmInfo copy(int i, String str, CharSequence charSequence, List<DialogContentSection> list, String str2, int i2, int i3, CharSequence charSequence2) {
        return new KeyGestureConfirmInfo(i, str, charSequence, list, str2, i2, i3, charSequence2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyGestureConfirmInfo)) {
            return false;
        }
        KeyGestureConfirmInfo keyGestureConfirmInfo = (KeyGestureConfirmInfo) obj;
        return this.keyGestureType == keyGestureConfirmInfo.keyGestureType && Intrinsics.areEqual(this.title, keyGestureConfirmInfo.title) && Intrinsics.areEqual(this.contentText, keyGestureConfirmInfo.contentText) && Intrinsics.areEqual(this.contentSections, keyGestureConfirmInfo.contentSections) && Intrinsics.areEqual(this.targetName, keyGestureConfirmInfo.targetName) && this.actionKeyIconResId == keyGestureConfirmInfo.actionKeyIconResId && this.displayId == keyGestureConfirmInfo.displayId && Intrinsics.areEqual(this.ttsText, keyGestureConfirmInfo.ttsText);
    }

    public final int getActionKeyIconResId() {
        return this.actionKeyIconResId;
    }

    public final List<DialogContentSection> getContentSections() {
        return this.contentSections;
    }

    public final CharSequence getContentText() {
        return this.contentText;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final int getKeyGestureType() {
        return this.keyGestureType;
    }

    public final String getTargetName() {
        return this.targetName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final CharSequence getTtsText() {
        return this.ttsText;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.actionKeyIconResId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.contentText, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.keyGestureType) * 31, 31, this.title), 31), 31, this.contentSections), 31, this.targetName), 31), 31);
        CharSequence charSequence = this.ttsText;
        return iM + (charSequence == null ? 0 : charSequence.hashCode());
    }

    public String toString() {
        String str = this.title;
        CharSequence charSequence = this.contentText;
        List<DialogContentSection> list = this.contentSections;
        String str2 = this.targetName;
        CharSequence charSequence2 = this.ttsText;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(this.keyGestureType, "KeyGestureConfirmInfo(keyGestureType=", ", title=", str, ", contentText=");
        sbM.append((Object) charSequence);
        sbM.append(", contentSections=");
        sbM.append(list);
        sbM.append(", targetName=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(this.actionKeyIconResId, str2, ", actionKeyIconResId=", ", displayId=", sbM);
        sbM.append(this.displayId);
        sbM.append(", ttsText=");
        sbM.append((Object) charSequence2);
        sbM.append(")");
        return sbM.toString();
    }
}
