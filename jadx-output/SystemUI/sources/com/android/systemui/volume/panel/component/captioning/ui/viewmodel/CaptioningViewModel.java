package com.android.systemui.volume.panel.component.captioning.ui.viewmodel;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.accessibility.domain.interactor.CaptioningInteractor;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CaptioningViewModel {
    private final StateFlow buttonViewModel;
    private final CaptioningInteractor captioningInteractor;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.captioning.ui.viewmodel.CaptioningViewModel$setIsSystemAudioCaptioningEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CaptioningViewModel.this.new AnonymousClass1(this.$enabled, continuation);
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
                CaptioningInteractor captioningInteractor = CaptioningViewModel.this.captioningInteractor;
                boolean z = this.$enabled;
                this.label = 1;
                if (captioningInteractor.setIsSystemAudioCaptioningEnabled(z, this) == coroutine_suspended) {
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

    public CaptioningViewModel(Context context, CaptioningInteractor captioningInteractor, CoroutineScope coroutineScope, UiEventLogger uiEventLogger) {
        this.context = context;
        this.captioningInteractor = captioningInteractor;
        this.coroutineScope = coroutineScope;
        this.uiEventLogger = uiEventLogger;
        Flow flowIsSystemAudioCaptioningEnabled = captioningInteractor.isSystemAudioCaptioningEnabled();
        CaptioningViewModel$special$$inlined$map$1 captioningViewModel$special$$inlined$map$1 = new CaptioningViewModel$special$$inlined$map$1();
        captioningViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsSystemAudioCaptioningEnabled;
        captioningViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.buttonViewModel = FlowKt.stateIn(captioningViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    public final StateFlow getButtonViewModel() {
        return this.buttonViewModel;
    }

    public final void setIsSystemAudioCaptioningEnabled(boolean z) {
        this.uiEventLogger.logWithPosition(VolumePanelUiEvent.VOLUME_PANEL_LIVE_CAPTION_TOGGLE_CLICKED, 0, (String) null, z ? 1 : 0);
        CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(z, null), 7);
    }
}
