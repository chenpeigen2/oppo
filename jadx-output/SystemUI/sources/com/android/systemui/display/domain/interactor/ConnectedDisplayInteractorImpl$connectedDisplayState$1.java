package com.android.systemui.display.domain.interactor;

import android.view.Display;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import java.util.ArrayList;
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
final class ConnectedDisplayInteractorImpl$connectedDisplayState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ConnectedDisplayInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectedDisplayInteractorImpl$connectedDisplayState$1(ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = connectedDisplayInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        ConnectedDisplayInteractorImpl$connectedDisplayState$1 connectedDisplayInteractorImpl$connectedDisplayState$1 = new ConnectedDisplayInteractorImpl$connectedDisplayState$1(this.this$0, (Continuation) obj3);
        connectedDisplayInteractorImpl$connectedDisplayState$1.L$0 = (Set) obj;
        return connectedDisplayInteractorImpl$connectedDisplayState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set set = (Set) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Set set2 = set;
        ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set2) {
            connectedDisplayInteractorImpl.getClass();
            if (((Display) obj2).getType() == 2) {
                arrayList.add(obj2);
            }
        }
        ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl2 = this.this$0;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            connectedDisplayInteractorImpl2.getClass();
            if ((((Display) obj3).getFlags() & 2) != 0) {
                arrayList2.add(obj3);
            }
        }
        ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl3 = this.this$0;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : set2) {
            if (ConnectedDisplayInteractorImpl.access$isVirtualDeviceOwnedMirrorDisplay(connectedDisplayInteractorImpl3, (Display) obj4)) {
                arrayList3.add(obj4);
            }
        }
        return (arrayList.isEmpty() && arrayList3.isEmpty()) ? ConnectedDisplayInteractor.State.DISCONNECTED : !arrayList2.isEmpty() ? ConnectedDisplayInteractor.State.CONNECTED_SECURE : ConnectedDisplayInteractor.State.CONNECTED;
    }
}
