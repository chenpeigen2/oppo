package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.compose.animation.scene.Key;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenLowerRegionViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenLowerRegionElementProvider$LowerRegionElement$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Key f$0;
    public /* synthetic */ LockscreenLowerRegionViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float end;
        Key key = this.f$0;
        LockscreenLowerRegionViewModel lockscreenLowerRegionViewModel = this.f$1;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        LockscreenElementKeys.Shortcuts shortcuts = LockscreenElementKeys.Shortcuts.INSTANCE;
        if (Intrinsics.areEqual(key, shortcuts.getStart())) {
            end = lockscreenLowerRegionViewModel.getUnfoldTranslations().getStart();
        } else {
            if (!Intrinsics.areEqual(key, shortcuts.getEnd())) {
                Gson$$ExternalSyntheticBUOutline0.m(key, "Invalid keyguard shortcut key: ");
                return null;
            }
            end = lockscreenLowerRegionViewModel.getUnfoldTranslations().getEnd();
        }
        ((ReusableGraphicsLayerScope) graphicsLayerScope).setTranslationX(end);
        return Unit.INSTANCE;
    }
}
