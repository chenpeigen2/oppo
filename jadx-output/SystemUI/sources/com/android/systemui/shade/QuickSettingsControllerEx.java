package com.android.systemui.shade;

import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QS;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class QuickSettingsControllerEx {
    public static final Companion Companion = new Companion();
    public float expandedFraction;
    public boolean isClosing;
    private QS qs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public void coverQsEffect(QuickSettingsControllerImpl quickSettingsControllerImpl, float f, int i) {
    }

    public final float getExpandedFraction() {
        return this.expandedFraction;
    }

    public int getNotificationSettingAreaHeight() {
        QS qs = this.qs;
        if (qs != null) {
            return qs.getQsMinExpansionHeight();
        }
        return 120;
    }

    public final QS getQs() {
        return this.qs;
    }

    public boolean isCoveringOrCoveredQs() {
        return false;
    }

    public boolean isOnLockscreenNtfCenter() {
        return false;
    }

    public boolean isQsFalseTouch(FalsingManager falsingManager, boolean z) {
        return falsingManager.isClassifierEnabled() ? falsingManager.isFalseTouch(0) : !z;
    }

    public final void setClosing(boolean z) {
        this.isClosing = z;
    }

    public final void setExpandedFraction(float f) {
        this.expandedFraction = f;
    }

    public void setIsPanelClosing(boolean z) {
        this.isClosing = z;
    }

    public final void setQs(QS qs) {
        this.qs = qs;
    }

    public void updateNotificationScrimViewAlpha(QuickSettingsControllerImpl quickSettingsControllerImpl) {
    }
}
