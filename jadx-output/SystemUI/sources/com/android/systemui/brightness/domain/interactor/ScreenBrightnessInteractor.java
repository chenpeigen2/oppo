package com.android.systemui.brightness.domain.interactor;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenBrightnessInteractor {
    StateFlow getBrightnessOverriddenByWindow();

    Flow getGammaBrightness();

    /* renamed from: getMaxGammaBrightness-EFqf-m4, reason: not valid java name */
    int mo5531getMaxGammaBrightnessEFqfm4();

    /* renamed from: getMinGammaBrightness-EFqf-m4, reason: not valid java name */
    int mo5532getMinGammaBrightnessEFqfm4();

    /* renamed from: setBrightness-mbjqfMo, reason: not valid java name */
    Object mo5533setBrightnessmbjqfMo(int i, Continuation continuation);

    /* renamed from: setTemporaryBrightness-mbjqfMo, reason: not valid java name */
    Object mo5534setTemporaryBrightnessmbjqfMo(int i, Continuation continuation);
}
