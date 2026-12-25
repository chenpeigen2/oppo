package com.android.systemui.communal.domain.interactor;

import android.content.pm.UserInfo;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CommunalInteractor$widgetContent$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CommunalInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalInteractor$widgetContent$2(CommunalInteractor communalInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = communalInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalInteractor$widgetContent$2 communalInteractor$widgetContent$2 = new CommunalInteractor$widgetContent$2(this.this$0, (Continuation) obj3);
        communalInteractor$widgetContent$2.L$0 = (List) obj;
        communalInteractor$widgetContent$2.L$1 = (UserInfo) obj2;
        return communalInteractor$widgetContent$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int identifier;
        List list = (List) this.L$0;
        UserInfo userInfo = (UserInfo) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CommunalInteractor communalInteractor = this.this$0;
        CommunalInteractor.Companion companion = CommunalInteractor.Companion;
        communalInteractor.getClass();
        if (userInfo == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            CommunalWidgetContentModel communalWidgetContentModel = (CommunalWidgetContentModel) obj2;
            if (communalWidgetContentModel instanceof CommunalWidgetContentModel.Available) {
                identifier = ((CommunalWidgetContentModel.Available) communalWidgetContentModel).getProviderInfo().getProfile().getIdentifier();
            } else {
                if (!(communalWidgetContentModel instanceof CommunalWidgetContentModel.Pending)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                identifier = ((CommunalWidgetContentModel.Pending) communalWidgetContentModel).getUser().getIdentifier();
            }
            if (identifier != userInfo.id) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
