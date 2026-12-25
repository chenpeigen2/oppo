package com.oplus.flashback.manager.panel;

import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.view.ui.activity.GuidePanelActivity;
import com.oplus.flashback.view.ui.activity.GuidePanelActivity$mPanelListener$1;
import com.oplus.flashback.view.ui.activity.GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$r8$classId) {
            case 0:
                ViewState viewState = ((FlashViewsImpl) obj).getViewState();
                if (!viewState.isDestroyed()) {
                    viewState.view.setLayoutDirection(DisplayConfigurationManager.getLayoutDirection());
                    break;
                }
                break;
            case 1:
                GuidePanelActivity guidePanelActivity = ((GuidePanelActivity$mPanelListener$1) obj).this$0;
                GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0 guidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0 = new GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0(0);
                guidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0.f$0 = guidePanelActivity;
                VarHandle.storeStoreFence();
                guidePanelActivity.runOnUiThread(guidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0);
                break;
            case 2:
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) obj;
                if (flashViewsImpl.getViewState().isShowing()) {
                    flashViewsImpl.getViewState().setState(3, FlashViewsImpl.REASON_PANEL_REMOVE);
                    MonitorManager.getInstance().sendViewEvent(flashViewsImpl, 6);
                    break;
                }
                break;
            default:
                GuidePanelActivity guidePanelActivity2 = ((GuidePanelActivity$mPanelListener$1) obj).this$0;
                GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0 guidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda02 = new GuidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda0(1);
                guidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda02.f$0 = guidePanelActivity2;
                VarHandle.storeStoreFence();
                guidePanelActivity2.runOnUiThread(guidePanelActivity$mPanelListener$1$$ExternalSyntheticLambda02);
                break;
        }
    }
}
