package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data;

import android.view.InputDevice;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusShortcutInputDeviceRepository$findPhysicalKeyboard$2$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InputDevice inputDevice = (InputDevice) obj;
        return Boolean.valueOf(inputDevice.isEnabled() && inputDevice.isFullKeyboard() && !inputDevice.isVirtual());
    }
}
