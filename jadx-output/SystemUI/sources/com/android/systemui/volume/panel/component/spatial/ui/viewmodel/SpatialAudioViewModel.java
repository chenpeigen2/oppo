package com.android.systemui.volume.panel.component.spatial.ui.viewmodel;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import com.android.systemui.volume.panel.component.spatial.domain.SpatialAudioAvailabilityCriteria;
import com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor;
import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SpatialAudioViewModel {
    private final Context context;
    private final SpatialAudioComponentInteractor interactor;
    private final StateFlow isAvailable;
    private final CoroutineScope scope;
    private final StateFlow shouldUsePopup;
    private final StateFlow spatialAudioButton;
    private final StateFlow spatialAudioButtons;
    private final Icon.Resource spatialSpeakerIcon = new Icon.Resource(R.drawable.ic_spatial_speaker, null);
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioViewModel$setEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SpatialAudioEnabledModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SpatialAudioEnabledModel spatialAudioEnabledModel, Continuation continuation) {
            super(2, continuation);
            this.$model = spatialAudioEnabledModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SpatialAudioViewModel.this.new AnonymousClass1(this.$model, continuation);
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
                SpatialAudioComponentInteractor spatialAudioComponentInteractor = SpatialAudioViewModel.this.interactor;
                SpatialAudioEnabledModel spatialAudioEnabledModel = this.$model;
                this.label = 1;
                if (spatialAudioComponentInteractor.setEnabled(spatialAudioEnabledModel, this) == coroutine_suspended) {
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

    public SpatialAudioViewModel(Context context, CoroutineScope coroutineScope, SpatialAudioAvailabilityCriteria spatialAudioAvailabilityCriteria, SpatialAudioComponentInteractor spatialAudioComponentInteractor, UiEventLogger uiEventLogger) {
        this.context = context;
        this.scope = coroutineScope;
        this.interactor = spatialAudioComponentInteractor;
        this.uiEventLogger = uiEventLogger;
        Flow flowCombine = FlowKt.combine(spatialAudioComponentInteractor.isEnabled(), spatialAudioComponentInteractor.isAvailable(), new SpatialAudioViewModel$spatialAudioButton$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.spatialAudioButton = FlowKt.stateIn(flowCombine, coroutineScope, companion.getEagerly(), null);
        StateFlow stateFlowIsAvailable = spatialAudioComponentInteractor.isAvailable();
        SpatialAudioViewModel$special$$inlined$map$1 spatialAudioViewModel$special$$inlined$map$1 = new SpatialAudioViewModel$special$$inlined$map$1();
        spatialAudioViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsAvailable;
        VarHandle.storeStoreFence();
        this.shouldUsePopup = FlowKt.stateIn(spatialAudioViewModel$special$$inlined$map$1, coroutineScope, companion.getEagerly(), Boolean.FALSE);
        this.isAvailable = FlowKt.stateIn(spatialAudioAvailabilityCriteria.isAvailable(), coroutineScope, companion.getEagerly(), Boolean.TRUE);
        this.spatialAudioButtons = FlowKt.stateIn(FlowKt.combine(spatialAudioComponentInteractor.isEnabled(), spatialAudioComponentInteractor.isAvailable(), new SpatialAudioViewModel$spatialAudioButtons$1(this, null)), coroutineScope, companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
    }

    public static final ButtonViewModel access$toViewModel(SpatialAudioViewModel spatialAudioViewModel, SpatialAudioEnabledModel spatialAudioEnabledModel, boolean z, boolean z2, boolean z3) {
        if (spatialAudioEnabledModel instanceof SpatialAudioEnabledModel.HeadTrackingEnabled) {
            String string = spatialAudioViewModel.context.getString(R.string.volume_panel_spatial_audio_tracking);
            return new ButtonViewModel(z2 ? new Icon.Resource(R.drawable.ic_head_tracking, null) : spatialAudioViewModel.spatialSpeakerIcon, string, z, z3 ? string : null);
        }
        if (spatialAudioEnabledModel instanceof SpatialAudioEnabledModel.SpatialAudioEnabled) {
            String string2 = spatialAudioViewModel.context.getString(R.string.volume_panel_spatial_audio_fixed);
            return new ButtonViewModel(z2 ? new Icon.Resource(R.drawable.ic_spatial_audio, null) : spatialAudioViewModel.spatialSpeakerIcon, string2, z, z3 ? string2 : null);
        }
        if (spatialAudioEnabledModel instanceof SpatialAudioEnabledModel.Disabled) {
            String string3 = spatialAudioViewModel.context.getString(R.string.volume_panel_spatial_audio_off);
            return new ButtonViewModel(z2 ? new Icon.Resource(R.drawable.ic_spatial_audio_off, null) : spatialAudioViewModel.spatialSpeakerIcon, string3, z, z3 ? string3 : null);
        }
        spatialAudioViewModel.getClass();
        JobSupport$$ExternalSyntheticBUOutline0.m(spatialAudioEnabledModel, "Unsupported model: ");
        return null;
    }

    public final StateFlow getShouldUsePopup() {
        return this.shouldUsePopup;
    }

    public final StateFlow getSpatialAudioButton() {
        return this.spatialAudioButton;
    }

    public final StateFlow getSpatialAudioButtons() {
        return this.spatialAudioButtons;
    }

    public final StateFlow isAvailable() {
        return this.isAvailable;
    }

    public final void setEnabled(SpatialAudioEnabledModel spatialAudioEnabledModel) {
        this.uiEventLogger.logWithPosition(VolumePanelUiEvent.VOLUME_PANEL_SPATIAL_AUDIO_TOGGLE_CLICKED, 0, (String) null, Intrinsics.areEqual(spatialAudioEnabledModel, SpatialAudioEnabledModel.Disabled.INSTANCE) ? 0 : Intrinsics.areEqual(spatialAudioEnabledModel, SpatialAudioEnabledModel.SpatialAudioEnabled.Companion) ? 1 : Intrinsics.areEqual(spatialAudioEnabledModel, SpatialAudioEnabledModel.HeadTrackingEnabled.INSTANCE) ? 2 : -1);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(spatialAudioEnabledModel, null), 7);
    }
}
