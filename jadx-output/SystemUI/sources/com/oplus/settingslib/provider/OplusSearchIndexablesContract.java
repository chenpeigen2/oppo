package com.oplus.settingslib.provider;

import com.oplus.synergynotificationsdk.contants.Constants;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusSearchIndexablesContract {
    public static final String[] INDEXABLES_XML_RES_COLUMNS = {"rank", "xmlResId", ItemInfo.KEY_CLASS_NAME, "iconResId", "intentAction", "intentTargetPackage", "intentTargetClass"};
    public static final String[] INDEXABLES_RAW_COLUMNS = {"rank", ItemInfo.KEY_TITLE, "summaryOn", "summaryOff", "entries", "keywords", "screenTitle", ItemInfo.KEY_CLASS_NAME, "iconResId", "intentAction", "intentTargetPackage", "intentTargetClass", Constants.KEY, "user_id", "payload_type", "payload"};
    public static final String[] NON_INDEXABLES_KEYS_COLUMNS = {Constants.KEY};
}
