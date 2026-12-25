package com.android.compose.ui.graphics;

import android.content.Context;
import android.view.View;
import android.view.ViewGroupOverlay;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DrawInOverlayKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ ViewGroupOverlay f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ CompositionContext f$3;
    public /* synthetic */ View f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        ViewGroupOverlay viewGroupOverlay = this.f$1;
        long j = this.f$2;
        CompositionContext compositionContext = this.f$3;
        View view = this.f$4;
        Function1 function1 = this.f$5;
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setParentCompositionContext(compositionContext);
        ViewTreeLifecycleOwner.set(composeView, ViewTreeLifecycleOwner.get(view));
        ViewTreeViewModelStoreOwner.set(composeView, ViewTreeViewModelStoreOwner.get(view));
        ViewTreeSavedStateRegistryOwner.set(composeView, ViewTreeSavedStateRegistryOwner.get(view));
        DrawInOverlayKt$$ExternalSyntheticLambda4 drawInOverlayKt$$ExternalSyntheticLambda4 = new DrawInOverlayKt$$ExternalSyntheticLambda4();
        drawInOverlayKt$$ExternalSyntheticLambda4.f$0 = function1;
        drawInOverlayKt$$ExternalSyntheticLambda4.f$1 = composeView;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1585226444, true, drawInOverlayKt$$ExternalSyntheticLambda4));
        viewGroupOverlay.add(composeView);
        int i = (int) (j >> 32);
        int i2 = (int) (4294967295L & j);
        composeView.measure(View.MeasureSpec.makeSafeMeasureSpec(i, 1073741824), View.MeasureSpec.makeSafeMeasureSpec(i2, 1073741824));
        composeView.layout(0, 0, i, i2);
        DrawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1 drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1 = new DrawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1();
        drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1.$overlay$inlined = viewGroupOverlay;
        drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1.$view$inlined = composeView;
        VarHandle.storeStoreFence();
        return drawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1;
    }
}
