package com.android.compose.animation.scene.content;

import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Alignment;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Overlay extends Content {
    private final MutableState alignment$delegate;
    private final MutableState isModal$delegate;
    private final OverlayKey key;

    public Overlay(OverlayKey overlayKey, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Function3 function3, Map<UserAction.Resolved, ? extends UserActionResult> map, float f, long j, Alignment alignment, boolean z, OverscrollFactory overscrollFactory, boolean z2) {
        super(overlayKey, sceneTransitionLayoutImpl, function3, map, f, j, overscrollFactory, z2);
        this.key = overlayKey;
        this.alignment$delegate = SnapshotStateKt.mutableStateOf(alignment, SnapshotStateKt.structuralEqualityPolicy());
        this.isModal$delegate = SnapshotStateKt.mutableStateOf(Boolean.valueOf(z), SnapshotStateKt.structuralEqualityPolicy());
    }

    public final Alignment getAlignment() {
        return (Alignment) this.alignment$delegate.getValue();
    }

    public final boolean isModal() {
        return ((Boolean) this.isModal$delegate.getValue()).booleanValue();
    }

    public final void setAlignment(Alignment alignment) {
        this.alignment$delegate.setValue(alignment);
    }

    public final void setModal(boolean z) {
        this.isModal$delegate.setValue(Boolean.valueOf(z));
    }

    public String toString() {
        return "Overlay(key=" + getKey() + ")";
    }

    @Override // com.android.compose.animation.scene.content.Content
    public OverlayKey getKey() {
        return this.key;
    }
}
