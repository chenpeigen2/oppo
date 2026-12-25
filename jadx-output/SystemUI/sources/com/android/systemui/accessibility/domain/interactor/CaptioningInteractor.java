package com.android.systemui.accessibility.domain.interactor;

import com.android.systemui.accessibility.data.repository.CaptioningRepository;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CaptioningInteractor {
    private final Flow isSystemAudioCaptioningEnabled;
    private final Flow isSystemAudioCaptioningUiEnabled;
    private final CaptioningRepository repository;

    public CaptioningInteractor(CaptioningRepository captioningRepository) {
        this.repository = captioningRepository;
        Flow flowFilterNotNull = FlowKt.filterNotNull(captioningRepository.getCaptioningModel());
        CaptioningInteractor$special$$inlined$map$1 captioningInteractor$special$$inlined$map$1 = new CaptioningInteractor$special$$inlined$map$1(0);
        captioningInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterNotNull;
        VarHandle.storeStoreFence();
        this.isSystemAudioCaptioningEnabled = captioningInteractor$special$$inlined$map$1;
        Flow flowFilterNotNull2 = FlowKt.filterNotNull(captioningRepository.getCaptioningModel());
        CaptioningInteractor$special$$inlined$map$1 captioningInteractor$special$$inlined$map$12 = new CaptioningInteractor$special$$inlined$map$1(1);
        captioningInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowFilterNotNull2;
        VarHandle.storeStoreFence();
        this.isSystemAudioCaptioningUiEnabled = captioningInteractor$special$$inlined$map$12;
    }

    public final Flow isSystemAudioCaptioningEnabled() {
        return this.isSystemAudioCaptioningEnabled;
    }

    public final Flow isSystemAudioCaptioningUiEnabled() {
        return this.isSystemAudioCaptioningUiEnabled;
    }

    public final Object setIsSystemAudioCaptioningEnabled(boolean z, Continuation continuation) {
        Object isSystemAudioCaptioningEnabled = this.repository.setIsSystemAudioCaptioningEnabled(z, continuation);
        return isSystemAudioCaptioningEnabled == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? isSystemAudioCaptioningEnabled : Unit.INSTANCE;
    }
}
