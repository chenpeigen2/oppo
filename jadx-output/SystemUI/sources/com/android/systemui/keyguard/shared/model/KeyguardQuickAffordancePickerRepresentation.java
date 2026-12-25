package com.android.systemui.keyguard.shared.model;

import android.content.Intent;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordancePickerRepresentation {
    private final Intent actionIntent;
    private final String actionText;
    private final Intent configureIntent;
    private final String explanation;
    public final int iconResourceId;
    private final String id;
    public final boolean isEnabled;
    private final String name;

    public KeyguardQuickAffordancePickerRepresentation(String str, String str2, int i, boolean z, String str3, String str4, Intent intent, Intent intent2) {
        this.id = str;
        this.name = str2;
        this.iconResourceId = i;
        this.isEnabled = z;
        this.explanation = str3;
        this.actionText = str4;
        this.actionIntent = intent;
        this.configureIntent = intent2;
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component5() {
        return this.explanation;
    }

    public final String component6() {
        return this.actionText;
    }

    public final Intent component7() {
        return this.actionIntent;
    }

    public final Intent component8() {
        return this.configureIntent;
    }

    public final KeyguardQuickAffordancePickerRepresentation copy(String str, String str2, int i, boolean z, String str3, String str4, Intent intent, Intent intent2) {
        return new KeyguardQuickAffordancePickerRepresentation(str, str2, i, z, str3, str4, intent, intent2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardQuickAffordancePickerRepresentation)) {
            return false;
        }
        KeyguardQuickAffordancePickerRepresentation keyguardQuickAffordancePickerRepresentation = (KeyguardQuickAffordancePickerRepresentation) obj;
        return Intrinsics.areEqual(this.id, keyguardQuickAffordancePickerRepresentation.id) && Intrinsics.areEqual(this.name, keyguardQuickAffordancePickerRepresentation.name) && this.iconResourceId == keyguardQuickAffordancePickerRepresentation.iconResourceId && this.isEnabled == keyguardQuickAffordancePickerRepresentation.isEnabled && Intrinsics.areEqual(this.explanation, keyguardQuickAffordancePickerRepresentation.explanation) && Intrinsics.areEqual(this.actionText, keyguardQuickAffordancePickerRepresentation.actionText) && Intrinsics.areEqual(this.actionIntent, keyguardQuickAffordancePickerRepresentation.actionIntent) && Intrinsics.areEqual(this.configureIntent, keyguardQuickAffordancePickerRepresentation.configureIntent);
    }

    public final Intent getActionIntent() {
        return this.actionIntent;
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final Intent getConfigureIntent() {
        return this.configureIntent;
    }

    public final String getExplanation() {
        return this.explanation;
    }

    public final int getIconResourceId() {
        return this.iconResourceId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.iconResourceId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name), 31), 31, this.isEnabled);
        String str = this.explanation;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.actionText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Intent intent = this.actionIntent;
        int iHashCode3 = (iHashCode2 + (intent == null ? 0 : intent.hashCode())) * 31;
        Intent intent2 = this.configureIntent;
        return iHashCode3 + (intent2 != null ? intent2.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.explanation;
        String str4 = this.actionText;
        Intent intent = this.actionIntent;
        Intent intent2 = this.configureIntent;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("KeyguardQuickAffordancePickerRepresentation(id=", str, ", name=", str2, ", iconResourceId=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.iconResourceId, ", isEnabled=", ", explanation=", sbM, this.isEnabled);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, ", actionText=", str4, ", actionIntent=");
        sbM.append(intent);
        sbM.append(", configureIntent=");
        sbM.append(intent2);
        sbM.append(")");
        return sbM.toString();
    }
}
