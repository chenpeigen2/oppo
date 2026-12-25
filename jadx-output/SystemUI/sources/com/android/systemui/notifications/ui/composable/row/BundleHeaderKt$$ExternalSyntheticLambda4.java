package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BundleHeaderKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = 0;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BundleHeaderViewModel bundleHeaderViewModel = (BundleHeaderViewModel) obj2;
                SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
                BundleHeader$Scenes bundleHeader$Scenes = BundleHeader$Scenes.INSTANCE;
                SceneKey collapsed = bundleHeader$Scenes.getCollapsed();
                BundleHeaderKt$$ExternalSyntheticLambda7 bundleHeaderKt$$ExternalSyntheticLambda7 = new BundleHeaderKt$$ExternalSyntheticLambda7(0);
                bundleHeaderKt$$ExternalSyntheticLambda7.f$0 = bundleHeaderViewModel;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, collapsed, null, ComposableLambdaKt.composableLambdaInstance(-860876447, true, bundleHeaderKt$$ExternalSyntheticLambda7), 14);
                SceneKey expanded = bundleHeader$Scenes.getExpanded();
                BundleHeaderKt$$ExternalSyntheticLambda7 bundleHeaderKt$$ExternalSyntheticLambda72 = new BundleHeaderKt$$ExternalSyntheticLambda7(1);
                bundleHeaderKt$$ExternalSyntheticLambda72.f$0 = bundleHeaderViewModel;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, expanded, null, ComposableLambdaKt.composableLambdaInstance(864532362, true, bundleHeaderKt$$ExternalSyntheticLambda72), 14);
                break;
            case 1:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, ((BundleHeaderViewModel) obj2).getNumberOfChildrenContentDescription());
                break;
            default:
                List list = (List) obj2;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                int size = list.size();
                int width = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    width += ((Placeable) ((ArrayList) list).get(i3)).getWidth() / 2;
                }
                int size2 = list.size();
                while (i2 < size2) {
                    Placeable placeable = (Placeable) ((ArrayList) list).get(i2);
                    int width2 = width - (placeable.getWidth() / 2);
                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable, width2, 0, 0.0f, 4, null);
                    i2++;
                    width = width2;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
