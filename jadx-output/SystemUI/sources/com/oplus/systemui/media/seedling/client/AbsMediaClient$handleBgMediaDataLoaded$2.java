package com.oplus.systemui.media.seedling.client;

import android.media.session.MediaSession;
import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.concurrent.Callable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AbsMediaClient$handleBgMediaDataLoaded$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $data;
    final /* synthetic */ long $newDuration;
    final /* synthetic */ MediaSession.Token $newToken;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ AbsMediaClient this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$handleBgMediaDataLoaded$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements Callable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Callable
        public final /* bridge */ /* synthetic */ Object call() {
            return "handleBgMediaDataLoaded: mediaButtonUriChanged true";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.seedling.client.AbsMediaClient$handleBgMediaDataLoaded$2$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$BooleanRef $shouldDispatch;
        int label;
        final /* synthetic */ AbsMediaClient this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AbsMediaClient absMediaClient, Ref$BooleanRef ref$BooleanRef, Continuation continuation) {
            super(2, continuation);
            this.this$0 = absMediaClient;
            this.$shouldDispatch = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, this.$shouldDispatch, continuation);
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
            if (this.this$0.isDestroyed) {
                return Unit.INSTANCE;
            }
            if (this.$shouldDispatch.element) {
                this.this$0.dispatchMediaDataLoaded(0, "bgHandler onMediaDataLoaded");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsMediaClient$handleBgMediaDataLoaded$2(long j, MediaSession.Token token, MediaData mediaData, AbsMediaClient absMediaClient, Continuation continuation) {
        super(2, continuation);
        this.this$0 = absMediaClient;
        this.$newToken = token;
        this.$newDuration = j;
        this.$data = mediaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AbsMediaClient absMediaClient = this.this$0;
        return new AbsMediaClient$handleBgMediaDataLoaded$2(this.$newDuration, this.$newToken, this.$data, absMediaClient, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AbsMediaClient$handleBgMediaDataLoaded$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0194, code lost:
    
        if (com.oplus.systemui.media.seedling.client.AbsMediaClient.access$bindSeedlingMediaActionButtons(r8, r14, r13) == r0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d2, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r14, r2, r13) != r0) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0185 A[ADDED_TO_REGION] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.seedling.client.AbsMediaClient$handleBgMediaDataLoaded$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
