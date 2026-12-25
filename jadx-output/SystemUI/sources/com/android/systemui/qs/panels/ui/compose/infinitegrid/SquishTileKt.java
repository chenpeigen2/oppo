package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LookaheadScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SquishTileKt {
    public static final Modifier verticalSquish(Modifier modifier, Function0 function0) {
        SquishTileKt$$ExternalSyntheticLambda0 squishTileKt$$ExternalSyntheticLambda0 = new SquishTileKt$$ExternalSyntheticLambda0(0);
        squishTileKt$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        SquishTileKt$$ExternalSyntheticLambda1 squishTileKt$$ExternalSyntheticLambda1 = new SquishTileKt$$ExternalSyntheticLambda1();
        squishTileKt$$ExternalSyntheticLambda1.f$0 = function0;
        VarHandle.storeStoreFence();
        return LookaheadScopeKt.approachLayout(modifier, squishTileKt$$ExternalSyntheticLambda0, LookaheadScopeKt.defaultPlacementApproachInProgress, squishTileKt$$ExternalSyntheticLambda1);
    }
}
