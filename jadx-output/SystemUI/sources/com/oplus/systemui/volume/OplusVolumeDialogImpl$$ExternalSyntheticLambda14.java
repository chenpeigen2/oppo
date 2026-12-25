package com.oplus.systemui.volume;

import android.content.res.Resources;
import com.oplus.systemui.volume.view.OplusVolumeRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusVolumeDialogImpl$$ExternalSyntheticLambda14 implements Runnable {
    public /* synthetic */ OplusVolumeDialogImpl f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ OplusVolumeRow f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ boolean f$6;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.f$0;
        boolean z = this.f$1;
        OplusVolumeRow oplusVolumeRow = this.f$2;
        boolean z2 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        boolean z3 = this.f$6;
        if (z) {
            oplusVolumeDialogImpl.updateVolumeRowSliderH(oplusVolumeRow, z2, i, i2, z3);
        } else {
            oplusVolumeDialogImpl.updateVolumeRowSliderH(oplusVolumeRow, z2, i, 0, z3);
        }
    }
}
