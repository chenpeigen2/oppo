package com.android.settingslib.media.domain.interactor;

import android.media.AudioDeviceAttributes;
import com.android.settingslib.media.data.repository.SpatializerRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SpatializerInteractor {
    private final SpatializerRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpatializerInteractor.this.isSpatialAudioEnabled(null, this);
        }
    }

    public SpatializerInteractor(SpatializerRepository spatializerRepository) {
        this.repository = spatializerRepository;
    }

    public final Object isHeadTrackingAvailable(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return this.repository.isHeadTrackingAvailableForDevice(audioDeviceAttributes, continuation);
    }

    public final Object isHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return this.repository.isHeadTrackingEnabled(audioDeviceAttributes, continuation);
    }

    public final Object isSpatialAudioAvailable(AudioDeviceAttributes audioDeviceAttributes, Continuation continuation) {
        return this.repository.isSpatialAudioAvailableForDevice(audioDeviceAttributes, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isSpatialAudioEnabled(android.media.AudioDeviceAttributes r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.settingslib.media.domain.interactor.SpatializerInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1 r0 = (com.android.settingslib.media.domain.interactor.SpatializerInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1 r0 = new com.android.settingslib.media.domain.interactor.SpatializerInteractor$isSpatialAudioEnabled$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            android.media.AudioDeviceAttributes r5 = (android.media.AudioDeviceAttributes) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.settingslib.media.data.repository.SpatializerRepository r4 = r4.repository
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.getSpatialAudioCompatibleDevices(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r4 = r6.contains(r5)
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.domain.interactor.SpatializerInteractor.isSpatialAudioEnabled(android.media.AudioDeviceAttributes, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object setHeadTrackingEnabled(AudioDeviceAttributes audioDeviceAttributes, boolean z, Continuation continuation) {
        Object headTrackingEnabled = this.repository.setHeadTrackingEnabled(audioDeviceAttributes, z, continuation);
        return headTrackingEnabled == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? headTrackingEnabled : Unit.INSTANCE;
    }

    public final Object setSpatialAudioEnabled(AudioDeviceAttributes audioDeviceAttributes, boolean z, Continuation continuation) {
        SpatializerRepository spatializerRepository = this.repository;
        if (z) {
            Object objAddSpatialAudioCompatibleDevice = spatializerRepository.addSpatialAudioCompatibleDevice(audioDeviceAttributes, continuation);
            return objAddSpatialAudioCompatibleDevice == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAddSpatialAudioCompatibleDevice : Unit.INSTANCE;
        }
        Object objRemoveSpatialAudioCompatibleDevice = spatializerRepository.removeSpatialAudioCompatibleDevice(audioDeviceAttributes, continuation);
        return objRemoveSpatialAudioCompatibleDevice == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveSpatialAudioCompatibleDevice : Unit.INSTANCE;
    }
}
