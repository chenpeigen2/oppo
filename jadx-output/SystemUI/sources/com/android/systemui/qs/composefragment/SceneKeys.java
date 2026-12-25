package com.android.systemui.qs.composefragment;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneKeys {
    public static final SceneKeys INSTANCE = new SceneKeys();
    private static final SceneKey QuickQuickSettings = new SceneKey("QuickQuickSettingsScene");
    private static final SceneKey QuickSettings = new SceneKey("QuickSettingsScene");
    private static final SceneKey EditMode = new SceneKey("EditModeScene");
    private static final ElementMatcher QqsTileElementMatcher = new SceneKeys$QqsTileElementMatcher$1();

    public final String getDebugName(TransitionState.Transition transition) {
        return CarZone$$ExternalSyntheticOutline0.m("[from=", transition.getFromContent().getDebugName(), ", to=", transition.getToContent().getDebugName(), "]");
    }

    public final SceneKey getEditMode() {
        return EditMode;
    }

    public final ElementMatcher getQqsTileElementMatcher() {
        return QqsTileElementMatcher;
    }

    public final SceneKey getQuickQuickSettings() {
        return QuickQuickSettings;
    }

    public final SceneKey getQuickSettings() {
        return QuickSettings;
    }

    public final SceneKey toIdleSceneKey(QSFragmentComposeViewModel.QSExpansionState qSExpansionState) {
        return qSExpansionState.getProgress() < 0.5f ? QuickQuickSettings : QuickSettings;
    }
}
