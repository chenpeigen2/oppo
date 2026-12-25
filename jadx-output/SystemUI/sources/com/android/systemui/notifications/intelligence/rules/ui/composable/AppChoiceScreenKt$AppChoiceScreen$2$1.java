package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class AppChoiceScreenKt$AppChoiceScreen$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $allApps$delegate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppChoiceScreenKt$AppChoiceScreen$2$1(State state, Continuation continuation) {
        super(2, continuation);
        this.$allApps$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AppChoiceScreenKt$AppChoiceScreen$2$1 appChoiceScreenKt$AppChoiceScreen$2$1 = new AppChoiceScreenKt$AppChoiceScreen$2$1(this.$allApps$delegate, continuation);
        appChoiceScreenKt$AppChoiceScreen$2$1.L$0 = obj;
        return appChoiceScreenKt$AppChoiceScreen$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppChoiceScreenKt$AppChoiceScreen$2$1) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List list = (List) this.$allApps$delegate.getValue();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (StringsKt__StringsKt.contains((CharSequence) ((AppModel) obj2).getLabel(), (CharSequence) str, true)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
