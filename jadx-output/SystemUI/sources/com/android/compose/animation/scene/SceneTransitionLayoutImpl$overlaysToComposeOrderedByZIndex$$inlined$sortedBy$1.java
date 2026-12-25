package com.android.compose.animation.scene;

import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SceneTransitionLayoutImpl$overlaysToComposeOrderedByZIndex$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((SceneTransitionLayoutImpl.OverlayToCompose) obj).getOverlay().getZIndex()), Float.valueOf(((SceneTransitionLayoutImpl.OverlayToCompose) obj2).getOverlay().getZIndex()));
    }
}
