package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.data.model.SceneStackKt;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneBackInteractor$replaceBottomScene$$inlined$updateBackStackList$1 implements Function1 {
    public /* synthetic */ SceneKey $from$inlined;
    public /* synthetic */ SceneKey $to$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List mutableList = CollectionsKt___CollectionsKt.toMutableList(SceneStackKt.asIterable((SceneStack) obj));
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.lastOrNull(mutableList), this.$from$inlined)) {
            mutableList.set(CollectionsKt__CollectionsKt.getLastIndex(mutableList), this.$to$inlined);
        }
        SceneKey[] sceneKeyArr = (SceneKey[]) mutableList.toArray(new SceneKey[0]);
        return SceneStackKt.sceneStackOf((SceneKey[]) Arrays.copyOf(sceneKeyArr, sceneKeyArr.length));
    }
}
