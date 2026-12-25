package com.oplus.systemui.edgepanel;

import android.content.ContentResolver;
import android.content.Context;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplusos.systemui.common.feature.EdgePanelFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EdgePanelSettingsValueProxy extends AbsSettingsValueProxy {
    @Override // com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy
    public final void checkValidity(Context context) {
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(context, "edge_panel_toggle", -1);
        if (secureIntValue != 0 && secureIntValue != 1) {
            secureIntValue = -1;
        }
        if (secureIntValue == -1) {
            ArrayList arrayList = EdgePanelFeatureOption.APP_FEATURE_CACHE_LIST;
            ContentResolver contentResolver = context.getContentResolver();
            AppFeatureProviderUtils.FeatureID featureID = AppFeatureProviderUtils.FeatureID.STATIC_COMPONENT;
            if (!AppFeatureProviderUtils.isFeatureSupport(contentResolver, featureID, "com.oplus.smartsidebar.default.off") && AppFeatureProviderUtils.getInt(context.getContentResolver(), featureID, "com.oplus.smartsidebar.light_os", 0) != 2) {
                AbsSettingsValueProxy.setSecureIntValue(context, "edge_panel_toggle", 1);
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelSettingsValueProxy", "checkValidity() disable function default.");
            }
        }
    }
}
