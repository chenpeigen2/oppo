package com.oplus.pantanal.seedling.update;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.pantanal.seedling.bean.CancelPanelActionConfigEnum;
import com.oplus.pantanal.seedling.bean.PanelActionEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SeedlingCardOptions {
    public static final Companion Companion = new Companion(null);
    public static final int GRADE_1 = 1;
    public static final int GRADE_2 = 2;
    public static final int GRADE_3 = 3;
    public static final int GRADE_4 = 4;
    public static final int GRADE_5 = 5;
    private static final int GRADE_BASE = 0;
    public static final int REMIND_TYPE_NORMAL = 0;
    public static final int REMIND_TYPE_STRONG_ALWAYS = 13;
    public static final int REMIND_TYPE_STRONG_LONG = 12;
    public static final int REMIND_TYPE_STRONG_SHORT = 11;
    private CancelPanelActionConfigEnum cancelPanelActionConfig;
    private Integer controlAction;
    private String dataSourcePkgName;
    private Map<String, ? extends Object> extensibleActionMap;
    private Long focusTimestamp;
    private Integer grade;
    private boolean isMilestone;
    private Map<SeedlingHostEnum, Boolean> lockScreenShowHostMap;
    private List<Integer> notificationIdList;
    private String pageId;
    private Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> panelActionConfigMap;
    private int remindType;
    private boolean requestHideStatusBar;
    private Boolean requestShowPanel;
    private boolean shouldFocus;
    private Map<SeedlingHostEnum, Boolean> showHostMap;

    public /* synthetic */ SeedlingCardOptions(String str, String str2, boolean z, Boolean bool, boolean z2, Integer num, List list, Map map, Map map2, CancelPanelActionConfigEnum cancelPanelActionConfigEnum, Map map3, Integer num2, int i, boolean z3, Long l, Map map4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : map, (i2 & 256) != 0 ? null : map2, (i2 & 512) != 0 ? null : cancelPanelActionConfigEnum, (i2 & 1024) != 0 ? null : map3, (i2 & 2048) != 0 ? null : num2, (i2 & 4096) != 0 ? 0 : i, (i2 & 8192) == 0 ? z3 : false, (i2 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? null : l, (i2 & 32768) != 0 ? null : map4);
    }

    @Deprecated
    public static /* synthetic */ void getCancelPanelActionConfig$annotations() {
    }

    public final String component1() {
        return this.pageId;
    }

    public final CancelPanelActionConfigEnum component10() {
        return this.cancelPanelActionConfig;
    }

    public final Map<PanelActionEnum, CancelPanelActionConfigEnum> component11() {
        return this.panelActionConfigMap;
    }

    public final Integer component12() {
        return this.controlAction;
    }

    public final int component13() {
        return this.remindType;
    }

    public final boolean component14() {
        return this.shouldFocus;
    }

    public final Long component15() {
        return this.focusTimestamp;
    }

    public final Map<String, Object> component16() {
        return this.extensibleActionMap;
    }

    public final String component2() {
        return this.dataSourcePkgName;
    }

    public final boolean component3() {
        return this.isMilestone;
    }

    public final Boolean component4() {
        return this.requestShowPanel;
    }

    public final boolean component5() {
        return this.requestHideStatusBar;
    }

    public final Integer component6() {
        return this.grade;
    }

    public final List<Integer> component7() {
        return this.notificationIdList;
    }

    public final Map<SeedlingHostEnum, Boolean> component8() {
        return this.showHostMap;
    }

    public final Map<SeedlingHostEnum, Boolean> component9() {
        return this.lockScreenShowHostMap;
    }

    public final SeedlingCardOptions copy(String str, String str2, boolean z, Boolean bool, boolean z2, Integer num, List<Integer> list, Map<SeedlingHostEnum, Boolean> map, Map<SeedlingHostEnum, Boolean> map2, CancelPanelActionConfigEnum cancelPanelActionConfigEnum, Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map3, Integer num2, int i, boolean z3, Long l, Map<String, ? extends Object> map4) {
        return new SeedlingCardOptions(str, str2, z, bool, z2, num, list, map, map2, cancelPanelActionConfigEnum, map3, num2, i, z3, l, map4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingCardOptions)) {
            return false;
        }
        SeedlingCardOptions seedlingCardOptions = (SeedlingCardOptions) obj;
        return Intrinsics.areEqual(this.pageId, seedlingCardOptions.pageId) && Intrinsics.areEqual(this.dataSourcePkgName, seedlingCardOptions.dataSourcePkgName) && this.isMilestone == seedlingCardOptions.isMilestone && Intrinsics.areEqual(this.requestShowPanel, seedlingCardOptions.requestShowPanel) && this.requestHideStatusBar == seedlingCardOptions.requestHideStatusBar && Intrinsics.areEqual(this.grade, seedlingCardOptions.grade) && Intrinsics.areEqual(this.notificationIdList, seedlingCardOptions.notificationIdList) && Intrinsics.areEqual(this.showHostMap, seedlingCardOptions.showHostMap) && Intrinsics.areEqual(this.lockScreenShowHostMap, seedlingCardOptions.lockScreenShowHostMap) && this.cancelPanelActionConfig == seedlingCardOptions.cancelPanelActionConfig && Intrinsics.areEqual(this.panelActionConfigMap, seedlingCardOptions.panelActionConfigMap) && Intrinsics.areEqual(this.controlAction, seedlingCardOptions.controlAction) && this.remindType == seedlingCardOptions.remindType && this.shouldFocus == seedlingCardOptions.shouldFocus && Intrinsics.areEqual(this.focusTimestamp, seedlingCardOptions.focusTimestamp) && Intrinsics.areEqual(this.extensibleActionMap, seedlingCardOptions.extensibleActionMap);
    }

    public final CancelPanelActionConfigEnum getCancelPanelActionConfig() {
        return this.cancelPanelActionConfig;
    }

    public final Integer getControlAction() {
        return this.controlAction;
    }

    public final String getDataSourcePkgName() {
        return this.dataSourcePkgName;
    }

    public final Map<String, Object> getExtensibleActionMap() {
        return this.extensibleActionMap;
    }

    public final Long getFocusTimestamp() {
        return this.focusTimestamp;
    }

    public final Integer getGrade() {
        return this.grade;
    }

    public final Map<SeedlingHostEnum, Boolean> getLockScreenShowHostMap() {
        return this.lockScreenShowHostMap;
    }

    public final List<Integer> getNotificationIdList() {
        return this.notificationIdList;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final Map<PanelActionEnum, CancelPanelActionConfigEnum> getPanelActionConfigMap() {
        return this.panelActionConfigMap;
    }

    public final int getRemindType() {
        return this.remindType;
    }

    public final boolean getRequestHideStatusBar() {
        return this.requestHideStatusBar;
    }

    public final Boolean getRequestShowPanel() {
        return this.requestShowPanel;
    }

    public final boolean getShouldFocus() {
        return this.shouldFocus;
    }

    public final Map<SeedlingHostEnum, Boolean> getShowHostMap() {
        return this.showHostMap;
    }

    public int hashCode() {
        String str = this.pageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dataSourcePkgName;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isMilestone);
        Boolean bool = this.requestShowPanel;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.requestHideStatusBar);
        Integer num = this.grade;
        int iHashCode2 = (iM2 + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list = this.notificationIdList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<SeedlingHostEnum, Boolean> map = this.showHostMap;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<SeedlingHostEnum, Boolean> map2 = this.lockScreenShowHostMap;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        CancelPanelActionConfigEnum cancelPanelActionConfigEnum = this.cancelPanelActionConfig;
        int iHashCode6 = (iHashCode5 + (cancelPanelActionConfigEnum == null ? 0 : cancelPanelActionConfigEnum.hashCode())) * 31;
        Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map3 = this.panelActionConfigMap;
        int iHashCode7 = (iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Integer num2 = this.controlAction;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.remindType, (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31, 31), 31, this.shouldFocus);
        Long l = this.focusTimestamp;
        int iHashCode8 = (iM3 + (l == null ? 0 : l.hashCode())) * 31;
        Map<String, ? extends Object> map4 = this.extensibleActionMap;
        return iHashCode8 + (map4 != null ? map4.hashCode() : 0);
    }

    public final boolean isMilestone() {
        return this.isMilestone;
    }

    public final void setCancelPanelActionConfig(CancelPanelActionConfigEnum cancelPanelActionConfigEnum) {
        this.cancelPanelActionConfig = cancelPanelActionConfigEnum;
    }

    public final void setControlAction(Integer num) {
        this.controlAction = num;
    }

    public final void setDataSourcePkgName(String str) {
        this.dataSourcePkgName = str;
    }

    public final void setExtensibleActionMap(Map<String, ? extends Object> map) {
        this.extensibleActionMap = map;
    }

    public final void setFocusTimestamp(Long l) {
        this.focusTimestamp = l;
    }

    public final void setGrade(Integer num) {
        this.grade = num;
    }

    public final void setLockScreenShowHostMap(Map<SeedlingHostEnum, Boolean> map) {
        this.lockScreenShowHostMap = map;
    }

    public final void setMilestone(boolean z) {
        this.isMilestone = z;
    }

    public final void setNotificationIdList(List<Integer> list) {
        this.notificationIdList = list;
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setPanelActionConfigMap(Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map) {
        this.panelActionConfigMap = map;
    }

    public final void setRemindType(int i) {
        this.remindType = i;
    }

    public final void setRequestHideStatusBar(boolean z) {
        this.requestHideStatusBar = z;
    }

    public final void setRequestShowPanel(Boolean bool) {
        this.requestShowPanel = bool;
    }

    public final void setShouldFocus(boolean z) {
        this.shouldFocus = z;
    }

    public final void setShowHostMap(Map<SeedlingHostEnum, Boolean> map) {
        this.showHostMap = map;
    }

    public String toString() {
        String str = this.pageId;
        String str2 = this.dataSourcePkgName;
        boolean z = this.isMilestone;
        Boolean bool = this.requestShowPanel;
        boolean z2 = this.requestHideStatusBar;
        Integer num = this.grade;
        List<Integer> list = this.notificationIdList;
        Map<SeedlingHostEnum, Boolean> map = this.showHostMap;
        Map<SeedlingHostEnum, Boolean> map2 = this.lockScreenShowHostMap;
        CancelPanelActionConfigEnum cancelPanelActionConfigEnum = this.cancelPanelActionConfig;
        Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map3 = this.panelActionConfigMap;
        Integer num2 = this.controlAction;
        int i = this.remindType;
        boolean z3 = this.shouldFocus;
        Long l = this.focusTimestamp;
        Map<String, ? extends Object> map4 = this.extensibleActionMap;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SeedlingCardOptions(pageId=", str, ", dataSourcePkgName=", str2, ", isMilestone=");
        sbM.append(z);
        sbM.append(", requestShowPanel=");
        sbM.append(bool);
        sbM.append(", requestHideStatusBar=");
        sbM.append(z2);
        sbM.append(", grade=");
        sbM.append(num);
        sbM.append(", notificationIdList=");
        sbM.append(list);
        sbM.append(", showHostMap=");
        sbM.append(map);
        sbM.append(", lockScreenShowHostMap=");
        sbM.append(map2);
        sbM.append(", cancelPanelActionConfig=");
        sbM.append(cancelPanelActionConfigEnum);
        sbM.append(", panelActionConfigMap=");
        sbM.append(map3);
        sbM.append(", controlAction=");
        sbM.append(num2);
        sbM.append(", remindType=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, ", shouldFocus=", ", focusTimestamp=", sbM, z3);
        sbM.append(l);
        sbM.append(", extensibleActionMap=");
        sbM.append(map4);
        sbM.append(")");
        return sbM.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SeedlingCardOptions(String str, String str2, boolean z, Boolean bool, boolean z2, Integer num, List<Integer> list, Map<SeedlingHostEnum, Boolean> map, Map<SeedlingHostEnum, Boolean> map2, CancelPanelActionConfigEnum cancelPanelActionConfigEnum, Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map3, Integer num2, int i, boolean z3, Long l, Map<String, ? extends Object> map4) {
        this.pageId = str;
        this.dataSourcePkgName = str2;
        this.isMilestone = z;
        this.requestShowPanel = bool;
        this.requestHideStatusBar = z2;
        this.grade = num;
        this.notificationIdList = list;
        this.showHostMap = map;
        this.lockScreenShowHostMap = map2;
        this.cancelPanelActionConfig = cancelPanelActionConfigEnum;
        this.panelActionConfigMap = map3;
        this.controlAction = num2;
        this.remindType = i;
        this.shouldFocus = z3;
        this.focusTimestamp = l;
        this.extensibleActionMap = map4;
    }

    public SeedlingCardOptions() {
        this(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null, 65535, null);
    }
}
