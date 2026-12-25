package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import com.android.systemui.controls.panels.SelectedComponentRepository;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class HomeControlsComponentInteractor$panelComponent$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeControlsComponentInteractor$panelComponent$1 homeControlsComponentInteractor$panelComponent$1 = new HomeControlsComponentInteractor$panelComponent$1(3, (Continuation) obj3);
        homeControlsComponentInteractor$panelComponent$1.L$0 = (List) obj;
        homeControlsComponentInteractor$panelComponent$1.L$1 = (SelectedComponentRepository.SelectedComponent) obj2;
        return homeControlsComponentInteractor$panelComponent$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        List list = (List) this.L$0;
        SelectedComponentRepository.SelectedComponent selectedComponent = (SelectedComponentRepository.SelectedComponent) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((HomeControlsComponentInteractor.PanelComponent) next).getComponentName(), selectedComponent != null ? selectedComponent.getComponentName() : null)) {
                break;
            }
        }
        HomeControlsComponentInteractor.PanelComponent panelComponent = (HomeControlsComponentInteractor.PanelComponent) next;
        if (panelComponent == null) {
            panelComponent = (HomeControlsComponentInteractor.PanelComponent) CollectionsKt___CollectionsKt.firstOrNull(list);
        }
        if (panelComponent != null) {
            return panelComponent.getPanelActivity();
        }
        return null;
    }
}
