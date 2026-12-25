package androidx.lifecycle;

import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CoroutineLiveDataKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ LiveData $source;
        final /* synthetic */ MediatorLiveData $this_addDisposableSource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MediatorLiveData mediatorLiveData, LiveData liveData, Continuation continuation) {
            super(2, continuation);
            this.$this_addDisposableSource = mediatorLiveData;
            this.$source = liveData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$this_addDisposableSource, this.$source, continuation);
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
            MediatorLiveData mediatorLiveData = this.$this_addDisposableSource;
            LiveData liveData = this.$source;
            CoroutineLiveDataKt$addDisposableSource$2$$ExternalSyntheticLambda0 coroutineLiveDataKt$addDisposableSource$2$$ExternalSyntheticLambda0 = new CoroutineLiveDataKt$addDisposableSource$2$$ExternalSyntheticLambda0();
            coroutineLiveDataKt$addDisposableSource$2$$ExternalSyntheticLambda0.f$0 = mediatorLiveData;
            VarHandle.storeStoreFence();
            CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 coroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 = new CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0();
            coroutineLiveDataKt$sam$androidx_lifecycle_Observer$0.function = coroutineLiveDataKt$addDisposableSource$2$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            mediatorLiveData.addSource(liveData, coroutineLiveDataKt$sam$androidx_lifecycle_Observer$0);
            return new EmittedSource(this.$source, this.$this_addDisposableSource);
        }
    }

    public static final <T> Object addDisposableSource(MediatorLiveData mediatorLiveData, LiveData liveData, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new AnonymousClass2(mediatorLiveData, liveData, null), continuation);
    }

    public static final <T> LiveData liveData(Duration duration, CoroutineContext coroutineContext, Function2 function2) {
        return new CoroutineLiveData(coroutineContext, Api26Impl.INSTANCE.toMillis(duration), function2);
    }

    public static final <T> LiveData liveData(Function2 function2) {
        return liveData(EmptyCoroutineContext.INSTANCE, 5000L, function2);
    }

    public static final <T> LiveData liveData(CoroutineContext coroutineContext, long j, Function2 function2) {
        return new CoroutineLiveData(coroutineContext, j, function2);
    }

    public static final <T> LiveData liveData(Duration duration, Function2 function2) {
        return liveData(duration, EmptyCoroutineContext.INSTANCE, function2);
    }

    public static final <T> LiveData liveData(CoroutineContext coroutineContext, Function2 function2) {
        return liveData(coroutineContext, 5000L, function2);
    }
}
