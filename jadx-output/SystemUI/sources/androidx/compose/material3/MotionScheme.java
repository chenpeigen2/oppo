package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.tokens.ExpressiveMotionTokens;
import androidx.compose.material3.tokens.StandardMotionTokens;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MotionScheme {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final MotionScheme expressive() {
            return ExpressiveMotionSchemeImpl.INSTANCE;
        }

        public final MotionScheme standard() {
            return StandardMotionSchemeImpl.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExpressiveMotionSchemeImpl implements MotionScheme {
        public static final ExpressiveMotionSchemeImpl INSTANCE = new ExpressiveMotionSchemeImpl();
        private static final SpringSpec defaultEffectsSpec;
        private static final SpringSpec defaultSpatialSpec;
        private static final SpringSpec fastEffectsSpec;
        private static final SpringSpec fastSpatialSpec;
        private static final SpringSpec slowEffectsSpec;
        private static final SpringSpec slowSpatialSpec;

        static {
            ExpressiveMotionTokens expressiveMotionTokens = ExpressiveMotionTokens.INSTANCE;
            defaultSpatialSpec = AnimationSpecKt.spring$default(expressiveMotionTokens.getSpringDefaultSpatialDamping(), expressiveMotionTokens.getSpringDefaultSpatialStiffness(), null, 4);
            fastSpatialSpec = AnimationSpecKt.spring$default(expressiveMotionTokens.getSpringFastSpatialDamping(), expressiveMotionTokens.getSpringFastSpatialStiffness(), null, 4);
            slowSpatialSpec = AnimationSpecKt.spring$default(expressiveMotionTokens.getSpringSlowSpatialDamping(), expressiveMotionTokens.getSpringSlowSpatialStiffness(), null, 4);
            defaultEffectsSpec = AnimationSpecKt.spring$default(expressiveMotionTokens.getSpringDefaultEffectsDamping(), expressiveMotionTokens.getSpringDefaultEffectsStiffness(), null, 4);
            fastEffectsSpec = AnimationSpecKt.spring$default(expressiveMotionTokens.getSpringFastEffectsDamping(), expressiveMotionTokens.getSpringFastEffectsStiffness(), null, 4);
            slowEffectsSpec = AnimationSpecKt.spring$default(expressiveMotionTokens.getSpringSlowEffectsDamping(), expressiveMotionTokens.getSpringSlowEffectsStiffness(), null, 4);
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec defaultEffectsSpec() {
            return defaultEffectsSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec defaultSpatialSpec() {
            return defaultSpatialSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec fastEffectsSpec() {
            return fastEffectsSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec fastSpatialSpec() {
            return fastSpatialSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec slowEffectsSpec() {
            return slowEffectsSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec slowSpatialSpec() {
            return slowSpatialSpec;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StandardMotionSchemeImpl implements MotionScheme {
        public static final StandardMotionSchemeImpl INSTANCE = new StandardMotionSchemeImpl();
        private static final SpringSpec defaultEffectsSpec;
        private static final SpringSpec defaultSpatialSpec;
        private static final SpringSpec fastEffectsSpec;
        private static final SpringSpec fastSpatialSpec;
        private static final SpringSpec slowEffectsSpec;
        private static final SpringSpec slowSpatialSpec;

        static {
            StandardMotionTokens standardMotionTokens = StandardMotionTokens.INSTANCE;
            defaultSpatialSpec = AnimationSpecKt.spring$default(standardMotionTokens.getSpringDefaultSpatialDamping(), standardMotionTokens.getSpringDefaultSpatialStiffness(), null, 4);
            fastSpatialSpec = AnimationSpecKt.spring$default(standardMotionTokens.getSpringFastSpatialDamping(), standardMotionTokens.getSpringFastSpatialStiffness(), null, 4);
            slowSpatialSpec = AnimationSpecKt.spring$default(standardMotionTokens.getSpringSlowSpatialDamping(), standardMotionTokens.getSpringSlowSpatialStiffness(), null, 4);
            defaultEffectsSpec = AnimationSpecKt.spring$default(standardMotionTokens.getSpringDefaultEffectsDamping(), standardMotionTokens.getSpringDefaultEffectsStiffness(), null, 4);
            fastEffectsSpec = AnimationSpecKt.spring$default(standardMotionTokens.getSpringFastEffectsDamping(), standardMotionTokens.getSpringFastEffectsStiffness(), null, 4);
            slowEffectsSpec = AnimationSpecKt.spring$default(standardMotionTokens.getSpringSlowEffectsDamping(), standardMotionTokens.getSpringSlowEffectsStiffness(), null, 4);
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec defaultEffectsSpec() {
            return defaultEffectsSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec defaultSpatialSpec() {
            return defaultSpatialSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec fastEffectsSpec() {
            return fastEffectsSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec fastSpatialSpec() {
            return fastSpatialSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec slowEffectsSpec() {
            return slowEffectsSpec;
        }

        @Override // androidx.compose.material3.MotionScheme
        public <T> FiniteAnimationSpec slowSpatialSpec() {
            return slowSpatialSpec;
        }
    }

    <T> FiniteAnimationSpec defaultEffectsSpec();

    <T> FiniteAnimationSpec defaultSpatialSpec();

    <T> FiniteAnimationSpec fastEffectsSpec();

    <T> FiniteAnimationSpec fastSpatialSpec();

    <T> FiniteAnimationSpec slowEffectsSpec();

    <T> FiniteAnimationSpec slowSpatialSpec();
}
