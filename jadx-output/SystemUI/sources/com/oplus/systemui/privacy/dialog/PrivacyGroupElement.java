package com.oplus.systemui.privacy.dialog;

import android.content.Intent;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyGroupElement {
    private final String appNameOrCustomLabel;
    private final CharSequence attributionLabel;
    private final String contentDescription;
    private String manageText;
    private final Intent navigationIntent;
    private final String packageName;
    private final String permGroupLabel;
    private final String permGroupName;
    private String usage;
    public final int userId;

    public PrivacyGroupElement(String str, String str2, String str3, String str4, String str5, String str6, CharSequence charSequence, Intent intent, String str7, int i) {
        this.contentDescription = str;
        this.permGroupName = str2;
        this.appNameOrCustomLabel = str3;
        this.manageText = str4;
        this.usage = str5;
        this.permGroupLabel = str6;
        this.attributionLabel = charSequence;
        this.navigationIntent = intent;
        this.packageName = str7;
        this.userId = i;
    }

    public final String component1() {
        return this.contentDescription;
    }

    public final String component2() {
        return this.permGroupName;
    }

    public final String component3() {
        return this.appNameOrCustomLabel;
    }

    public final String component4() {
        return this.manageText;
    }

    public final String component5() {
        return this.usage;
    }

    public final String component6() {
        return this.permGroupLabel;
    }

    public final CharSequence component7() {
        return this.attributionLabel;
    }

    public final Intent component8() {
        return this.navigationIntent;
    }

    public final String component9() {
        return this.packageName;
    }

    public final PrivacyGroupElement copy(String str, String str2, String str3, String str4, String str5, String str6, CharSequence charSequence, Intent intent, String str7, int i) {
        return new PrivacyGroupElement(str, str2, str3, str4, str5, str6, charSequence, intent, str7, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyGroupElement)) {
            return false;
        }
        PrivacyGroupElement privacyGroupElement = (PrivacyGroupElement) obj;
        return Intrinsics.areEqual(this.contentDescription, privacyGroupElement.contentDescription) && Intrinsics.areEqual(this.permGroupName, privacyGroupElement.permGroupName) && Intrinsics.areEqual(this.appNameOrCustomLabel, privacyGroupElement.appNameOrCustomLabel) && Intrinsics.areEqual(this.manageText, privacyGroupElement.manageText) && Intrinsics.areEqual(this.usage, privacyGroupElement.usage) && Intrinsics.areEqual(this.permGroupLabel, privacyGroupElement.permGroupLabel) && Intrinsics.areEqual(this.attributionLabel, privacyGroupElement.attributionLabel) && Intrinsics.areEqual(this.navigationIntent, privacyGroupElement.navigationIntent) && Intrinsics.areEqual(this.packageName, privacyGroupElement.packageName) && this.userId == privacyGroupElement.userId;
    }

    public final String getAppNameOrCustomLabel() {
        return this.appNameOrCustomLabel;
    }

    public final CharSequence getAttributionLabel() {
        return this.attributionLabel;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getManageText() {
        return this.manageText;
    }

    public final Intent getNavigationIntent() {
        return this.navigationIntent;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPermGroupLabel() {
        return this.permGroupLabel;
    }

    public final String getPermGroupName() {
        return this.permGroupName;
    }

    public final String getUsage() {
        return this.usage;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.contentDescription.hashCode() * 31, 31, this.permGroupName), 31, this.appNameOrCustomLabel), 31, this.manageText), 31, this.usage), 31, this.permGroupLabel);
        CharSequence charSequence = this.attributionLabel;
        int iHashCode = (iM + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Intent intent = this.navigationIntent;
        return Integer.hashCode(this.userId) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (intent != null ? intent.hashCode() : 0)) * 31, 31, this.packageName);
    }

    public final void setManageText(String str) {
        this.manageText = str;
    }

    public final void setUsage(String str) {
        this.usage = str;
    }

    public String toString() {
        String str = this.contentDescription;
        String str2 = this.permGroupName;
        String str3 = this.appNameOrCustomLabel;
        String str4 = this.manageText;
        String str5 = this.usage;
        String str6 = this.permGroupLabel;
        CharSequence charSequence = this.attributionLabel;
        Intent intent = this.navigationIntent;
        String str7 = this.packageName;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("PrivacyGroupElement(contentDescription=", str, ", permGroupName=", str2, ", appNameOrCustomLabel=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, ", manageText=", str4, ", usage=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str5, ", permGroupLabel=", str6, ", attributionLabel=");
        sbM.append((Object) charSequence);
        sbM.append(", navigationIntent=");
        sbM.append(intent);
        sbM.append(", packageName=");
        sbM.append(str7);
        sbM.append(", userId=");
        sbM.append(this.userId);
        sbM.append(")");
        return sbM.toString();
    }
}
