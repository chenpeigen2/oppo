package com.android.wifitrackerlib;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityDiagnosticsManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.MloLink;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.os.BuildCompat;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class Utils {
    public static String bandToBandString(int i, Context context) {
        return i != 1 ? i != 2 ? i != 8 ? context.getResources().getString(R.string.wifitrackerlib_wifi_band_unknown) : context.getResources().getString(R.string.wifitrackerlib_wifi_band_6_ghz) : context.getResources().getString(R.string.wifitrackerlib_wifi_band_5_ghz) : context.getResources().getString(R.string.wifitrackerlib_wifi_band_24_ghz);
    }

    public static String frequencyToBandString(int i, Context context) {
        return bandToBandString((i < 2400 || i >= 2500) ? (i < 4900 || i >= 5900) ? (i < 5925 || i >= 7125) ? 0 : 8 : 2 : 1, context);
    }

    public static ScanResult getBestScanResultByLevel(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return (ScanResult) Collections.max(list, Comparator.comparingInt(new Utils$$ExternalSyntheticLambda4()));
    }

    public static String getConnectedDescription(Context context, WifiConfiguration wifiConfiguration, NetworkCapabilities networkCapabilities, WifiInfo wifiInfo, boolean z, boolean z2, ConnectivityDiagnosticsManager.ConnectivityReport connectivityReport) {
        StringJoiner stringJoiner = new StringJoiner(context.getString(R.string.wifitrackerlib_summary_separator));
        boolean zHasCapability = networkCapabilities.hasCapability(16);
        boolean zHasCapability2 = networkCapabilities.hasCapability(17);
        boolean zHasCapability3 = networkCapabilities.hasCapability(24);
        boolean z3 = wifiConfiguration != null && wifiConfiguration.isNoInternetAccessExpected();
        boolean z4 = !zHasCapability && networkCapabilities.isPrivateDnsBroken();
        boolean z5 = (zHasCapability || zHasCapability3 || connectivityReport != null || z3) ? false : true;
        boolean z6 = networkCapabilities.hasCapability(22) || networkCapabilities.hasCapability(26);
        String suggestionOrSpecifierLabel = (wifiConfiguration == null || !(wifiConfiguration.fromWifiNetworkSuggestion || wifiConfiguration.fromWifiNetworkSpecifier)) ? null : getSuggestionOrSpecifierLabel(context, wifiConfiguration);
        if (!zHasCapability) {
            z = !(z5 || zHasCapability2 || z4 || z3) || z6;
        }
        if (!TextUtils.isEmpty(suggestionOrSpecifierLabel)) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_connected_via_app, suggestionOrSpecifierLabel));
        } else if (z) {
            stringJoiner.add(context.getResources().getStringArray(R.array.wifitrackerlib_wifi_status)[NetworkInfo.DetailedState.CONNECTED.ordinal()]);
        }
        if (z && wifiInfo != null && wifiInfo.getCurrentSecurityType() == 1) {
            stringJoiner.add(context.getString(R.string.wifi_connected_less_secure, getSecurityString(context, Arrays.asList(1), false)));
        }
        if (z2) {
            stringJoiner.add(context.getString(R.string.wifi_connected_low_quality));
        }
        if (zHasCapability2) {
            stringJoiner.add(context.getString(context.getResources().getIdentifier("network_available_sign_in", "string", "android")));
        } else if (zHasCapability3) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_limited_connection));
        } else if (z5) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_checking_for_internet_access));
        } else if (z4) {
            stringJoiner.add(context.getString(R.string.wifitrackerlib_private_dns_broken));
        } else if (!zHasCapability) {
            if (z3) {
                stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_connected_cannot_provide_internet));
            } else {
                stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_no_internet));
            }
        }
        return stringJoiner.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getDisconnectedDescription(com.android.wifitrackerlib.WifiTrackerInjector r5, android.content.Context r6, android.net.wifi.WifiConfiguration r7, boolean r8) {
        /*
            java.lang.String r5 = ""
            if (r6 == 0) goto L10f
            if (r7 != 0) goto L8
            goto L10f
        L8:
            java.util.StringJoiner r0 = new java.util.StringJoiner
            r1 = 2131957410(0x7f1316a2, float:1.9551403E38)
            java.lang.String r1 = r6.getString(r1)
            r0.<init>(r1)
            if (r8 == 0) goto L21
            r8 = 2131957425(0x7f1316b1, float:1.9551434E38)
            java.lang.String r8 = r6.getString(r8)
            r0.add(r8)
            goto L48
        L21:
            boolean r8 = r7.fromWifiNetworkSuggestion
            if (r8 == 0) goto L3e
            java.lang.String r8 = getSuggestionOrSpecifierLabel(r6, r7)
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 != 0) goto L48
            r1 = 2131957383(0x7f131687, float:1.9551348E38)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r8 = r6.getString(r1, r8)
            r0.add(r8)
            goto L48
        L3e:
            r8 = 2131957435(0x7f1316bb, float:1.9551454E38)
            java.lang.String r8 = r6.getString(r8)
            r0.add(r8)
        L48:
            android.net.wifi.WifiConfiguration$NetworkSelectionStatus r8 = r7.getNetworkSelectionStatus()
            int r1 = r8.getNetworkSelectionStatus()
            r2 = 2131957422(0x7f1316ae, float:1.9551428E38)
            r3 = 2
            r4 = 2131957423(0x7f1316af, float:1.955143E38)
            if (r1 == 0) goto Laa
            int r1 = r8.getNetworkSelectionDisableReason()
            switch(r1) {
                case 1: goto La2;
                case 2: goto L9d;
                case 3: goto L97;
                case 4: goto L8e;
                case 5: goto L9d;
                case 6: goto L8e;
                case 7: goto L60;
                case 8: goto L85;
                case 9: goto L9d;
                case 10: goto L60;
                case 11: goto L60;
                case 12: goto L6a;
                case 13: goto L61;
                default: goto L60;
            }
        L60:
            goto Lc7
        L61:
            r5 = 2131957424(0x7f1316b0, float:1.9551432E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        L6a:
            boolean r5 = r8.hasEverConnected()
            if (r5 != 0) goto L7c
            int r5 = r8.getDisableReasonCounter(r3)
            if (r5 <= 0) goto L7c
            java.lang.String r5 = r6.getString(r4)
            goto L102
        L7c:
            r5 = 2131957420(0x7f1316ac, float:1.9551423E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        L85:
            r5 = 2131957418(0x7f1316aa, float:1.955142E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        L8e:
            r5 = 2131957432(0x7f1316b8, float:1.9551448E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        L97:
            java.lang.String r5 = r6.getString(r2)
            goto L102
        L9d:
            java.lang.String r5 = r6.getString(r4)
            goto L102
        La2:
            r5 = 2131957421(0x7f1316ad, float:1.9551425E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        Laa:
            int r1 = r8.getDisableReasonCounter(r3)
            if (r1 <= 0) goto Lbb
            boolean r1 = r8.hasEverConnected()
            if (r1 != 0) goto Lbb
            java.lang.String r5 = r6.getString(r4)
            goto L102
        Lbb:
            r1 = 3
            int r8 = r8.getDisableReasonCounter(r1)
            if (r8 <= 0) goto Lc7
            java.lang.String r5 = r6.getString(r2)
            goto L102
        Lc7:
            int r7 = r7.getRecentFailureReason()
            r8 = 17
            if (r7 == r8) goto Lfb
            switch(r7) {
                case 1002: goto Lfb;
                case 1003: goto Lf3;
                case 1004: goto Lfb;
                case 1005: goto Leb;
                case 1006: goto Le3;
                case 1007: goto Leb;
                case 1008: goto Leb;
                case 1009: goto Ldb;
                case 1010: goto Ldb;
                case 1011: goto Ld3;
                default: goto Ld2;
            }
        Ld2:
            goto L102
        Ld3:
            r5 = 2131957431(0x7f1316b7, float:1.9551446E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        Ldb:
            r5 = 2131957429(0x7f1316b5, float:1.9551442E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        Le3:
            r5 = 2131957428(0x7f1316b4, float:1.955144E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        Leb:
            r5 = 2131957427(0x7f1316b3, float:1.9551438E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        Lf3:
            r5 = 2131957434(0x7f1316ba, float:1.9551452E38)
            java.lang.String r5 = r6.getString(r5)
            goto L102
        Lfb:
            r5 = 2131957413(0x7f1316a5, float:1.955141E38)
            java.lang.String r5 = r6.getString(r5)
        L102:
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L10b
            r0.add(r5)
        L10b:
            java.lang.String r5 = r0.toString()
        L10f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.Utils.getDisconnectedDescription(com.android.wifitrackerlib.WifiTrackerInjector, android.content.Context, android.net.wifi.WifiConfiguration, boolean):java.lang.String");
    }

    public static String getMaxSupportedLinkSpeedString(Context context, WifiInfo wifiInfo, boolean z) {
        if (wifiInfo == null) {
            return "";
        }
        if (wifiInfo.getAssociatedMloLinks().size() > 1) {
            StringJoiner stringJoiner = new StringJoiner(context.getString(R.string.wifitrackerlib_multiband_separator));
            for (MloLink mloLink : wifiInfo.getAssociatedMloLinks()) {
                int maxSupportedTxLinkSpeedMbps = z ? mloLink.getMaxSupportedTxLinkSpeedMbps() : mloLink.getMaxSupportedRxLinkSpeedMbps();
                if (maxSupportedTxLinkSpeedMbps > 0) {
                    stringJoiner.add(context.getString(R.string.wifitrackerlib_link_speed_on_band, context.getString(R.string.wifitrackerlib_link_speed_mbps, Integer.valueOf(maxSupportedTxLinkSpeedMbps)), bandToBandString(mloLink.getBand(), context)));
                }
            }
            if (stringJoiner.length() > 0) {
                return stringJoiner.toString();
            }
        }
        int maxSupportedTxLinkSpeedMbps2 = z ? wifiInfo.getMaxSupportedTxLinkSpeedMbps() : wifiInfo.getMaxSupportedRxLinkSpeedMbps();
        return maxSupportedTxLinkSpeedMbps2 <= 0 ? "" : context.getString(R.string.wifitrackerlib_link_speed_mbps, Integer.valueOf(maxSupportedTxLinkSpeedMbps2));
    }

    public static String getMeteredDescription(Context context, WifiEntry wifiEntry) {
        return context != null ? (wifiEntry.canSetMeteredChoice() || wifiEntry.getMeteredChoice() == 1) ? wifiEntry.getMeteredChoice() == 1 ? context.getString(R.string.wifitrackerlib_wifi_metered_label) : wifiEntry.getMeteredChoice() == 2 ? context.getString(R.string.wifitrackerlib_wifi_unmetered_label) : wifiEntry.isMetered() ? context.getString(R.string.wifitrackerlib_wifi_metered_label) : "" : "" : "";
    }

    public static InetAddress getNetworkPart(InetAddress inetAddress, int i) {
        byte[] address = inetAddress.getAddress();
        if (i < 0 || i > address.length * 8) {
            Path$$ExternalSyntheticBUOutline0.m(Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("IP address with "), address.length, i, " bytes has invalid prefix length "));
            return null;
        }
        int i2 = i / 8;
        byte b = (byte) (255 << (8 - (i % 8)));
        if (i2 < address.length) {
            address[i2] = (byte) (b & address[i2]);
        }
        while (true) {
            i2++;
            if (i2 >= address.length) {
                try {
                    return InetAddress.getByAddress(address);
                } catch (UnknownHostException e) {
                    throw new IllegalArgumentException("getNetworkPart error - " + e.toString());
                }
            }
            address[i2] = 0;
        }
    }

    public static String getNetworkSelectionDescription(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        WifiConfiguration.NetworkSelectionStatus networkSelectionStatus = wifiConfiguration.getNetworkSelectionStatus();
        if (networkSelectionStatus.getNetworkSelectionStatus() != 0) {
            sb.append(" (" + networkSelectionStatus.getNetworkStatusString());
            if (networkSelectionStatus.getDisableTime() > 0) {
                sb.append(" " + DateUtils.formatElapsedTime((System.currentTimeMillis() - networkSelectionStatus.getDisableTime()) / 1000));
            }
            sb.append(")");
        }
        int maxNetworkSelectionDisableReason = WifiConfiguration.NetworkSelectionStatus.getMaxNetworkSelectionDisableReason();
        for (int i = 0; i <= maxNetworkSelectionDisableReason; i++) {
            int disableReasonCounter = networkSelectionStatus.getDisableReasonCounter(i);
            if (disableReasonCounter != 0) {
                sb.append(" ");
                sb.append(WifiConfiguration.NetworkSelectionStatus.getNetworkSelectionDisableReasonString(i));
                sb.append("=");
                sb.append(disableReasonCounter);
            }
        }
        return sb.toString();
    }

    public static String getSecurityString(Context context, List list, boolean z) {
        if (list.size() == 0) {
            return z ? "" : context.getString(R.string.wifitrackerlib_wifi_security_none);
        }
        if (list.size() == 1) {
            switch (((Integer) list.get(0)).intValue()) {
                case 0:
                    return z ? "" : context.getString(R.string.wifitrackerlib_wifi_security_none);
                case 1:
                    return context.getString(R.string.wifitrackerlib_wifi_security_wep);
                case 2:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_wpa_wpa2) : context.getString(R.string.wifitrackerlib_wifi_security_wpa_wpa2);
                case 3:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_wpa_wpa2) : context.getString(R.string.wifitrackerlib_wifi_security_eap_wpa_wpa2);
                case 4:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_sae) : context.getString(R.string.wifitrackerlib_wifi_security_sae);
                case 5:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_suiteb) : context.getString(R.string.wifitrackerlib_wifi_security_eap_suiteb);
                case 6:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_owe) : context.getString(R.string.wifitrackerlib_wifi_security_owe);
                case 7:
                    return context.getString(R.string.wifi_security_wapi_psk);
                case 8:
                    return context.getString(R.string.wifi_security_wapi_cert);
                case 9:
                    return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_wpa3) : context.getString(R.string.wifitrackerlib_wifi_security_eap_wpa3);
            }
        }
        if (list.size() == 2) {
            if (list.contains(0) && list.contains(6)) {
                StringJoiner stringJoiner = new StringJoiner("/");
                stringJoiner.add(context.getString(R.string.wifitrackerlib_wifi_security_none));
                stringJoiner.add(z ? context.getString(R.string.wifitrackerlib_wifi_security_short_owe) : context.getString(R.string.wifitrackerlib_wifi_security_owe));
                return stringJoiner.toString();
            }
            if (list.contains(2) && list.contains(4)) {
                return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_wpa_wpa2_wpa3) : context.getString(R.string.wifitrackerlib_wifi_security_wpa_wpa2_wpa3);
            }
            if (list.contains(3) && list.contains(9)) {
                return z ? context.getString(R.string.wifitrackerlib_wifi_security_short_eap_wpa_wpa2_wpa3) : context.getString(R.string.wifitrackerlib_wifi_security_eap_wpa_wpa2_wpa3);
            }
        }
        return z ? "" : context.getString(R.string.wifitrackerlib_wifi_security_none);
    }

    public static List getSecurityTypesFromWifiConfiguration(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration.allowedKeyManagement.get(14)) {
            return Arrays.asList(8);
        }
        if (wifiConfiguration.allowedKeyManagement.get(13)) {
            return Arrays.asList(7);
        }
        if (wifiConfiguration.allowedKeyManagement.get(10)) {
            return Arrays.asList(5);
        }
        if (wifiConfiguration.allowedKeyManagement.get(9)) {
            return Arrays.asList(6);
        }
        if (wifiConfiguration.allowedKeyManagement.get(8)) {
            return Arrays.asList(4);
        }
        if (wifiConfiguration.allowedKeyManagement.get(4)) {
            return Arrays.asList(2);
        }
        if (wifiConfiguration.allowedKeyManagement.get(2)) {
            return (wifiConfiguration.requirePmf && !wifiConfiguration.allowedPairwiseCiphers.get(1) && wifiConfiguration.allowedProtocols.get(1)) ? Arrays.asList(9) : Arrays.asList(3, 9);
        }
        if (wifiConfiguration.allowedKeyManagement.get(1)) {
            return Arrays.asList(2);
        }
        if (wifiConfiguration.allowedKeyManagement.get(0) && wifiConfiguration.wepKeys != null) {
            int i = 0;
            while (true) {
                String[] strArr = wifiConfiguration.wepKeys;
                if (i >= strArr.length) {
                    break;
                }
                if (strArr[i] != null) {
                    return Arrays.asList(1);
                }
                i++;
            }
        }
        return Arrays.asList(0);
    }

    public static int getSingleSecurityTypeFromMultipleSecurityTypes(List list) {
        if (list.size() == 0) {
            return -1;
        }
        if (list.size() == 1) {
            return ((Integer) list.get(0)).intValue();
        }
        if (list.size() == 2) {
            if (list.contains(0)) {
                return 0;
            }
            if (list.contains(2)) {
                return 2;
            }
            if (list.contains(3)) {
                return 3;
            }
        }
        return ((Integer) list.get(0)).intValue();
    }

    public static String getSpeedString(Context context, WifiInfo wifiInfo, boolean z) {
        if (wifiInfo == null) {
            return "";
        }
        int txLinkSpeedMbps = z ? wifiInfo.getTxLinkSpeedMbps() : wifiInfo.getRxLinkSpeedMbps();
        if (txLinkSpeedMbps <= 0) {
            return "";
        }
        BuildCompat buildCompat = BuildCompat.INSTANCE;
        List<MloLink> list = (List) wifiInfo.getAssociatedMloLinks().stream().filter(new Utils$$ExternalSyntheticLambda0(1)).collect(Collectors.toList());
        if (list.size() <= 1) {
            return context.getString(R.string.wifitrackerlib_link_speed_mbps, Integer.valueOf(txLinkSpeedMbps));
        }
        StringJoiner stringJoiner = new StringJoiner(context.getString(R.string.wifitrackerlib_multiband_separator));
        for (MloLink mloLink : list) {
            int txLinkSpeedMbps2 = z ? mloLink.getTxLinkSpeedMbps() : mloLink.getRxLinkSpeedMbps();
            if (txLinkSpeedMbps2 > 0) {
                stringJoiner.add(context.getString(R.string.wifitrackerlib_link_speed_on_band, context.getString(R.string.wifitrackerlib_link_speed_mbps, Integer.valueOf(txLinkSpeedMbps2)), bandToBandString(mloLink.getBand(), context)));
            }
        }
        return stringJoiner.toString();
    }

    public static String getStandardString(int i, Context context) {
        if (i == 1) {
            return context.getString(R.string.wifitrackerlib_wifi_standard_legacy);
        }
        switch (i) {
            case 4:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11n);
            case 5:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11ac);
            case 6:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11ax);
            case 7:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11ad);
            case 8:
                return context.getString(R.string.wifitrackerlib_wifi_standard_11be);
            default:
                return context.getString(R.string.wifitrackerlib_wifi_standard_unknown);
        }
    }

    public static String getSuggestionOrSpecifierLabel(Context context, WifiConfiguration wifiConfiguration) {
        int subscriptionId;
        String string = "";
        if (context == null || wifiConfiguration == null) {
            return "";
        }
        int i = wifiConfiguration.carrierId;
        if (i == -1) {
            try {
                string = context.getPackageManager().getApplicationInfo(wifiConfiguration.creatorName, 0).loadLabel(context.getPackageManager()).toString();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return !TextUtils.isEmpty(string) ? string : wifiConfiguration.creatorName;
        }
        if (i != -1) {
            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
            if (subscriptionManager == null) {
                Log.e("WifiTrackerLibUtils", "getSubIdForCarrierId: Failed to get SubscriptionManager.");
            } else {
                List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList();
                if (activeSubscriptionInfoList == null || activeSubscriptionInfoList.isEmpty()) {
                    Log.e("WifiTrackerLibUtils", "getSubIdForCarrierId: Failed to get active subscription info list.");
                } else {
                    int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                    subscriptionId = -1;
                    for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                        if (subscriptionInfo.getCarrierId() == i && (subscriptionId = subscriptionInfo.getSubscriptionId()) == defaultDataSubscriptionId) {
                            break;
                        }
                    }
                    if (subscriptionId == -1) {
                        Log.e("WifiTrackerLibUtils", "getSubIdForCarrierId: Failed to find matching subscription id");
                    }
                }
            }
            subscriptionId = -1;
        } else {
            subscriptionId = -1;
        }
        if (subscriptionId == -1) {
            ListPopupWindow$$ExternalSyntheticOutline0.m(wifiConfiguration.carrierId, "WifiTrackerLibUtils", new StringBuilder("getSuggestionOrSpecifierLabel: Failed to get sub id for carrier id "));
            return "";
        }
        String simOperatorName = null;
        if (subscriptionId != -1) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                Log.e("WifiTrackerLibUtils", "getCarrierNameForSubId: Failed to get TelephonyManager");
            } else {
                TelephonyManager telephonyManagerCreateForSubscriptionId = telephonyManager.createForSubscriptionId(subscriptionId);
                if (telephonyManagerCreateForSubscriptionId == null) {
                    WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(subscriptionId, "getCarrierNameForSubId: Failed to create TelephonyManager for subId ", "WifiTrackerLibUtils");
                } else {
                    simOperatorName = telephonyManagerCreateForSubscriptionId.getSimOperatorName();
                    if (TextUtils.isEmpty(simOperatorName)) {
                        Log.e("WifiTrackerLibUtils", "getCarrierNameForSubId: Sim operator name for subId " + subscriptionId + " is empty");
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(simOperatorName)) {
            return simOperatorName;
        }
        WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(subscriptionId, "getSuggestionOrSpecifierLabel: Failed to get carrier name for sub id ", "WifiTrackerLibUtils");
        return "";
    }

    public static String getVerboseSummary(WifiEntry wifiEntry) {
        StringJoiner stringJoiner = new StringJoiner(" ");
        String wifiInfoDescription = wifiEntry.getWifiInfoDescription();
        if (!TextUtils.isEmpty(wifiInfoDescription)) {
            stringJoiner.add(wifiInfoDescription);
        }
        String networkCapabilityDescription = wifiEntry.getNetworkCapabilityDescription();
        if (!TextUtils.isEmpty(networkCapabilityDescription)) {
            stringJoiner.add(networkCapabilityDescription);
        }
        String scanResultDescription = wifiEntry.getScanResultDescription();
        if (!TextUtils.isEmpty(scanResultDescription)) {
            stringJoiner.add(scanResultDescription);
        }
        String networkSelectionDescription = wifiEntry.getNetworkSelectionDescription();
        if (!TextUtils.isEmpty(networkSelectionDescription)) {
            stringJoiner.add(networkSelectionDescription);
        }
        return stringJoiner.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isDeviceOrProfileOwner(android.content.Context r4, int r5, java.lang.String r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L4
            goto L49
        L4:
            java.lang.Class<android.app.admin.DevicePolicyManager> r1 = android.app.admin.DevicePolicyManager.class
            java.lang.Object r1 = r4.getSystemService(r1)
            android.app.admin.DevicePolicyManager r1 = (android.app.admin.DevicePolicyManager) r1
            if (r1 != 0) goto L10
        Le:
            r3 = r0
            goto L29
        L10:
            android.os.UserHandle r2 = r1.getDeviceOwnerUser()     // Catch: java.lang.Exception -> L73
            android.content.ComponentName r1 = r1.getDeviceOwnerComponentOnAnyUser()     // Catch: java.lang.Exception -> L73
            if (r2 == 0) goto Le
            if (r1 != 0) goto L1d
            goto Le
        L1d:
            java.lang.String r3 = r1.getPackageName()
            if (r3 != 0) goto L24
            goto Le
        L24:
            android.util.Pair r3 = new android.util.Pair
            r3.<init>(r2, r1)
        L29:
            if (r3 != 0) goto L2c
            goto L49
        L2c:
            java.lang.Object r1 = r3.first
            android.os.UserHandle r1 = (android.os.UserHandle) r1
            android.os.UserHandle r2 = android.os.UserHandle.getUserHandleForUid(r5)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L49
            java.lang.Object r1 = r3.second
            android.content.ComponentName r1 = (android.content.ComponentName) r1
            java.lang.String r1 = r1.getPackageName()
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L49
            goto L71
        L49:
            r1 = 0
            if (r6 != 0) goto L4e
        L4c:
            r4 = r1
            goto L6f
        L4e:
            java.lang.String r2 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            android.os.UserHandle r5 = android.os.UserHandle.getUserHandleForUid(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            android.content.Context r4 = r4.createPackageContextAsUser(r2, r1, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5b
            goto L5c
        L5b:
            r4 = r0
        L5c:
            if (r4 != 0) goto L5f
            goto L68
        L5f:
            java.lang.Class<android.app.admin.DevicePolicyManager> r5 = android.app.admin.DevicePolicyManager.class
            java.lang.Object r4 = r4.getSystemService(r5)
            r0 = r4
            android.app.admin.DevicePolicyManager r0 = (android.app.admin.DevicePolicyManager) r0
        L68:
            if (r0 != 0) goto L6b
            goto L4c
        L6b:
            boolean r4 = r0.isProfileOwnerApp(r6)
        L6f:
            if (r4 == 0) goto L72
        L71:
            r1 = 1
        L72:
            return r1
        L73:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "getDeviceOwner error - "
            r6.<init>(r0)
            java.lang.String r4 = r4.toString()
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.Utils.isDeviceOrProfileOwner(android.content.Context, int, java.lang.String):boolean");
    }

    public static String wifiInfoToBandString(Context context, WifiInfo wifiInfo) {
        BuildCompat buildCompat = BuildCompat.INSTANCE;
        StringJoiner stringJoiner = new StringJoiner(context.getResources().getString(R.string.wifitrackerlib_multiband_separator));
        Stream streamSorted = wifiInfo.getAssociatedMloLinks().stream().filter(new Utils$$ExternalSyntheticLambda0(0)).map(new Utils$$ExternalSyntheticLambda1()).distinct().sorted();
        Utils$$ExternalSyntheticLambda2 utils$$ExternalSyntheticLambda2 = new Utils$$ExternalSyntheticLambda2();
        utils$$ExternalSyntheticLambda2.f$0 = stringJoiner;
        utils$$ExternalSyntheticLambda2.f$1 = context;
        VarHandle.storeStoreFence();
        streamSorted.forEach(utils$$ExternalSyntheticLambda2);
        return stringJoiner.length() == 0 ? frequencyToBandString(wifiInfo.getFrequency(), context) : stringJoiner.toString();
    }
}
