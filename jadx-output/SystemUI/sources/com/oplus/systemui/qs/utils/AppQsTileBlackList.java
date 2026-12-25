package com.oplus.systemui.qs.utils;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppQsTileBlackList {
    private static final String TAG = "AppQsTileBlackList";
    public static final AppQsTileBlackList INSTANCE = new AppQsTileBlackList();
    private static final List<String> sAppQuickSettingsBlackList = new ArrayList();
    private static final List<String> sDefaultQuickSettingsBlackList = new ArrayList();
    private static final List<String> sTabletQuickSettingsBlackList = new ArrayList();

    public static final List<String> getAppQuickSettingsBlackList() {
        List<String> list = sAppQuickSettingsBlackList;
        return list.isEmpty() ? sDefaultQuickSettingsBlackList : list;
    }

    public static /* synthetic */ void getAppQuickSettingsBlackList$annotations() {
    }

    public static final List<String> getDefaultQuickSettingsBlackList() {
        return sDefaultQuickSettingsBlackList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void init(android.content.Context r5) throws android.content.res.Resources.NotFoundException {
        /*
            com.oplus.systemui.qs.utils.AppQsTileBlackList r0 = com.oplus.systemui.qs.utils.AppQsTileBlackList.INSTANCE
            r0.getClass()
            java.util.List<java.lang.String> r0 = com.oplus.systemui.qs.utils.AppQsTileBlackList.sDefaultQuickSettingsBlackList
            java.lang.String r1 = "custom(com.bluewhale.vpn.shadowsocks/.bg.TileService)"
            r0.add(r1)
            java.lang.String r1 = "sys_systemui_quicksettingstile_blacklist"
            java.util.List r1 = com.oplus.systemui.provider.ProviderUtil.getListFromLocalRomUpdateFile(r5, r1)
            if (r1 == 0) goto L28
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r2 = r1.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 != r3) goto L28
            java.util.List<java.lang.String> r0 = com.oplus.systemui.qs.utils.AppQsTileBlackList.sAppQuickSettingsBlackList
            r0.clear()
            r0.addAll(r1)
            goto L35
        L28:
            java.util.List<java.lang.String> r1 = com.oplus.systemui.qs.utils.AppQsTileBlackList.sAppQuickSettingsBlackList
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L35
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r0)
        L35:
            android.content.res.Resources r5 = r5.getResources()
            r0 = 2130903172(0x7f030084, float:1.7413154E38)
            java.lang.String[] r5 = r5.getStringArray(r0)
            int r0 = r5.length
            if (r0 != 0) goto L44
            goto L52
        L44:
            int r0 = r5.length
            r1 = 0
        L46:
            if (r1 >= r0) goto L52
            java.util.List<java.lang.String> r2 = com.oplus.systemui.qs.utils.AppQsTileBlackList.sTabletQuickSettingsBlackList
            r3 = r5[r1]
            r2.add(r3)
            int r1 = r1 + 1
            goto L46
        L52:
            java.util.List<java.lang.String> r5 = com.oplus.systemui.qs.utils.AppQsTileBlackList.sAppQuickSettingsBlackList
            java.util.List<java.lang.String> r0 = com.oplus.systemui.qs.utils.AppQsTileBlackList.sTabletQuickSettingsBlackList
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "initQuickSettingsBlackList sAppQuickSettingsBlackList: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " tabletBlackList: "
            r1.append(r5)
            r1.append(r0)
            java.lang.String r5 = r1.toString()
            r1 = 0
            r2 = 8
            java.lang.String r3 = "QuickSettings"
            java.lang.String r4 = "AppQsTileBlackList"
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r4, r5, r1, r2)
            com.oplusos.systemui.common.feature.FlavorOneFeatureOption r5 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.INSTANCE
            r5.getClass()
            boolean r5 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.sOtgAutoCloseAlarmDisable
            if (r5 == 0) goto L85
            java.lang.String r5 = "otg"
            r0.add(r5)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.utils.AppQsTileBlackList.init(android.content.Context):void");
    }

    public static final boolean isTabletBlackListTile(String str) {
        return CollectionsKt___CollectionsKt.contains(sTabletQuickSettingsBlackList, str);
    }

    public static final void setAppQuickSettingsBlackList(List<String> list) {
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        List<String> list2 = sAppQuickSettingsBlackList;
        list2.clear();
        list2.addAll(list);
    }
}
