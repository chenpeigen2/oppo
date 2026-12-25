package com.oplus.systemui.scenario.host.api.data.model;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileInfo {
    private final Drawable activeIcon;
    private final String aliasName;
    private final ScenarioTileActionInfo clickAction;
    private final Drawable inactiveIcon;
    private final String label;
    private final ScenarioTileActionInfo longClickAction;
    private final ScenarioTileActionInfo secondaryClickAction;
    private final ScenarioTileActionInfo stateAction;
    private final ScenarioTileStatisticInfo statistic;
    public final int tileType;

    public ScenarioTileInfo(String str, String str2, int i, Drawable drawable, Drawable drawable2, ScenarioTileActionInfo scenarioTileActionInfo, ScenarioTileActionInfo scenarioTileActionInfo2, ScenarioTileActionInfo scenarioTileActionInfo3, ScenarioTileActionInfo scenarioTileActionInfo4, ScenarioTileStatisticInfo scenarioTileStatisticInfo) {
        this.aliasName = str;
        this.label = str2;
        this.tileType = i;
        this.activeIcon = drawable;
        this.inactiveIcon = drawable2;
        this.clickAction = scenarioTileActionInfo;
        this.stateAction = scenarioTileActionInfo2;
        this.longClickAction = scenarioTileActionInfo3;
        this.secondaryClickAction = scenarioTileActionInfo4;
        this.statistic = scenarioTileStatisticInfo;
    }

    public final String component1() {
        return this.aliasName;
    }

    public final ScenarioTileStatisticInfo component10() {
        return this.statistic;
    }

    public final String component2() {
        return this.label;
    }

    public final Drawable component4() {
        return this.activeIcon;
    }

    public final Drawable component5() {
        return this.inactiveIcon;
    }

    public final ScenarioTileActionInfo component6() {
        return this.clickAction;
    }

    public final ScenarioTileActionInfo component7() {
        return this.stateAction;
    }

    public final ScenarioTileActionInfo component8() {
        return this.longClickAction;
    }

    public final ScenarioTileActionInfo component9() {
        return this.secondaryClickAction;
    }

    public final ScenarioTileInfo copy(String str, String str2, int i, Drawable drawable, Drawable drawable2, ScenarioTileActionInfo scenarioTileActionInfo, ScenarioTileActionInfo scenarioTileActionInfo2, ScenarioTileActionInfo scenarioTileActionInfo3, ScenarioTileActionInfo scenarioTileActionInfo4, ScenarioTileStatisticInfo scenarioTileStatisticInfo) {
        return new ScenarioTileInfo(str, str2, i, drawable, drawable2, scenarioTileActionInfo, scenarioTileActionInfo2, scenarioTileActionInfo3, scenarioTileActionInfo4, scenarioTileStatisticInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileInfo)) {
            return false;
        }
        ScenarioTileInfo scenarioTileInfo = (ScenarioTileInfo) obj;
        return Intrinsics.areEqual(this.aliasName, scenarioTileInfo.aliasName) && Intrinsics.areEqual(this.label, scenarioTileInfo.label) && this.tileType == scenarioTileInfo.tileType && Intrinsics.areEqual(this.activeIcon, scenarioTileInfo.activeIcon) && Intrinsics.areEqual(this.inactiveIcon, scenarioTileInfo.inactiveIcon) && Intrinsics.areEqual(this.clickAction, scenarioTileInfo.clickAction) && Intrinsics.areEqual(this.stateAction, scenarioTileInfo.stateAction) && Intrinsics.areEqual(this.longClickAction, scenarioTileInfo.longClickAction) && Intrinsics.areEqual(this.secondaryClickAction, scenarioTileInfo.secondaryClickAction) && Intrinsics.areEqual(this.statistic, scenarioTileInfo.statistic);
    }

    public final Drawable getActiveIcon() {
        return this.activeIcon;
    }

    public final String getAliasName() {
        return this.aliasName;
    }

    public final ScenarioTileActionInfo getClickAction() {
        return this.clickAction;
    }

    public final Drawable getInactiveIcon() {
        return this.inactiveIcon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ScenarioTileActionInfo getLongClickAction() {
        return this.longClickAction;
    }

    public final ScenarioTileActionInfo getSecondaryClickAction() {
        return this.secondaryClickAction;
    }

    public final ScenarioTileActionInfo getStateAction() {
        return this.stateAction;
    }

    public final ScenarioTileStatisticInfo getStatistic() {
        return this.statistic;
    }

    public final int getTileType() {
        return this.tileType;
    }

    public final int hashCode() {
        int iHashCode = (this.inactiveIcon.hashCode() + ((this.activeIcon.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.tileType, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.aliasName.hashCode() * 31, 31, this.label), 31)) * 31)) * 31;
        ScenarioTileActionInfo scenarioTileActionInfo = this.clickAction;
        int iHashCode2 = (iHashCode + (scenarioTileActionInfo == null ? 0 : scenarioTileActionInfo.hashCode())) * 31;
        ScenarioTileActionInfo scenarioTileActionInfo2 = this.stateAction;
        int iHashCode3 = (iHashCode2 + (scenarioTileActionInfo2 == null ? 0 : scenarioTileActionInfo2.hashCode())) * 31;
        ScenarioTileActionInfo scenarioTileActionInfo3 = this.longClickAction;
        int iHashCode4 = (iHashCode3 + (scenarioTileActionInfo3 == null ? 0 : scenarioTileActionInfo3.hashCode())) * 31;
        ScenarioTileActionInfo scenarioTileActionInfo4 = this.secondaryClickAction;
        int iHashCode5 = (iHashCode4 + (scenarioTileActionInfo4 == null ? 0 : scenarioTileActionInfo4.hashCode())) * 31;
        ScenarioTileStatisticInfo scenarioTileStatisticInfo = this.statistic;
        return iHashCode5 + (scenarioTileStatisticInfo != null ? scenarioTileStatisticInfo.hashCode() : 0);
    }

    public String toString() {
        String str = this.aliasName;
        String str2 = this.label;
        Drawable drawable = this.activeIcon;
        Drawable drawable2 = this.inactiveIcon;
        ScenarioTileActionInfo scenarioTileActionInfo = this.clickAction;
        ScenarioTileActionInfo scenarioTileActionInfo2 = this.stateAction;
        ScenarioTileActionInfo scenarioTileActionInfo3 = this.longClickAction;
        ScenarioTileActionInfo scenarioTileActionInfo4 = this.secondaryClickAction;
        ScenarioTileStatisticInfo scenarioTileStatisticInfo = this.statistic;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ScenarioTileInfo(aliasName=", str, ", label=", str2, ", tileType=");
        sbM.append(this.tileType);
        sbM.append(", activeIcon=");
        sbM.append(drawable);
        sbM.append(", inactiveIcon=");
        sbM.append(drawable2);
        sbM.append(", clickAction=");
        sbM.append(scenarioTileActionInfo);
        sbM.append(", stateAction=");
        sbM.append(scenarioTileActionInfo2);
        sbM.append(", longClickAction=");
        sbM.append(scenarioTileActionInfo3);
        sbM.append(", secondaryClickAction=");
        sbM.append(scenarioTileActionInfo4);
        sbM.append(", statistic=");
        sbM.append(scenarioTileStatisticInfo);
        sbM.append(")");
        return sbM.toString();
    }
}
