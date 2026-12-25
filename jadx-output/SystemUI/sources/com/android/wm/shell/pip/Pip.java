package com.android.wm.shell.pip;

import android.annotation.NonNull;
import android.graphics.Rect;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.shared.annotations.ExternalThread;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface Pip {
    default void addOnIsInPipStateChangedListener(@NonNull Executor executor, @NonNull Consumer<Boolean> consumer) {
    }

    default void addPipExclusionBoundsChangeListener(Executor executor, Consumer<Rect> consumer) {
    }

    default void expandPip() {
    }

    default void onSystemUiStateChanged(boolean z, long j) {
    }

    default void registerPipTransitionCallback(@NonNull PipTransitionController.PipTransitionCallback pipTransitionCallback, @NonNull Executor executor) {
    }

    default void removeOnIsInPipStateChangedListener(@NonNull Consumer<Boolean> consumer) {
    }

    default void removePipExclusionBoundsChangeListener(Consumer<Rect> consumer) {
    }

    default void showPictureInPictureMenu() {
    }
}
