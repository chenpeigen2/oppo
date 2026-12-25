package com.android.systemui.volume;

import android.os.Handler;
import android.view.accessibility.CaptioningManager;
import com.android.systemui.plugins.VolumeDialogController;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusVolumeControllerEx {
    void addCallback(VolumeDialogController.Callbacks callbacks, Handler handler);

    boolean getUserSwitch();

    void onGetCaptionsComponentStateW(boolean z, CaptioningManager captioningManager);

    void register(Handler handler);

    void setCaptionsEnabled(boolean z);

    void setPanelExpandedSysUiFlag(boolean z);

    void setScoMaxLevel(boolean z);

    void setUserSwitch(boolean z);

    void updateAudibleStreamVolume(Collection<Integer> collection);
}
