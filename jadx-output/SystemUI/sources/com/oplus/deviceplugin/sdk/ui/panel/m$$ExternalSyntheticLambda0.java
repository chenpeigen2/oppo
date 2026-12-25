package com.oplus.deviceplugin.sdk.ui.panel;

import android.content.res.Resources;
import com.oplus.deviceplugin.sdk.utils.MaterialStateHelper;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m$$ExternalSyntheticLambda0 implements MaterialStateHelper.OnSpotLightStateChangedListener {
    public /* synthetic */ m f$0;

    @Override // com.oplus.deviceplugin.sdk.utils.MaterialStateHelper.OnSpotLightStateChangedListener
    public final void onSpotLightStateChanged() throws Resources.NotFoundException {
        m mVar = this.f$0;
        mVar.v = PlatformUtils.isBlurStrokeEnable(mVar.getContext());
        mVar.w = PlatformUtils.isEffectiveMaterialBlurEnable(mVar.getContext());
        com.oplus.deviceplugin.sdk.ui.adapter.d dVar = mVar.g;
        if (dVar != null) {
            dVar.a$2();
        }
    }
}
