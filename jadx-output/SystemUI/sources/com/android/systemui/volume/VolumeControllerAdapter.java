package com.android.systemui.volume;

import android.media.IVolumeController;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.volume.data.model.VolumeControllerEvent;
import com.android.settingslib.volume.data.repository.AudioRepository;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VolumeControllerAdapter {
    private final AudioRepository audioRepository;
    private final CoroutineScope coroutineScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.VolumeControllerAdapter$collectToController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ IVolumeController $controller;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.volume.VolumeControllerAdapter$collectToController$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C06171 implements FlowCollector {
            public /* synthetic */ IVolumeController $controller;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                VolumeControllerEvent volumeControllerEvent = (VolumeControllerEvent) obj;
                if (volumeControllerEvent instanceof VolumeControllerEvent.VolumeChanged) {
                    VolumeControllerEvent.VolumeChanged volumeChanged = (VolumeControllerEvent.VolumeChanged) volumeControllerEvent;
                    this.$controller.volumeChanged(volumeChanged.getStreamType(), volumeChanged.getFlags());
                } else if (Intrinsics.areEqual(volumeControllerEvent, VolumeControllerEvent.Dismiss.INSTANCE)) {
                    this.$controller.dismiss();
                } else if (volumeControllerEvent instanceof VolumeControllerEvent.DisplayCsdWarning) {
                    VolumeControllerEvent.DisplayCsdWarning displayCsdWarning = (VolumeControllerEvent.DisplayCsdWarning) volumeControllerEvent;
                    this.$controller.displayCsdWarning(displayCsdWarning.getCsdWarning(), displayCsdWarning.getDisplayDurationMs());
                } else if (volumeControllerEvent instanceof VolumeControllerEvent.DisplaySafeVolumeWarning) {
                    this.$controller.displaySafeVolumeWarning(((VolumeControllerEvent.DisplaySafeVolumeWarning) volumeControllerEvent).getFlags());
                } else if (volumeControllerEvent instanceof VolumeControllerEvent.MasterMuteChanged) {
                    this.$controller.masterMuteChanged(((VolumeControllerEvent.MasterMuteChanged) volumeControllerEvent).getFlags());
                } else if (volumeControllerEvent instanceof VolumeControllerEvent.SetA11yMode) {
                    this.$controller.setA11yMode(((VolumeControllerEvent.SetA11yMode) volumeControllerEvent).getMode());
                } else {
                    if (!(volumeControllerEvent instanceof VolumeControllerEvent.SetLayoutDirection)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    this.$controller.setLayoutDirection(((VolumeControllerEvent.SetLayoutDirection) volumeControllerEvent).getLayoutDirection());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IVolumeController iVolumeController, Continuation continuation) {
            super(2, continuation);
            this.$controller = iVolumeController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeControllerAdapter.this.new AnonymousClass1(this.$controller, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow volumeControllerEvents = VolumeControllerAdapter.this.audioRepository.getVolumeControllerEvents();
                IVolumeController iVolumeController = this.$controller;
                C06171 c06171 = new C06171();
                c06171.$controller = iVolumeController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (volumeControllerEvents.collect(c06171, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.VolumeControllerAdapter$notifyVolumeControllerVisible$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C17621 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isVisible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17621(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isVisible = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeControllerAdapter.this.new C17621(this.$isVisible, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C17621) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioRepository audioRepository = VolumeControllerAdapter.this.audioRepository;
                boolean z = this.$isVisible;
                this.label = 1;
                if (audioRepository.notifyVolumeControllerVisible(z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeControllerAdapter(CoroutineScope coroutineScope, AudioRepository audioRepository) {
        this.coroutineScope = coroutineScope;
        this.audioRepository = audioRepository;
    }

    public final void collectToController(IVolumeController iVolumeController) {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(iVolumeController, null), 7);
    }

    public final void notifyVolumeControllerVisible(boolean z) {
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new C17621(z, null), 7);
    }
}
