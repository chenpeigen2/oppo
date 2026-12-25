package com.android.systemui.screencapture.common.domain.interactor;

import android.content.res.Resources;
import android.content.res.TypedArray;
import com.android.systemui.R;
import com.android.systemui.content.res.TypedArrayExtKt;
import com.android.systemui.screencapture.common.data.repository.ScreenCaptureMarkupRepository;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureMarkupInteractor {
    private final List<Integer> availableColors;
    private final StateFlow color;
    private final CoroutineScope coroutineScope;
    private final Flow enabled;
    private final ScreenCaptureMarkupRepository repository;
    private final ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor;

    public ScreenCaptureMarkupInteractor(Resources resources, CoroutineScope coroutineScope, ScreenCaptureMarkupRepository screenCaptureMarkupRepository, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) throws Resources.NotFoundException {
        this.coroutineScope = coroutineScope;
        this.repository = screenCaptureMarkupRepository;
        this.screenCaptureRecordFeaturesInteractor = screenCaptureRecordFeaturesInteractor;
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.screen_record_color_palette);
        List<Integer> map = TypedArrayExtKt.map(typedArrayObtainTypedArray, new ScreenCaptureMarkupInteractor$$ExternalSyntheticLambda0());
        typedArrayObtainTypedArray.recycle();
        this.availableColors = map;
        StateFlow color = screenCaptureMarkupRepository.getColor();
        ScreenCaptureMarkupInteractor$special$$inlined$map$1 screenCaptureMarkupInteractor$special$$inlined$map$1 = new ScreenCaptureMarkupInteractor$special$$inlined$map$1(0);
        screenCaptureMarkupInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = color;
        screenCaptureMarkupInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted eagerly = SharingStarted.Companion.getEagerly();
        Integer num = (Integer) screenCaptureMarkupRepository.getColor().getValue();
        this.color = FlowKt.stateIn(screenCaptureMarkupInteractor$special$$inlined$map$1, coroutineScope, eagerly, Integer.valueOf(num != null ? num.intValue() : ((Number) CollectionsKt___CollectionsKt.first((List) map)).intValue()));
        StateFlow enabled = screenCaptureMarkupRepository.getEnabled();
        ScreenCaptureMarkupInteractor$special$$inlined$map$1 screenCaptureMarkupInteractor$special$$inlined$map$12 = new ScreenCaptureMarkupInteractor$special$$inlined$map$1(1);
        screenCaptureMarkupInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = enabled;
        screenCaptureMarkupInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.enabled = screenCaptureMarkupInteractor$special$$inlined$map$12;
    }

    public final List<Integer> getAvailableColors() {
        return this.availableColors;
    }

    public final StateFlow getColor() {
        return this.color;
    }

    public final Flow getEnabled() {
        return this.enabled;
    }

    public final void setColor(int i) {
        this.repository.setColor(i);
    }

    public final void setEnabled(boolean z) {
        this.repository.setEnabled(z);
    }
}
