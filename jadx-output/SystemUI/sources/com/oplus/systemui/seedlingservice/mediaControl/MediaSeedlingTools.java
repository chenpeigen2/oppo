package com.oplus.systemui.seedlingservice.mediaControl;

import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.util.SeedlingTool;
import com.oplus.systemui.seedlingservice.datamanager.UiData;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaSeedlingTools {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "MediaSeedlingTools";
    private static final SeedlingCardOptions baseCardOptions;
    private static final SeedlingCardOptions disableNotificationCardOptions;
    private static final SeedlingCardOptions disableSecondHomeCardOptions;
    private static final SeedlingCardOptions disableStatusBarAndNotificationCardOptions;
    private static final SeedlingCardOptions disableStatusBarCardOptions;

    static {
        SeedlingHostEnum seedlingHostEnum = SeedlingHostEnum.Notification;
        Boolean bool = Boolean.TRUE;
        Pair pair = TuplesKt.to(seedlingHostEnum, bool);
        SeedlingHostEnum seedlingHostEnum2 = SeedlingHostEnum.StatusBar;
        Pair pair2 = TuplesKt.to(seedlingHostEnum2, bool);
        SeedlingHostEnum seedlingHostEnum3 = SeedlingHostEnum.SecondaryNotification;
        Pair pair3 = TuplesKt.to(seedlingHostEnum3, bool);
        SeedlingHostEnum seedlingHostEnum4 = SeedlingHostEnum.SecondaryLockScreen;
        Pair pair4 = TuplesKt.to(seedlingHostEnum4, bool);
        SeedlingHostEnum seedlingHostEnum5 = SeedlingHostEnum.AOD;
        Boolean bool2 = Boolean.FALSE;
        SeedlingCardOptions seedlingCardOptions = new SeedlingCardOptions(null, null, true, null, false, 4, null, MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to(seedlingHostEnum5, bool2)), MapsKt__MapsKt.mapOf(TuplesKt.to(seedlingHostEnum, bool), TuplesKt.to(seedlingHostEnum2, bool2)), null, null, null, 0, false, null, null, 65115, null);
        baseCardOptions = seedlingCardOptions;
        disableStatusBarCardOptions = seedlingCardOptions.copy((65403 & 1) != 0 ? seedlingCardOptions.pageId : null, (65403 & 2) != 0 ? seedlingCardOptions.dataSourcePkgName : null, (65403 & 4) != 0 ? seedlingCardOptions.isMilestone : true, (65403 & 8) != 0 ? seedlingCardOptions.requestShowPanel : null, (65403 & 16) != 0 ? seedlingCardOptions.requestHideStatusBar : false, (65403 & 32) != 0 ? seedlingCardOptions.grade : null, (65403 & 64) != 0 ? seedlingCardOptions.notificationIdList : null, (65403 & 128) != 0 ? seedlingCardOptions.showHostMap : MapsKt__MapsKt.mapOf(TuplesKt.to(seedlingHostEnum, bool), TuplesKt.to(seedlingHostEnum2, bool2), TuplesKt.to(seedlingHostEnum3, bool), TuplesKt.to(seedlingHostEnum4, bool)), (65403 & 256) != 0 ? seedlingCardOptions.lockScreenShowHostMap : null, (65403 & 512) != 0 ? seedlingCardOptions.cancelPanelActionConfig : null, (65403 & 1024) != 0 ? seedlingCardOptions.panelActionConfigMap : null, (65403 & 2048) != 0 ? seedlingCardOptions.controlAction : null, (65403 & 4096) != 0 ? seedlingCardOptions.remindType : 0, (65403 & 8192) != 0 ? seedlingCardOptions.shouldFocus : false, (65403 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? seedlingCardOptions.focusTimestamp : null, (65403 & 32768) != 0 ? seedlingCardOptions.extensibleActionMap : null);
        disableNotificationCardOptions = seedlingCardOptions.copy((65403 & 1) != 0 ? seedlingCardOptions.pageId : null, (65403 & 2) != 0 ? seedlingCardOptions.dataSourcePkgName : null, (65403 & 4) != 0 ? seedlingCardOptions.isMilestone : true, (65403 & 8) != 0 ? seedlingCardOptions.requestShowPanel : null, (65403 & 16) != 0 ? seedlingCardOptions.requestHideStatusBar : false, (65403 & 32) != 0 ? seedlingCardOptions.grade : null, (65403 & 64) != 0 ? seedlingCardOptions.notificationIdList : null, (65403 & 128) != 0 ? seedlingCardOptions.showHostMap : MapsKt__MapsKt.mapOf(TuplesKt.to(seedlingHostEnum, bool2), TuplesKt.to(seedlingHostEnum2, bool), TuplesKt.to(seedlingHostEnum3, bool), TuplesKt.to(seedlingHostEnum4, bool)), (65403 & 256) != 0 ? seedlingCardOptions.lockScreenShowHostMap : null, (65403 & 512) != 0 ? seedlingCardOptions.cancelPanelActionConfig : null, (65403 & 1024) != 0 ? seedlingCardOptions.panelActionConfigMap : null, (65403 & 2048) != 0 ? seedlingCardOptions.controlAction : null, (65403 & 4096) != 0 ? seedlingCardOptions.remindType : 0, (65403 & 8192) != 0 ? seedlingCardOptions.shouldFocus : false, (65403 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? seedlingCardOptions.focusTimestamp : null, (65403 & 32768) != 0 ? seedlingCardOptions.extensibleActionMap : null);
        disableStatusBarAndNotificationCardOptions = seedlingCardOptions.copy((65403 & 1) != 0 ? seedlingCardOptions.pageId : null, (65403 & 2) != 0 ? seedlingCardOptions.dataSourcePkgName : null, (65403 & 4) != 0 ? seedlingCardOptions.isMilestone : true, (65403 & 8) != 0 ? seedlingCardOptions.requestShowPanel : null, (65403 & 16) != 0 ? seedlingCardOptions.requestHideStatusBar : false, (65403 & 32) != 0 ? seedlingCardOptions.grade : null, (65403 & 64) != 0 ? seedlingCardOptions.notificationIdList : null, (65403 & 128) != 0 ? seedlingCardOptions.showHostMap : MapsKt__MapsKt.mapOf(TuplesKt.to(seedlingHostEnum, bool2), TuplesKt.to(seedlingHostEnum2, bool2), TuplesKt.to(seedlingHostEnum3, bool), TuplesKt.to(seedlingHostEnum4, bool)), (65403 & 256) != 0 ? seedlingCardOptions.lockScreenShowHostMap : null, (65403 & 512) != 0 ? seedlingCardOptions.cancelPanelActionConfig : null, (65403 & 1024) != 0 ? seedlingCardOptions.panelActionConfigMap : null, (65403 & 2048) != 0 ? seedlingCardOptions.controlAction : null, (65403 & 4096) != 0 ? seedlingCardOptions.remindType : 0, (65403 & 8192) != 0 ? seedlingCardOptions.shouldFocus : false, (65403 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? seedlingCardOptions.focusTimestamp : null, (65403 & 32768) != 0 ? seedlingCardOptions.extensibleActionMap : null);
        disableSecondHomeCardOptions = seedlingCardOptions.copy((65403 & 1) != 0 ? seedlingCardOptions.pageId : null, (65403 & 2) != 0 ? seedlingCardOptions.dataSourcePkgName : null, (65403 & 4) != 0 ? seedlingCardOptions.isMilestone : true, (65403 & 8) != 0 ? seedlingCardOptions.requestShowPanel : null, (65403 & 16) != 0 ? seedlingCardOptions.requestHideStatusBar : false, (65403 & 32) != 0 ? seedlingCardOptions.grade : null, (65403 & 64) != 0 ? seedlingCardOptions.notificationIdList : null, (65403 & 128) != 0 ? seedlingCardOptions.showHostMap : MapsKt__MapsKt.mapOf(TuplesKt.to(seedlingHostEnum, bool), TuplesKt.to(seedlingHostEnum2, bool), TuplesKt.to(seedlingHostEnum3, bool2), TuplesKt.to(seedlingHostEnum4, bool2)), (65403 & 256) != 0 ? seedlingCardOptions.lockScreenShowHostMap : null, (65403 & 512) != 0 ? seedlingCardOptions.cancelPanelActionConfig : null, (65403 & 1024) != 0 ? seedlingCardOptions.panelActionConfigMap : null, (65403 & 2048) != 0 ? seedlingCardOptions.controlAction : null, (65403 & 4096) != 0 ? seedlingCardOptions.remindType : 0, (65403 & 8192) != 0 ? seedlingCardOptions.shouldFocus : false, (65403 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? seedlingCardOptions.focusTimestamp : null, (65403 & 32768) != 0 ? seedlingCardOptions.extensibleActionMap : null);
    }

    public static /* synthetic */ SeedlingCardOptions getOptions$default(MediaSeedlingTools mediaSeedlingTools, boolean z, boolean z2, boolean z3, boolean z4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return mediaSeedlingTools.getOptions(z, z2, z3, z4, str);
    }

    public final SeedlingCardOptions getOptions(boolean z, boolean z2, boolean z3, boolean z4, String str) {
        if (z2 && z) {
            return disableStatusBarAndNotificationCardOptions;
        }
        if (z) {
            return disableStatusBarCardOptions;
        }
        if (z2) {
            return disableNotificationCardOptions;
        }
        if (z3) {
            return disableSecondHomeCardOptions;
        }
        SeedlingCardOptions seedlingCardOptions = baseCardOptions;
        return seedlingCardOptions.copy((65403 & 1) != 0 ? seedlingCardOptions.pageId : null, (65403 & 2) != 0 ? seedlingCardOptions.dataSourcePkgName : str, (65403 & 4) != 0 ? seedlingCardOptions.isMilestone : z4, (65403 & 8) != 0 ? seedlingCardOptions.requestShowPanel : null, (65403 & 16) != 0 ? seedlingCardOptions.requestHideStatusBar : false, (65403 & 32) != 0 ? seedlingCardOptions.grade : null, (65403 & 64) != 0 ? seedlingCardOptions.notificationIdList : null, (65403 & 128) != 0 ? seedlingCardOptions.showHostMap : null, (65403 & 256) != 0 ? seedlingCardOptions.lockScreenShowHostMap : null, (65403 & 512) != 0 ? seedlingCardOptions.cancelPanelActionConfig : null, (65403 & 1024) != 0 ? seedlingCardOptions.panelActionConfigMap : null, (65403 & 2048) != 0 ? seedlingCardOptions.controlAction : null, (65403 & 4096) != 0 ? seedlingCardOptions.remindType : 0, (65403 & 8192) != 0 ? seedlingCardOptions.shouldFocus : false, (65403 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? seedlingCardOptions.focusTimestamp : null, (65403 & 32768) != 0 ? seedlingCardOptions.extensibleActionMap : null);
    }

    public final void hideSeedlingCard(SeedlingCard seedlingCard, SeedlingCardOptions seedlingCardOptions) {
        SeedlingTool.INSTANCE.updateData(seedlingCard, null, seedlingCardOptions);
    }

    public final void updateSeedling(SeedlingCard seedlingCard, UiData uiData, SeedlingCardOptions seedlingCardOptions) {
        SeedlingTool.INSTANCE.updateData(seedlingCard, uiData.build(), seedlingCardOptions);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
