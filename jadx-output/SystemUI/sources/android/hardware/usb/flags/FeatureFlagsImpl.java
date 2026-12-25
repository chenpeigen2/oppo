package android.hardware.usb.flags;

import android.provider.DeviceConfig;
import io.grpc.Status$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FeatureFlagsImpl {
    public static boolean enableInputPowerLimitedWarning;
    public static boolean enableUsbDataComplianceWarning;
    public static boolean system_sw_usb_is_cached;

    public static void load_overrides_system_sw_usb() {
        try {
            DeviceConfig.Properties properties = DeviceConfig.getProperties("system_sw_usb", new String[0]);
            enableInputPowerLimitedWarning = properties.getBoolean("android.hardware.usb.flags.enable_input_power_limited_warning", false);
            properties.getBoolean("android.hardware.usb.flags.enable_report_usb_data_compliance_warning", false);
            enableUsbDataComplianceWarning = properties.getBoolean("android.hardware.usb.flags.enable_usb_data_compliance_warning", false);
            system_sw_usb_is_cached = true;
        } catch (NullPointerException e) {
            Status$$ExternalSyntheticBUOutline0.m("Cannot read value from namespace system_sw_usb from DeviceConfig. It could be that the code using flag executed before SettingsProvider initialization. Please use fixed read-only flag by adding is_fixed_read_only: true in flag declaration.", e);
        }
    }
}
