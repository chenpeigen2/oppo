package com.android.systemui.inputdevice.tutorial.ui.view;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyboardTouchpadTutorialActivity f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = this.f$0;
        return keyboardTouchpadTutorialActivity.viewModelFactoryAssistedProvider.create(keyboardTouchpadTutorialActivity.touchpadTutorialScreensProvider.isPresent());
    }
}
