package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AudioSharingInteractorImpl implements AudioSharingInteractor {
    private final AudioSharingRepository audioSharingRepository;
    private final Channel audioSharingStartedEvents = ChannelKt.Channel$default(-2, 6, null);
    private final Flow audioSourceStateUpdate;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final Flow isAudioSharingOn;
    private final LocalBluetoothManager localBluetoothManager;
    private final BluetoothTileDialogLogger logger;
    private Boolean previewEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00cc, code lost:
        
            if (r4.collect(r5, r9) == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L26
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1b
                java.lang.Object r9 = r9.L$0
                com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast r9 = (com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lcf
            L1b:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L22:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L5e
            L26:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L39
            L2a:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                r9.label = r5
                java.lang.Object r10 = r10.audioSharingAvailable(r9)
                if (r10 != r0) goto L39
                goto Lce
            L39:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto Lcf
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.access$getAudioSharingRepository$p(r10)
                kotlinx.coroutines.flow.StateFlow r10 = r10.isAudioSharingProfilesReady()
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1 r1 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1
                r1.<init>(r2)
                r1.$this_unsafeTransform$inlined = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                r9.label = r4
                java.lang.Object r10 = kotlinx.coroutines.flow.FlowKt.first(r1, r9)
                if (r10 != r0) goto L5e
                goto Lce
            L5e:
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r10 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.access$getAudioSharingRepository$p(r10)
                com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast r10 = r10.getLeAudioBroadcastProfile()
                if (r10 == 0) goto Lcf
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r1 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                kotlinx.coroutines.channels.Channel r6 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.access$getAudioSharingStartedEvents$p(r1)
                kotlinx.coroutines.flow.Flow r6 = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(r6)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1 r7 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1
                r7.<init>(r5)
                r7.$this_unsafeTransform$inlined = r6
                java.lang.invoke.VarHandle.storeStoreFence()
                kotlinx.coroutines.flow.Flow r6 = com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastCallbackExtKt.getOnBroadcastStartedOrStopped(r10)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1 r8 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1
                r8.<init>(r2)
                r8.$this_unsafeTransform$inlined = r6
                r8.$profile$inlined = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1 r6 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$$inlined$filter$1
                r6.<init>(r4)
                r6.$this_unsafeTransform$inlined = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                kotlinx.coroutines.flow.Flow[] r4 = new kotlinx.coroutines.flow.Flow[]{r7, r6}
                kotlinx.coroutines.flow.Flow r4 = kotlinx.coroutines.flow.FlowKt.merge(r4)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1 r6 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$invokeSuspend$lambda$5$$inlined$filterNot$1
                r6.<init>(r5)
                r6.$this_unsafeTransform$inlined = r4
                r6.$profile$inlined = r10
                java.lang.invoke.VarHandle.storeStoreFence()
                kotlinx.coroutines.CoroutineDispatcher r4 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.access$getBackgroundDispatcher$p(r1)
                kotlinx.coroutines.flow.Flow r4 = kotlinx.coroutines.flow.FlowKt.flowOn(r6, r4)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$2$5 r5 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$handleAudioSourceWhenReady$2$2$5
                r5.<init>()
                r5.this$0 = r1
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r9.L$0 = r10
                r9.I$0 = r2
                r9.label = r3
                java.lang.Object r9 = r4.collect(r5, r9)
                if (r9 != r0) goto Lcf
            Lce:
                return r0
            Lcf:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$isAudioSharingOn$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = AudioSharingInteractorImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
        
            if (r2.emit(r6, r5) == r1) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = r5.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r5.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4e
            L16:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L1d:
                java.lang.Object r2 = r5.L$1
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3c
            L25:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r6 = com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.this
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r2
                r5.L$1 = r0
                r5.label = r4
                java.lang.Object r6 = r6.audioSharingAvailable(r5)
                if (r6 != r1) goto L3b
                goto L4d
            L3b:
                r2 = r0
            L3c:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r0
                r0 = 0
                r5.L$1 = r0
                r5.label = r3
                java.lang.Object r5 = r2.emit(r6, r5)
                if (r5 != r1) goto L4e
            L4d:
                return r1
            L4e:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$isAvailableAudioSharingMediaBluetoothDevice$2, reason: invalid class name and case insensitive filesystem */
    final class C12302 extends SuspendLambda implements Function2 {
        final /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12302(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
            super(2, continuation);
            this.$cachedBluetoothDevice = cachedBluetoothDevice;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new C12302(this.$cachedBluetoothDevice, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12302) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingInteractorImpl audioSharingInteractorImpl = AudioSharingInteractorImpl.this;
                this.label = 1;
                obj = audioSharingInteractorImpl.audioSharingAvailable(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(((Boolean) obj).booleanValue() ? BluetoothUtils.isAvailableAudioSharingMediaBluetoothDevice(this.$cachedBluetoothDevice, AudioSharingInteractorImpl.this.localBluetoothManager) : false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$qsDialogImprovementAvailable$2, reason: invalid class name and case insensitive filesystem */
    final class C12312 extends SuspendLambda implements Function2 {
        int label;

        public C12312(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new C12312(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12312) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1, reason: invalid class name and case insensitive filesystem */
    final class C12321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12321(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioSharingInteractorImpl.startAudioSharing$suspendImpl(AudioSharingInteractorImpl.this, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1, reason: invalid class name and case insensitive filesystem */
    final class C12331 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12331(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioSharingInteractorImpl.stopAudioSharing$suspendImpl(AudioSharingInteractorImpl.this, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1, reason: invalid class name and case insensitive filesystem */
    final class C12341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C12341(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioSharingInteractorImpl.switchActive$suspendImpl(AudioSharingInteractorImpl.this, null, this);
        }
    }

    public AudioSharingInteractorImpl(Context context, LocalBluetoothManager localBluetoothManager, AudioSharingRepository audioSharingRepository, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.localBluetoothManager = localBluetoothManager;
        this.audioSharingRepository = audioSharingRepository;
        this.logger = bluetoothTileDialogLogger;
        this.backgroundDispatcher = coroutineDispatcher;
        this.isAudioSharingOn = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.flow(new AnonymousClass1(null)), new AudioSharingInteractorImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        this.audioSourceStateUpdate = FlowKt.flowOn(FlowKt.transformLatest(FlowKt.onEach(isAudioSharingOn(), new AudioSharingInteractorImpl$audioSourceStateUpdate$1(this, null)), new AudioSharingInteractorImpl$special$$inlined$flatMapLatest$2(this, null)), coroutineDispatcher);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r6.startAudioSharing(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object startAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C12321
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1 r0 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C12321) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1 r0 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$startAudioSharing$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L70
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            java.lang.Object r5 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.audioSharingAvailable(r0)
            if (r6 != r1) goto L4d
            goto L6f
        L4d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L58
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L58:
            kotlinx.coroutines.channels.Channel r6 = r5.audioSharingStartedEvents
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r6.mo11133trySendJP2dKIU(r2)
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r6 = r5.audioSharingRepository
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r5 = r6.startAudioSharing(r0)
            if (r5 != r1) goto L70
        L6f:
            return r1
        L70:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.startAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (r6.stopAudioSharing(r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object stopAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C12331
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1 r0 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C12331) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1 r0 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$stopAudioSharing$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L69
        L30:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L37:
            java.lang.Object r5 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.audioSharingAvailable(r0)
            if (r6 != r1) goto L4d
            goto L68
        L4d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L58
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L58:
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r6 = r5.audioSharingRepository
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r5 = r6.stopAudioSharing(r0)
            if (r5 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.stopAudioSharing$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r7.setActive(r6, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object switchActive$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5, com.android.settingslib.bluetooth.CachedBluetoothDevice r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C12341
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1 r0 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.C12341) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1 r0 = new com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl$switchActive$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$1
            com.android.settingslib.bluetooth.CachedBluetoothDevice r5 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7a
        L34:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L3b:
            java.lang.Object r5 = r0.L$1
            r6 = r5
            com.android.settingslib.bluetooth.CachedBluetoothDevice r6 = (com.android.settingslib.bluetooth.CachedBluetoothDevice) r6
            java.lang.Object r5 = r0.L$0
            com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl r5 = (com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L58
        L48:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.audioSharingAvailable(r0)
            if (r7 != r1) goto L58
            goto L79
        L58:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L63
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L63:
            com.android.systemui.bluetooth.qsdialog.AudioSharingRepository r7 = r5.audioSharingRepository
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r5 = r7.setActive(r6, r0)
            if (r5 != r1) goto L7a
        L79:
            return r1
        L7a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl.switchActive$suspendImpl(com.android.systemui.bluetooth.qsdialog.AudioSharingInteractorImpl, com.android.settingslib.bluetooth.CachedBluetoothDevice, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object audioSharingAvailable(Continuation continuation) {
        return this.audioSharingRepository.audioSharingAvailable(continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object handleAudioSourceWhenReady(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Flow isAudioSharingOn() {
        return this.isAudioSharingOn;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C12302(cachedBluetoothDevice, null), continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object qsDialogImprovementAvailable(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C12312(null), continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object startAudioSharing(Continuation continuation) {
        return startAudioSharing$suspendImpl(this, continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object stopAudioSharing(Continuation continuation) {
        return stopAudioSharing$suspendImpl(this, continuation);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object switchActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return switchActive$suspendImpl(this, cachedBluetoothDevice, continuation);
    }
}
