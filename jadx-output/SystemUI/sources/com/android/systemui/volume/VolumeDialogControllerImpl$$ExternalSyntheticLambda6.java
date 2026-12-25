package com.android.systemui.volume;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ VolumeDialogControllerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        VolumeDialogControllerImpl volumeDialogControllerImpl = this.f$0;
        volumeDialogControllerImpl.mAudio.forceVolumeControlStream(this.f$1);
    }
}
