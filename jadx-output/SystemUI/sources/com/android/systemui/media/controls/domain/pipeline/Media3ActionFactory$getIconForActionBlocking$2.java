package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.graphics.ImageLoader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class Media3ActionFactory$getIconForActionBlocking$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $size;
    final /* synthetic */ ImageLoader.Uri $source;
    int label;
    final /* synthetic */ Media3ActionFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Media3ActionFactory$getIconForActionBlocking$2(Media3ActionFactory media3ActionFactory, ImageLoader.Uri uri, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = media3ActionFactory;
        this.$source = uri;
        this.$size = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Media3ActionFactory$getIconForActionBlocking$2(this.this$0, this.$source, this.$size, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Media3ActionFactory$getIconForActionBlocking$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ImageLoader imageLoader = this.this$0.imageLoader;
        ImageLoader.Uri uri = this.$source;
        int i2 = this.$size;
        this.label = 1;
        ImageLoader.Companion companion = ImageLoader.Companion;
        Object objLoadDrawable = imageLoader.loadDrawable(uri, i2, i2, 0, this);
        return objLoadDrawable == coroutine_suspended ? coroutine_suspended : objLoadDrawable;
    }
}
