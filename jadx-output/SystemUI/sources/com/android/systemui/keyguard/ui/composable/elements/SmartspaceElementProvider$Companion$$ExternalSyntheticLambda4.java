package com.android.systemui.keyguard.ui.composable.elements;

import android.view.View;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$Companion$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SmartspaceElementProvider$Companion$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Placeable.PlacementScope) obj).m3854place70tqf50((Placeable) obj2, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
                return Unit.INSTANCE;
            case 1:
                SmartspaceElementProvider smartspaceElementProvider = (SmartspaceElementProvider) obj2;
                if (Intrinsics.areEqual(smartspaceElementProvider.keyguardUnlockAnimationController.getLockscreenSmartspace(), (View) obj)) {
                    smartspaceElementProvider.keyguardUnlockAnimationController.setLockscreenSmartspace(null);
                }
                return Unit.INSTANCE;
            case 2:
                return ((SmartspaceElementProvider.DWAColumnElement) obj2).getView();
            default:
                return ((SmartspaceElementProvider.DWARowElement) obj2).getView();
        }
    }
}
