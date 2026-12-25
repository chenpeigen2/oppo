package com.android.compose.animation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.animation.ComposableControllerFactory;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ExpandableKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ComposableControllerFactory composableControllerFactory = (ComposableControllerFactory) this.f$0;
                composableControllerFactory.onCompose((Expandable) this.f$1);
                ExpandableKt$Expandable$lambda$5$lambda$4$lambda$3$$inlined$onDispose$1 expandableKt$Expandable$lambda$5$lambda$4$lambda$3$$inlined$onDispose$1 = new ExpandableKt$Expandable$lambda$5$lambda$4$lambda$3$$inlined$onDispose$1();
                expandableKt$Expandable$lambda$5$lambda$4$lambda$3$$inlined$onDispose$1.$factory$inlined = composableControllerFactory;
                VarHandle.storeStoreFence();
                return expandableKt$Expandable$lambda$5$lambda$4$lambda$3$$inlined$onDispose$1;
            case 1:
                return Modifier.Companion.then(new DrawExpandableInOverlayElement((ComposeView) obj, (ExpandableControllerImpl) this.f$0, (GraphicsLayer) this.f$1));
            default:
                ExpandableControllerImpl expandableControllerImpl = (ExpandableControllerImpl) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                TransitionAnimator.State animatorState = expandableControllerImpl.getAnimatorState();
                if (animatorState != null && animatorState.getVisible()) {
                    ExpandableKt.m4853drawBackgroundHilfTbk(contentDrawScope, animatorState, ((Color) function0.invoke()).value, expandableControllerImpl.getBorderStroke(), contentDrawScope.mo3230getSizeNHjbRc());
                    ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
        }
    }
}
