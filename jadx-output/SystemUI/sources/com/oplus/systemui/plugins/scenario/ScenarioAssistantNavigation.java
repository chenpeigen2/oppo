package com.oplus.systemui.plugins.scenario;

import android.content.Intent;
import android.view.View;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.oplusos.systemui.common.viewdialog.model.DialogPage;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes8.dex */
public interface ScenarioAssistantNavigation extends ViewDialogNavigation {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation
    /* synthetic */ StateFlow getPageStack();

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation
    /* synthetic */ void navigateTo(DialogPage dialogPage);

    void postStartActivityDismissingKeyguard(Intent intent, int i, View view);

    void setMirrorShowing(boolean z);

    void showHeaderTips(String str);

    void startActivityByZoonWindow(Intent intent);

    void startService(Intent intent);
}
