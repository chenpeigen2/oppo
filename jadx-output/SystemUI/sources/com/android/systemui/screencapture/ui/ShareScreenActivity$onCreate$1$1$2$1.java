package com.android.systemui.screencapture.ui;

import android.content.Intent;
import android.media.projection.IMediaProjection;
import android.os.Bundle;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ShareScreenUiInteractor;
import com.android.systemui.screencapture.ui.ShareScreenActivity;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ShareScreenActivity$onCreate$1$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ShareScreenUiInteractor $shareScreenUiInteractor;
    final /* synthetic */ int $uid;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShareScreenActivity this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.ui.ShareScreenActivity$onCreate$1$1$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $uid;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ShareScreenActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShareScreenActivity shareScreenActivity, int i, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shareScreenActivity;
            this.$uid = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$uid, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ShareScreenUiInteractor.SharingState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ShareScreenUiInteractor.SharingState sharingState = (ShareScreenUiInteractor.SharingState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (sharingState instanceof ShareScreenUiInteractor.SharingState.Approved) {
                ShareScreenActivity shareScreenActivity = this.this$0;
                IMediaProjection projection = ((ShareScreenUiInteractor.SharingState.Approved) sharingState).getProjection();
                ShareScreenActivity.Companion companion = ShareScreenActivity.Companion;
                shareScreenActivity.getClass();
                Bundle bundle = new Bundle();
                bundle.putBinder("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", projection.asBinder());
                Intent intent = new Intent();
                intent.putExtras(bundle);
                shareScreenActivity.setResult(-1, intent);
                this.this$0.setForceSendResultForMediaProjection();
                this.this$0.visibleState.setTargetState$animation_core(Boolean.FALSE);
            } else if (sharingState instanceof ShareScreenUiInteractor.SharingState.Denied) {
                this.this$0.setResult(0);
                this.this$0.mediaProjectionMetricsLogger.notifyProjectionRequestCancelled(this.$uid);
                this.this$0.announceCancellationIfNeeded();
                this.this$0.visibleState.setTargetState$animation_core(Boolean.FALSE);
            } else if (!(sharingState instanceof ShareScreenUiInteractor.SharingState.NotStarted)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareScreenActivity$onCreate$1$1$2$1(ShareScreenUiInteractor shareScreenUiInteractor, ShareScreenActivity shareScreenActivity, int i, Continuation continuation) {
        super(2, continuation);
        this.$shareScreenUiInteractor = shareScreenUiInteractor;
        this.this$0 = shareScreenActivity;
        this.$uid = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ShareScreenActivity$onCreate$1$1$2$1 shareScreenActivity$onCreate$1$1$2$1 = new ShareScreenActivity$onCreate$1$1$2$1(this.$shareScreenUiInteractor, this.this$0, this.$uid, continuation);
        shareScreenActivity$onCreate$1$1$2$1.L$0 = obj;
        return shareScreenActivity$onCreate$1$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShareScreenActivity$onCreate$1$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        FlowKt.launchIn(FlowKt.onEach(this.$shareScreenUiInteractor.getSharingState(), new AnonymousClass1(this.this$0, this.$uid, null)), coroutineScope);
        return Unit.INSTANCE;
    }
}
