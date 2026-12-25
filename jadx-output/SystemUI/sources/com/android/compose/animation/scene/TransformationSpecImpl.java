package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import com.android.compose.animation.scene.transformation.TransformationWithRange;
import com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation;
import com.android.mechanics.GestureContext;
import com.oplus.utrace.lib.HLogConst;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformationSpecImpl implements TransformationSpec {
    private final Map<ElementKey, Map<ContentKey, ElementTransformations>> cache = new LinkedHashMap();
    private final GestureContext defaultGestureContext;
    private final UserActionDistance distance;
    private final SwipeDirection intrinsicDirection;
    public final boolean isReversed;
    private final AnimationSpec progressSpec;
    private final List<TransformationMatcher> transformationMatchers;

    public TransformationSpecImpl(AnimationSpec animationSpec, UserActionDistance userActionDistance, SwipeDirection swipeDirection, List<TransformationMatcher> list, boolean z) {
        TransformationSpecImpl$defaultGestureContext$1$1 transformationSpecImpl$defaultGestureContext$1$1;
        this.progressSpec = animationSpec;
        this.distance = userActionDistance;
        this.intrinsicDirection = swipeDirection;
        this.transformationMatchers = list;
        this.isReversed = z;
        SwipeDirection intrinsicDirection = getIntrinsicDirection();
        if (intrinsicDirection != null) {
            transformationSpecImpl$defaultGestureContext$1$1 = new TransformationSpecImpl$defaultGestureContext$1$1();
            transformationSpecImpl$defaultGestureContext$1$1.$intrinsicDirection = intrinsicDirection;
            VarHandle.storeStoreFence();
        } else {
            transformationSpecImpl$defaultGestureContext$1$1 = null;
        }
        this.defaultGestureContext = transformationSpecImpl$defaultGestureContext$1$1;
    }

    public static void throwIfNotNull(Object obj, ElementKey elementKey, String str) {
        if (obj == null) {
            return;
        }
        throw new IllegalStateException((elementKey + " has multiple " + str + " transformations").toString());
    }

    public final GestureContext getDefaultGestureContext() {
        return this.defaultGestureContext;
    }

    @Override // com.android.compose.animation.scene.TransformationSpec
    public UserActionDistance getDistance() {
        return this.distance;
    }

    @Override // com.android.compose.animation.scene.TransformationSpec
    public SwipeDirection getIntrinsicDirection() {
        return this.intrinsicDirection;
    }

    @Override // com.android.compose.animation.scene.TransformationSpec
    public AnimationSpec getProgressSpec() {
        return this.progressSpec;
    }

    @Override // com.android.compose.animation.scene.TransformationSpec
    public List<TransformationMatcher> getTransformationMatchers() {
        return this.transformationMatchers;
    }

    public final boolean hasTransformation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ElementKey elementKey, ContentKey contentKey) {
        return transformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, contentKey) != null;
    }

    public final ElementTransformations transformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ElementKey elementKey, ContentKey contentKey) {
        List<TransformationMatcher> list;
        int i;
        Map<ElementKey, Map<ContentKey, ElementTransformations>> map = this.cache;
        Map<ContentKey, ElementTransformations> linkedHashMap = map.get(elementKey);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(elementKey, linkedHashMap);
        }
        Map<ContentKey, ElementTransformations> map2 = linkedHashMap;
        ElementTransformations elementTransformations = map2.get(contentKey);
        if (elementTransformations == null) {
            List<TransformationMatcher> transformationMatchers = getTransformationMatchers();
            int size = transformationMatchers.size();
            int i2 = 0;
            Transformation transformation = null;
            SharedElementPropertyTransformation sharedElementPropertyTransformation = null;
            SharedElementPropertyTransformation sharedElementPropertyTransformation2 = null;
            TransformationWithRange transformationWithRange = null;
            TransformationWithRange transformationWithRange2 = null;
            TransformationWithRange transformationWithRange3 = null;
            TransformationWithRange transformationWithRange4 = null;
            SharedElementPropertyTransformation sharedElementPropertyTransformation3 = null;
            SharedElementPropertyTransformation sharedElementPropertyTransformation4 = null;
            while (i2 < size) {
                TransformationMatcher transformationMatcher = transformationMatchers.get(i2);
                if (transformationMatcher.getMatcher().matches(elementKey, contentKey)) {
                    Transformation transformationCreate = transformationMatcher.getFactory().create();
                    list = transformationMatchers;
                    if (transformationCreate instanceof SharedElementTransformation) {
                        i = size;
                        throwIfNotNull(transformation, elementKey, "shared");
                        if (transformationMatcher.getRange() != null) {
                            Fragment$$ExternalSyntheticBUOutline0.m$1("sharedElement() transformation for ", elementKey, " should not have a range");
                            return null;
                        }
                        transformation = transformationCreate;
                    } else {
                        i = size;
                        if (transformationCreate instanceof TransformedElementPropertyTransformation) {
                            TransformedElementPropertyTransformation transformedElementPropertyTransformation = (TransformedElementPropertyTransformation) transformationCreate;
                            PropertyTransformation.Property property = transformedElementPropertyTransformation.getProperty();
                            if (Intrinsics.areEqual(property, PropertyTransformation.Property.Offset.INSTANCE)) {
                                throwIfNotNull(transformationWithRange, elementKey, "offset");
                                transformationWithRange = new TransformationWithRange(transformedElementPropertyTransformation, transformationMatcher.getRange());
                            } else if (Intrinsics.areEqual(property, PropertyTransformation.Property.Size.INSTANCE)) {
                                throwIfNotNull(transformationWithRange2, elementKey, HLogConst.KEY_SIZE);
                                transformationWithRange2 = new TransformationWithRange(transformedElementPropertyTransformation, transformationMatcher.getRange());
                            } else if (Intrinsics.areEqual(property, PropertyTransformation.Property.Scale.INSTANCE)) {
                                throwIfNotNull(transformationWithRange3, elementKey, "drawScale");
                                transformationWithRange3 = new TransformationWithRange(transformedElementPropertyTransformation, transformationMatcher.getRange());
                            } else {
                                if (!Intrinsics.areEqual(property, PropertyTransformation.Property.Alpha.INSTANCE)) {
                                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                    return null;
                                }
                                throwIfNotNull(transformationWithRange4, elementKey, "alpha");
                                transformationWithRange4 = new TransformationWithRange(transformedElementPropertyTransformation, transformationMatcher.getRange());
                            }
                        } else {
                            if (!(transformationCreate instanceof SharedElementPropertyTransformation)) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                            if (transformationMatcher.getRange() != null) {
                                Fragment$$ExternalSyntheticBUOutline0.m$1("SharedElementPropertyTransformation for ", elementKey, " should not have a range");
                                return null;
                            }
                            SharedElementPropertyTransformation sharedElementPropertyTransformation5 = (SharedElementPropertyTransformation) transformationCreate;
                            PropertyTransformation.Property property2 = sharedElementPropertyTransformation5.getProperty();
                            if (Intrinsics.areEqual(property2, PropertyTransformation.Property.Offset.INSTANCE)) {
                                throwIfNotNull(sharedElementPropertyTransformation3, elementKey, "sharedOffset");
                                sharedElementPropertyTransformation3 = sharedElementPropertyTransformation5;
                            } else if (Intrinsics.areEqual(property2, PropertyTransformation.Property.Size.INSTANCE)) {
                                throwIfNotNull(sharedElementPropertyTransformation4, elementKey, "sharedSize");
                                sharedElementPropertyTransformation4 = sharedElementPropertyTransformation5;
                            } else if (Intrinsics.areEqual(property2, PropertyTransformation.Property.Scale.INSTANCE)) {
                                throwIfNotNull(sharedElementPropertyTransformation, elementKey, "sharedDrawScale");
                                sharedElementPropertyTransformation = sharedElementPropertyTransformation5;
                            } else {
                                if (!Intrinsics.areEqual(property2, PropertyTransformation.Property.Alpha.INSTANCE)) {
                                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                    return null;
                                }
                                throwIfNotNull(sharedElementPropertyTransformation2, elementKey, "sharedAlpha");
                                sharedElementPropertyTransformation2 = sharedElementPropertyTransformation5;
                            }
                        }
                    }
                } else {
                    list = transformationMatchers;
                    i = size;
                }
                i2++;
                transformationMatchers = list;
                size = i;
            }
            if (transformation == null && transformationWithRange == null && transformationWithRange2 == null && transformationWithRange3 == null && transformationWithRange4 == null && sharedElementPropertyTransformation3 == null && sharedElementPropertyTransformation4 == null && sharedElementPropertyTransformation == null && sharedElementPropertyTransformation2 == null) {
                elementTransformations = null;
            } else {
                elementTransformations = new ElementTransformations((SharedElementTransformation) transformation, transformationWithRange, transformationWithRange2, transformationWithRange3, transformationWithRange4, sharedElementPropertyTransformation3, sharedElementPropertyTransformation4, sharedElementPropertyTransformation, sharedElementPropertyTransformation2);
            }
            map2.put(contentKey, elementTransformations);
        }
        return elementTransformations;
    }
}
