package com.android.systemui.controls.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.Window;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsSettingsDialogManagerImpl implements ControlsSettingsDialogManager {
    private final ActivityStarter activityStarter;
    private final ControlsSettingsRepository controlsSettingsRepository;
    private AlertDialog dialog;
    private final Function2 dialogProvider;
    private final SecureSettings secureSettings;
    private final UserFileManager userFileManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogListener implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {
        public final int attempts;
        private final Function0 onComplete;
        private final SharedPreferences prefs;

        public DialogListener(SharedPreferences sharedPreferences, int i, Function0 function0) {
            this.prefs = sharedPreferences;
            this.attempts = i;
            this.onComplete = function0;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (dialogInterface == null) {
                return;
            }
            if (this.attempts < 2) {
                this.prefs.edit().putInt("show_settings_attempts", this.attempts + 1).apply();
            }
            this.onComplete.invoke();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (dialogInterface == null) {
                return;
            }
            if (i == -1) {
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("lockscreen_allow_trivial_controls");
                if (!ControlsSettingsDialogManagerImpl.this.getShowDeviceControlsInLockscreen()) {
                    listMutableListOf.add("lockscreen_show_controls");
                }
                ControlsSettingsDialogManagerImpl.access$turnOnSettingSecurely(ControlsSettingsDialogManagerImpl.this, listMutableListOf, this.onComplete);
            } else {
                this.onComplete.invoke();
            }
            if (this.attempts != 2) {
                this.prefs.edit().putInt("show_settings_attempts", 2).apply();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsDialog extends AlertDialog {
        public SettingsDialog(Context context, int i) {
            super(context, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.settings.ControlsSettingsDialogManagerImpl$maybeShowDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((ControlsSettingsDialogManagerImpl) this.this$0).dialog = null;
                    break;
                default:
                    ((Function0) this.this$0).invoke();
                    break;
            }
        }
    }

    public ControlsSettingsDialogManagerImpl(SecureSettings secureSettings, UserFileManager userFileManager, ControlsSettingsRepository controlsSettingsRepository, UserTracker userTracker, ActivityStarter activityStarter, Function2 function2) {
        this.secureSettings = secureSettings;
        this.userFileManager = userFileManager;
        this.controlsSettingsRepository = controlsSettingsRepository;
        this.userTracker = userTracker;
        this.activityStarter = activityStarter;
        this.dialogProvider = function2;
    }

    public static final void access$turnOnSettingSecurely(ControlsSettingsDialogManagerImpl controlsSettingsDialogManagerImpl, List list, Function0 function0) {
        controlsSettingsDialogManagerImpl.getClass();
        ControlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1 controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1 = new ControlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1();
        controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1.$settings = list;
        controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1.$onComplete = function0;
        controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1.this$0 = controlsSettingsDialogManagerImpl;
        VarHandle.storeStoreFence();
        ActivityStarter activityStarter = controlsSettingsDialogManagerImpl.activityStarter;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = function0;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(controlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1, anonymousClass1, true);
    }

    private final boolean getAllowTrivialControls() {
        return ((Boolean) this.controlsSettingsRepository.getAllowActionOnTrivialControlsInLockscreen().getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getShowDeviceControlsInLockscreen() {
        return ((Boolean) this.controlsSettingsRepository.getCanShowControlsInLockscreen().getValue()).booleanValue();
    }

    public final void closeDialog() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.android.systemui.controls.settings.ControlsSettingsDialogManager
    public void maybeShowDialog(Context context, Function0 function0) {
        closeDialog();
        int i = 0;
        SharedPreferences sharedPreferences = this.userFileManager.getSharedPreferences(DeviceControlsControllerImpl.PREFS_CONTROLS_FILE, 0, this.userTracker.getUserId());
        int i2 = sharedPreferences.getInt("show_settings_attempts", 0);
        if (i2 >= 2 || (getShowDeviceControlsInLockscreen() && getAllowTrivialControls())) {
            function0.invoke();
            return;
        }
        DialogListener dialogListener = new DialogListener(sharedPreferences, i2, function0);
        AlertDialog alertDialog = (AlertDialog) this.dialogProvider.invoke(context, Integer.valueOf(R.style.Theme_SystemUI_Dialog));
        alertDialog.setIcon(R.drawable.ic_lock_locked);
        alertDialog.setOnCancelListener(dialogListener);
        alertDialog.setButton(-3, alertDialog.getContext().getText(R.string.controls_settings_dialog_neutral_button), dialogListener);
        alertDialog.setButton(-1, alertDialog.getContext().getText(R.string.controls_settings_dialog_positive_button), dialogListener);
        if (getShowDeviceControlsInLockscreen()) {
            alertDialog.setTitle(R.string.controls_settings_trivial_controls_dialog_title);
            alertDialog.setMessage(alertDialog.getContext().getText(R.string.controls_settings_trivial_controls_dialog_message));
        } else {
            alertDialog.setTitle(R.string.controls_settings_show_controls_dialog_title);
            alertDialog.setMessage(alertDialog.getContext().getText(R.string.controls_settings_show_controls_dialog_message));
        }
        Window window = alertDialog.getWindow();
        if (window != null) {
            window.addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(alertDialog, anonymousClass1);
        SystemUIDialog.setDialogSize(alertDialog);
        SystemUIDialog.setShowForAllUsers(alertDialog, true);
        this.dialog = alertDialog;
        alertDialog.show();
    }

    public ControlsSettingsDialogManagerImpl(SecureSettings secureSettings, UserFileManager userFileManager, ControlsSettingsRepository controlsSettingsRepository, UserTracker userTracker, ActivityStarter activityStarter) {
        this(secureSettings, userFileManager, controlsSettingsRepository, userTracker, activityStarter, new ControlsSettingsDialogManagerImpl$$ExternalSyntheticLambda0());
    }
}
