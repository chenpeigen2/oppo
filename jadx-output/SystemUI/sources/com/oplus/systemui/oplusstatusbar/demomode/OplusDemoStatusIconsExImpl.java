package com.oplus.systemui.oplusstatusbar.demomode;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.widget.LinearLayout;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.R;
import com.android.systemui.statusbar.demomode.OplusDemoStatusIconsEx;
import com.android.systemui.statusbar.phone.DemoStatusIcons;
import com.oplus.systemui.statusbar.phone.OplusStatusBarIcon;
import com.oplus.systemui.statusbar.widget.StatIconView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusDemoStatusIconsExImpl extends OplusDemoStatusIconsEx {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_SHOW = "show";
    private static final String TAG = "OplusDemoStatusIconsExImpl";
    private final Resources resources;
    private final Lazy slotAlarmClock$delegate;
    private final String slotBlockBanner;
    private final Lazy slotBluetooth$delegate;
    private final Lazy slotConnectedDisplay$delegate;
    private final Lazy slotDataSaver$delegate;
    private final String slotDemoAirplane;
    private final String slotDemoStealth;
    private final String slotDemoWirelessReverse;
    private final Lazy slotHeadset$delegate;
    private final String slotHighPerformance;
    private final Lazy slotLocation$delegate;
    private final String slotLogging;
    private final Lazy slotNfc$delegate;
    private final Lazy slotSatellite$delegate;
    private final Lazy slotVolume$delegate;
    private final Lazy slotVpn$delegate;
    private final Lazy slotWifi$delegate;
    private final Lazy slotZen$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusDemoStatusIconsExImpl(Resources resources) {
        this.resources = resources;
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(0);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotWifi$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda02 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(5);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotBluetooth$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda02);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda03 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(6);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotLocation$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda03);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda04 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(7);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotVolume$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda04);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda05 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(8);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotAlarmClock$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda05);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda06 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(9);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotZen$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda06);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda07 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(10);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotHeadset$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda07);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda08 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(11);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotNfc$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda08);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda09 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(1);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotVpn$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda09);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda010 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(2);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotDataSaver$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda010);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda011 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(3);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda011.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotConnectedDisplay$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda011);
        OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0 oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda012 = new OplusDemoStatusIconsExImpl$$ExternalSyntheticLambda0(4);
        oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda012.f$0 = this;
        VarHandle.storeStoreFence();
        this.slotSatellite$delegate = LazyKt__LazyJVMKt.lazy(oplusDemoStatusIconsExImpl$$ExternalSyntheticLambda012);
        this.slotHighPerformance = "high_performance";
        this.slotLogging = "logging";
        this.slotBlockBanner = "block_banner";
        this.slotDemoWirelessReverse = "oplus_demo_wireless_reverse";
        this.slotDemoStealth = "oplus_demo_stealth_mode";
        this.slotDemoAirplane = "oplus_demo_airplane";
    }

    private final String getSlotAlarmClock() {
        return (String) this.slotAlarmClock$delegate.getValue();
    }

    private final String getSlotBluetooth() {
        return (String) this.slotBluetooth$delegate.getValue();
    }

    private final String getSlotConnectedDisplay() {
        return (String) this.slotConnectedDisplay$delegate.getValue();
    }

    private final String getSlotDataSaver() {
        return (String) this.slotDataSaver$delegate.getValue();
    }

    private final String getSlotHeadset() {
        return (String) this.slotHeadset$delegate.getValue();
    }

    private final String getSlotLocation() {
        return (String) this.slotLocation$delegate.getValue();
    }

    private final String getSlotNfc() {
        return (String) this.slotNfc$delegate.getValue();
    }

    private final String getSlotSatellite() {
        return (String) this.slotSatellite$delegate.getValue();
    }

    private final String getSlotVolume() {
        return (String) this.slotVolume$delegate.getValue();
    }

    private final String getSlotVpn() {
        return (String) this.slotVpn$delegate.getValue();
    }

    private final String getSlotWifi() {
        return (String) this.slotWifi$delegate.getValue();
    }

    private final String getSlotZen() {
        return (String) this.slotZen$delegate.getValue();
    }

    public static void updateIcon$default(Bundle bundle, DemoStatusIcons demoStatusIcons, String str, String str2, int i) {
        String string;
        if (bundle == null || (string = bundle.getString(str2)) == null) {
            return;
        }
        if (!EXTRA_SHOW.equals(string)) {
            demoStatusIcons.updateSlot(0, str, false);
        } else {
            demoStatusIcons.updateSlot(0, str, false);
            demoStatusIcons.updateSlot(i, str, false);
        }
    }

    @Override // com.android.systemui.statusbar.demomode.OplusDemoStatusIconsEx
    public void dispatchDemoCommand(String str, Bundle bundle, DemoStatusIcons demoStatusIcons) {
        String string;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusDemoStatusIconsExImpl-->".concat("dispatchDemoCommand command:" + str + " args:" + bundle));
        }
        updateIcon$default(bundle, demoStatusIcons, getSlotWifi(), "stat_signal_wifi_signal_0", R.drawable.stat_signal_wifi_signal_0);
        updateIcon$default(bundle, demoStatusIcons, getSlotWifi(), "stat_signal_wifi_signal_1", R.drawable.stat_signal_wifi_signal_1);
        updateIcon$default(bundle, demoStatusIcons, getSlotWifi(), "stat_signal_wifi_signal_2", R.drawable.stat_signal_wifi_signal_2);
        updateIcon$default(bundle, demoStatusIcons, getSlotWifi(), "stat_signal_wifi_signal_3", R.drawable.stat_signal_wifi_signal_3);
        updateIcon$default(bundle, demoStatusIcons, getSlotWifi(), "stat_signal_wifi_signal_4", R.drawable.stat_signal_wifi_signal_4);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_sys_data_bluetooth", R.drawable.stat_sys_data_bluetooth);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_0", R.drawable.stat_bt_battery_black_0);
        updateIconBluetoothLowComposite(bundle, demoStatusIcons, "stat_bt_battery_low_1", R.drawable.stat_bt_battery_low_1);
        updateIconBluetoothLowComposite(bundle, demoStatusIcons, "stat_bt_battery_low_2", R.drawable.stat_bt_battery_low_2);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_3", R.drawable.stat_bt_battery_black_3);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_4", R.drawable.stat_bt_battery_black_4);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_5", R.drawable.stat_bt_battery_black_5);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_6", R.drawable.stat_bt_battery_black_6);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_7", R.drawable.stat_bt_battery_black_7);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_8", R.drawable.stat_bt_battery_black_8);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_bt_battery_black_9", R.drawable.stat_bt_battery_black_9);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_sys_data_bluetooth_connected_ing", R.drawable.stat_sys_data_bluetooth_connected_ing);
        updateIcon$default(bundle, demoStatusIcons, getSlotBluetooth(), "stat_sys_data_bluetooth_connected_stop", R.drawable.stat_sys_data_bluetooth_connected_stop);
        updateIcon$default(bundle, demoStatusIcons, getSlotLocation(), "stat_sys_location", R.drawable.stat_sys_location);
        updateIcon$default(bundle, demoStatusIcons, getSlotVolume(), "stat_sys_ringer_vibrate", R.drawable.stat_sys_ringer_vibrate);
        updateIcon$default(bundle, demoStatusIcons, getSlotVolume(), "stat_sys_ringer_silent", R.drawable.stat_sys_ringer_silent);
        updateIcon$default(bundle, demoStatusIcons, getSlotAlarmClock(), "stat_sys_alarm", R.drawable.stat_sys_alarm);
        updateIcon$default(bundle, demoStatusIcons, this.slotHighPerformance, "stat_sys_high_performance", R.drawable.stat_sys_high_performance);
        updateIcon$default(bundle, demoStatusIcons, getSlotZen(), "stat_sys_dnd", R.drawable.stat_sys_dnd);
        updateIcon$default(bundle, demoStatusIcons, getSlotHeadset(), "stat_sys_headset", R.drawable.stat_sys_headset);
        updateIcon$default(bundle, demoStatusIcons, getSlotNfc(), "stat_sys_nfc", R.drawable.stat_sys_nfc);
        updateIcon$default(bundle, demoStatusIcons, getSlotVpn(), "stat_sys_vpn_ic", R.drawable.stat_sys_vpn_ic);
        updateIcon$default(bundle, demoStatusIcons, getSlotDataSaver(), "stat_sys_data_saver", R.drawable.stat_sys_data_saver);
        updateIcon$default(bundle, demoStatusIcons, this.slotLogging, "stat_sys_logging", R.drawable.stat_sys_logging);
        updateIcon$default(bundle, demoStatusIcons, this.slotDemoWirelessReverse, "stat_charge_wireless_reverse", R.drawable.stat_charge_wireless_reverse);
        updateIcon$default(bundle, demoStatusIcons, this.slotBlockBanner, "stat_sys_tool_block_banner_on", R.drawable.stat_sys_tool_block_banner_on);
        updateIcon$default(bundle, demoStatusIcons, getSlotSatellite(), "stat_satellite_icon", R.drawable.stat_satellite_icon);
        updateIcon$default(bundle, demoStatusIcons, getSlotConnectedDisplay(), "connected_display", R.drawable.stat_sys_connected_display);
        String str2 = this.slotDemoStealth;
        if (bundle != null && (string = bundle.getString("stat_stealth_mode")) != null) {
            if (EXTRA_SHOW.equals(string)) {
                demoStatusIcons.updateSlot(0, str2, false);
                demoStatusIcons.updateSlot(R.drawable.stat_stealth_mode, str2, true);
            } else {
                demoStatusIcons.updateSlot(0, str2, false);
            }
        }
        updateIcon$default(bundle, demoStatusIcons, this.slotDemoAirplane, "stat_sys_airplane_mode", R.drawable.stat_sys_airplane_mode);
    }

    public final void updateIconBluetoothLowComposite(Bundle bundle, DemoStatusIcons demoStatusIcons, String str, int i) {
        String string;
        if (bundle == null || (string = bundle.getString(str)) == null) {
            return;
        }
        if (!EXTRA_SHOW.equals(string)) {
            demoStatusIcons.updateSlot(0, getSlotBluetooth(), false);
            return;
        }
        demoStatusIcons.updateSlot(0, getSlotBluetooth(), false);
        Context context = demoStatusIcons.getContext();
        String packageName = context.getPackageName();
        UserHandle userHandle = UserHandle.SYSTEM;
        packageName.getClass();
        OplusStatusBarIcon oplusStatusBarIcon = new OplusStatusBarIcon(userHandle, packageName, Icon.createWithResource(packageName, R.drawable.stat_bt_battery_black_0), 0, 0, "Demo", StatusBarIcon.Type.SystemIcon);
        ((StatusBarIcon) oplusStatusBarIcon).visible = true;
        oplusStatusBarIcon.setForeDrawableResId(i);
        StatIconView statIconView = new StatIconView(context, getSlotBluetooth(), false);
        statIconView.setTag(getSlotBluetooth());
        statIconView.set(oplusStatusBarIcon);
        int demoIconTint = demoStatusIcons.getDemoIconTint();
        demoStatusIcons.getDemoIconContrastTint();
        statIconView.setStaticDrawableColor(demoIconTint);
        statIconView.setDecorColor(demoStatusIcons.getDemoIconTint());
        statIconView.setIsIconColorable(true);
        demoStatusIcons.addView(statIconView, 0, new LinearLayout.LayoutParams(-2, demoStatusIcons.getDemoIconHeightPx()));
    }
}
