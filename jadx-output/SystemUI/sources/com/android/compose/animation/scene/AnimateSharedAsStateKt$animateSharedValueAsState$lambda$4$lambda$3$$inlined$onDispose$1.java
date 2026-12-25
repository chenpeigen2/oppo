package com.android.compose.animation.scene;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $content$inlined;
    public /* synthetic */ ElementKey $element$inlined;
    public /* synthetic */ ValueKey $key$inlined;
    public /* synthetic */ SceneTransitionLayoutImpl $layoutImpl$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SharedValue $sharedValue$inlined;
    public /* synthetic */ SnapshotStateMap $targetValues$inlined;
    public /* synthetic */ Map $valueMap$inlined;

    public /* synthetic */ AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$targetValues$inlined.remove((ContentKey) this.$content$inlined);
                AnimateSharedAsStateKt.access$maybePruneMaps(this.$layoutImpl$inlined, this.$element$inlined, this.$key$inlined, this.$valueMap$inlined, this.$sharedValue$inlined, this.$targetValues$inlined);
                break;
            default:
                SnapshotStateMap snapshotStateMap = this.$targetValues$inlined;
                SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.$layoutImpl$inlined;
                List<Ancestor> ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
                int size = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
                for (int i = 0; i < size; i++) {
                    Ancestor ancestor = ancestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
                    if (Intrinsics.areEqual(snapshotStateMap.get(ancestor.getInContent()), (SharedTargetValue) this.$content$inlined)) {
                        snapshotStateMap.remove(ancestor.getInContent());
                    }
                }
                AnimateSharedAsStateKt.access$maybePruneMaps(sceneTransitionLayoutImpl, this.$element$inlined, this.$key$inlined, this.$valueMap$inlined, this.$sharedValue$inlined, this.$targetValues$inlined);
                break;
        }
    }
}
