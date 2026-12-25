package com.oplus.systemui.notification.envelope.proxy;

import android.content.Context;
import com.oplus.systemui.common.recovery.AbsRecoveryProxy;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EnvelopeRecoveryProxy extends AbsRecoveryProxy {
    @Override // com.oplus.systemui.common.recovery.AbsRecoveryProxy
    public final void doRecoveryOperation(Context context) {
        AbsSettingsValueProxy.setSecureIntValue(context, "envelope_assistant_enable", 1);
        AbsSettingsValueProxy.setSecureIntValue(context, "envelope_notice_sound_enable", 1);
        AbsSettingsValueProxy.setSecureIntValue(context, "envelope_auto_open", 0);
        AbsSettingsValueProxy.setSecureIntValue(context, "key_envelope_count", 0);
    }
}
