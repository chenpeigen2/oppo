package com.android.systemui.screencapture.common.ui.viewmodel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DrawableLoaderViewModelImpl implements DrawableLoaderViewModel {
    private final CoroutineContext uiBackgroundCoroutineContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModelImpl$loadDrawable$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $resId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, int i, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$resId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, this.$resId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Drawable drawable = this.$context.getDrawable(this.$resId);
            drawable.getClass();
            return drawable;
        }
    }

    public DrawableLoaderViewModelImpl(CoroutineContext coroutineContext) {
        this.uiBackgroundCoroutineContext = coroutineContext;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return BuildersKt.withContext(this.uiBackgroundCoroutineContext, new AnonymousClass2(context, i, null), continuation);
    }
}
