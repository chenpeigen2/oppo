package com.android.systemui.communal.ui.viewmodel;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CommunalEditModeViewModel$communalContent$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CommunalEditModeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalEditModeViewModel$communalContent$1(CommunalEditModeViewModel communalEditModeViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalEditModeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalEditModeViewModel$communalContent$1 communalEditModeViewModel$communalContent$1 = new CommunalEditModeViewModel$communalContent$1(this.this$0, continuation);
        communalEditModeViewModel$communalContent$1.L$0 = obj;
        return communalEditModeViewModel$communalContent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalEditModeViewModel$communalContent$1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Logger logger = this.this$0.logger;
        final int i = 0;
        Function1 function1 = new Function1() { // from class: com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel$communalContent$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                switch (i) {
                    case 0:
                        return FileProvider$$ExternalSyntheticOutline0.m("Content updated: ", ((LogMessage) obj2).getStr1());
                    default:
                        return ((CommunalContentModel.WidgetContent) obj2).getKey();
                }
            }
        };
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, function1, null);
        List list2 = list;
        final int i2 = 1;
        logMessageObtain.setStr1(CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, new Function1() { // from class: com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel$communalContent$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                switch (i2) {
                    case 0:
                        return FileProvider$$ExternalSyntheticOutline0.m("Content updated: ", ((LogMessage) obj2).getStr1());
                    default:
                        return ((CommunalContentModel.WidgetContent) obj2).getKey();
                }
            }
        }, 31));
        logger.getBuffer().commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
