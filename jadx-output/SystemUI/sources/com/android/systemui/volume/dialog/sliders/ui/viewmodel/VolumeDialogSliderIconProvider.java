package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import android.content.Context;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.domain.model.ActiveZenModes;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderIconProvider {
    private final AudioVolumeInteractor audioVolumeInteractor;
    private final Context context;
    private final CoroutineContext uiBackgroundContext;
    private final ZenModeInteractor zenModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getAudioSharingIcon$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isMuted;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VolumeDialogSliderIconProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, VolumeDialogSliderIconProvider volumeDialogSliderIconProvider, Continuation continuation) {
            super(2, continuation);
            this.$isMuted = z;
            this.this$0 = volumeDialogSliderIconProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isMuted, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
        
            if (r0.emit(r5, r8) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L27
                if (r2 == r5) goto L21
                if (r2 != r4) goto L1b
                java.lang.Object r8 = r8.L$1
                android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto L75
            L1b:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r3
            L21:
                int r2 = r8.I$0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L51
            L27:
                kotlin.ResultKt.throwOnFailure(r9)
                boolean r9 = r8.$isMuted
                if (r9 == 0) goto L33
                r9 = 2131234635(0x7f080f4b, float:1.8085441E38)
            L31:
                r2 = r9
                goto L37
            L33:
                r9 = 2131234634(0x7f080f4a, float:1.808544E38)
                goto L31
            L37:
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider r9 = r8.this$0
                kotlin.coroutines.CoroutineContext r9 = com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider.access$getUiBackgroundContext$p(r9)
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getAudioSharingIcon$1$drawable$1 r6 = new com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getAudioSharingIcon$1$drawable$1
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider r7 = r8.this$0
                r6.<init>(r7, r2, r3)
                r8.L$0 = r0
                r8.I$0 = r2
                r8.label = r5
                java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r6, r8)
                if (r9 != r1) goto L51
                goto L74
            L51:
                android.graphics.drawable.Drawable r9 = (android.graphics.drawable.Drawable) r9
                com.android.systemui.common.shared.model.Icon$Loaded r5 = new com.android.systemui.common.shared.model.Icon$Loaded
                java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
                r7 = 8
                r5.<init>(r9, r3, r6, r7)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r3
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r8.L$1 = r9
                r8.I$0 = r2
                r8.label = r4
                java.lang.Object r8 = r0.emit(r5, r8)
                if (r8 != r1) goto L75
            L74:
                return r1
            L75:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getCastIcon$1, reason: invalid class name and case insensitive filesystem */
    final class C17661 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isMuted;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VolumeDialogSliderIconProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17661(boolean z, VolumeDialogSliderIconProvider volumeDialogSliderIconProvider, Continuation continuation) {
            super(2, continuation);
            this.$isMuted = z;
            this.this$0 = volumeDialogSliderIconProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C17661 c17661 = new C17661(this.$isMuted, this.this$0, continuation);
            c17661.L$0 = obj;
            return c17661;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17661) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
        
            if (r0.emit(r5, r8) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L27
                if (r2 == r5) goto L21
                if (r2 != r4) goto L1b
                java.lang.Object r8 = r8.L$1
                android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto L75
            L1b:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r3
            L21:
                int r2 = r8.I$0
                kotlin.ResultKt.throwOnFailure(r9)
                goto L51
            L27:
                kotlin.ResultKt.throwOnFailure(r9)
                boolean r9 = r8.$isMuted
                if (r9 == 0) goto L33
                r9 = 2131234642(0x7f080f52, float:1.8085456E38)
            L31:
                r2 = r9
                goto L37
            L33:
                r9 = 2131234641(0x7f080f51, float:1.8085453E38)
                goto L31
            L37:
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider r9 = r8.this$0
                kotlin.coroutines.CoroutineContext r9 = com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider.access$getUiBackgroundContext$p(r9)
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getCastIcon$1$drawable$1 r6 = new com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getCastIcon$1$drawable$1
                com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider r7 = r8.this$0
                r6.<init>(r7, r2, r3)
                r8.L$0 = r0
                r8.I$0 = r2
                r8.label = r5
                java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r6, r8)
                if (r9 != r1) goto L51
                goto L74
            L51:
                android.graphics.drawable.Drawable r9 = (android.graphics.drawable.Drawable) r9
                com.android.systemui.common.shared.model.Icon$Loaded r5 = new com.android.systemui.common.shared.model.Icon$Loaded
                java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
                r7 = 8
                r5.<init>(r9, r3, r6, r7)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r3
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r8.L$1 = r9
                r8.I$0 = r2
                r8.label = r4
                java.lang.Object r8 = r0.emit(r5, r8)
                if (r8 != r1) goto L75
            L74:
                return r1
            L75:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider.C17661.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider$getStreamIcon$1, reason: invalid class name and case insensitive filesystem */
    final class C17671 extends SuspendLambda implements Function3 {
        final /* synthetic */ boolean $isMuted;
        final /* synthetic */ boolean $isRoutedToBluetooth;
        final /* synthetic */ int $level;
        final /* synthetic */ int $levelMax;
        final /* synthetic */ int $levelMin;
        final /* synthetic */ int $stream;
        int I$0;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17671(int i, int i2, int i3, int i4, boolean z, boolean z2, Continuation continuation) {
            super(3, continuation);
            this.$stream = i;
            this.$level = i2;
            this.$levelMin = i3;
            this.$levelMax = i4;
            this.$isMuted = z;
            this.$isRoutedToBluetooth = z2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C17671 c17671 = VolumeDialogSliderIconProvider.this.new C17671(this.$stream, this.$level, this.$levelMin, this.$levelMax, this.$isMuted, this.$isRoutedToBluetooth, (Continuation) obj3);
            c17671.L$0 = (ActiveZenModes) obj;
            c17671.L$1 = (RingerMode) obj2;
            return c17671.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderIconProvider.C17671.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public VolumeDialogSliderIconProvider(Context context, CoroutineContext coroutineContext, ZenModeInteractor zenModeInteractor, AudioVolumeInteractor audioVolumeInteractor) {
        this.context = context;
        this.uiBackgroundContext = coroutineContext;
        this.zenModeInteractor = zenModeInteractor;
        this.audioVolumeInteractor = audioVolumeInteractor;
    }

    public final Flow getAudioSharingIcon(boolean z) {
        return FlowKt.flow(new AnonymousClass1(z, this, null));
    }

    public final Flow getCastIcon(boolean z) {
        return FlowKt.flow(new C17661(z, this, null));
    }

    public final Flow getStreamIcon(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        Flow flowFlowOf;
        ZenModeInteractor zenModeInteractor = this.zenModeInteractor;
        if (AudioStream.Companion.getSupportedStreamTypes().contains(Integer.valueOf(i))) {
            AudioStream.m5395constructorimpl(i);
            flowFlowOf = zenModeInteractor.m6862canBeBlockedByZenModetLTdkI8(i) ? zenModeInteractor.m6861activeModesBlockingStreamtLTdkI8(i) : FlowKt.flowOf((Object) null);
        } else {
            flowFlowOf = FlowKt.flowOf((Object) null);
        }
        return FlowKt.combine(flowFlowOf, (i == 2 || i == 5) ? this.audioVolumeInteractor.getRingerMode() : FlowKt.flowOf((Object) null), new C17671(i, i2, i3, i4, z, z2, null));
    }
}
