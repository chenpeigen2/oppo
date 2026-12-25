package com.android.systemui.ambient.lowlight;

import android.os.PowerManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AmbientSuppressionLowLightAction extends ExclusiveActivatable {
    public final int flags;
    private final PowerManager powerManager;
    private final String suppressionToken;

    public AmbientSuppressionLowLightAction(PowerManager powerManager, int i) {
        this.powerManager = powerManager;
        this.flags = i;
        this.suppressionToken = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "AmbientSuppressionLowLightAction:");
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        this.powerManager.suppressAmbientDisplay(this.suppressionToken, this.flags);
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onDeactivated(Continuation continuation) {
        this.powerManager.suppressAmbientDisplay(this.suppressionToken, 0);
        return Unit.INSTANCE;
    }
}
