package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.ui.unit.IntRect;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DualShadeEducationalTooltipViewModel {
    IntRect getAnchorBounds();

    Function0 getOnDismissed();

    Function0 getOnShown();

    String getText();
}
