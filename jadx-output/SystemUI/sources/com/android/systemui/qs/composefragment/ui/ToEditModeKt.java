package com.android.systemui.qs.composefragment.ui;

import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.qs.composefragment.SceneKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToEditModeKt {
    public static final void toEditMode(TransitionBuilder transitionBuilder) {
        Float fValueOf = Float.valueOf(0.5f);
        final int i = 0;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, null, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.ToEditModeKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(SceneKeys.INSTANCE.getEditMode().getRootElementKey());
                        break;
                    default:
                        SceneKeys sceneKeys = SceneKeys.INSTANCE;
                        propertyTransformationBuilder.fade(sceneKeys.getQuickQuickSettings().getRootElementKey());
                        propertyTransformationBuilder.fade(sceneKeys.getQuickSettings().getRootElementKey());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
        final int i2 = 1;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, fValueOf, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.ToEditModeKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(SceneKeys.INSTANCE.getEditMode().getRootElementKey());
                        break;
                    default:
                        SceneKeys sceneKeys = SceneKeys.INSTANCE;
                        propertyTransformationBuilder.fade(sceneKeys.getQuickQuickSettings().getRootElementKey());
                        propertyTransformationBuilder.fade(sceneKeys.getQuickSettings().getRootElementKey());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
    }
}
