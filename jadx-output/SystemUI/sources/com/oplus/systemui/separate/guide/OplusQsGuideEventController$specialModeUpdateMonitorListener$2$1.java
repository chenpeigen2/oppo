package com.oplus.systemui.separate.guide;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.plugins.qs.GuideEvent;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.separate.guide.OplusQsGuideEventController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideEventController$specialModeUpdateMonitorListener$2$1 implements QSSpecialModeUpdateMonitor.IQSSpecialModeChangeListener {
    public /* synthetic */ OplusQsGuideEventController this$0;

    @Override // com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor.IQSSpecialModeChangeListener
    public final void onConfigChanged(Configuration configuration) {
        int i = configuration.orientation;
        OplusQsGuideEventController oplusQsGuideEventController = this.this$0;
        if (i != oplusQsGuideEventController.orientation) {
            oplusQsGuideEventController.orientation = i;
            oplusQsGuideEventController.notifyGuideEvent(GuideEvent.SCREEN_DIRECTION_CHANGE);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor.IQSSpecialModeChangeListener
    public final void onSuperPowerSaveModeChanged() {
        OplusQsGuideEventController oplusQsGuideEventController = this.this$0;
        oplusQsGuideEventController.specialModeUpdateMonitor.getClass();
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        if (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
            oplusQsGuideEventController.notifyGuideEvent(GuideEvent.SUPER_SAVE_MODE_CHANGE);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor.IQSSpecialModeChangeListener
    public final void onUserChanged(int i, Context context) {
        OplusQsGuideEventController oplusQsGuideEventController = this.this$0;
        GuideEvent guideEvent = GuideEvent.MAIN_USER_CHANGE;
        OplusQsGuideEventController.Companion companion = OplusQsGuideEventController.Companion;
        oplusQsGuideEventController.notifyGuideEvent(guideEvent);
    }
}
