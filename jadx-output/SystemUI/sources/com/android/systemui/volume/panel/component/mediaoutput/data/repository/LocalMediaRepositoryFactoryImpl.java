package com.android.systemui.volume.panel.component.mediaoutput.data.repository;

import com.android.settingslib.volume.data.repository.LocalMediaRepositoryImpl;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiver;
import com.android.systemui.media.controls.util.LocalMediaManagerFactory;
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
/* loaded from: classes7.dex */
public final class LocalMediaRepositoryFactoryImpl implements LocalMediaRepositoryFactory {
    private final CoroutineContext backgroundCoroutineContext;
    private final AudioManagerEventsReceiver eventsReceiver;
    private final LocalMediaManagerFactory localMediaManagerFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.data.repository.LocalMediaRepositoryFactoryImpl$create$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $coroutineScope;
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, CoroutineScope coroutineScope, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$coroutineScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LocalMediaRepositoryFactoryImpl.this.new AnonymousClass2(this.$packageName, this.$coroutineScope, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new LocalMediaRepositoryImpl(LocalMediaRepositoryFactoryImpl.this.eventsReceiver, LocalMediaRepositoryFactoryImpl.this.localMediaManagerFactory.create(this.$packageName, null), this.$coroutineScope);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public LocalMediaRepositoryFactoryImpl(AudioManagerEventsReceiver audioManagerEventsReceiver, LocalMediaManagerFactory localMediaManagerFactory, CoroutineContext coroutineContext) {
        this.eventsReceiver = audioManagerEventsReceiver;
        this.localMediaManagerFactory = localMediaManagerFactory;
        this.backgroundCoroutineContext = coroutineContext;
    }

    @Override // com.android.systemui.volume.panel.component.mediaoutput.data.repository.LocalMediaRepositoryFactory
    public Object create(String str, CoroutineScope coroutineScope, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(str, coroutineScope, null), continuation);
    }
}
