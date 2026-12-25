package com.android.systemui.accessibility.hearingaid;

import android.view.View;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController$$ExternalSyntheticLambda13;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public /* synthetic */ AmbientVolumeLayout f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        if (ambientVolumeLayout.mExpandable) {
            int i = 1;
            ambientVolumeLayout.setControlExpanded(!ambientVolumeLayout.mExpanded);
            HearingDevicesUiEvent hearingDevicesUiEvent = ambientVolumeLayout.mExpanded ? HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_EXPAND_CONTROLS : HearingDevicesUiEvent.HEARING_DEVICES_AMBIENT_COLLAPSE_CONTROLS;
            HearingDevicesUiEventLogger hearingDevicesUiEventLogger = ambientVolumeLayout.mUiEventLogger;
            if (hearingDevicesUiEventLogger != null) {
                hearingDevicesUiEventLogger.log(hearingDevicesUiEvent, ambientVolumeLayout.mLaunchSourceId);
            }
            AmbientVolumeUi.AmbientVolumeUiListener ambientVolumeUiListener = ambientVolumeLayout.mListener;
            if (ambientVolumeUiListener != null) {
                AmbientVolumeUiController ambientVolumeUiController = (AmbientVolumeUiController) ambientVolumeUiListener;
                HashBiMap hashBiMap = ambientVolumeUiController.mSideToDeviceMap;
                int i2 = 0;
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                AmbientVolumeLayout ambientVolumeLayout2 = (AmbientVolumeLayout) ambientVolumeUiController.mAmbientLayout;
                if (!ambientVolumeLayout2.mExpanded && ambientVolumeLayout2.getSliderMuteState(999) == 0) {
                    AmbientVolumeUiController$$ExternalSyntheticLambda13 ambientVolumeUiController$$ExternalSyntheticLambda13 = new AmbientVolumeUiController$$ExternalSyntheticLambda13(i2);
                    ambientVolumeUiController$$ExternalSyntheticLambda13.f$0 = ambientVolumeUiController;
                    ambientVolumeUiController$$ExternalSyntheticLambda13.f$1 = atomicBoolean;
                    VarHandle.storeStoreFence();
                    hashBiMap.forEach(ambientVolumeUiController$$ExternalSyntheticLambda13);
                }
                AmbientVolumeUiController$$ExternalSyntheticLambda13 ambientVolumeUiController$$ExternalSyntheticLambda132 = new AmbientVolumeUiController$$ExternalSyntheticLambda13(i);
                ambientVolumeUiController$$ExternalSyntheticLambda132.f$0 = ambientVolumeUiController;
                ambientVolumeUiController$$ExternalSyntheticLambda132.f$1 = atomicBoolean;
                VarHandle.storeStoreFence();
                hashBiMap.forEach(ambientVolumeUiController$$ExternalSyntheticLambda132);
                ambientVolumeUiController.mLocalDataManager.flush();
            }
        }
    }
}
