package com.android.systemui.statusbar.chips.mediaprojection.ui.view;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EndMediaProjectionDialogHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "EndMediaProjectionDialogHelper";
    private final Context applicationContext;
    private final SystemUIDialog.Factory dialogFactory;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final PackageManager packageManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper$wrapStopAction$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ Function0 $stopAction;
        public /* synthetic */ EndMediaProjectionDialogHelper this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            this.this$0.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
            this.$stopAction.invoke();
        }
    }

    public EndMediaProjectionDialogHelper(Context context, SystemUIDialog.Factory factory, DialogTransitionAnimator dialogTransitionAnimator, PackageManager packageManager) {
        this.applicationContext = context;
        this.dialogFactory = factory;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.packageManager = packageManager;
    }

    public final SystemUIDialog createDialog(Context context, SystemUIDialog.Delegate delegate) {
        SystemUIDialog.Factory factory = this.dialogFactory;
        if (!Intrinsics.areEqual(context, this.applicationContext)) {
            context = context.createDisplayContext(context.getDisplay());
        }
        return factory.create(context, delegate);
    }

    public final CharSequence getAppName(String str) {
        try {
            return this.packageManager.getApplicationInfo(str, 0).loadLabel(this.packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "Failed to find application info for package: " + str + " when creating end media projection dialog", e);
            return null;
        }
    }

    public final DialogInterface.OnClickListener wrapStopAction(Function0 function0) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$stopAction = function0;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final CharSequence getAppName(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Intent intent;
        ComponentName component;
        String packageName;
        if (runningTaskInfo == null || (intent = runningTaskInfo.baseIntent) == null || (component = intent.getComponent()) == null || (packageName = component.getPackageName()) == null) {
            return null;
        }
        return getAppName(packageName);
    }

    public final CharSequence getAppName(MediaProjectionState.Projecting projecting) {
        return getAppName(projecting instanceof MediaProjectionState.Projecting.SingleTask ? ((MediaProjectionState.Projecting.SingleTask) projecting).getTask() : null);
    }
}
