package com.android.systemui.accessibility.extradim;

import android.app.Dialog;
import android.os.Handler;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ExtraDimDialogManager {
    private SystemUIDialog dialog;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final Provider extraDimDialogDelegateProvider;
    private final ActivityStarter mActivityStarter;
    private final Handler mainHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Expandable $expandable;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ExtraDimDialogManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ActivityStarter activityStarter = this.this$0.mActivityStarter;
                    ExtraDimDialogManager extraDimDialogManager = this.this$0;
                    Expandable expandable = this.$expandable;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
                    anonymousClass1.this$0 = extraDimDialogManager;
                    anonymousClass1.$expandable = expandable;
                    VarHandle.storeStoreFence();
                    activityStarter.executeRunnableDismissingKeyguard(anonymousClass1, null, true, true, false);
                    break;
                default:
                    ExtraDimDialogManager.access$showRemoveExtraDimShortcutsDialog(this.this$0, this.$expandable);
                    break;
            }
        }
    }

    public ExtraDimDialogManager(Provider provider, ActivityStarter activityStarter, DialogTransitionAnimator dialogTransitionAnimator, Handler handler) {
        this.extraDimDialogDelegateProvider = provider;
        this.mActivityStarter = activityStarter;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.mainHandler = handler;
    }

    public static final void access$showRemoveExtraDimShortcutsDialog(ExtraDimDialogManager extraDimDialogManager, Expandable expandable) {
        SystemUIDialog systemUIDialog = extraDimDialogManager.dialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
        SystemUIDialog systemUIDialogCreateDialog = ((ExtraDimDialogDelegate) extraDimDialogManager.extraDimDialogDelegateProvider.get()).createDialog();
        extraDimDialogManager.dialog = systemUIDialogCreateDialog;
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(new DialogCuj(58, null)) : null;
        if (controllerDialogTransitionController == null) {
            systemUIDialogCreateDialog.show();
        } else {
            TransitionAnimator.Companion.getClass();
            extraDimDialogManager.dialogTransitionAnimator.show((Dialog) systemUIDialogCreateDialog, controllerDialogTransitionController, true);
        }
    }

    public final void dismissKeyguardIfNeededAndShowDialog(Expandable expandable) {
        Handler handler = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$expandable = expandable;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
