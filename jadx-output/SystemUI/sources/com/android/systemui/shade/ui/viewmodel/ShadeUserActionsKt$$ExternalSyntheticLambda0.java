package com.android.systemui.shade.ui.viewmodel;

import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.animation.scene.Swipe;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.viewmodel.SceneContainerArea;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeUserActionsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        PointerType pointerType = (PointerType) obj;
        Swipe.Companion companion = Swipe.Companion;
        list.add(Swipe.Companion.m4914DownloWS4t8$default(companion, 0, pointerType, null, 5).to(Overlays.NotificationsShade));
        list.add(Swipe.Companion.m4914DownloWS4t8$default(companion, 0, pointerType, SceneContainerArea.TopEdgeEndHalf.INSTANCE, 1).to(Overlays.QuickSettingsShade));
        return Unit.INSTANCE;
    }
}
