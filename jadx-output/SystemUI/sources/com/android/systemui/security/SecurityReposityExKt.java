package com.android.systemui.security;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.UserManager;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.qs.QSSecurityFooterUtils;
import com.android.systemui.security.data.model.SecurityModel;
import com.android.systemui.settings.UserTracker;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SecurityReposityExKt {
    private static final String LOCK_ASSISTANT_PACKAGE = "com.coloros.lockassistant";

    public static final CharSequence caCertsMessage(SecurityModel securityModel, Context context) {
        if (securityModel.getHasCACertInCurrentUser() || securityModel.getHasCACertInWorkProfile()) {
            return securityModel.isDeviceManaged ? context.getString(R.string.monitoring_description_management_ca_certificate) : securityModel.getHasCACertInWorkProfile() ? context.getString(R.string.monitoring_description_managed_profile_ca_certificate) : context.getString(R.string.monitoring_description_ca_certificate);
        }
        return null;
    }

    public static final String contentText(SecurityModel securityModel, Context context) {
        if (!securityModel.isDeviceManaged) {
            if (securityModel.getHasCACertInWorkProfile()) {
                return securityModel.getWorkProfileOrganizationName() == null ? context.getString(R.string.quick_settings_disclosure_managed_profile_monitoring) : context.getString(R.string.quick_settings_disclosure_named_managed_profile_monitoring, securityModel.getWorkProfileOrganizationName());
            }
            if (securityModel.getHasCACertInCurrentUser()) {
                return context.getString(R.string.quick_settings_disclosure_monitoring);
            }
            if (securityModel.getPrimaryVpnName() != null && securityModel.getWorkProfileVpnName() != null) {
                return context.getString(R.string.quick_settings_disclosure_vpns);
            }
            if (securityModel.getWorkProfileVpnName() != null) {
                return context.getString(R.string.quick_settings_disclosure_managed_profile_named_vpn, securityModel.getWorkProfileVpnName());
            }
            if (securityModel.getPrimaryVpnName() != null) {
                return securityModel.getHasWorkProfile() ? context.getString(R.string.quick_settings_disclosure_personal_profile_named_vpn, securityModel.getPrimaryVpnName()) : context.getString(R.string.quick_settings_disclosure_named_vpn, securityModel.getPrimaryVpnName());
            }
            if (securityModel.isProfileOwnerOfOrganizationOwnedDevice) {
                return securityModel.getWorkProfileOrganizationName() == null ? context.getString(R.string.quick_settings_disclosure_management) : context.getString(R.string.quick_settings_disclosure_named_management, securityModel.getWorkProfileOrganizationName());
            }
            return null;
        }
        if (securityModel.getHasCACertInCurrentUser() || securityModel.getHasCACertInWorkProfile() || securityModel.isNetworkLoggingEnabled) {
            return securityModel.getDeviceOwnerOrganizationName() == null ? context.getString(R.string.quick_settings_disclosure_management_monitoring) : context.getString(R.string.quick_settings_disclosure_named_management_monitoring, securityModel.getDeviceOwnerOrganizationName());
        }
        if (securityModel.getPrimaryVpnName() != null && securityModel.getWorkProfileVpnName() != null) {
            return securityModel.getDeviceOwnerOrganizationName() == null ? context.getString(R.string.quick_settings_disclosure_management_vpns) : context.getString(R.string.quick_settings_disclosure_named_management_vpns, securityModel.getDeviceOwnerOrganizationName());
        }
        if (securityModel.getPrimaryVpnName() == null && securityModel.getWorkProfileVpnName() == null) {
            return securityModel.getDeviceOwnerOrganizationName() == null ? context.getString(R.string.quick_settings_disclosure_management) : context.getString(R.string.quick_settings_disclosure_named_management, securityModel.getDeviceOwnerOrganizationName());
        }
        if (securityModel.getDeviceOwnerOrganizationName() == null) {
            String primaryVpnName = securityModel.getPrimaryVpnName();
            if (primaryVpnName == null) {
                primaryVpnName = securityModel.getWorkProfileVpnName();
            }
            return context.getString(R.string.quick_settings_disclosure_management_named_vpn, primaryVpnName);
        }
        String deviceOwnerOrganizationName = securityModel.getDeviceOwnerOrganizationName();
        String primaryVpnName2 = securityModel.getPrimaryVpnName();
        if (primaryVpnName2 == null) {
            primaryVpnName2 = securityModel.getWorkProfileVpnName();
        }
        return context.getString(R.string.quick_settings_disclosure_named_management_named_vpn, deviceOwnerOrganizationName, primaryVpnName2);
    }

    public static final int footerIconId(SecurityModel securityModel) {
        if (securityModel.isDeviceManaged || securityModel.isProfileOwnerOfOrganizationOwnedDevice) {
            return R.drawable.status_bar_qs_device_management_tip;
        }
        return 0;
    }

    public static final boolean isSecurityDisclosureVisible(SecurityModel securityModel, Context context, UserTracker userTracker) {
        ComponentName deviceOwnerComponentOnAnyUser;
        boolean z = UserManager.isDeviceInDemoMode(context) && userTracker.getUserInfo().isDemo();
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
        return (!(!securityModel.isDeviceManaged || z || Intrinsics.areEqual((devicePolicyManager == null || (deviceOwnerComponentOnAnyUser = devicePolicyManager.getDeviceOwnerComponentOnAnyUser()) == null) ? null : deviceOwnerComponentOnAnyUser.getPackageName(), LOCK_ASSISTANT_PACKAGE)) || securityModel.getHasCACertInCurrentUser() || securityModel.getHasCACertInWorkProfile() || securityModel.getPrimaryVpnName() != null || securityModel.getWorkProfileVpnName() != null || securityModel.isProfileOwnerOfOrganizationOwnedDevice) && !CustomizeFeatureOption.sHideOrganizationMsg;
    }

    public static final boolean isShowVpn(SecurityModel securityModel) {
        String primaryVpnName;
        return (securityModel.isDeviceManaged || securityModel.getHasWorkProfile() || (primaryVpnName = securityModel.getPrimaryVpnName()) == null || primaryVpnName.length() <= 0) ? false : true;
    }

    public static final boolean isVpnMode(SecurityModel securityModel) {
        if (!securityModel.isDeviceManaged) {
            if (securityModel.getHasCACertInCurrentUser() || securityModel.getHasCACertInWorkProfile()) {
                return false;
            }
            return (securityModel.getPrimaryVpnName() == null && securityModel.getWorkProfileVpnName() == null) ? false : true;
        }
        if (securityModel.getHasCACertInCurrentUser() || securityModel.getHasCACertInWorkProfile() || securityModel.isNetworkLoggingEnabled) {
            return false;
        }
        return (securityModel.getPrimaryVpnName() == null && securityModel.getWorkProfileVpnName() == null) ? false : true;
    }

    public static final CharSequence managementMessage(SecurityModel securityModel, Context context) {
        boolean z = securityModel.isDeviceManaged;
        boolean z2 = securityModel.isProfileOwnerOfOrganizationOwnedDevice;
        if (z || z2) {
            return (!z || securityModel.getDeviceOwnerOrganizationName() == null) ? (!z2 || securityModel.getWorkProfileOrganizationName() == null) ? context.getString(R.string.monitoring_description_management) : context.getString(R.string.monitoring_description_named_management, securityModel.getWorkProfileOrganizationName()) : context.getString(R.string.monitoring_description_named_management, securityModel.getDeviceOwnerOrganizationName());
        }
        return null;
    }

    public static final CharSequence networkLoggingMessage(SecurityModel securityModel, Context context) {
        if (securityModel.isNetworkLoggingEnabled) {
            return context.getString(R.string.monitoring_description_management_network_logging);
        }
        return null;
    }

    public static final String securityBody(SecurityModel securityModel, Context context, QSSecurityFooterUtils qSSecurityFooterUtils) {
        int i;
        CharSequence charSequenceManagementMessage = managementMessage(securityModel, context);
        StringBuilder sb = new StringBuilder();
        if (charSequenceManagementMessage != null) {
            sb.append(qSSecurityFooterUtils.getManagementTitle(securityModel.getDeviceOwnerOrganizationName()));
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            sb.append(charSequenceManagementMessage);
            i = 1;
        } else {
            i = 0;
            charSequenceManagementMessage = null;
        }
        CharSequence charSequenceCaCertsMessage = caCertsMessage(securityModel, context);
        if (charSequenceCaCertsMessage != null) {
            if (charSequenceManagementMessage != null) {
                sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            }
            i++;
            sb.append(context.getString(R.string.monitoring_subtitle_ca_certificate));
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            sb.append(charSequenceCaCertsMessage);
            charSequenceManagementMessage = charSequenceCaCertsMessage;
        }
        CharSequence charSequenceNetworkLoggingMessage = networkLoggingMessage(securityModel, context);
        if (charSequenceNetworkLoggingMessage != null) {
            if (charSequenceManagementMessage != null) {
                sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            }
            i++;
            sb.append(context.getString(R.string.monitoring_subtitle_network_logging));
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            sb.append(charSequenceNetworkLoggingMessage);
            charSequenceManagementMessage = charSequenceNetworkLoggingMessage;
        }
        CharSequence charSequenceVpnMessage = vpnMessage(securityModel, context);
        if (charSequenceVpnMessage != null) {
            if (charSequenceManagementMessage != null) {
                sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            }
            i++;
            sb.append(context.getString(R.string.monitoring_subtitle_vpn));
            sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            sb.append(charSequenceVpnMessage);
            charSequenceManagementMessage = charSequenceVpnMessage;
        }
        if (i > 1) {
            return sb.toString();
        }
        if (charSequenceManagementMessage != null) {
            return charSequenceManagementMessage.toString();
        }
        return null;
    }

    public static final CharSequence vpnMessage(SecurityModel securityModel, Context context) {
        String workProfileVpnName;
        String primaryVpnName = securityModel.getPrimaryVpnName();
        if ((primaryVpnName == null || primaryVpnName.length() == 0) && ((workProfileVpnName = securityModel.getWorkProfileVpnName()) == null || workProfileVpnName.length() == 0)) {
            return null;
        }
        if (!securityModel.isDeviceManaged) {
            return (securityModel.getPrimaryVpnName() == null || securityModel.getWorkProfileVpnName() == null) ? securityModel.getWorkProfileVpnName() != null ? context.getString(R.string.monitoring_description_managed_profile_named_vpn, securityModel.getWorkProfileVpnName()) : securityModel.getHasWorkProfile() ? context.getString(R.string.monitoring_description_personal_profile_named_vpn, securityModel.getPrimaryVpnName()) : context.getString(R.string.monitoring_message_named_vpn) : context.getString(R.string.monitoring_description_two_named_vpns, securityModel.getPrimaryVpnName(), securityModel.getWorkProfileVpnName());
        }
        if (securityModel.getPrimaryVpnName() != null && securityModel.getWorkProfileVpnName() != null) {
            return context.getString(R.string.monitoring_description_two_named_vpns, securityModel.getPrimaryVpnName(), securityModel.getWorkProfileVpnName());
        }
        String primaryVpnName2 = securityModel.getPrimaryVpnName();
        if (primaryVpnName2 == null) {
            primaryVpnName2 = securityModel.getWorkProfileVpnName();
        }
        return context.getString(R.string.monitoring_description_named_vpn, primaryVpnName2);
    }
}
