package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.bar.DragToBubbleController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_GetDragToBubbleControllerFactory implements Factory {
    private final Provider bubbleControllerProvider;
    private final Provider contextProvider;

    private WMShellModule_GetDragToBubbleControllerFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.bubbleControllerProvider = provider2;
    }

    public static WMShellModule_GetDragToBubbleControllerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_GetDragToBubbleControllerFactory(provider, provider2);
    }

    public static DragToBubbleController getDragToBubbleController(Context context, BubbleController bubbleController) {
        DragToBubbleController dragToBubbleController = WMShellModule.getDragToBubbleController(context, bubbleController);
        dragToBubbleController.getClass();
        return dragToBubbleController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DragToBubbleController get() {
        return getDragToBubbleController((Context) this.contextProvider.get(), (BubbleController) this.bubbleControllerProvider.get());
    }
}
