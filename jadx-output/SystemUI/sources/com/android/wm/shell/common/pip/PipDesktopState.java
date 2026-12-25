package com.android.wm.shell.common.pip;

import android.app.WindowConfiguration;
import android.content.res.Configuration;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.window.DisplayAreaInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionStateListener;
import com.android.wm.shell.shared.pip.PipFlags;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PipDesktopState {
    private static final String TAG = "PipDesktopState";
    private final Optional<DesktopUserRepositories> desktopUserRepositoriesOptional;
    private final Optional<DragToDesktopTransitionHandler> dragToDesktopTransitionHandlerOptional;
    private final PipDisplayLayoutState pipDisplayLayoutState;
    private int recentsTransitionState = 1;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    public static final Companion Companion = new Companion(null);
    private static final Lazy isConnectedDisplaySupported$delegate = LazyKt__LazyJVMKt.lazy(new PipDesktopState$$ExternalSyntheticLambda0());

    public PipDesktopState(PipDisplayLayoutState pipDisplayLayoutState, RecentsTransitionHandler recentsTransitionHandler, Optional<DesktopUserRepositories> optional, Optional<DragToDesktopTransitionHandler> optional2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        this.pipDisplayLayoutState = pipDisplayLayoutState;
        this.desktopUserRepositoriesOptional = optional;
        this.dragToDesktopTransitionHandlerOptional = optional2;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        recentsTransitionHandler.addTransitionStateListener(new RecentsTransitionStateListener() { // from class: com.android.wm.shell.common.pip.PipDesktopState.1
            @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
            public void onTransitionStateChanged(int i, int i2) {
                PipDesktopState.this.logD("Recents transition state changed: %s", RecentsTransitionStateListener.stateToString(i));
                PipDesktopState.this.recentsTransitionState = i;
            }
        });
    }

    public static /* synthetic */ int getOutPipWindowingMode$default(PipDesktopState pipDesktopState, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return pipDesktopState.getOutPipWindowingMode(z);
    }

    private static /* synthetic */ void getRecentsTransitionState$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isConnectedDisplaySupported_delegate$lambda$0() {
        return FlexibleWindowManager.getInstance().isConnectedDisplaySupported();
    }

    private final boolean isDisplayInFreeform() {
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        DisplayAreaInfo displayAreaInfo = this.rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(this.pipDisplayLayoutState.getDisplayId());
        return (displayAreaInfo == null || (configuration = displayAreaInfo.configuration) == null || (windowConfiguration = configuration.windowConfiguration) == null || windowConfiguration.getWindowingMode() != 5) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final int getCurrentDisplayId() {
        return this.pipDisplayLayoutState.getDisplayId();
    }

    public final DisplayLayout getCurrentDisplayLayout() {
        return this.pipDisplayLayoutState.getDisplayLayout();
    }

    public final int getOutPipWindowingMode(boolean z) {
        boolean zIsPipInDesktopMode = isPipInDesktopMode();
        if (isRecentsAnimating() && zIsPipInDesktopMode) {
            logD("getOutPipWindowingMode forcing WINDOWING_MODE_FULLSCREEN due to Recents animating", new Object[0]);
            return 1;
        }
        if (z) {
            return !zIsPipInDesktopMode ? 1 : 0;
        }
        logD("getOutPipWindowingMode isInDesktop=%b isDisplayInFreeform=%b", Boolean.valueOf(zIsPipInDesktopMode), Boolean.valueOf(isDisplayInFreeform()));
        return 0;
    }

    public final RootTaskDisplayAreaOrganizer getRootTaskDisplayAreaOrganizer() {
        return this.rootTaskDisplayAreaOrganizer;
    }

    public final boolean isDesktopWindowingPipEnabled() {
        return (this.desktopUserRepositoriesOptional.isPresent() && this.dragToDesktopTransitionHandlerOptional.isPresent() && PipFlags.Companion.isPip2ExperimentEnabled()) || Intrinsics.areEqual(Companion.isConnectedDisplaySupported(), Boolean.TRUE);
    }

    public final boolean isDisplayDesktopFirst(int i) {
        return DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, i);
    }

    public final boolean isDragToDesktopInProgress() {
        return isDesktopWindowingPipEnabled() && this.dragToDesktopTransitionHandlerOptional.get().getInProgress();
    }

    public final boolean isDraggingPipAcrossDisplaysEnabled() {
        return isDesktopWindowingPipEnabled();
    }

    public final boolean isFreeFloatingPipEnabled() {
        int displayId = this.pipDisplayLayoutState.getDisplayId();
        logD("isFreeFloatingPipEnabled displayId=%d flag=%b isDisplayDesktopFirst=%b", Integer.valueOf(displayId), Boolean.TRUE, Boolean.valueOf(isDisplayDesktopFirst(displayId)));
        return isDisplayDesktopFirst(displayId);
    }

    public final boolean isPipInDesktopMode() {
        if (!isDesktopWindowingPipEnabled()) {
            return false;
        }
        int displayId = this.pipDisplayLayoutState.getDisplayId();
        logD("isPipInDesktopMode isAnyDeskActive=%b isDisplayDesktopFirst=%b", Boolean.valueOf(this.desktopUserRepositoriesOptional.isPresent() && this.desktopUserRepositoriesOptional.get().getCurrent().isAnyDeskActive(displayId)), Boolean.valueOf(isDisplayDesktopFirst(displayId)));
        return (this.desktopUserRepositoriesOptional.isPresent() && this.desktopUserRepositoriesOptional.get().getCurrent().isAnyDeskActive(displayId)) || isDisplayDesktopFirst(displayId);
    }

    public final boolean isPipOnConnectedExternalDisplay() {
        return Companion.isConnectedDisplaySupported() == Boolean.TRUE && this.pipDisplayLayoutState.getDisplayId() != 0;
    }

    public final boolean isRecentsAnimating() {
        return RecentsTransitionStateListener.isAnimating(this.recentsTransitionState);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Boolean isConnectedDisplaySupported() {
            return (Boolean) PipDesktopState.isConnectedDisplaySupported$delegate.getValue();
        }

        private Companion() {
        }
    }
}
