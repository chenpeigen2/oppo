package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.verify.domain.DomainVerificationUserState;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OpenByDefaultDialog extends BaseOpenByDefaultDialog<OpenByDefaultDialogView> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "OpenByDefaultDialog";
    private ImageView appIconView;
    private TextView appNameView;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final String dialogName;
    private boolean linkHandlingAllowed;
    private RadioButton openInAppButton;
    private RadioButton openInBrowserButton;

    public OpenByDefaultDialog(Context context, Context context2, Transitions transitions, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Supplier<SurfaceControl.Transaction> supplier, @ShellMainThread CoroutineScope coroutineScope, DialogLifecycleListener dialogLifecycleListener, DesktopModeUiEventLogger desktopModeUiEventLogger) {
        super(context, context2, transitions, runningTaskInfo, surfaceControl, displayController, windowDecorTaskResourceLoader, supplier, coroutineScope, dialogLifecycleListener, null, null, 3072, null);
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.dialogName = TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDialog$lambda$0(OpenByDefaultDialog openByDefaultDialog, View view) {
        openByDefaultDialog.closeMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createDialog$lambda$1(OpenByDefaultDialog openByDefaultDialog, View view) {
        openByDefaultDialog.setDefaultLinkHandlingSetting();
        if (openByDefaultDialog.isConfirmingSettingsChange()) {
            openByDefaultDialog.desktopModeUiEventLogger.log(openByDefaultDialog.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOWING_APP_TO_WEB_CHANGE_OPEN_BY_DEFAULT_SETTINGS);
        }
        openByDefaultDialog.closeMenu();
        return Unit.INSTANCE;
    }

    private final void initializeRadioButtons() {
        this.openInAppButton = (RadioButton) getDialog().requireViewById(R.id.open_in_app_button);
        this.openInBrowserButton = (RadioButton) getDialog().requireViewById(R.id.open_in_browser_button);
        DomainVerificationUserState domainVerificationUserState = AppToWebUtils.getDomainVerificationUserState(getDomainVerificationManager(), getPackageName());
        if (domainVerificationUserState == null) {
            return;
        }
        boolean zIsLinkHandlingAllowed = domainVerificationUserState.isLinkHandlingAllowed();
        this.linkHandlingAllowed = zIsLinkHandlingAllowed;
        RadioButton radioButton = this.openInAppButton;
        if (radioButton == null) {
            radioButton = null;
        }
        radioButton.setChecked(zIsLinkHandlingAllowed);
        RadioButton radioButton2 = this.openInBrowserButton;
        (radioButton2 != null ? radioButton2 : null).setChecked(!this.linkHandlingAllowed);
    }

    private final boolean isConfirmingSettingsChange() {
        if (this.linkHandlingAllowed) {
            RadioButton radioButton = this.openInBrowserButton;
            return (radioButton != null ? radioButton : null).isChecked();
        }
        RadioButton radioButton2 = this.openInAppButton;
        return (radioButton2 != null ? radioButton2 : null).isChecked();
    }

    private final void setDefaultLinkHandlingSetting() {
        RadioButton radioButton = this.openInAppButton;
        if (radioButton == null) {
            radioButton = null;
        }
        setDefaultLinkHandlingSetting(radioButton.isChecked());
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public void bindAppInfo(Bitmap bitmap, CharSequence charSequence) {
        ImageView imageView = this.appIconView;
        if (imageView == null) {
            imageView = null;
        }
        imageView.setImageBitmap(bitmap);
        TextView textView = this.appNameView;
        (textView != null ? textView : null).setText(charSequence);
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public void createDialog() {
        setDialog((OpenByDefaultDialogView) LayoutInflater.from(getContext()).inflate(R.layout.open_by_default_settings_dialog, (ViewGroup) null));
        this.appIconView = (ImageView) getDialog().requireViewById(R.id.application_icon);
        this.appNameView = (TextView) getDialog().requireViewById(R.id.application_name);
        getTransitions().runOnIdle(new Runnable() { // from class: com.android.wm.shell.apptoweb.OpenByDefaultDialog.createDialog.1
            @Override // java.lang.Runnable
            public final void run() {
                OpenByDefaultDialog.this.showDialogWindow();
            }
        });
        OpenByDefaultDialogView dialog = getDialog();
        OpenByDefaultDialog$$ExternalSyntheticLambda0 openByDefaultDialog$$ExternalSyntheticLambda0 = new OpenByDefaultDialog$$ExternalSyntheticLambda0(0);
        openByDefaultDialog$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dialog.setDismissOnClickListener(openByDefaultDialog$$ExternalSyntheticLambda0);
        OpenByDefaultDialogView dialog2 = getDialog();
        OpenByDefaultDialog$$ExternalSyntheticLambda0 openByDefaultDialog$$ExternalSyntheticLambda02 = new OpenByDefaultDialog$$ExternalSyntheticLambda0(1);
        openByDefaultDialog$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        dialog2.setConfirmButtonClickListener(openByDefaultDialog$$ExternalSyntheticLambda02);
        initializeRadioButtons();
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public String getDialogName() {
        return this.dialogName;
    }

    @Override // com.android.wm.shell.apptoweb.BaseOpenByDefaultDialog
    public void onAnimationEnded() {
        getDialog().post(new Runnable() { // from class: com.android.wm.shell.apptoweb.OpenByDefaultDialog.onAnimationEnded.1
            @Override // java.lang.Runnable
            public final void run() {
                OpenByDefaultDialog.this.getDialog().sendAccessibilityEvent(32);
                TextView textView = (TextView) OpenByDefaultDialog.this.getDialog().requireViewById(R.id.dialog_subheader);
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
