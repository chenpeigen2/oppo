package com.android.systemui.shade.display.domain.interactor;

import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeExpansionTargetDisplayInteractor {
    private final FocusedDisplayRepository focusedDisplayRepository;
    private final Lazy notificationElement;
    private final StatusBarTouchShadeDisplayPolicy policy;
    private final Lazy qsShadeElement;

    public ShadeExpansionTargetDisplayInteractor(StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, FocusedDisplayRepository focusedDisplayRepository, Lazy lazy, Lazy lazy2) {
        this.policy = statusBarTouchShadeDisplayPolicy;
        this.focusedDisplayRepository = focusedDisplayRepository;
        this.qsShadeElement = lazy;
        this.notificationElement = lazy2;
    }

    public final void onNotificationPanelKeyboardShortcut() {
        this.policy.setExpansionIntentForElement((ShadeExpandedStateInteractor.ShadeElement) this.notificationElement.get(), ((Number) this.focusedDisplayRepository.getFocusedDisplayId().getValue()).intValue());
    }

    public final void onQSPanelKeyboardShortcut() {
        this.policy.setExpansionIntentForElement((ShadeExpandedStateInteractor.ShadeElement) this.qsShadeElement.get(), ((Number) this.focusedDisplayRepository.getFocusedDisplayId().getValue()).intValue());
    }

    public final void setExpansionIntentForNotificationElement(int i) {
        this.policy.setExpansionIntentForElement((ShadeExpandedStateInteractor.ShadeElement) this.notificationElement.get(), i);
    }

    public final void setExpansionIntentForQsElement(int i) {
        this.policy.setExpansionIntentForElement((ShadeExpandedStateInteractor.ShadeElement) this.qsShadeElement.get(), i);
    }

    public final void setExpansionIntentFromStatusBarEvent(float f, float f2, int i, int i2, boolean z) {
        ShadeExpandedStateInteractor.ShadeElement shadeElement;
        float f3 = f / i2;
        if (z) {
            f3 = 1.0f - f3;
        }
        if (f3 < f2) {
            Object obj = this.notificationElement.get();
            obj.getClass();
            shadeElement = (ShadeExpandedStateInteractor.ShadeElement) obj;
        } else {
            Object obj2 = this.qsShadeElement.get();
            obj2.getClass();
            shadeElement = (ShadeExpandedStateInteractor.ShadeElement) obj2;
        }
        this.policy.setExpansionIntentForElement(shadeElement, i);
    }
}
