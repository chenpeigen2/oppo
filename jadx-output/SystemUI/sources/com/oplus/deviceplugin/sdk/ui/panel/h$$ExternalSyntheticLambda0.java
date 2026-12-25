package com.oplus.deviceplugin.sdk.ui.panel;

import android.content.res.Resources;
import com.oplus.deviceplugin.sdk.utils.MaterialStateHelper;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class h$$ExternalSyntheticLambda0 implements MaterialStateHelper.OnSpotLightStateChangedListener {
    public /* synthetic */ h f$0;

    @Override // com.oplus.deviceplugin.sdk.utils.MaterialStateHelper.OnSpotLightStateChangedListener
    public final void onSpotLightStateChanged() throws Resources.NotFoundException {
        h hVar = this.f$0;
        boolean z = hVar.u;
        com.oplus.deviceplugin.sdk.presenter.l lVar = hVar.d;
        if (z) {
            hVar.a(lVar.b(), true);
        } else {
            hVar.b(PluginUtils.safeGetSettingsSystemIntForUser(lVar.b, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2));
        }
    }
}
