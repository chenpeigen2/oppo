package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TransformationSpec {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final TransformationSpecImpl Empty = new TransformationSpecImpl(AnimationSpecKt.snap(0), null, null, CollectionsKt__CollectionsKt.emptyList(), false);
        private static final Function1 EmptyProvider = new TransformationSpec$Companion$$ExternalSyntheticLambda0();

        public final TransformationSpecImpl getEmpty$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            return Empty;
        }

        public final Function1 getEmptyProvider$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            return EmptyProvider;
        }
    }

    UserActionDistance getDistance();

    SwipeDirection getIntrinsicDirection();

    AnimationSpec getProgressSpec();

    List<TransformationMatcher> getTransformationMatchers();
}
