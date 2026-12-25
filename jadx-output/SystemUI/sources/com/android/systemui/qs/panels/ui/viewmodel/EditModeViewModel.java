package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.Context;
import androidx.recyclerview.widget.DiffUtil;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor;
import com.android.systemui.qs.panels.domain.interactor.GridLayoutTypeInteractor;
import com.android.systemui.qs.panels.domain.interactor.TilesAvailabilityInteractor;
import com.android.systemui.qs.panels.shared.model.GridLayoutType;
import com.android.systemui.qs.panels.ui.compose.GridLayout;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.MinimumTilesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TileSpecKt;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeViewModel {
    private final MutableStateFlow _isEditing;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    private final ConfigurationInteractor configurationInteractor;
    private final Context context;
    private final CurrentTilesInteractor currentTilesInteractor;
    private final GridLayout defaultGridLayout;
    private final EditTilesListInteractor editTilesListInteractor;
    private final StateFlow gridLayout;
    private final StateFlow isEditing;
    private final MinimumTilesInteractor minTilesInteractor;
    private final Flow tiles;
    private final TilesAvailabilityInteractor tilesAvailabilityInteractor;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel$setTiles$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<TileSpec> $currentTiles;
        final /* synthetic */ List<TileSpec> $tileSpecs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List list, List list2, Continuation continuation) {
            super(2, continuation);
            this.$currentTiles = list;
            this.$tileSpecs = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return EditModeViewModel.this.new AnonymousClass1(this.$currentTiles, this.$tileSpecs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            EditModeViewModel editModeViewModel = EditModeViewModel.this;
            List<TileSpec> list = this.$currentTiles;
            List<TileSpec> list2 = this.$tileSpecs;
            editModeViewModel.getClass();
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffCallback(list, list2));
            EditModeViewModel$calculateDiffsAndEmitUiEvents$1 editModeViewModel$calculateDiffsAndEmitUiEvents$1 = new EditModeViewModel$calculateDiffsAndEmitUiEvents$1();
            editModeViewModel$calculateDiffsAndEmitUiEvents$1.$newTiles = list2;
            editModeViewModel$calculateDiffsAndEmitUiEvents$1.this$0 = editModeViewModel;
            editModeViewModel$calculateDiffsAndEmitUiEvents$1.$currentTiles = list;
            VarHandle.storeStoreFence();
            diffResultCalculateDiff.dispatchUpdatesTo(editModeViewModel$calculateDiffsAndEmitUiEvents$1);
            return Unit.INSTANCE;
        }
    }

    public EditModeViewModel(EditTilesListInteractor editTilesListInteractor, CurrentTilesInteractor currentTilesInteractor, TilesAvailabilityInteractor tilesAvailabilityInteractor, MinimumTilesInteractor minimumTilesInteractor, UiEventLogger uiEventLogger, ConfigurationInteractor configurationInteractor, Context context, GridLayout gridLayout, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, GridLayoutTypeInteractor gridLayoutTypeInteractor, Map<GridLayoutType, GridLayout> map) {
        this.editTilesListInteractor = editTilesListInteractor;
        this.currentTilesInteractor = currentTilesInteractor;
        this.tilesAvailabilityInteractor = tilesAvailabilityInteractor;
        this.minTilesInteractor = minimumTilesInteractor;
        this.uiEventLogger = uiEventLogger;
        this.configurationInteractor = configurationInteractor;
        this.context = context;
        this.defaultGridLayout = gridLayout;
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isEditing = MutableStateFlow;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.isEditing = stateFlowAsStateFlow;
        Flow layout = gridLayoutTypeInteractor.getLayout();
        EditModeViewModel$special$$inlined$map$1 editModeViewModel$special$$inlined$map$1 = new EditModeViewModel$special$$inlined$map$1();
        editModeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = layout;
        editModeViewModel$special$$inlined$map$1.$gridLayoutMap$inlined = map;
        editModeViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.gridLayout = FlowKt.stateIn(editModeViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), gridLayout);
        this.tiles = FlowKt.transformLatest(stateFlowAsStateFlow, new EditModeViewModel$special$$inlined$flatMapLatest$1(this, null));
    }

    public final void addTile(TileSpec tileSpec, int i) {
        List<? extends TileSpec> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.currentTilesInteractor.getCurrentTilesSpecs());
        int iIndexOf = mutableList.indexOf(tileSpec);
        boolean z = iIndexOf != -1;
        if (iIndexOf != -1) {
            if (iIndexOf == i) {
                return;
            } else {
                mutableList.remove(iIndexOf);
            }
        }
        if (i < 0 || i >= mutableList.size()) {
            mutableList.add(tileSpec);
        } else {
            mutableList.add(i, tileSpec);
        }
        UiEventLogger uiEventLogger = this.uiEventLogger;
        QSEditEvent qSEditEvent = z ? QSEditEvent.QS_EDIT_MOVE : QSEditEvent.QS_EDIT_ADD;
        String metricSpec = TileSpecKt.getMetricSpec(tileSpec);
        if (z && i == CurrentTilesInteractor.Companion.getPOSITION_AT_END()) {
            i = mutableList.size() - 1;
        }
        uiEventLogger.logWithPosition(qSEditEvent, 0, metricSpec, i);
        this.currentTilesInteractor.setTiles(mutableList);
    }

    public final StateFlow getGridLayout() {
        return this.gridLayout;
    }

    public final Flow getTiles() {
        return this.tiles;
    }

    public final StateFlow isEditing() {
        return this.isEditing;
    }

    public final void removeTile(TileSpec tileSpec) {
        this.uiEventLogger.log(QSEditEvent.QS_EDIT_REMOVE, 0, TileSpecKt.getMetricSpec(tileSpec));
        this.currentTilesInteractor.removeTiles(CollectionsKt__CollectionsJVMKt.listOf(tileSpec));
    }

    public final void setTiles(List<? extends TileSpec> list) {
        List<TileSpec> currentTilesSpecs = this.currentTilesInteractor.getCurrentTilesSpecs();
        this.currentTilesInteractor.setTiles(list);
        BuildersKt.launch$default(this.applicationScope, this.bgDispatcher, null, new AnonymousClass1(currentTilesSpecs, list, null), 2);
    }

    public final void startEditing() {
        if (!((Boolean) this.isEditing.getValue()).booleanValue()) {
            this.uiEventLogger.log(QSEditEvent.QS_EDIT_OPEN);
        }
        this._isEditing.setValue(Boolean.TRUE);
    }

    public final void stopEditing() {
        if (((Boolean) this.isEditing.getValue()).booleanValue()) {
            this.uiEventLogger.log(QSEditEvent.QS_EDIT_CLOSED);
        }
        this._isEditing.setValue(Boolean.FALSE);
    }
}
