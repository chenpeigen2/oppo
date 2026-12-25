package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import java.util.Set;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class SceneInteractor$topmostContent$1 extends AdaptedFunctionReference implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((SceneInteractor) this.receiver).determineTopmostContent((SceneKey) obj, (Set) obj2);
    }
}
