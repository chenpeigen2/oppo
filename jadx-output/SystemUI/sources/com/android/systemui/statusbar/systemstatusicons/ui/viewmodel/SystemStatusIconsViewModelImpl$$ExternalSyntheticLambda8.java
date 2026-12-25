package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemStatusIconsViewModelImpl f$0;

    public /* synthetic */ SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SystemStatusIconsViewModelImpl systemStatusIconsViewModelImpl = this.f$0;
        switch (i) {
            case 0:
                return CollectionsKt__CollectionsKt.listOf(systemStatusIconsViewModelImpl.getAirplaneModeIcon(), systemStatusIconsViewModelImpl.getBluetoothIcon(), systemStatusIconsViewModelImpl.getConnectedDisplayIcon(), systemStatusIconsViewModelImpl.getDataSaverIcon(), systemStatusIconsViewModelImpl.getDeviceSatelliteIcon(), systemStatusIconsViewModelImpl.getEthernetIcon(), systemStatusIconsViewModelImpl.getHeadsetIcon(), systemStatusIconsViewModelImpl.getHotspotIcon(), systemStatusIconsViewModelImpl.getManagedProfileIcon(), systemStatusIconsViewModelImpl.getMobileIcons(), systemStatusIconsViewModelImpl.getMuteIcon(), systemStatusIconsViewModelImpl.getNextAlarmIcon(), systemStatusIconsViewModelImpl.getTtyIcon(), systemStatusIconsViewModelImpl.getVibrateIcon(), systemStatusIconsViewModelImpl.getVpnIcon(), systemStatusIconsViewModelImpl.getWifiIcon(), systemStatusIconsViewModelImpl.getZenModeIcon());
            default:
                return SystemStatusIconsViewModelImpl.$r8$lambda$NGuBjQWPeMl4VGb3LQfr7mrcQMY(systemStatusIconsViewModelImpl);
        }
    }
}
