package com.android.systemui.volume.panel.component.bottombar.ui.viewmodel;

import android.content.Intent;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BottomBarViewModel {
    private final ActivityStarter activityStarter;
    private final UiEventLogger uiEventLogger;
    private final VolumePanelViewModel volumePanelViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.bottombar.ui.viewmodel.BottomBarViewModel$onSettingsClicked$1, reason: invalid class name */
    public final class AnonymousClass1 implements ActivityStarter.Callback {
        public /* synthetic */ BottomBarViewModel this$0;

        @Override // com.android.systemui.plugins.ActivityStarter.Callback
        public final void onActivityStarted(int i) {
            this.this$0.volumePanelViewModel.dismissPanel$1();
        }
    }

    public BottomBarViewModel(ActivityStarter activityStarter, VolumePanelViewModel volumePanelViewModel, UiEventLogger uiEventLogger) {
        this.activityStarter = activityStarter;
        this.volumePanelViewModel = volumePanelViewModel;
        this.uiEventLogger = uiEventLogger;
    }

    public final void onDoneClicked() {
        this.volumePanelViewModel.dismissPanel$1();
    }

    public final void onSettingsClicked() {
        this.uiEventLogger.log(VolumePanelUiEvent.VOLUME_PANEL_SOUND_SETTINGS_CLICKED);
        ActivityStarter activityStarter = this.activityStarter;
        Intent intent = new Intent("android.settings.SOUND_SETTINGS");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        activityStarter.startActivityDismissingKeyguard(intent, false, true, false, anonymousClass1, 131072, null, null);
    }
}
