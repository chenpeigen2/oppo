package com.android.settingslib;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.UserInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.hardware.usb.UsbManager;
import android.hardware.usb.UsbPort;
import android.hardware.usb.UsbPortStatus;
import android.hardware.usb.flags.FeatureFlagsImpl;
import android.icu.text.NumberFormat;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.ServiceState;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.launcher3.icons.IconFactory;
import com.android.launcher3.util.UserIconInfo;
import com.android.users.UserType;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class Utils {

    @VisibleForTesting
    static final String STORAGE_MANAGER_ENABLED_PROPERTY = "ro.storage_manager.enabled";

    public static boolean containsIncompatibleChargers(Context context, String str) {
        List<UsbPort> ports;
        UsbPortStatus status;
        int[] complianceWarnings;
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "incompatible_charger_warning_disabled", 0) == 1) {
                Log.d(str, "containsIncompatibleChargers: disabled");
                return false;
            }
            UsbManager usbManager = (UsbManager) context.getSystemService(UsbManager.class);
            if (usbManager != null && (ports = usbManager.getPorts()) != null && !ports.isEmpty()) {
                for (UsbPort usbPort : ports) {
                    Log.d(str, "usbPort: " + usbPort);
                    if (usbPort.supportsComplianceWarnings() && (status = usbPort.getStatus()) != null && status.isConnected() && (complianceWarnings = status.getComplianceWarnings()) != null && complianceWarnings.length != 0) {
                        for (int i : complianceWarnings) {
                            if (!FeatureFlagsImpl.system_sw_usb_is_cached) {
                                FeatureFlagsImpl.load_overrides_system_sw_usb();
                            }
                            if (FeatureFlagsImpl.enableUsbDataComplianceWarning) {
                                if (!FeatureFlagsImpl.system_sw_usb_is_cached) {
                                    FeatureFlagsImpl.load_overrides_system_sw_usb();
                                }
                                if (FeatureFlagsImpl.enableInputPowerLimitedWarning) {
                                    if (i == 2 || i == 5) {
                                        return true;
                                    }
                                }
                            }
                            if (i == 1 || i == 2) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(str, "containsIncompatibleChargers()", e);
            return false;
        }
    }

    public static UserIconInfo fetchUserIconInfo(Context context, UserHandle userHandle) {
        UserType userType = UserType.MAIN;
        try {
            UserInfo userInfo = ((UserManager) context.getSystemService(UserManager.class)).getUserInfo(userHandle.getIdentifier());
            if (userInfo != null) {
                if (userInfo.isCloneProfile()) {
                    userType = UserType.CLONED;
                } else if (userInfo.isManagedProfile()) {
                    userType = UserType.WORK;
                } else if (userInfo.isPrivateProfile()) {
                    userType = UserType.PRIVATE;
                }
            }
        } catch (Exception unused) {
        }
        return new UserIconInfo(userHandle, userType);
    }

    public static String formatPercentage(int i) {
        return NumberFormat.getPercentInstance().format(i / 100.0d);
    }

    public static FastBitmapDrawable getBadgedIcon(Context context, ApplicationInfo applicationInfo) {
        Drawable drawableLoadUnbadgedIcon = applicationInfo.loadUnbadgedIcon(context.getPackageManager());
        UserHandle userHandleForUid = UserHandle.getUserHandleForUid(applicationInfo.uid);
        IconFactory iconFactoryObtain = IconFactory.obtain(context);
        try {
            FastBitmapDrawable fastBitmapDrawableNewIcon = iconFactoryObtain.createBadgedIconBitmap(drawableLoadUnbadgedIcon, new BaseIconFactory.IconOptions().setUser(fetchUserIconInfo(context, userHandleForUid))).newIcon(context);
            iconFactoryObtain.close();
            return fastBitmapDrawableNewIcon;
        } catch (Throwable th) {
            try {
                iconFactoryObtain.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static ColorStateList getColorAttr(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        try {
            return typedArrayObtainStyledAttributes.getColorStateList(0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int getColorAttrDefaultColor(int i, int i2, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static int getColorStateListDefaultColor(int i, Context context) {
        return context.getResources().getColorStateList(i, context.getTheme()).getDefaultColor();
    }

    public static int getThemeAttr(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static boolean isInService(ServiceState serviceState) {
        NetworkRegistrationInfo networkRegistrationInfo;
        if (serviceState == null) {
            return false;
        }
        int voiceRegState = serviceState.getVoiceRegState();
        if ((voiceRegState == 1 || voiceRegState == 2) && (networkRegistrationInfo = serviceState.getNetworkRegistrationInfo(2, 1)) != null && (networkRegistrationInfo.getRegistrationState() == 1 || networkRegistrationInfo.getRegistrationState() == 5)) {
            voiceRegState = 0;
        }
        return (voiceRegState == 3 || voiceRegState == 1 || voiceRegState == 2) ? false : true;
    }
}
