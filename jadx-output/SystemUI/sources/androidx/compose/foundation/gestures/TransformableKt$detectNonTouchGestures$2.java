package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TransformableKt$detectNonTouchGestures$2 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ CoroutineContext $currentContext;
    final /* synthetic */ ScrollConfig $scrollConfig;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableKt$detectNonTouchGestures$2(CoroutineContext coroutineContext, ScrollConfig scrollConfig, Channel channel, Continuation continuation) {
        super(2, continuation);
        this.$currentContext = coroutineContext;
        this.$scrollConfig = scrollConfig;
        this.$channel = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableKt$detectNonTouchGestures$2 transformableKt$detectNonTouchGestures$2 = new TransformableKt$detectNonTouchGestures$2(this.$currentContext, this.$scrollConfig, this.$channel, continuation);
        transformableKt$detectNonTouchGestures$2.L$0 = obj;
        return transformableKt$detectNonTouchGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TransformableKt$detectNonTouchGestures$2) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0142, code lost:
    
        if (r7 != r0) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:9:0x001a, B:55:0x0145, B:57:0x014d, B:52:0x011e, B:27:0x005a, B:30:0x0068, B:35:0x0080, B:36:0x0089, B:39:0x00c9, B:41:0x00d3, B:43:0x00d8, B:44:0x00e2, B:47:0x0105, B:49:0x010d, B:51:0x0112, B:60:0x015b, B:61:0x0162, B:16:0x002f, B:19:0x003a, B:22:0x0045), top: B:66:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:9:0x001a, B:55:0x0145, B:57:0x014d, B:52:0x011e, B:27:0x005a, B:30:0x0068, B:35:0x0080, B:36:0x0089, B:39:0x00c9, B:41:0x00d3, B:43:0x00d8, B:44:0x00e2, B:47:0x0105, B:49:0x010d, B:51:0x0112, B:60:0x015b, B:61:0x0162, B:16:0x002f, B:19:0x003a, B:22:0x0045), top: B:66:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010d A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:9:0x001a, B:55:0x0145, B:57:0x014d, B:52:0x011e, B:27:0x005a, B:30:0x0068, B:35:0x0080, B:36:0x0089, B:39:0x00c9, B:41:0x00d3, B:43:0x00d8, B:44:0x00e2, B:47:0x0105, B:49:0x010d, B:51:0x0112, B:60:0x015b, B:61:0x0162, B:16:0x002f, B:19:0x003a, B:22:0x0045), top: B:66:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007c -> B:27:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d1 -> B:59:0x0152). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d3 -> B:36:0x0089). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x010b -> B:59:0x0152). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x010d -> B:44:0x00e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0142 -> B:55:0x0145). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TransformableKt$detectNonTouchGestures$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
