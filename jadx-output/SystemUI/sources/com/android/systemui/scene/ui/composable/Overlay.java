package com.android.systemui.scene.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.lifecycle.Activatable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Overlay extends Activatable, ActionableContent {
    void Content(ContentScope contentScope, Modifier modifier, Composer composer, int i);

    @Override // com.android.systemui.lifecycle.Activatable
    /* synthetic */ Object activate(Continuation continuation);

    boolean getAlwaysCompose();

    OverlayKey getKey();

    default Flow getUserActions() {
        return FlowKt.flowOf(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Back.INSTANCE, new UserActionResult.HideOverlay(getKey()))));
    }
}
