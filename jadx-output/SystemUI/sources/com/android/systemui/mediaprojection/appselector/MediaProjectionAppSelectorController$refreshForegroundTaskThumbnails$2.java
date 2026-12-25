package com.android.systemui.mediaprojection.appselector;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<RecentTask> $tasks;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ MediaProjectionAppSelectorController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2(List list, MediaProjectionAppSelectorController mediaProjectionAppSelectorController, Continuation continuation) {
        super(2, continuation);
        this.$tasks = list;
        this.this$0 = mediaProjectionAppSelectorController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2 mediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2 = new MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2(this.$tasks, this.this$0, continuation);
        mediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2.L$0 = obj;
        return mediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        int i;
        List list;
        Object obj2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List<RecentTask> list2 = this.$tasks;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list2) {
                if (((RecentTask) obj3).isForegroundTask) {
                    arrayList.add(obj3);
                }
            }
            MediaProjectionAppSelectorController mediaProjectionAppSelectorController = this.this$0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj4 = arrayList.get(i3);
                i3++;
                arrayList2.add(CoroutineTracingKt.asyncTraced$default(coroutineScope, null, null, new MediaProjectionAppSelectorController$refreshForegroundTaskThumbnails$2$thumbnails$2$1(mediaProjectionAppSelectorController, (RecentTask) obj4, null), 7));
            }
            it = arrayList2.iterator();
            i = 0;
            list = arrayList2;
            obj2 = arrayList2;
        } else {
            if (i2 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.I$0;
            it = (Iterator) this.L$3;
            Object obj5 = (Iterable) this.L$2;
            list = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            obj2 = obj5;
        }
        while (it.hasNext()) {
            Object next = it.next();
            Deferred deferred = (Deferred) next;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
            this.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
            this.L$3 = it;
            this.L$4 = SpillingKt.nullOutSpilledVariable(next);
            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred);
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 1;
            if (deferred.await(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
