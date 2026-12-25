package com.oplus.systemui.keyguard.data.quickaffordance.snapchat;

import android.content.Context;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SnapchatAppData implements IAffordanceAppData {
    private static final String PACKAGE_NAME = "com.snapchat.android";
    private static final String SHA_256_ALPHA = "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78";
    private static final String SHA_256_DEV = "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78";
    private static final String SHA_256_MASTER = "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78";
    private static final String SHA_256_PERF = "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78";
    private static final String TAG = "SnapchatAppData";
    public static final SnapchatAppData INSTANCE = new SnapchatAppData();
    private static final String SHA_256_PRODUCTION = "2F:1C:AA:FC:A1:ED:30:D0:B4:E3:88:63:EE:FA:BE:A0:E8:15:71:1F:A4:CF:79:B8:22:51:9A:82:59:D9:5A:58";
    private static final String PACKAGE_NAME_DEBUG = "com.snapchat.android.dev";
    private static final String PACKAGE_NAME_MASTER = "com.snapchat.android.master";
    private static final String PACKAGE_NAME_PERF = "com.snapchat.android.perf";
    private static final String PACKAGE_NAME_ALPHA = "com.snapchat.android.alpha";
    private static final HashMap<String, String> SNAPCHAT_PKG = MapsKt__MapsKt.hashMapOf(TuplesKt.to("com.snapchat.android", SHA_256_PRODUCTION), TuplesKt.to(PACKAGE_NAME_DEBUG, "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78"), TuplesKt.to(PACKAGE_NAME_MASTER, "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78"), TuplesKt.to(PACKAGE_NAME_PERF, "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78"), TuplesKt.to(PACKAGE_NAME_ALPHA, "AD:25:4E:D9:80:DB:1F:7B:F6:32:A6:BE:C0:CD:FA:05:60:67:35:C6:AB:F7:54:9D:31:7E:BF:E3:91:16:65:78"));

    public final void addPackageSupport(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        SNAPCHAT_PKG.put(str, str2);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData
    public String getAffordanceId() {
        return "snapchat";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData
    public String getLockStartAction() {
        return "android.media.action.STILL_IMAGE_CAMERA_SECURE";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData
    public String getSetDialogMessage(Context context) {
        String string;
        return (context == null || (string = context.getString(R.string.shortcut_dialog_snapchat_message)) == null) ? "" : string;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData
    public String getSetDialogTitle(Context context) {
        String string;
        return (context == null || (string = context.getString(R.string.shortcut_dialog_snapchat_title)) == null) ? "" : string;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData
    public String getSignature(String str) {
        String str2 = SNAPCHAT_PKG.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData
    public String getUnlockStartAction() {
        return "android.intent.action.MAIN";
    }

    public final String getValidPkgName(Context context) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "SnapchatAppData-->getValidPkgName");
        }
        for (String str : SNAPCHAT_PKG.keySet()) {
            if (AppInfoUtil.isValidCaller(context, str)) {
                str.getClass();
                return str;
            }
        }
        return "";
    }

    public final boolean isSnapchatPackage(String str) {
        return SNAPCHAT_PKG.keySet().contains(str);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData
    public boolean isSupportShortCut(Context context) {
        boolean z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "SnapchatAppData-->isSupportShortCut");
        }
        Iterator<T> it = SNAPCHAT_PKG.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (AppInfoUtil.isValidCaller(context, (String) it.next())) {
                z = true;
                break;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isSupportShortCut: isSnapchatValid = ", "SnapchatAppData-->", "SystemUi--Keyguard", z);
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isExpRegion() && z;
    }
}
