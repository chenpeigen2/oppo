package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconState;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsStateImpl extends HydratedActivatable implements MobileIconsState {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(MobileIconsStateImpl.class, "isStackable", "isStackable()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, MobileIconsStateImpl.class, "mobileSubViewModels", "getMobileSubViewModels()Ljava/util/List;", 0)};
    private final ReadOnlyProperty isStackable$delegate;
    private final ReadOnlyProperty mobileSubViewModels$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory extends MobileIconsState.Factory {
        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState.Factory
        /* synthetic */ MobileIconsState create();

        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState.Factory
        MobileIconsStateImpl create();
    }

    public MobileIconsStateImpl(MobileIconsViewModel mobileIconsViewModel) {
        super(3, null, false);
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(mobileIconsViewModel.isStackable());
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isStackable$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        StateFlow mobileSubViewModels = mobileIconsViewModel.getMobileSubViewModels();
        MobileIconsStateImpl$special$$inlined$map$1 mobileIconsStateImpl$special$$inlined$map$1 = new MobileIconsStateImpl$special$$inlined$map$1();
        mobileIconsStateImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = mobileSubViewModels;
        VarHandle.storeStoreFence();
        this.mobileSubViewModels$delegate = hydratedStateOf((Flow) mobileIconsStateImpl$special$$inlined$map$1, (MobileIconsStateImpl$special$$inlined$map$1) CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[1]);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState
    public List<MobileIconState.Factory> getMobileSubViewModels() {
        return (List) this.mobileSubViewModels$delegate.getValue(this, $$delegatedProperties[1]);
    }
}
