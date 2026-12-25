package com.oplus.systemui.keyguard.helper;

import android.os.Bundle;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardOneshotControllerDebugger {
    private static final String FLOW_LOG_TAG = "LauncherMessenger";
    public static final KeyguardOneshotControllerDebugger INSTANCE = new KeyguardOneshotControllerDebugger();
    private static final String PROP_DEBUG_BUNDLE_LOG = "persist.debug.launcher.messenger.bundle";
    public static volatile boolean bundleLogEnabled = SystemProperties.getBoolean(PROP_DEBUG_BUNDLE_LOG, false);

    public static final String appendBundleLogSuffix(Bundle bundle) {
        if (!bundleLogEnabled || bundle == null || bundle.isEmpty()) {
            return "";
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (bundle.containsKey(LauncherMessenger.KEY_EVENT_ID)) {
            listCreateListBuilder.add("EventID=" + bundle.getInt(LauncherMessenger.KEY_EVENT_ID));
        }
        if (bundle.containsKey("error_code")) {
            listCreateListBuilder.add("error_code=" + bundle.getInt("error_code"));
        }
        if (bundle.containsKey(LauncherMessenger.KEY_UI_STATE)) {
            listCreateListBuilder.add("uiState=" + bundle.getInt(LauncherMessenger.KEY_UI_STATE));
        }
        if (bundle.containsKey(LauncherMessenger.KEY_CLOCK_SIZE)) {
            listCreateListBuilder.add("clockSize=" + bundle.getInt(LauncherMessenger.KEY_CLOCK_SIZE));
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        return listBuild.isEmpty() ? "" : FileProvider$$ExternalSyntheticOutline0.m(", ", CollectionsKt___CollectionsKt.joinToString$default(listBuild, ", ", null, null, null, 62));
    }

    public static final void logFlow(String str, Bundle bundle) {
        MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, appendBundleLogSuffix(bundle), "LauncherMessenger_Flow");
    }

    public static final void setBundleLogEnabled(boolean z) {
        bundleLogEnabled = z;
    }
}
