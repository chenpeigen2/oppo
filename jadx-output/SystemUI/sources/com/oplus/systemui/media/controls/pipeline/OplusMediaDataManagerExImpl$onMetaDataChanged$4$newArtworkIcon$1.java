package com.oplus.systemui.media.controls.pipeline;

import android.media.MediaMetadata;
import android.os.UserHandle;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusMediaDataManagerExImpl$onMetaDataChanged$4$newArtworkIcon$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $mediaData;
    final /* synthetic */ MediaMetadata $metaData;
    int label;
    final /* synthetic */ OplusMediaDataManagerExImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMediaDataManagerExImpl$onMetaDataChanged$4$newArtworkIcon$1(OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl, MediaMetadata mediaMetadata, MediaData mediaData, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusMediaDataManagerExImpl;
        this.$metaData = mediaMetadata;
        this.$mediaData = mediaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusMediaDataManagerExImpl$onMetaDataChanged$4$newArtworkIcon$1(this.this$0, this.$metaData, this.$mediaData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusMediaDataManagerExImpl$onMetaDataChanged$4$newArtworkIcon$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        OplusMediaDataManagerExImpl oplusMediaDataManagerExImpl = this.this$0;
        MediaMetadata mediaMetadata = this.$metaData;
        String packageName = this.$mediaData.getPackageName();
        UserHandle userHandleOf = UserHandle.of(this.$mediaData.getUserId());
        this.label = 1;
        Object artWorkIconByMediaMetaData = oplusMediaDataManagerExImpl.getArtWorkIconByMediaMetaData(mediaMetadata, packageName, userHandleOf, this);
        return artWorkIconByMediaMetaData == coroutine_suspended ? coroutine_suspended : artWorkIconByMediaMetaData;
    }
}
