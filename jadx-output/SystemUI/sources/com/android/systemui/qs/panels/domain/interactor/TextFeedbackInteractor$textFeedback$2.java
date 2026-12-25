package com.android.systemui.qs.panels.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class TextFeedbackInteractor$textFeedback$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TextFeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFeedbackInteractor$textFeedback$2(TextFeedbackInteractor textFeedbackInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textFeedbackInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFeedbackInteractor$textFeedback$2 textFeedbackInteractor$textFeedback$2 = new TextFeedbackInteractor$textFeedback$2(this.this$0, continuation);
        textFeedbackInteractor$textFeedback$2.L$0 = obj;
        return textFeedbackInteractor$textFeedback$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFeedbackInteractor$textFeedback$2) create((TextFeedbackRequestModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TextFeedbackRequestModel textFeedbackRequestModel = (TextFeedbackRequestModel) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (textFeedbackRequestModel instanceof TextFeedbackRequestModel.NoFeedback) {
                return TextFeedbackModel.NoFeedback.INSTANCE;
            }
            if (!(textFeedbackRequestModel instanceof TextFeedbackRequestModel.FeedbackForTile)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            TileSpec tile = ((TextFeedbackRequestModel.FeedbackForTile) textFeedbackRequestModel).getTile();
            boolean z = tile instanceof TileSpec.CustomTileSpec;
            TextFeedbackInteractor textFeedbackInteractor = this.this$0;
            if (!z) {
                if (!textFeedbackInteractor.qsConfigProvider.hasConfig(tile.getSpec())) {
                    return TextFeedbackModel.NoFeedback.INSTANCE;
                }
                QSTileConfig config = this.this$0.qsConfigProvider.getConfig(tile.getSpec());
                return new TextFeedbackModel.TextFeedback(config.getUiConfig().getLabelRes(), config.getUiConfig().getIconRes());
            }
            ComponentName componentName = ((TileSpec.CustomTileSpec) tile).getComponentName();
            this.L$0 = SpillingKt.nullOutSpilledVariable(textFeedbackRequestModel);
            this.L$1 = SpillingKt.nullOutSpilledVariable(tile);
            this.label = 1;
            obj = BuildersKt.withContext(textFeedbackInteractor.backgroundDispatcher, new TextFeedbackInteractor$loadCustomTileDefaults$2(textFeedbackInteractor, componentName, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return (TextFeedbackModel) obj;
    }
}
