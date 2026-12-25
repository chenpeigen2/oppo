package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm;
import com.android.wm.shell.pip.tv.TvPipBoundsController;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import com.android.wm.shell.pip.tv.TvPipNotificationController;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.tv.TvPipController;
import com.android.wm.shell.pip2.tv.TvPipScheduler;
import com.android.wm.shell.pip2.tv.TvPipTaskListener;
import com.android.wm.shell.pip2.tv.TvPipTransition;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TvPip2Module {
    @WMSingleton
    public static Optional<TvPipController.TvPipImpl> providePip2(Context context, ShellInit shellInit, ShellController shellController, TvPipBoundsState tvPipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipBoundsController tvPipBoundsController, PipTransitionState pipTransitionState, PipAppOpsListener pipAppOpsListener, TvPipScheduler tvPipScheduler, TvPipMenuController tvPipMenuController, PipMediaController pipMediaController, TvPipNotificationController tvPipNotificationController, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayController displayController, WindowManagerShellWrapper windowManagerShellWrapper, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor) {
        return !PipFlags.isPip2ExperimentEnabled() ? Optional.empty() : Optional.ofNullable(TvPipController.create(context, shellInit, shellController, tvPipBoundsState, pipDisplayLayoutState, tvPipBoundsAlgorithm, tvPipBoundsController, pipTransitionState, pipAppOpsListener, tvPipScheduler, tvPipMenuController, pipMediaController, tvPipNotificationController, taskStackListenerImpl, pipParamsChangedForwarder, displayController, windowManagerShellWrapper, handler, shellExecutor));
    }

    @WMSingleton
    public static PipSurfaceTransactionHelper providePipSurfaceTransactionHelper(Context context, ShellInit shellInit, PipDisplayLayoutState pipDisplayLayoutState) {
        return new PipSurfaceTransactionHelper(context, shellInit, pipDisplayLayoutState);
    }

    @WMSingleton
    public static PipTransitionState providePipTransitionState(@ShellMainThread Handler handler) {
        return new PipTransitionState(handler, null);
    }

    @WMSingleton
    public static TvPipScheduler provideTvPipScheduler(Context context, PipTransitionState pipTransitionState, PipTransitionController pipTransitionController, TvPipBoundsState tvPipBoundsState, @ShellMainThread ShellExecutor shellExecutor) {
        return new TvPipScheduler(context, pipTransitionState, pipTransitionController, tvPipBoundsState, shellExecutor);
    }

    @WMSingleton
    public static TvPipTaskListener provideTvPipTaskListener(Context context, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, TvPipBoundsState tvPipBoundsState, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, PipParamsChangedForwarder pipParamsChangedForwarder, @ShellMainThread ShellExecutor shellExecutor) {
        return new TvPipTaskListener(context, shellTaskOrganizer, pipTransitionState, tvPipBoundsState, tvPipBoundsAlgorithm, pipParamsChangedForwarder, shellExecutor);
    }

    @WMSingleton
    public static TvPipTransition provideTvPipTransition(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, TvPipBoundsState tvPipBoundsState, TvPipMenuController tvPipMenuController, TvPipBoundsAlgorithm tvPipBoundsAlgorithm, TvPipTaskListener tvPipTaskListener, PipTransitionState pipTransitionState) {
        return new TvPipTransition(context, pipSurfaceTransactionHelper, shellInit, shellTaskOrganizer, transitions, tvPipBoundsState, tvPipMenuController, tvPipBoundsAlgorithm, tvPipTaskListener, pipTransitionState);
    }
}
