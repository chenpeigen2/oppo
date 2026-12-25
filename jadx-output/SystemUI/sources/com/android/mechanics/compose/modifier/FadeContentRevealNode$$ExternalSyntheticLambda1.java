package com.android.mechanics.compose.modifier;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FadeContentRevealNode$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ FadeContentRevealNode f$1;

    public /* synthetic */ FadeContentRevealNode$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Placeable placeable = this.f$0;
                FadeContentRevealNode fadeContentRevealNode = this.f$1;
                long jM4554getZeronOccac = IntOffset.Companion.m4554getZeronOccac();
                FadeContentRevealNode$$ExternalSyntheticLambda3 fadeContentRevealNode$$ExternalSyntheticLambda3 = new FadeContentRevealNode$$ExternalSyntheticLambda3(0);
                fadeContentRevealNode$$ExternalSyntheticLambda3.f$0 = fadeContentRevealNode;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.m3853placeWithLayeraW9wM$default((Placeable.PlacementScope) obj, placeable, jM4554getZeronOccac, fadeContentRevealNode$$ExternalSyntheticLambda3, 2);
                return Unit.INSTANCE;
            default:
                return FadeContentRevealNode.m5175$r8$lambda$L9ve4esHXvp_hGwyc2CEWA8s7w(this.f$1, this.f$0, (Placeable.PlacementScope) obj);
        }
    }
}
