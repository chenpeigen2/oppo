package com.android.systemui.media.remedia.ui.compose;

import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.media.remedia.ui.compose.Media;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class Media$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Media$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 6;
        switch (this.$r8$classId) {
            case 0:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                Media.Scenes scenes = Media.Scenes.INSTANCE;
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getDefault(), scenes.getCompact(), null, null, null, null, new Media$$ExternalSyntheticLambda0(2), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getDefault(), scenes.getLarge(), null, null, null, null, new Media$$ExternalSyntheticLambda0(3), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getDefault(), scenes.getCompressed(), null, null, null, null, new Media$$ExternalSyntheticLambda0(4), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getCompressed(), scenes.getDefault(), null, null, null, null, new Media$$ExternalSyntheticLambda0(5), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getCompact(), scenes.getCompressed(), null, null, null, null, new Media$$ExternalSyntheticLambda0(i), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getThumbnail(), scenes.getDefault(), null, null, null, null, new Media$$ExternalSyntheticLambda0(7), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getThumbnail(), scenes.getCompact(), null, null, null, null, new Media$$ExternalSyntheticLambda0(8), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getThumbnail(), scenes.getLarge(), null, null, null, null, new Media$$ExternalSyntheticLambda0(9), 124);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, scenes.getThumbnail(), scenes.getCompressed(), null, null, null, null, new Media$$ExternalSyntheticLambda0(10), 124);
                break;
            case 1:
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                Media.Elements elements = Media.Elements.INSTANCE;
                propertyTransformationBuilder.fade(elements.getSeekBarSlider());
                propertyTransformationBuilder.fade(elements.getPrevButton());
                for (int i2 = 0; i2 < 6; i2++) {
                    propertyTransformationBuilder.fade(Media.Elements.INSTANCE.additionalActionButton(i2));
                }
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                ((TransitionBuilder) obj).fade(Media.Elements.INSTANCE.getSeekBarSlider());
                break;
            case 5:
                BaseTransitionBuilder.fractionRange$default((TransitionBuilder) obj, Float.valueOf(0.35f), null, null, new Media$$ExternalSyntheticLambda0(1), 6);
                break;
            case 6:
                ((TransitionBuilder) obj).fade(Media.Elements.INSTANCE.getSeekBarSlider());
                break;
            case 7:
                Media.INSTANCE.getClass();
                Media.fadeAll((TransitionBuilder) obj);
                break;
            case 8:
                Media.INSTANCE.getClass();
                Media.fadeAll((TransitionBuilder) obj);
                break;
            case 9:
                Media.INSTANCE.getClass();
                Media.fadeAll((TransitionBuilder) obj);
                break;
            default:
                Media.INSTANCE.getClass();
                Media.fadeAll((TransitionBuilder) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
