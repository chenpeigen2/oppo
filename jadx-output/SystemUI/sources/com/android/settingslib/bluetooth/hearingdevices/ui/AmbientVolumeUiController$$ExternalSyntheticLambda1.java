package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.util.ArraySet;
import android.widget.Toast;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientVolumeUiController f$0;

    public /* synthetic */ AmbientVolumeUiController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 1;
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        switch (i) {
            case 0:
                ambientVolumeUiController.loadDevice(ambientVolumeUiController.mCachedDevice);
                AmbientVolumeUiController$$ExternalSyntheticLambda1 ambientVolumeUiController$$ExternalSyntheticLambda1 = new AmbientVolumeUiController$$ExternalSyntheticLambda1(i2);
                ambientVolumeUiController$$ExternalSyntheticLambda1.f$0 = ambientVolumeUiController;
                VarHandle.storeStoreFence();
                ThreadUtils.postOnBackgroundThread(ambientVolumeUiController$$ExternalSyntheticLambda1);
                break;
            case 1:
                Set set = ambientVolumeUiController.mCachedDevices;
                AmbientVolumeUiController$$ExternalSyntheticLambda0 ambientVolumeUiController$$ExternalSyntheticLambda0 = new AmbientVolumeUiController$$ExternalSyntheticLambda0(i2);
                ambientVolumeUiController$$ExternalSyntheticLambda0.f$0 = ambientVolumeUiController;
                VarHandle.storeStoreFence();
                ((ArraySet) set).forEach(ambientVolumeUiController$$ExternalSyntheticLambda0);
                break;
            case 2:
                Toast.makeText(ambientVolumeUiController.mContext, R.string.bluetooth_hearing_device_ambient_error, 0).show();
                ambientVolumeUiController.refresh();
                break;
            case 3:
                ambientVolumeUiController.refresh();
                break;
            default:
                ambientVolumeUiController.refresh();
                break;
        }
    }
}
