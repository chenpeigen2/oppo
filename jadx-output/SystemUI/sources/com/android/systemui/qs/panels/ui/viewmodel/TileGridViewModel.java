package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.qs.panels.domain.interactor.GridLayoutTypeInteractor;
import com.android.systemui.qs.panels.shared.model.GridLayoutType;
import com.android.systemui.qs.panels.ui.compose.GridLayout;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileGridViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(TileGridViewModel.class, "gridLayout", "getGridLayout()Lcom/android/systemui/qs/panels/ui/compose/GridLayout;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, TileGridViewModel.class, "tileModels", "getTileModels()Ljava/util/List;", 0)};
    private final ReadOnlyProperty gridLayout$delegate;
    private final ReadOnlyProperty tileModels$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        TileGridViewModel create();
    }

    public TileGridViewModel(GridLayoutTypeInteractor gridLayoutTypeInteractor, Map<GridLayoutType, GridLayout> map, CurrentTilesInteractor currentTilesInteractor, GridLayout gridLayout) {
        super(3, null, false);
        Flow layout = gridLayoutTypeInteractor.getLayout();
        TileGridViewModel$special$$inlined$map$1 tileGridViewModel$special$$inlined$map$1 = new TileGridViewModel$special$$inlined$map$1();
        tileGridViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = layout;
        tileGridViewModel$special$$inlined$map$1.$gridLayoutMap$inlined = map;
        tileGridViewModel$special$$inlined$map$1.$defaultGridLayout$inlined = gridLayout;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) tileGridViewModel$special$$inlined$map$1, (TileGridViewModel$special$$inlined$map$1) gridLayout);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.gridLayout$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.tileModels$delegate = hydratedStateOf(currentTilesInteractor.getCurrentTiles()).provideDelegate(this, kPropertyArr[1]);
    }

    private final List<TileModel> getTileModels() {
        return (List) this.tileModels$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final GridLayout getGridLayout() {
        return (GridLayout) this.gridLayout$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final List<TileViewModel> getTileViewModels() {
        List<TileModel> tileModels = getTileModels();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tileModels, 10));
        for (TileModel tileModel : tileModels) {
            arrayList.add(new TileViewModel(tileModel.getTile(), tileModel.getSpec(), tileModel.getExpandable()));
        }
        return arrayList;
    }
}
