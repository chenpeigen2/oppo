package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.UpdateArtInfoModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaRepositoryImpl$addCurrentUserMediaEntry$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $data;
    final /* synthetic */ UpdateArtInfoModel $updateModel;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$addCurrentUserMediaEntry$1$1(MediaRepositoryImpl mediaRepositoryImpl, MediaData mediaData, UpdateArtInfoModel updateArtInfoModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaRepositoryImpl;
        this.$data = mediaData;
        this.$updateModel = updateArtInfoModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$addCurrentUserMediaEntry$1$1(this.this$0, this.$data, this.$updateModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$addCurrentUserMediaEntry$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0089 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001c, B:22:0x0080, B:24:0x0089, B:27:0x0093, B:32:0x009d, B:34:0x00a7, B:36:0x00af, B:38:0x00d1, B:37:0x00c2, B:25:0x008f), top: B:45:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001c, B:22:0x0080, B:24:0x0089, B:27:0x0093, B:32:0x009d, B:34:0x00a7, B:36:0x00af, B:38:0x00d1, B:37:0x00c2, B:25:0x008f), top: B:45:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:7:0x001c, B:22:0x0080, B:24:0x0089, B:27:0x0093, B:32:0x009d, B:34:0x00a7, B:36:0x00af, B:38:0x00d1, B:37:0x00c2, B:25:0x008f), top: B:45:0x001c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.data.repository.MediaRepositoryImpl$addCurrentUserMediaEntry$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
