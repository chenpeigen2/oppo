package com.android.systemui.volume;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.android.systemui.volume.domain.interactor.VolumePanelNavigationInteractor;
import com.android.systemui.volume.ui.navigation.VolumeNavigator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VolumePanelDialogReceiver extends BroadcastReceiver {
    public static final Companion Companion = new Companion();
    public static final String DISMISS_ACTION = "com.android.systemui.action.DISMISS_VOLUME_PANEL_DIALOG";
    public static final String LAUNCH_ACTION = "com.android.systemui.action.LAUNCH_VOLUME_PANEL_DIALOG";
    private final VolumeNavigator volumeNavigator;
    private final VolumePanelNavigationInteractor volumePanelNavigationInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public VolumePanelDialogReceiver(VolumeNavigator volumeNavigator, VolumePanelNavigationInteractor volumePanelNavigationInteractor) {
        this.volumeNavigator = volumeNavigator;
        this.volumePanelNavigationInteractor = volumePanelNavigationInteractor;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (TextUtils.equals(LAUNCH_ACTION, intent.getAction()) || TextUtils.equals("android.settings.panel.action.VOLUME", intent.getAction())) {
            this.volumeNavigator.openVolumePanel(this.volumePanelNavigationInteractor.getVolumePanelRoute());
        }
    }
}
