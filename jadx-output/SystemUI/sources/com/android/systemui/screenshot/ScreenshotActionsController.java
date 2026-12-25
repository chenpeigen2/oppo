package com.android.systemui.screenshot;

import android.app.assist.AssistContent;
import com.android.systemui.screenshot.ScreenshotActionsProvider;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonAppearance;
import com.android.systemui.screenshot.ui.viewmodel.PreviewAction;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotActionsController {
    private final ActionExecutor actionExecutor;
    private final Map<UUID, ScreenshotActionsProvider> actionProviders = new LinkedHashMap();
    private final ScreenshotActionsProvider.Factory actionsProviderFactory;
    private UUID currentScreenshotId;
    private final ScreenshotViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActionsCallback {
        private final UUID screenshotId;

        public ActionsCallback(UUID uuid) {
            this.screenshotId = uuid;
        }

        public final int provideActionButton(ActionButtonAppearance actionButtonAppearance, boolean z, Function0 function0) {
            UUID uuid = this.screenshotId;
            ScreenshotActionsController screenshotActionsController = ScreenshotActionsController.this;
            if (Intrinsics.areEqual(uuid, screenshotActionsController.currentScreenshotId)) {
                return screenshotActionsController.viewModel.addAction(actionButtonAppearance, z, function0);
            }
            return 0;
        }

        public final void providePreviewAction(PreviewAction previewAction) {
            UUID uuid = this.screenshotId;
            ScreenshotActionsController screenshotActionsController = ScreenshotActionsController.this;
            if (Intrinsics.areEqual(uuid, screenshotActionsController.currentScreenshotId)) {
                screenshotActionsController.viewModel.setPreviewAction(previewAction);
            }
        }

        public final void updateActionButtonAppearance(int i, ActionButtonAppearance actionButtonAppearance) {
            UUID uuid = this.screenshotId;
            ScreenshotActionsController screenshotActionsController = ScreenshotActionsController.this;
            if (Intrinsics.areEqual(uuid, screenshotActionsController.currentScreenshotId)) {
                screenshotActionsController.viewModel.updateActionAppearance(i, actionButtonAppearance);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ScreenshotActionsController getController(ActionExecutor actionExecutor);
    }

    public ScreenshotActionsController(ScreenshotViewModel screenshotViewModel, ScreenshotActionsProvider.Factory factory, ActionExecutor actionExecutor) {
        this.viewModel = screenshotViewModel;
        this.actionsProviderFactory = factory;
        this.actionExecutor = actionExecutor;
    }

    public final void endScreenshotSession() {
        this.currentScreenshotId = null;
    }

    public final ActionExecutor getActionExecutor() {
        return this.actionExecutor;
    }

    public final void onAssistContent(UUID uuid, AssistContent assistContent) {
        ScreenshotActionsProvider screenshotActionsProvider = this.actionProviders.get(uuid);
        if (screenshotActionsProvider != null) {
            screenshotActionsProvider.onAssistContent(assistContent);
        }
    }

    public final void onScrollChipInvalidated() {
        Iterator<ScreenshotActionsProvider> it = this.actionProviders.values().iterator();
        while (it.hasNext()) {
            ((DefaultScreenshotActionsProvider) it.next()).onScrollChipInvalidated();
        }
    }

    public final void onScrollChipReady(UUID uuid, Function1 function1) {
        ScreenshotActionsProvider screenshotActionsProvider;
        if (!Intrinsics.areEqual(uuid, this.currentScreenshotId) || (screenshotActionsProvider = this.actionProviders.get(uuid)) == null) {
            return;
        }
        screenshotActionsProvider.onScrollChipReady(function1);
    }

    public final void setCompletedScreenshot(UUID uuid, ScreenshotSavedResult screenshotSavedResult) {
        ScreenshotActionsProvider screenshotActionsProvider;
        if (!Intrinsics.areEqual(uuid, this.currentScreenshotId) || (screenshotActionsProvider = this.actionProviders.get(uuid)) == null) {
            return;
        }
        screenshotActionsProvider.setCompletedScreenshot(screenshotSavedResult);
    }

    public final UUID setCurrentScreenshot(ScreenshotData screenshotData) {
        UUID uuidRandomUUID = UUID.randomUUID();
        this.currentScreenshotId = uuidRandomUUID;
        Map<UUID, ScreenshotActionsProvider> map = this.actionProviders;
        ScreenshotActionsProvider.Factory factory = this.actionsProviderFactory;
        uuidRandomUUID.getClass();
        map.put(uuidRandomUUID, factory.create(uuidRandomUUID, screenshotData, this.actionExecutor, new ActionsCallback(uuidRandomUUID)));
        return uuidRandomUUID;
    }
}
