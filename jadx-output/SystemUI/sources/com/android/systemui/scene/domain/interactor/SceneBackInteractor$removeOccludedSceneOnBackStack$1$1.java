package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.data.model.SceneStackKt;
import com.android.systemui.scene.shared.model.Scenes;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneBackInteractor$removeOccludedSceneOnBackStack$1$1 implements Function1 {
    public static final SceneBackInteractor$removeOccludedSceneOnBackStack$1$1 INSTANCE = new SceneBackInteractor$removeOccludedSceneOnBackStack$1$1(0);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SceneBackInteractor$removeOccludedSceneOnBackStack$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(Intrinsics.areEqual((SceneKey) obj, Scenes.Occluded));
            case 1:
                List mutableList = CollectionsKt___CollectionsKt.toMutableList(SceneStackKt.asIterable((SceneStack) obj));
                if (mutableList.isEmpty()) {
                    mutableList.add(Scenes.Lockscreen);
                } else if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.lastOrNull(mutableList), Scenes.Gone)) {
                    mutableList.set(CollectionsKt__CollectionsKt.getLastIndex(mutableList), Scenes.Lockscreen);
                }
                SceneKey[] sceneKeyArr = (SceneKey[]) mutableList.toArray(new SceneKey[0]);
                return SceneStackKt.sceneStackOf((SceneKey[]) Arrays.copyOf(sceneKeyArr, sceneKeyArr.length));
            default:
                List mutableList2 = CollectionsKt___CollectionsKt.toMutableList(SceneStackKt.asIterable((SceneStack) obj));
                CollectionsKt__MutableCollectionsKt.removeAll(mutableList2, (Function1) INSTANCE);
                SceneKey[] sceneKeyArr2 = (SceneKey[]) mutableList2.toArray(new SceneKey[0]);
                return SceneStackKt.sceneStackOf((SceneKey[]) Arrays.copyOf(sceneKeyArr2, sceneKeyArr2.length));
        }
    }
}
