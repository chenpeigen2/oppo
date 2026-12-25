package com.android.personalcontext.ace.visualizer.templates.call;

import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.service.personalcontext.insight.ContextInsight;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerGeneralCard {
    private final String cardExpandButtonAccessibilityContentDescription;
    private final RemoteAction dataSource;
    private final String date;
    private final String detailedText;
    private final Icon detailedTextIcon;
    private final String listUuid;
    private final ContextInsight originalInsight;
    private final String title;

    public CallVisualizerGeneralCard(String str, String str2, String str3, Icon icon, RemoteAction remoteAction, String str4, String str5, ContextInsight contextInsight) {
        this.title = str;
        this.date = str2;
        this.detailedText = str3;
        this.detailedTextIcon = icon;
        this.dataSource = remoteAction;
        this.cardExpandButtonAccessibilityContentDescription = str4;
        this.listUuid = str5;
        this.originalInsight = contextInsight;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.date;
    }

    public final String component3() {
        return this.detailedText;
    }

    public final Icon component4() {
        return this.detailedTextIcon;
    }

    public final RemoteAction component5() {
        return this.dataSource;
    }

    public final String component6() {
        return this.cardExpandButtonAccessibilityContentDescription;
    }

    public final String component7() {
        return this.listUuid;
    }

    public final ContextInsight component8() {
        return this.originalInsight;
    }

    public final CallVisualizerGeneralCard copy(String str, String str2, String str3, Icon icon, RemoteAction remoteAction, String str4, String str5, ContextInsight contextInsight) {
        return new CallVisualizerGeneralCard(str, str2, str3, icon, remoteAction, str4, str5, contextInsight);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallVisualizerGeneralCard)) {
            return false;
        }
        CallVisualizerGeneralCard callVisualizerGeneralCard = (CallVisualizerGeneralCard) obj;
        return Intrinsics.areEqual(this.title, callVisualizerGeneralCard.title) && Intrinsics.areEqual(this.date, callVisualizerGeneralCard.date) && Intrinsics.areEqual(this.detailedText, callVisualizerGeneralCard.detailedText) && Intrinsics.areEqual(this.detailedTextIcon, callVisualizerGeneralCard.detailedTextIcon) && Intrinsics.areEqual(this.dataSource, callVisualizerGeneralCard.dataSource) && Intrinsics.areEqual(this.cardExpandButtonAccessibilityContentDescription, callVisualizerGeneralCard.cardExpandButtonAccessibilityContentDescription) && Intrinsics.areEqual(this.listUuid, callVisualizerGeneralCard.listUuid) && Intrinsics.areEqual(this.originalInsight, callVisualizerGeneralCard.originalInsight);
    }

    public final String getCardExpandButtonAccessibilityContentDescription() {
        return this.cardExpandButtonAccessibilityContentDescription;
    }

    public final RemoteAction getDataSource() {
        return this.dataSource;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getDetailedText() {
        return this.detailedText;
    }

    public final Icon getDetailedTextIcon() {
        return this.detailedTextIcon;
    }

    public final String getListUuid() {
        return this.listUuid;
    }

    public final ContextInsight getOriginalInsight() {
        return this.originalInsight;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.date);
        String str = this.detailedText;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Icon icon = this.detailedTextIcon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        RemoteAction remoteAction = this.dataSource;
        return this.originalInsight.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode2 + (remoteAction != null ? remoteAction.hashCode() : 0)) * 31, 31, this.cardExpandButtonAccessibilityContentDescription), 31, this.listUuid);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.date;
        String str3 = this.detailedText;
        Icon icon = this.detailedTextIcon;
        RemoteAction remoteAction = this.dataSource;
        String str4 = this.cardExpandButtonAccessibilityContentDescription;
        String str5 = this.listUuid;
        ContextInsight contextInsight = this.originalInsight;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("CallVisualizerGeneralCard(title=", str, ", date=", str2, ", detailedText=");
        sbM.append(str3);
        sbM.append(", detailedTextIcon=");
        sbM.append(icon);
        sbM.append(", dataSource=");
        sbM.append(remoteAction);
        sbM.append(", cardExpandButtonAccessibilityContentDescription=");
        sbM.append(str4);
        sbM.append(", listUuid=");
        sbM.append(str5);
        sbM.append(", originalInsight=");
        sbM.append(contextInsight);
        sbM.append(")");
        return sbM.toString();
    }
}
