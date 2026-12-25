package com.android.settingslib.media.data.repository;

import android.media.AudioDeviceAttributes;
import android.media.Spatializer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SpatializerRepositoryImpl implements SpatializerRepository {
    private final CoroutineContext backgroundContext;
    private final Spatializer spatializer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$addSpatialAudioCompatibleDevice$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new AnonymousClass2(this.$audioDeviceAttributes, continuation);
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
            SpatializerRepositoryImpl.this.spatializer.addCompatibleAudioDevice(this.$audioDeviceAttributes);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpatializerRepositoryImpl.this.getSpatialAudioCompatibleDevices(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$2, reason: invalid class name and case insensitive filesystem */
    final class C11642 extends SuspendLambda implements Function2 {
        int label;

        public C11642(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C11642(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11642) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return SpatializerRepositoryImpl.this.spatializer.getCompatibleAudioDevices();
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$isHeadTrackingAvailableForDevice$2, reason: invalid class name and case insensitive filesystem */
    final class C11652 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11652(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C11652(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11652) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(SpatializerRepositoryImpl.this.spatializer.hasHeadTracker(this.$audioDeviceAttributes));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$isHeadTrackingEnabled$2, reason: invalid class name and case insensitive filesystem */
    final class C11662 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11662(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C11662(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11662) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(SpatializerRepositoryImpl.this.spatializer.isHeadTrackerEnabled(this.$audioDeviceAttributes));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$isSpatialAudioAvailableForDevice$2, reason: invalid class name and case insensitive filesystem */
    final class C11672 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11672(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C11672(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11672) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(SpatializerRepositoryImpl.this.spatializer.isAvailableForDevice(this.$audioDeviceAttributes));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$removeSpatialAudioCompatibleDevice$2, reason: invalid class name and case insensitive filesystem */
    final class C11682 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11682(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C11682(this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11682) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SpatializerRepositoryImpl.this.spatializer.removeCompatibleAudioDevice(this.$audioDeviceAttributes);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$setHeadTrackingEnabled$2, reason: invalid class name and case insensitive filesystem */
    final class C11692 extends SuspendLambda implements Function2 {
        final /* synthetic */ AudioDeviceAttributes $audioDeviceAttributes;
        final /* synthetic */ boolean $isEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11692(boolean z, AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
            super(2, continuation);
            this.$isEnabled = z;
            this.$audioDeviceAttributes = audioDeviceAttributes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatializerRepositoryImpl.this.new C11692(this.$isEnabled, this.$audioDeviceAttributes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11692) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SpatializerRepositoryImpl.this.spatializer.setHeadTrackerEnabled(this.$isEnabled, this.$audioDeviceAttributes);
            return Unit.INSTANCE;
        }
    }

    public SpatializerRepositoryImpl(Spatializer spatializer, CoroutineContext coroutineContext) {
        this.spatializer = spatializer;
        this.backgroundContext = coroutineContext;
    }

    @Override // com.android.settingslib.media.data.repository.SpatializerRepository
    public Object addSpatialAudioCompatibleDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(audioDeviceAttributes, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.settingslib.media.data.repository.SpatializerRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getSpatialAudioCompatibleDevices(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.settingslib.media.data.repository.SpatializerRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1 r0 = (com.android.settingslib.media.data.repository.SpatializerRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1 r0 = new com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.coroutines.CoroutineContext r6 = r5.backgroundContext
            com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$2 r2 = new com.android.settingslib.media.data.repository.SpatializerRepositoryImpl$getSpatialAudioCompatibleDevices$2
            r2.<init>(r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.data.repository.SpatializerRepositoryImpl.getSpatialAudioCompatibleDevices(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.settingslib.media.data.repository.SpatializerRepository
    public Object isHeadTrackingAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C11652(audioDeviceAttributes, null), continuation);
    }

    @Override // com.android.settingslib.media.data.repository.SpatializerRepository
    public Object isHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C11662(audioDeviceAttributes, null), continuation);
    }

    @Override // com.android.settingslib.media.data.repository.SpatializerRepository
    public Object isSpatialAudioAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundContext, new C11672(audioDeviceAttributes, null), continuation);
    }

    @Override // com.android.settingslib.media.data.repository.SpatializerRepository
    public Object removeSpatialAudioCompatibleDevice(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new C11682(audioDeviceAttributes, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.settingslib.media.data.repository.SpatializerRepository
    public Object setHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new C11692(z, audioDeviceAttributes, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
