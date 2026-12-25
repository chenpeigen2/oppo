package androidx.compose.animation;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.snapshots.SnapshotStateList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ SnapshotStateList $currentlyVisible$inlined;
    public /* synthetic */ AnimatedContentTransitionScopeImpl $rootScope$inlined;
    public /* synthetic */ Object $stateForContent$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        SnapshotStateList snapshotStateList = this.$currentlyVisible$inlined;
        Object obj = this.$stateForContent$inlined;
        snapshotStateList.remove(obj);
        this.$rootScope$inlined.getTargetSizeMap$animation().remove(obj);
    }
}
