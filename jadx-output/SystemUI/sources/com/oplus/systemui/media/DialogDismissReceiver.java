package com.oplus.systemui.media;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.android.systemui.Dependency;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.oplus.systemui.common.receiver.ScreenStateReceiver;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DialogDismissReceiver {
    public static final DialogDismissReceiver INSTANCE = new DialogDismissReceiver();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.DialogDismissReceiver$registerDismissListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnDismissListener {
        public /* synthetic */ ReceiverDialogListener $receiverDialogListener;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ScreenStateReceiver.getInstance().removeListener(this.$receiverDialogListener);
            SystemDialogReceiver.Companion.getInstance().removeListener(this.$receiverDialogListener);
        }
    }

    public final void registerDismissListener(Context context, Dialog dialog, Runnable runnable) {
        ReceiverDialogListener receiverDialogListener = new ReceiverDialogListener(dialog, runnable, (DialogTransitionAnimator) Dependency.sDependency.getDependencyInner(DialogTransitionAnimator.class));
        ScreenStateReceiver.getInstance().register(context);
        SystemDialogReceiver.Companion companion = SystemDialogReceiver.Companion;
        companion.getInstance().register(context);
        ScreenStateReceiver.getInstance().addListener(receiverDialogListener);
        companion.getInstance().addListener(receiverDialogListener);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$receiverDialogListener = receiverDialogListener;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(anonymousClass1);
    }
}
