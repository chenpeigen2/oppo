package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.plugins.qs.QS;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QuickSettingsController extends OplusQuickSettingsController {
    void closeQs();

    void closeQsCustomizer();

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    /* bridge */ /* synthetic */ default void flingQs(float f, int i, Runnable runnable, boolean z) {
        super.flingQs(f, i, runnable, z);
    }

    boolean getExpanded();

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    /* bridge */ /* synthetic */ default boolean getFullyExpanded() {
        return super.getFullyExpanded();
    }

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    /* bridge */ /* synthetic */ default int getMinExpansionHeight() {
        return super.getMinExpansionHeight();
    }

    @Override // com.android.systemui.shade.OplusQuickSettingsController
    /* bridge */ /* synthetic */ default QS getQs() {
        return super.getQs();
    }

    boolean isCustomizing();

    void setPanelExpanded(boolean z);

    @Deprecated
    boolean shouldQuickSettingsIntercept(float f, float f2, float f3, MotionEvent motionEvent);
}
