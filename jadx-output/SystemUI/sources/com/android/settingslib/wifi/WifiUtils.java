package com.android.settingslib.wifi;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.icu.text.MessageFormat;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.sqlite.SQLite__SQLiteKt$$ExternalSyntheticOutline0;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.settingslib.internal.resource.InternalResLoader;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WifiUtils {
    public static final String ACTION_WIFI_DETAILS_SETTINGS = "android.settings.WIFI_DETAILS_SETTINGS";
    public static final String ACTION_WIFI_DIALOG = "com.android.settings.WIFI_DIALOG";
    public static final Companion Companion;
    public static final String DIALOG_WINDOW_TYPE = "dialog_window_type";
    public static final String EXTRA_CHOSEN_WIFI_ENTRY_KEY = "key_chosen_wifientry_key";
    public static final String EXTRA_CONNECT_FOR_CALLER = "connect_for_caller";
    public static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    public static final String KEY_CHOSEN_WIFIENTRY_KEY = "key_chosen_wifientry_key";
    private static final int[] NO_INTERNET_WIFI_PIE;
    public static final String SSID = "ssid";
    private static final String TAG = "WifiUtils";
    public static final int[] WIFI_PIE;
    private static final String[] WIFI_PIE_NAME;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class InternetIconInjector {
        private final Context context;

        public InternetIconInjector(Context context) {
            this.context = context;
        }

        public final Context getContext() {
            return this.context;
        }

        public Drawable getIcon(boolean z, int i) {
            Context context = this.context;
            Companion companion = WifiUtils.Companion;
            companion.getClass();
            if (i < 0) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Wi-Fi level is out of range! level:", WifiUtils.TAG);
                i = 0;
            } else {
                int[] iArr = WifiUtils.WIFI_PIE;
                if (i >= iArr.length) {
                    WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Wi-Fi level is out of range! level:", WifiUtils.TAG);
                    i = iArr.length - 1;
                }
            }
            return context.getDrawable(z ? companion.getNO_INTERNET_WIFI_PIE()[i] : WifiUtils.WIFI_PIE[i]);
        }
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        WIFI_PIE = companion.getIconsBasedOnFlag();
        NO_INTERNET_WIFI_PIE = companion.getErrorIconsBasedOnFlag();
        WIFI_PIE_NAME = new String[]{"com.android.internal.R.drawable.ic_wifi_signal_0", "com.android.internal.R.drawable.ic_wifi_signal_1", "com.android.internal.R.drawable.ic_wifi_signal_2", "com.android.internal.R.drawable.ic_wifi_signal_3", "com.android.internal.R.drawable.ic_wifi_signal_4"};
    }

    public static final String buildLoggingSummary(AccessPoint accessPoint, WifiConfiguration wifiConfiguration) {
        return Companion.buildLoggingSummary(accessPoint, wifiConfiguration);
    }

    public static final Job checkWepAllowed(Context context, CoroutineScope coroutineScope, String str, int i, Function1 function1, Function0 function0) {
        return Companion.checkWepAllowed(context, coroutineScope, str, i, function1, function0);
    }

    public static final int getInternetIconResource(Context context, int i, boolean z) {
        return Companion.getInternetIconResource(context, i, z);
    }

    public static final String getMeteredLabel(Context context, WifiConfiguration wifiConfiguration) {
        return Companion.getMeteredLabel(context, wifiConfiguration);
    }

    public static final String getVisibilityStatus(AccessPoint accessPoint) {
        return Companion.getVisibilityStatus(accessPoint);
    }

    public static final Intent getWifiDetailsSettingsIntent(String str) {
        return Companion.getWifiDetailsSettingsIntent(str);
    }

    public static final Intent getWifiDialogIntent(String str, boolean z) {
        return Companion.getWifiDialogIntent(str, z);
    }

    public static final String getWifiTetherSummaryForConnectedDevices(Context context, int i) {
        return Companion.getWifiTetherSummaryForConnectedDevices(context, i);
    }

    public static final boolean isMeteredOverridden(WifiConfiguration wifiConfiguration) {
        return Companion.isMeteredOverridden(wifiConfiguration);
    }

    public static final String verboseScanResultSummary(AccessPoint accessPoint, ScanResult scanResult, String str, long j) {
        return Companion.verboseScanResultSummary(accessPoint, scanResult, str, j);
    }

    public static final void checkWepAllowed(Context context, LifecycleOwner lifecycleOwner, String str, Function0 function0) {
        Companion.checkWepAllowed(context, lifecycleOwner, str, function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getACTION_WIFI_DIALOG$annotations() {
        }

        public static /* synthetic */ void getEXTRA_CHOSEN_WIFI_ENTRY_KEY$annotations() {
        }

        public static /* synthetic */ void getEXTRA_CONNECT_FOR_CALLER$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int[] getErrorIconsBasedOnFlag() {
            return new int[]{R.drawable.ic_wifi_0_error, R.drawable.ic_wifi_1_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_2_error, R.drawable.ic_wifi_3_error};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int[] getIconsBasedOnFlag() {
            return new int[]{R.drawable.ic_wifi_0, R.drawable.ic_wifi_1, R.drawable.ic_wifi_2, R.drawable.ic_wifi_2, R.drawable.ic_wifi_3};
        }

        public final String buildLoggingSummary(AccessPoint accessPoint, WifiConfiguration wifiConfiguration) {
            StringBuilder sb = new StringBuilder();
            WifiInfo info = accessPoint.getInfo();
            if (accessPoint.isActive() && info != null) {
                SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(info.getFrequency(), " f=", sb);
            }
            sb.append(" " + getVisibilityStatus(accessPoint));
            if (wifiConfiguration != null && wifiConfiguration.getNetworkSelectionStatus().getNetworkSelectionStatus() != 0) {
                sb.append(" (" + wifiConfiguration.getNetworkSelectionStatus().getNetworkStatusString());
                if (wifiConfiguration.getNetworkSelectionStatus().getDisableTime() > 0) {
                    long jCurrentTimeMillis = (System.currentTimeMillis() - wifiConfiguration.getNetworkSelectionStatus().getDisableTime()) / 1000;
                    long j = jCurrentTimeMillis % 60;
                    long j2 = (jCurrentTimeMillis / 60) % 60;
                    long j3 = (j2 / 60) % 60;
                    sb.append(", ");
                    if (j3 > 0) {
                        sb.append(j3 + "h ");
                    }
                    sb.append(j2 + "m ");
                    sb.append(j + "s ");
                }
                sb.append(")");
            }
            if (wifiConfiguration != null) {
                WifiConfiguration.NetworkSelectionStatus networkSelectionStatus = wifiConfiguration.getNetworkSelectionStatus();
                int maxNetworkSelectionDisableReason = WifiConfiguration.NetworkSelectionStatus.getMaxNetworkSelectionDisableReason();
                if (maxNetworkSelectionDisableReason >= 0) {
                    int i = 0;
                    while (true) {
                        if (networkSelectionStatus.getDisableReasonCounter(i) != 0) {
                            sb.append(" ");
                            sb.append(WifiConfiguration.NetworkSelectionStatus.getNetworkSelectionDisableReasonString(i));
                            sb.append("=");
                            sb.append(networkSelectionStatus.getDisableReasonCounter(i));
                        }
                        if (i == maxNetworkSelectionDisableReason) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return sb.toString();
        }

        public final void checkWepAllowed(Context context, LifecycleOwner lifecycleOwner, String str, Function0 function0) {
            CoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
            WifiUtils$Companion$$ExternalSyntheticLambda0 wifiUtils$Companion$$ExternalSyntheticLambda0 = new WifiUtils$Companion$$ExternalSyntheticLambda0();
            wifiUtils$Companion$$ExternalSyntheticLambda0.f$0 = context;
            VarHandle.storeStoreFence();
            checkWepAllowed(context, lifecycleScope, str, 2, wifiUtils$Companion$$ExternalSyntheticLambda0, function0);
        }

        public final int getInternetIconResource(Context context, int i, boolean z) {
            if (i < 0) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Wi-Fi level is out of range! level:", WifiUtils.TAG);
                i = 0;
            } else {
                Companion companion = WifiUtils.Companion;
                if (i >= companion.getWIFI_PIE_NAME().length) {
                    Log.e(WifiUtils.TAG, "Wi-Fi level is out of range! level:" + i);
                    i = companion.getWIFI_PIE_NAME().length + (-1);
                }
            }
            return z ? getNO_INTERNET_WIFI_PIE()[i] : InternalResLoader.getInternalResIdAsInt(context, WifiUtils.Companion.getWIFI_PIE_NAME()[i]);
        }

        public final String getMeteredLabel(Context context, WifiConfiguration wifiConfiguration) {
            if (wifiConfiguration.meteredOverride != 1 && (!wifiConfiguration.meteredHint || isMeteredOverridden(wifiConfiguration))) {
                return context.getString(R.string.wifi_unmetered_label);
            }
            String string = context.getString(R.string.wifi_metered_label);
            string.getClass();
            return string;
        }

        public final int[] getNO_INTERNET_WIFI_PIE() {
            return WifiUtils.NO_INTERNET_WIFI_PIE;
        }

        public final String getVisibilityStatus(AccessPoint accessPoint) {
            String bssid;
            Iterator<ScanResult> it;
            int i;
            WifiInfo info = accessPoint.getInfo();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            if (!accessPoint.isActive() || info == null) {
                bssid = null;
            } else {
                bssid = info.getBSSID();
                if (bssid != null) {
                    sb.append(" ");
                    sb.append(bssid);
                }
                sb.append(" standard = ");
                sb.append(info.getWifiStandard());
                sb.append(" rssi=");
                sb.append(info.getRssi());
                sb.append("  score=");
                sb.append(info.getScore());
                if (accessPoint.getSpeed() != 0) {
                    sb.append(" speed=");
                    sb.append(accessPoint.getSpeedLabel());
                }
                sb.append(String.format(" tx=%.1f,", Arrays.copyOf(new Object[]{Double.valueOf(info.getSuccessfulTxPacketsPerSecond())}, 1)));
                sb.append(String.format("%.1f,", Arrays.copyOf(new Object[]{Double.valueOf(info.getRetriedTxPacketsPerSecond())}, 1)));
                sb.append(String.format("%.1f ", Arrays.copyOf(new Object[]{Double.valueOf(info.getLostTxPacketsPerSecond())}, 1)));
                sb.append(String.format("rx=%.1f", Arrays.copyOf(new Object[]{Double.valueOf(info.getSuccessfulRxPacketsPerSecond())}, 1)));
            }
            String str = bssid;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<ScanResult> it2 = accessPoint.getScanResults().iterator();
            int i2 = 0;
            int i3 = -127;
            int i4 = 0;
            int i5 = 0;
            int i6 = -127;
            int i7 = -127;
            while (it2.hasNext()) {
                ScanResult next = it2.next();
                if (next == null) {
                    it = it2;
                } else {
                    int i8 = next.frequency;
                    it = it2;
                    if (i8 < 4900 || i8 > 5900) {
                        i = i3;
                        if (i8 >= 2400 && i8 <= 2500) {
                            i2++;
                            int i9 = next.level;
                            if (i9 > i6) {
                                i6 = i9;
                            }
                            if (i2 <= 4) {
                                sb2.append(verboseScanResultSummary(accessPoint, next, str, jElapsedRealtime));
                            }
                        } else if (i8 >= 58320 && i8 <= 70200) {
                            i5++;
                            int i10 = next.level;
                            if (i10 > i) {
                                i = i10;
                            }
                            if (i5 <= 4) {
                                sb4.append(verboseScanResultSummary(accessPoint, next, str, jElapsedRealtime));
                            }
                        }
                    } else {
                        i4++;
                        int i11 = next.level;
                        if (i11 > i7) {
                            i7 = i11;
                        }
                        if (i4 <= 4) {
                            i = i3;
                            sb3.append(verboseScanResultSummary(accessPoint, next, str, jElapsedRealtime));
                        }
                    }
                    i3 = i;
                    it2 = it;
                }
                i = i3;
                i3 = i;
                it2 = it;
            }
            int i12 = i3;
            sb.append(" [");
            if (i2 > 0) {
                sb.append("(");
                sb.append(i2);
                sb.append(")");
                if (i2 > 4) {
                    sb.append("max=");
                    sb.append(i6);
                    sb.append(",");
                }
                sb.append(sb2.toString());
            }
            sb.append(";");
            if (i4 > 0) {
                sb.append("(");
                sb.append(i4);
                sb.append(")");
                if (i4 > 4) {
                    sb.append("max=");
                    sb.append(i7);
                    sb.append(",");
                }
                sb.append(sb3.toString());
            }
            sb.append(";");
            if (i5 > 0) {
                sb.append("(");
                sb.append(i5);
                sb.append(")");
                if (i5 > 4) {
                    sb.append("max=");
                    sb.append(i12);
                    sb.append(",");
                }
                sb.append(sb4.toString());
            }
            sb.append("]");
            return sb.toString();
        }

        public final String[] getWIFI_PIE_NAME() {
            return WifiUtils.WIFI_PIE_NAME;
        }

        public final Intent getWifiDetailsSettingsIntent(String str) {
            Intent intent = new Intent(WifiUtils.ACTION_WIFI_DETAILS_SETTINGS);
            Bundle bundle = new Bundle();
            bundle.putString(WifiUtils.KEY_CHOSEN_WIFIENTRY_KEY, str);
            intent.putExtra(":settings:show_fragment_args", bundle);
            return intent;
        }

        public final Intent getWifiDialogIntent(String str, boolean z) {
            Intent intent = new Intent(WifiUtils.ACTION_WIFI_DIALOG);
            intent.putExtra(WifiUtils.EXTRA_CHOSEN_WIFI_ENTRY_KEY, str);
            intent.putExtra(WifiUtils.EXTRA_CONNECT_FOR_CALLER, z);
            return intent;
        }

        public final String getWifiTetherSummaryForConnectedDevices(Context context, int i) {
            MessageFormat messageFormat = new MessageFormat(context.getResources().getString(R.string.wifi_tether_connected_summary), Locale.getDefault());
            HashMap map = new HashMap();
            map.put("count", Integer.valueOf(i));
            return messageFormat.format(map);
        }

        public final boolean isMeteredOverridden(WifiConfiguration wifiConfiguration) {
            return wifiConfiguration.meteredOverride != 0;
        }

        public final String verboseScanResultSummary(AccessPoint accessPoint, ScanResult scanResult, String str, long j) {
            StringBuilder sb = new StringBuilder(" \n{");
            sb.append(scanResult.BSSID);
            if (Intrinsics.areEqual(scanResult.BSSID, str)) {
                sb.append("*");
            }
            sb.append("=");
            sb.append(scanResult.frequency);
            sb.append(",");
            sb.append(scanResult.level);
            TimestampedScoredNetwork timestampedScoredNetwork = accessPoint.getScoredNetworkCache().get(scanResult.BSSID);
            int iCalculateBadge = timestampedScoredNetwork == null ? 0 : timestampedScoredNetwork.getScore().calculateBadge(scanResult.level);
            if (iCalculateBadge != 0) {
                sb.append(",");
                sb.append(AccessPoint.getSpeedLabel(iCalculateBadge, accessPoint.mContext));
            }
            int i = ((int) (j - (scanResult.timestamp / 1000))) / 1000;
            sb.append(",");
            sb.append(i);
            sb.append("s}");
            return sb.toString();
        }

        public final Job checkWepAllowed(Context context, CoroutineScope coroutineScope, String str, int i, Function1 function1, Function0 function0) {
            return BuildersKt.launch$default(coroutineScope, null, null, new WifiUtils$Companion$checkWepAllowed$2(context, function0, i, str, function1, null), 3);
        }
    }
}
