package com.android.systemui.screencapture.common.domain.interactor;

import com.android.systemui.screencapture.common.data.repository.ScreenCaptureAppContentRepository;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureAppContentInteractor {
    private final ScreenCaptureUiParameters parameters;
    private final ScreenCaptureAppContentRepository repository;

    public ScreenCaptureAppContentInteractor(ScreenCaptureAppContentRepository screenCaptureAppContentRepository, ScreenCaptureUiParameters screenCaptureUiParameters) {
        this.repository = screenCaptureAppContentRepository;
        this.parameters = screenCaptureUiParameters;
    }

    public final Flow appContentsFor(String str, int i, int i2, int i3) {
        Flow flowAppContentsFor = this.repository.appContentsFor(str, ((ScreenCaptureUiParameters.ShareScreen) this.parameters).getHostAppUserHandle(), i, i2, i3);
        ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1 screenCaptureAppContentInteractor$appContentsFor$$inlined$map$1 = new ScreenCaptureAppContentInteractor$appContentsFor$$inlined$map$1();
        screenCaptureAppContentInteractor$appContentsFor$$inlined$map$1.$this_unsafeTransform$inlined = flowAppContentsFor;
        screenCaptureAppContentInteractor$appContentsFor$$inlined$map$1.$packageName$inlined = str;
        VarHandle.storeStoreFence();
        return screenCaptureAppContentInteractor$appContentsFor$$inlined$map$1;
    }
}
