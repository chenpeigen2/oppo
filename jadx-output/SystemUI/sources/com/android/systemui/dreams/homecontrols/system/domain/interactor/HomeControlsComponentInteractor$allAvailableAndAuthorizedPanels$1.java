package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1 homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1 = new HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1(3, (Continuation) obj3);
        homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1.L$0 = (List) obj;
        homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1.L$1 = (Set) obj2;
        return homeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<ControlsServiceInfo> list = (List) this.L$0;
        Set set = (Set) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        for (ControlsServiceInfo controlsServiceInfo : list) {
            ComponentName panelActivity = controlsServiceInfo.getPanelActivity();
            HomeControlsComponentInteractor.PanelComponent panelComponent = (!set.contains(controlsServiceInfo.componentName.getPackageName()) || panelActivity == null) ? null : new HomeControlsComponentInteractor.PanelComponent(controlsServiceInfo.componentName, panelActivity);
            if (panelComponent != null) {
                arrayList.add(panelComponent);
            }
        }
        return arrayList;
    }
}
