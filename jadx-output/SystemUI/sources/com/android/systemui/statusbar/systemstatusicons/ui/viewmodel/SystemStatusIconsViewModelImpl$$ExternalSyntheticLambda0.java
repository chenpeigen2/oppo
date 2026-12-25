package com.android.systemui.statusbar.systemstatusicons.ui.viewmodel;

import android.content.Context;
import com.android.systemui.statusbar.systemstatusicons.airplane.ui.viewmodel.AirplaneModeIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.alarm.ui.viewmodel.NextAlarmIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.bluetooth.ui.viewmodel.BluetoothIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.connecteddisplay.ui.viewmodel.ConnectedDisplayIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.datasaver.ui.viewmodel.DataSaverIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.devicesatellite.ui.viewmodel.DeviceBasedSatelliteIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ethernet.ui.viewmodel.EthernetIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.heaset.ui.viewmodel.HeadsetIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.hotspot.ui.viewmodel.HotspotIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.mobile.ui.viewmodel.MobileSystemStatusIconsViewModel;
import com.android.systemui.statusbar.systemstatusicons.profile.ui.viewmodel.ManagedProfileIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ringer.ui.viewmodel.MuteIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.ringer.ui.viewmodel.VibrateIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.tty.ui.viewmodel.TtyIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.vpn.ui.viewmodel.VpnIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.wifi.ui.viewmodel.WifiIconViewModel;
import com.android.systemui.statusbar.systemstatusicons.zenmode.ui.viewmodel.ZenModeIconViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Context f$1;

    public /* synthetic */ SystemStatusIconsViewModelImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AirplaneModeIconViewModel.Factory factory = (AirplaneModeIconViewModel.Factory) this.f$0;
                Context context = this.f$1;
                KProperty[] kPropertyArr = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory.create(context);
            case 1:
                BluetoothIconViewModel.Factory factory2 = (BluetoothIconViewModel.Factory) this.f$0;
                Context context2 = this.f$1;
                KProperty[] kPropertyArr2 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory2.create(context2);
            case 2:
                ConnectedDisplayIconViewModel.Factory factory3 = (ConnectedDisplayIconViewModel.Factory) this.f$0;
                Context context3 = this.f$1;
                KProperty[] kPropertyArr3 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory3.create(context3);
            case 3:
                DataSaverIconViewModel.Factory factory4 = (DataSaverIconViewModel.Factory) this.f$0;
                Context context4 = this.f$1;
                KProperty[] kPropertyArr4 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory4.create(context4);
            case 4:
                DeviceBasedSatelliteIconViewModel.Factory factory5 = (DeviceBasedSatelliteIconViewModel.Factory) this.f$0;
                Context context5 = this.f$1;
                KProperty[] kPropertyArr5 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory5.create(context5);
            case 5:
                EthernetIconViewModel.Factory factory6 = (EthernetIconViewModel.Factory) this.f$0;
                Context context6 = this.f$1;
                KProperty[] kPropertyArr6 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory6.create(context6);
            case 6:
                HeadsetIconViewModel.Factory factory7 = (HeadsetIconViewModel.Factory) this.f$0;
                Context context7 = this.f$1;
                KProperty[] kPropertyArr7 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory7.create(context7);
            case 7:
                HotspotIconViewModel.Factory factory8 = (HotspotIconViewModel.Factory) this.f$0;
                Context context8 = this.f$1;
                KProperty[] kPropertyArr8 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory8.create(context8);
            case 8:
                ManagedProfileIconViewModel.Factory factory9 = (ManagedProfileIconViewModel.Factory) this.f$0;
                Context context9 = this.f$1;
                KProperty[] kPropertyArr9 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory9.create(context9);
            case 9:
                MobileSystemStatusIconsViewModel.Factory factory10 = (MobileSystemStatusIconsViewModel.Factory) this.f$0;
                Context context10 = this.f$1;
                KProperty[] kPropertyArr10 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory10.create(context10);
            case 10:
                MuteIconViewModel.Factory factory11 = (MuteIconViewModel.Factory) this.f$0;
                Context context11 = this.f$1;
                KProperty[] kPropertyArr11 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory11.create(context11);
            case 11:
                NextAlarmIconViewModel.Factory factory12 = (NextAlarmIconViewModel.Factory) this.f$0;
                Context context12 = this.f$1;
                KProperty[] kPropertyArr12 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory12.create(context12);
            case 12:
                TtyIconViewModel.Factory factory13 = (TtyIconViewModel.Factory) this.f$0;
                Context context13 = this.f$1;
                KProperty[] kPropertyArr13 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory13.create(context13);
            case 13:
                VibrateIconViewModel.Factory factory14 = (VibrateIconViewModel.Factory) this.f$0;
                Context context14 = this.f$1;
                KProperty[] kPropertyArr14 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory14.create(context14);
            case 14:
                VpnIconViewModel.Factory factory15 = (VpnIconViewModel.Factory) this.f$0;
                Context context15 = this.f$1;
                KProperty[] kPropertyArr15 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory15.create(context15);
            case 15:
                WifiIconViewModel.Factory factory16 = (WifiIconViewModel.Factory) this.f$0;
                Context context16 = this.f$1;
                KProperty[] kPropertyArr16 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory16.create(context16);
            default:
                ZenModeIconViewModel.Factory factory17 = (ZenModeIconViewModel.Factory) this.f$0;
                Context context17 = this.f$1;
                KProperty[] kPropertyArr17 = SystemStatusIconsViewModelImpl.$$delegatedProperties;
                return factory17.create(context17);
        }
    }
}
