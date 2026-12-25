package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda74 implements Function1 {
    public /* synthetic */ Expandable f$0;
    public /* synthetic */ MediaViewModel f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ MediaKt$rememberAnimatedColorScheme$1$1 f$3;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$4;
    public /* synthetic */ MediaPresentationStyle f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Modifier f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Expandable expandable = this.f$0;
        MediaViewModel mediaViewModel = this.f$1;
        int i = this.f$2;
        MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = this.f$3;
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$4;
        MediaPresentationStyle mediaPresentationStyle = this.f$5;
        Function0 function0 = this.f$6;
        Modifier modifier = this.f$7;
        SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
        Media.Scenes scenes = Media.Scenes.INSTANCE;
        SceneKey sceneKey = scenes.getDefault();
        MediaKt$$ExternalSyntheticLambda77 mediaKt$$ExternalSyntheticLambda77 = new MediaKt$$ExternalSyntheticLambda77(0);
        mediaKt$$ExternalSyntheticLambda77.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda77.f$1 = mediaViewModel;
        mediaKt$$ExternalSyntheticLambda77.f$2 = i;
        mediaKt$$ExternalSyntheticLambda77.f$3 = mediaKt$rememberAnimatedColorScheme$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey, null, ComposableLambdaKt.composableLambdaInstance(175087611, true, mediaKt$$ExternalSyntheticLambda77), 14);
        SceneKey large = scenes.getLarge();
        MediaKt$$ExternalSyntheticLambda77 mediaKt$$ExternalSyntheticLambda772 = new MediaKt$$ExternalSyntheticLambda77(1);
        mediaKt$$ExternalSyntheticLambda772.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda772.f$1 = mediaViewModel;
        mediaKt$$ExternalSyntheticLambda772.f$2 = i;
        mediaKt$$ExternalSyntheticLambda772.f$3 = mediaKt$rememberAnimatedColorScheme$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, large, null, ComposableLambdaKt.composableLambdaInstance(-1664976476, true, mediaKt$$ExternalSyntheticLambda772), 14);
        SceneKey compressed = scenes.getCompressed();
        MediaKt$$ExternalSyntheticLambda77 mediaKt$$ExternalSyntheticLambda773 = new MediaKt$$ExternalSyntheticLambda77(2);
        mediaKt$$ExternalSyntheticLambda773.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda773.f$1 = mediaViewModel;
        mediaKt$$ExternalSyntheticLambda773.f$2 = i;
        mediaKt$$ExternalSyntheticLambda773.f$3 = mediaKt$rememberAnimatedColorScheme$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, compressed, null, ComposableLambdaKt.composableLambdaInstance(-1352870269, true, mediaKt$$ExternalSyntheticLambda773), 14);
        SceneKey compact = scenes.getCompact();
        MediaKt$$ExternalSyntheticLambda5 mediaKt$$ExternalSyntheticLambda5 = new MediaKt$$ExternalSyntheticLambda5(5);
        mediaKt$$ExternalSyntheticLambda5.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda5.f$1 = mediaViewModel$cards$2$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, compact, null, ComposableLambdaKt.composableLambdaInstance(-1040764062, true, mediaKt$$ExternalSyntheticLambda5), 14);
        SceneKey thumbnail = scenes.getThumbnail();
        MediaKt$$ExternalSyntheticLambda81 mediaKt$$ExternalSyntheticLambda81 = new MediaKt$$ExternalSyntheticLambda81();
        mediaKt$$ExternalSyntheticLambda81.f$0 = mediaViewModel$cards$2$1$1;
        mediaKt$$ExternalSyntheticLambda81.f$1 = expandable;
        mediaKt$$ExternalSyntheticLambda81.f$2 = mediaPresentationStyle;
        mediaKt$$ExternalSyntheticLambda81.f$3 = function0;
        mediaKt$$ExternalSyntheticLambda81.f$4 = modifier;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, thumbnail, null, ComposableLambdaKt.composableLambdaInstance(-728657855, true, mediaKt$$ExternalSyntheticLambda81), 14);
        return Unit.INSTANCE;
    }
}
