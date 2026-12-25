package com.oplus.systemui.volume.utils.effect;

import com.coui.appcompat.OnMaterialStateChangeListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeSpotLightGate$materialStateListener$1 implements OnMaterialStateChangeListener {
    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final CharSequence onDump() {
        return "OplusVolumeSpotLightGate";
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 4) {
            OplusVolumeSpotLightGate.access$notifyChanged(OplusVolumeSpotLightGate.INSTANCE);
        }
    }
}
