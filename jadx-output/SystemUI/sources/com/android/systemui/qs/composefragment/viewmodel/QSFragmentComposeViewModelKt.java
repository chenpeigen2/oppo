package com.android.systemui.qs.composefragment.viewmodel;

import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.util.animation.DisappearParameters;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class QSFragmentComposeViewModelKt {
    public static final void access$applyDisappearParameters(MediaHost mediaHost, boolean z) {
        DisappearParameters disappearParameters = mediaHost.getDisappearParameters();
        disappearParameters.setFadeStartPosition(0.95f);
        disappearParameters.setDisappearStart(0.0f);
        if (z) {
            disappearParameters.getDisappearSize().set(0.0f, 0.4f);
            disappearParameters.getGonePivot().set(1.0f, 0.0f);
            disappearParameters.getContentTranslationFraction().set(0.25f, 1.0f);
            disappearParameters.setDisappearEnd(0.6f);
            return;
        }
        disappearParameters.getDisappearSize().set(1.0f, 0.0f);
        disappearParameters.getGonePivot().set(0.0f, 0.0f);
        disappearParameters.getContentTranslationFraction().set(0.0f, 1.0f);
        disappearParameters.setDisappearEnd(0.95f);
    }
}
