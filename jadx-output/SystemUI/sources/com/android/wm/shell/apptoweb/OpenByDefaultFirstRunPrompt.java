package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OpenByDefaultFirstRunPrompt extends BaseOpenByDefaultDialog<OpenByDefaultFirstRunPromptView> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "OpenByDefaultFirstRunPrompt";
    private final String dialogName;
    private final Function0 onAckedCallback;
    private final Function0 onSwitchToWeb;

    public OpenByDefaultFirstRunPrompt(Context context, Context context2, Transitions transitions, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Supplier<SurfaceControl.Transaction> supplier, @ShellMainThread CoroutineScope coroutineScope, DialogLifecycleListener dialogLifecycleListener, Function0 function0, Function0 function02) {
        super(context, context2, transitions, runningTaskInfo, surfaceControl, displayController, windowDecorTaskResourceLoader, supplier, coroutineScope, dialogLifecycleListener, null, null, 3072, null);
        this.onAckedCallback = function0;
        this.onSwitchToWeb = function02;
        this.dialogName = TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDialog$lambda$0(OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt, View view) {
        openByDefaultFirstRunPrompt.closeMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDialog$lambda$1(OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt, View view) {
        openByDefaultFirstRunPrompt.setDefaultLinkHandlingSetting(true);
        openByDefaultFirstRunPrompt.onAckedCallback.invoke();
        openByDefaultFirstRunPrompt.closeMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDialog$lambda$2(OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt, View view) {
        openByDefaultFirstRunPrompt.setDefaultLinkHandlingSetting(false);
        openByDefaultFirstRunPrompt.onAckedCallback.invoke();
        openByDefaultFirstRunPrompt.closeMenu();
        openByDefaultFirstRunPrompt.onSwitchToWeb.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDialog$lambda$3(OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt, View view) {
        openByDefaultFirstRunPrompt.closeMenu();
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public void bindAppInfo(Bitmap bitmap, CharSequence charSequence) {
        getDialog().bindAppName(charSequence);
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public void createDialog() {
        setDialog((OpenByDefaultFirstRunPromptView) LayoutInflater.from(getContext()).inflate(R.layout.open_by_default_first_run_prompt, (ViewGroup) null));
        getTransitions().runOnIdle(new Runnable() { // from class: com.android.wm.shell.apptoweb.OpenByDefaultFirstRunPrompt.createDialog.1
            @Override // java.lang.Runnable
            public final void run() {
                OpenByDefaultFirstRunPrompt.this.showDialogWindow();
            }
        });
        OpenByDefaultFirstRunPromptView dialog = getDialog();
        OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0 openByDefaultFirstRunPrompt$$ExternalSyntheticLambda0 = new OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0(0);
        openByDefaultFirstRunPrompt$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dialog.setDismissOnClickListener(openByDefaultFirstRunPrompt$$ExternalSyntheticLambda0);
        OpenByDefaultFirstRunPromptView dialog2 = getDialog();
        OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0 openByDefaultFirstRunPrompt$$ExternalSyntheticLambda02 = new OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0(1);
        openByDefaultFirstRunPrompt$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        dialog2.setOpenInAppButtonClickListener(openByDefaultFirstRunPrompt$$ExternalSyntheticLambda02);
        OpenByDefaultFirstRunPromptView dialog3 = getDialog();
        OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0 openByDefaultFirstRunPrompt$$ExternalSyntheticLambda03 = new OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0(2);
        openByDefaultFirstRunPrompt$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        dialog3.setOpenInBrowserButtonClickListener(openByDefaultFirstRunPrompt$$ExternalSyntheticLambda03);
        OpenByDefaultFirstRunPromptView dialog4 = getDialog();
        OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0 openByDefaultFirstRunPrompt$$ExternalSyntheticLambda04 = new OpenByDefaultFirstRunPrompt$$ExternalSyntheticLambda0(3);
        openByDefaultFirstRunPrompt$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        dialog4.setAskMeLaterButtonClickListener(openByDefaultFirstRunPrompt$$ExternalSyntheticLambda04);
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public String getDialogName() {
        return this.dialogName;
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public void onAnimationEnded() {
        getDialog().post(new Runnable() { // from class: com.android.wm.shell.apptoweb.OpenByDefaultFirstRunPrompt.onAnimationEnded.1
            @Override // java.lang.Runnable
            public final void run() {
                OpenByDefaultFirstRunPrompt.this.getDialog().sendAccessibilityEvent(32);
                TextView textView = (TextView) OpenByDefaultFirstRunPrompt.this.getDialog().requireViewById(R.id.title);
                textView.requestFocus();
                textView.requestAccessibilityFocus();
            }
        });
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
