package com.android.systemui.communal;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.ContextualSetupInteractor;
import com.android.systemui.plugins.ActivityStarter;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualSetupCoordinator implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ContextualSetupCoordinator";
    private final ActivityStarter activityStarter;
    private final CoroutineScope bgScope;
    private final Context context;
    private final ContextualSetupInteractor contextualSetupInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ContextualSetupCoordinator(Context context, ActivityStarter activityStarter, ContextualSetupInteractor contextualSetupInteractor, CoroutineScope coroutineScope) {
        this.context = context;
        this.activityStarter = activityStarter;
        this.contextualSetupInteractor = contextualSetupInteractor;
        this.bgScope = coroutineScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
