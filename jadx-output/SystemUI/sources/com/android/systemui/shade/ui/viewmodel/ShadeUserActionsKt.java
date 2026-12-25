package com.android.systemui.shade.ui.viewmodel;

import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShadeUserActionsKt {
    private static final UserActionResult quickSettingsSceneUserActionResult;
    private static final UserActionResult singleShadeUserActionResult;
    private static final UserActionResult splitShadeUserActionResult;

    static {
        UserActionResult.Companion companion = UserActionResult.Companion;
        SceneKey sceneKey = Scenes.Shade;
        singleShadeUserActionResult = UserActionResult.Companion.invoke$default(companion, sceneKey, null, 6);
        quickSettingsSceneUserActionResult = UserActionResult.Companion.invoke$default(companion, Scenes.QuickSettings, null, 6);
        splitShadeUserActionResult = UserActionResult.Companion.invoke$default(companion, sceneKey, TransitionKeys.INSTANCE.getToSplitShade(), 4);
    }

    public static final Pair<UserAction, UserActionResult>[] dualShadeActions(boolean z) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        ShadeUserActionsKt$$ExternalSyntheticLambda0 shadeUserActionsKt$$ExternalSyntheticLambda0 = new ShadeUserActionsKt$$ExternalSyntheticLambda0();
        shadeUserActionsKt$$ExternalSyntheticLambda0.f$0 = listCreateListBuilder;
        VarHandle.storeStoreFence();
        PointerType.Companion companion = PointerType.Companion;
        shadeUserActionsKt$$ExternalSyntheticLambda0.invoke(PointerType.m3796boximpl(companion.m3798getEraserT8wyACA()));
        shadeUserActionsKt$$ExternalSyntheticLambda0.invoke(PointerType.m3796boximpl(companion.m3800getStylusT8wyACA()));
        shadeUserActionsKt$$ExternalSyntheticLambda0.invoke(PointerType.m3796boximpl(companion.m3801getTouchT8wyACA()));
        if (z) {
            listCreateListBuilder.add(Swipe.Companion.m4914DownloWS4t8$default(Swipe.Companion, 2, null, null, 6).to(Overlays.QuickSettingsShade));
        }
        return (Pair[]) CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder).toArray(new Pair[0]);
    }

    public static final Pair<UserAction, UserActionResult>[] singleShadeActions(boolean z, boolean z2) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        Swipe.Companion companion = Swipe.Companion;
        Swipe down = companion.getDown();
        UserActionResult userActionResult = singleShadeUserActionResult;
        listCreateListBuilder.add(TuplesKt.to(down, userActionResult));
        listCreateListBuilder.add(TuplesKt.to(Swipe.Companion.m4914DownloWS4t8$default(companion, 2, null, null, 6), userActionResult));
        if (z) {
            Edge edge = Edge.Top;
            Swipe swipeM4914DownloWS4t8$default = Swipe.Companion.m4914DownloWS4t8$default(companion, 1, null, edge, 2);
            if (!z2) {
                userActionResult = quickSettingsSceneUserActionResult;
            }
            listCreateListBuilder.add(TuplesKt.to(swipeM4914DownloWS4t8$default, userActionResult));
            listCreateListBuilder.add(TuplesKt.to(Swipe.Companion.m4914DownloWS4t8$default(companion, 2, null, edge, 2), quickSettingsSceneUserActionResult));
        }
        return (Pair[]) CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder).toArray(new Pair[0]);
    }

    public static final Pair<UserAction, UserActionResult>[] splitShadeActions() {
        Swipe.Companion companion = Swipe.Companion;
        Swipe down = companion.getDown();
        UserActionResult userActionResult = splitShadeUserActionResult;
        Pair pair = TuplesKt.to(down, userActionResult);
        Pair pair2 = TuplesKt.to(Swipe.Companion.m4914DownloWS4t8$default(companion, 2, null, null, 6), userActionResult);
        Edge edge = Edge.Top;
        return new Pair[]{pair, pair2, TuplesKt.to(Swipe.Companion.m4914DownloWS4t8$default(companion, 1, null, edge, 2), userActionResult), TuplesKt.to(Swipe.Companion.m4914DownloWS4t8$default(companion, 2, null, edge, 2), userActionResult)};
    }
}
