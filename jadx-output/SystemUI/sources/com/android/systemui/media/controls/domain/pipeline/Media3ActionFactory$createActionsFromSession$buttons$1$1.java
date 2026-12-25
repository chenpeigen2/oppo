package com.android.systemui.media.controls.domain.pipeline;

import androidx.media3.session.MediaController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Media3ActionFactory$createActionsFromSession$buttons$1$1 implements Function1 {
    public /* synthetic */ Job $job;
    public /* synthetic */ MediaController $m3controller;
    public /* synthetic */ String $packageName;
    public /* synthetic */ Media3ActionFactory this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.domain.pipeline.Media3ActionFactory$createActionsFromSession$buttons$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaController $m3controller;
        final /* synthetic */ String $packageName;
        int label;
        final /* synthetic */ Media3ActionFactory this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaController mediaController, String str, Media3ActionFactory media3ActionFactory, Continuation continuation) {
            super(2, continuation);
            this.$m3controller = mediaController;
            this.$packageName = str;
            this.this$0 = media3ActionFactory;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$m3controller, this.$packageName, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Media3ActionFactoryKt.access$tryRelease(this.$m3controller, this.$packageName, this.this$0.logger);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Job job = this.$job;
        Job.Key key = Job.Key;
        job.cancel(null);
        Media3ActionFactory media3ActionFactory = this.this$0;
        BuildersKt.launch$default(media3ActionFactory.bgScope, null, null, new AnonymousClass1(this.$m3controller, this.$packageName, media3ActionFactory, null), 3);
        return Unit.INSTANCE;
    }
}
