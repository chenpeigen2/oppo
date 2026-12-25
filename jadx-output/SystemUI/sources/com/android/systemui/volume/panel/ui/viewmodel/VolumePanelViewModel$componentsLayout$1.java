package com.android.systemui.volume.panel.ui.viewmodel;

import com.android.systemui.volume.panel.domain.model.ComponentModel;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumePanelViewModel$componentsLayout$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ VolumePanelViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumePanelViewModel$componentsLayout$1(VolumePanelViewModel volumePanelViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = volumePanelViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumePanelViewModel$componentsLayout$1 volumePanelViewModel$componentsLayout$1 = new VolumePanelViewModel$componentsLayout$1(this.this$0, (Continuation) obj3);
        volumePanelViewModel$componentsLayout$1.L$0 = (Collection) obj;
        volumePanelViewModel$componentsLayout$1.L$1 = (VolumePanelState) obj2;
        return volumePanelViewModel$componentsLayout$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Collection collection = (Collection) this.L$0;
        VolumePanelState volumePanelState = (VolumePanelState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Collection<ComponentModel> collection2 = collection;
        VolumePanelViewModel volumePanelViewModel = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        for (ComponentModel componentModel : collection2) {
            arrayList.add(new ComponentState(componentModel.getKey(), volumePanelViewModel.getComponentsFactory().createComponent(componentModel.getKey()), componentModel.isAvailable));
        }
        return this.this$0.getComponentsLayoutManager().layout(volumePanelState, arrayList);
    }
}
