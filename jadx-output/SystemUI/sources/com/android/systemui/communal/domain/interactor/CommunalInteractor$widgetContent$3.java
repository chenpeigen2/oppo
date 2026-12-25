package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CommunalInteractor$widgetContent$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunalInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalInteractor$widgetContent$3(CommunalInteractor communalInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = communalInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalInteractor$widgetContent$3 communalInteractor$widgetContent$3 = new CommunalInteractor$widgetContent$3(this.this$0, (Continuation) obj3);
        communalInteractor$widgetContent$3.L$0 = (List) obj;
        return communalInteractor$widgetContent$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommunalContentModel.WidgetContent pendingWidget;
        List list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List<CommunalWidgetContentModel> list2 = list;
        CommunalInteractor communalInteractor = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (CommunalWidgetContentModel communalWidgetContentModel : list2) {
            if (communalWidgetContentModel instanceof CommunalWidgetContentModel.Available) {
                CommunalWidgetContentModel.Available available = (CommunalWidgetContentModel.Available) communalWidgetContentModel;
                pendingWidget = new CommunalContentModel.WidgetContent.Widget(available.getAppWidgetId(), available.getRank(), available.getProviderInfo(), CommunalInteractor.access$isQuietModeEnabled(communalInteractor, available.getProviderInfo().getProfile()), CommunalContentSize.Companion.toSize(available.getSpanY()));
            } else {
                if (!(communalWidgetContentModel instanceof CommunalWidgetContentModel.Pending)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                CommunalWidgetContentModel.Pending pending = (CommunalWidgetContentModel.Pending) communalWidgetContentModel;
                pendingWidget = new CommunalContentModel.WidgetContent.PendingWidget(pending.getAppWidgetId(), pending.getRank(), pending.getComponentName(), CommunalContentSize.Companion.toSize(pending.getSpanY()), pending.getIcon());
            }
            arrayList.add(pendingWidget);
        }
        return arrayList;
    }
}
