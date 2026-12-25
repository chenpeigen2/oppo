package com.oplus.systemui.volume;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplus.systemui.volume.repository.SuperVolumeRepository;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusVolumeDialogImpl$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ OplusVolumeDialogImpl f$0;
    public /* synthetic */ OplusVolumeRow f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;

    @Override // java.lang.Runnable
    public final void run() {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.f$0;
        OplusVolumeRow oplusVolumeRow = this.f$1;
        boolean z = this.f$2;
        int i = this.f$3;
        boolean z2 = this.f$4;
        SuperVolumeRepository superVolumeRepository = oplusVolumeDialogImpl.mSuperVolumeRepository;
        int superCallStreamVolumeDevice = superVolumeRepository.getSuperCallStreamVolumeDevice(0, oplusVolumeDialogImpl.mAudioManager, false);
        boolean superVolumeState = superVolumeRepository.getSuperVolumeState(0, superCallStreamVolumeDevice);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_VOLUME, "OplusVolumeDialogImpl", KeyguardLogger$$ExternalSyntheticOutline0.m("beforeUpdateVolumeRowSliderH callDevice: ", superCallStreamVolumeDevice, ",isSuperVolumeMode: ", superVolumeState));
        }
        OplusVolumeDialogImpl.H h = oplusVolumeDialogImpl.mHandler;
        OplusVolumeDialogImpl$$ExternalSyntheticLambda14 oplusVolumeDialogImpl$$ExternalSyntheticLambda14 = new OplusVolumeDialogImpl$$ExternalSyntheticLambda14();
        oplusVolumeDialogImpl$$ExternalSyntheticLambda14.f$0 = oplusVolumeDialogImpl;
        oplusVolumeDialogImpl$$ExternalSyntheticLambda14.f$1 = superVolumeState;
        oplusVolumeDialogImpl$$ExternalSyntheticLambda14.f$2 = oplusVolumeRow;
        oplusVolumeDialogImpl$$ExternalSyntheticLambda14.f$3 = z;
        oplusVolumeDialogImpl$$ExternalSyntheticLambda14.f$4 = i;
        oplusVolumeDialogImpl$$ExternalSyntheticLambda14.f$5 = superCallStreamVolumeDevice;
        oplusVolumeDialogImpl$$ExternalSyntheticLambda14.f$6 = z2;
        VarHandle.storeStoreFence();
        h.post(oplusVolumeDialogImpl$$ExternalSyntheticLambda14);
    }
}
