package com.android.systemui.keyguard.ui.view;

import android.content.Context;
import android.view.WindowManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerWindowViewBinder implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final Context context;
    private final AlternateBouncerDependencies dependencies;
    private final AlternateBouncerViewModel viewModel;
    private final WindowManager windowManager;

    public AlternateBouncerWindowViewBinder(CoroutineScope coroutineScope, Context context, AlternateBouncerViewModel alternateBouncerViewModel, AlternateBouncerDependencies alternateBouncerDependencies, WindowManager windowManager) {
        this.applicationScope = coroutineScope;
        this.context = context;
        this.viewModel = alternateBouncerViewModel;
        this.dependencies = alternateBouncerDependencies;
        this.windowManager = windowManager;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
