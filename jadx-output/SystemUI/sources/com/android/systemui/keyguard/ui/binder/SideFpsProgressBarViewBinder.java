package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.ui.view.SideFpsProgressBar;
import com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel;
import com.android.systemui.log.SideFpsLogger;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SideFpsProgressBarViewBinder implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final CommandRegistry commandRegistry;
    private final SideFpsLogger logger;
    private final SideFpsProgressBar view;
    private final SideFpsProgressBarViewModel viewModel;

    public SideFpsProgressBarViewBinder(SideFpsProgressBarViewModel sideFpsProgressBarViewModel, SideFpsProgressBar sideFpsProgressBar, CoroutineScope coroutineScope, SideFpsLogger sideFpsLogger, CommandRegistry commandRegistry) {
        this.viewModel = sideFpsProgressBarViewModel;
        this.view = sideFpsProgressBar;
        this.applicationScope = coroutineScope;
        this.logger = sideFpsLogger;
        this.commandRegistry = commandRegistry;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
