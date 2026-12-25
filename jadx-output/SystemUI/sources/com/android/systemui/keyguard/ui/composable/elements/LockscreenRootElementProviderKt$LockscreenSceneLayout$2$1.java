package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenRootElementProviderKt$LockscreenSceneLayout$2$1 implements Function1 {
    public static final LockscreenRootElementProviderKt$LockscreenSceneLayout$2$1 INSTANCE = new LockscreenRootElementProviderKt$LockscreenSceneLayout$2$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setAlpha(0.0f);
        return Unit.INSTANCE;
    }
}
