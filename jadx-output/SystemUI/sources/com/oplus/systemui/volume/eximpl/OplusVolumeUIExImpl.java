package com.oplus.systemui.volume.eximpl;

import android.content.Context;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.OplusVolumeControllerEx;
import com.android.systemui.volume.OplusVolumeUIEx;
import com.oplus.systemui.volume.repository.AudioRepositoryEmptyImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeUIExImpl implements OplusVolumeUIEx {
    private final Context context;
    private OplusVolumeControllerExImpl mOplusVolumeControllerExImpl;

    public OplusVolumeUIExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.volume.OplusVolumeUIEx
    public AudioRepository getAudioRepositoryExptyImpl() {
        return new AudioRepositoryEmptyImpl();
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.volume.OplusVolumeUIEx
    public OplusVolumeControllerEx getOplusVolumeController(Context context, VolumeDialogController volumeDialogController) {
        if (this.mOplusVolumeControllerExImpl == null) {
            this.mOplusVolumeControllerExImpl = new OplusVolumeControllerExImpl(context, volumeDialogController);
        }
        OplusVolumeControllerExImpl oplusVolumeControllerExImpl = this.mOplusVolumeControllerExImpl;
        oplusVolumeControllerExImpl.getClass();
        return oplusVolumeControllerExImpl;
    }
}
