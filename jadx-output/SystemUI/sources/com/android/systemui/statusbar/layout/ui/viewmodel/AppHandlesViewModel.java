package com.android.systemui.statusbar.layout.ui.viewmodel;

import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.windowdecor.viewholder.AppHandles;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AppHandlesViewModel extends HydratedActivatable {
    private final Flow _appHandleBounds;
    private final Flow _touchableExclusionRegion;
    private final State appHandleBounds$delegate;
    private final State touchableExclusionRegion$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        AppHandlesViewModel create(int i);
    }

    public AppHandlesViewModel(int i, Optional<AppHandles> optional, CoroutineScope coroutineScope, Executor executor) {
        super(3, null, false);
        StateFlow stateFlowStateIn = FlowKt.stateIn(optional.isPresent() ? FlowConflatedKt.conflatedCallbackFlow(new AppHandlesViewModel$_appHandleBounds$1(optional, executor, i, null)) : FlowKt.flowOf(CollectionsKt__CollectionsKt.emptyList()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this._appHandleBounds = stateFlowStateIn;
        this.appHandleBounds$delegate = hydratedStateOf(stateFlowStateIn, "StatusBar.appHandleBounds", CollectionsKt__CollectionsKt.emptyList());
        AppHandlesViewModel$special$$inlined$map$1 appHandlesViewModel$special$$inlined$map$1 = new AppHandlesViewModel$special$$inlined$map$1();
        appHandlesViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this._touchableExclusionRegion = appHandlesViewModel$special$$inlined$map$1;
        this.touchableExclusionRegion$delegate = hydratedStateOf(appHandlesViewModel$special$$inlined$map$1, "StatusBar.touchableExclusionRegion", Region.obtain());
    }

    public final List<Rect> getAppHandleBounds() {
        return (List) this.appHandleBounds$delegate.getValue();
    }

    public final Region getTouchableExclusionRegion() {
        return (Region) this.touchableExclusionRegion$delegate.getValue();
    }
}
