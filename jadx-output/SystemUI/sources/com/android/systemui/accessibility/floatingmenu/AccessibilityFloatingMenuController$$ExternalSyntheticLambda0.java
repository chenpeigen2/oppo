package com.android.systemui.accessibility.floatingmenu;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class AccessibilityFloatingMenuController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ AccessibilityFloatingMenuController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AccessibilityFloatingMenuController accessibilityFloatingMenuController = this.f$0;
        accessibilityFloatingMenuController.mKeyguardState = (KeyguardState) obj;
        accessibilityFloatingMenuController.handleFloatingMenuVisibility();
    }
}
