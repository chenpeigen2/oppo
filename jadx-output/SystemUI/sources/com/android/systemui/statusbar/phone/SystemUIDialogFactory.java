package com.android.systemui.statusbar.phone;

import android.content.Context;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.Assert;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemUIDialogFactory {
    private final Context applicationContext;
    private final WindowRootViewBlurInteractor blurInteractor;
    private final BroadcastDispatcher broadcastDispatcher;
    private final SystemUIDialogManager dialogManager;
    private final DialogTransitionAnimator dialogTransitionAnimator;

    public SystemUIDialogFactory(Context context, SystemUIDialogManager systemUIDialogManager, BroadcastDispatcher broadcastDispatcher, DialogTransitionAnimator dialogTransitionAnimator, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        this.applicationContext = context;
        this.dialogManager = systemUIDialogManager;
        this.broadcastDispatcher = broadcastDispatcher;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.blurInteractor = windowRootViewBlurInteractor;
    }

    public final ComponentSystemUIDialog create(Context context, int i, boolean z, boolean z2, DialogDelegate dialogDelegate, boolean z3) {
        Assert.isMainThread();
        return new ComponentSystemUIDialog(context, i, z, z2, this.dialogManager, this.broadcastDispatcher, this.dialogTransitionAnimator, this.blurInteractor, dialogDelegate, z3);
    }

    public final Context getApplicationContext() {
        return this.applicationContext;
    }
}
