package com.android.systemui.notifications.intelligence.rules.data.repository;

import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftFilterModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.KeywordsModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.ResponseModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FreeformRuleRepositoryImpl implements FreeformRuleRepository {
    private final CoroutineDispatcher backgroundDispatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.FreeformRuleRepositoryImpl$createDraftRuleFromFreeformText$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActionModel $action;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ActionModel actionModel, String str, Continuation continuation) {
            super(2, continuation);
            this.$text = str;
            this.$action = actionModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$action, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new ResponseModel.Success(new DraftRuleModel.New(this.$action, new DraftFilterModel(null, null, !StringsKt__StringsKt.isBlank(this.$text) ? new KeywordsModel(CollectionsKt__CollectionsJVMKt.listOf(this.$text)) : null)));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public FreeformRuleRepositoryImpl(CoroutineDispatcher coroutineDispatcher) {
        this.backgroundDispatcher = coroutineDispatcher;
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.FreeformRuleRepository
    public Object createDraftRuleFromFreeformText(ActionModel actionModel, String str, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(actionModel, str, null), continuation);
    }
}
