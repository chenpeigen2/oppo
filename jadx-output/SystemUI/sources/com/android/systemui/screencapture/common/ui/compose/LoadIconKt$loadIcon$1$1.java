package com.android.systemui.screencapture.common.ui.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.ProduceStateScope;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class LoadIconKt$loadIcon$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ContentDescription $contentDescription;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $resId;
    final /* synthetic */ DrawableLoaderViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadIconKt$loadIcon$1$1(DrawableLoaderViewModel drawableLoaderViewModel, Context context, int i, ContentDescription contentDescription, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = drawableLoaderViewModel;
        this.$context = context;
        this.$resId = i;
        this.$contentDescription = contentDescription;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LoadIconKt$loadIcon$1$1 loadIconKt$loadIcon$1$1 = new LoadIconKt$loadIcon$1$1(this.$viewModel, this.$context, this.$resId, this.$contentDescription, continuation);
        loadIconKt$loadIcon$1$1.L$0 = obj;
        return loadIconKt$loadIcon$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoadIconKt$loadIcon$1$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DrawableLoaderViewModel drawableLoaderViewModel = this.$viewModel;
            Context context = this.$context;
            int i2 = this.$resId;
            this.L$0 = produceStateScope;
            this.label = 1;
            obj = drawableLoaderViewModel.loadDrawable(context, i2, this);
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
        produceStateScope.setValue(new Icon.Loaded((Drawable) obj, this.$contentDescription, Boxing.boxInt(this.$resId), 8));
        return Unit.INSTANCE;
    }
}
