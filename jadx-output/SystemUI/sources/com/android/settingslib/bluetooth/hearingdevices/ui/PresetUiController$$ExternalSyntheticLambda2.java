package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PresetUiController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PresetUiController f$0;

    public /* synthetic */ PresetUiController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        PresetUiController presetUiController = this.f$0;
        switch (i) {
            case 0:
                presetUiController.presetLayout.setVisible(false);
                break;
            case 1:
                PresetUiController.$r8$lambda$WmgsC09Uf0MJ50lsEWU78Q2dRTg(presetUiController);
                break;
            case 2:
                presetUiController.presetLayout.setVisible(false);
                break;
            case 3:
                presetUiController.presetLayout.setVisible(false);
                break;
            case 4:
                PresetUiController.m5358$r8$lambda$9zGZ6iHgRhqZtM3atkFkvj4tTE(presetUiController);
                break;
            default:
                presetUiController.refresh();
                break;
        }
    }
}
