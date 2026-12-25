package com.oplus.systemui.notification.dnd;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.util.SeparateModeHelper;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplus.view.OplusWindowAttributesManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class DndAlertActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mCurUiMode = 0;
    public final DndAlertActivity$$ExternalSyntheticLambda0 mDisplayDialogRunnable;
    public AlertDialog mSecurityDialog;

    public DndAlertActivity() {
        DndAlertActivity$$ExternalSyntheticLambda0 dndAlertActivity$$ExternalSyntheticLambda0 = new DndAlertActivity$$ExternalSyntheticLambda0();
        dndAlertActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayDialogRunnable = dndAlertActivity$$ExternalSyntheticLambda0;
    }

    public final void displayDialog() {
        COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = new COUISecurityAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(this));
        COUISecurityAlertDialogBuilder positiveString = cOUISecurityAlertDialogBuilder.setChecked(Settings.Secure.getIntForUser(getContentResolver(), QsSettingsValueProxy.KEY_PREFERENCE_DND_FIRST_NOTICE, 1, -2) == 1).setHasCheckBox(true).setShowStatementText(false).setNegativeString(R.string.dnd_warning_cancel).setPositiveString(R.string.dnd_warning_setting_on);
        DndAlertActivity$$ExternalSyntheticLambda1 dndAlertActivity$$ExternalSyntheticLambda1 = new DndAlertActivity$$ExternalSyntheticLambda1();
        dndAlertActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSecurityDialog = positiveString.setOnSelectedListener(dndAlertActivity$$ExternalSyntheticLambda1).setTitle(R.string.dnd_notice_turn_on_title).setMessage(R.string.dnd_setting_prompt).create();
        cOUISecurityAlertDialogBuilder.setShowStatementText(false);
        this.mSecurityDialog.setCancelable(false);
        Window window = this.mSecurityDialog.getWindow();
        window.setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
        this.mSecurityDialog.show();
        cOUISecurityAlertDialogBuilder.updateViewAfterShown();
        OplusWindowAttributesManager.setIgnoreHomeMenuKeyState(window, 1);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.4f;
        window.setAttributes(attributes);
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mCurUiMode, LogUtil.TAG_NOTIFICATION, "DndAlertActivity", new StringBuilder("displayDialog curUiMode: "));
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = configuration.uiMode;
        if (i != this.mCurUiMode) {
            this.mCurUiMode = i;
            AlertDialog alertDialog = this.mSecurityDialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            this.mSecurityDialog.dismiss();
            displayDialog();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet()) {
            setRequestedOrientation(3);
        } else {
            setRequestedOrientation(5);
        }
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        Resources resources = getResources();
        if (resources != null && resources.getConfiguration() != null) {
            this.mCurUiMode = resources.getConfiguration().uiMode;
        }
        long j = SeparateModeHelper.INSTANCE.getSeparateMode() ? 300L : 400L;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "DndAlertActivity", "schedule displayDialog delay=" + j);
        }
        getWindow().getDecorView().postDelayed(this.mDisplayDialogRunnable, j);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        getWindow().getDecorView().removeCallbacks(this.mDisplayDialogRunnable);
        AlertDialog alertDialog = this.mSecurityDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mSecurityDialog.dismiss();
        }
        super.onDestroy();
    }
}
