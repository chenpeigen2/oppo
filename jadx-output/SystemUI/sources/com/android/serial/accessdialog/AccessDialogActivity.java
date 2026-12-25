package com.android.serial.accessdialog;

import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.serial.SerialManager;
import android.os.Bundle;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.app.AlertActivity;
import com.android.internal.app.AlertController;
import com.android.systemui.R;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class AccessDialogActivity extends AlertActivity implements DialogInterface.OnClickListener {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SerialAccessDialog";
    public AccessDialogHelper helper;
    private final Function0 onDisconnectedCallback;
    private SerialAccessManager serialAccessManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @VisibleForTesting
    public AccessDialogActivity(SerialAccessManager serialAccessManager) {
        this.serialAccessManager = serialAccessManager;
        AccessDialogActivity$$ExternalSyntheticLambda0 accessDialogActivity$$ExternalSyntheticLambda0 = new AccessDialogActivity$$ExternalSyntheticLambda0();
        accessDialogActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onDisconnectedCallback = accessDialogActivity$$ExternalSyntheticLambda0;
    }

    @VisibleForTesting
    public final CharSequence getAlertTitle() {
        return ((AlertActivity) this).mAlertParams.mTitle;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        AccessDialogHelper accessDialogHelper = this.helper;
        if (i == -1) {
            if (accessDialogHelper == null) {
                accessDialogHelper = null;
            }
            accessDialogHelper.setGranted(true);
        } else {
            if (accessDialogHelper == null) {
                accessDialogHelper = null;
            }
            accessDialogHelper.setGranted(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.serialAccessManager == null) {
            Object systemService = getSystemService(SerialManager.class);
            if (systemService == null) {
                Path$$ExternalSyntheticBUOutline0.m("Serial manager is null");
                return;
            }
            this.serialAccessManager = new SerialAccessManagerImpl((SerialManager) systemService);
        }
        try {
            Intent intent = getIntent();
            SerialAccessManager serialAccessManager = this.serialAccessManager;
            serialAccessManager.getClass();
            AccessDialogHelper accessDialogHelper = new AccessDialogHelper(this, intent, serialAccessManager);
            this.helper = accessDialogHelper;
            AlertController.AlertParams alertParams = ((AlertActivity) this).mAlertParams;
            CharSequence appLabel = accessDialogHelper.getAppLabel();
            AccessDialogHelper accessDialogHelper2 = this.helper;
            if (accessDialogHelper2 == null) {
                accessDialogHelper2 = null;
            }
            alertParams.mTitle = getString(R.string.dialog_title, new Object[]{appLabel, accessDialogHelper2.getRequestedPort()});
            alertParams.mPositiveButtonText = getString(R.string.dialog_positive_button);
            alertParams.mPositiveButtonListener = this;
            alertParams.mNegativeButtonText = getString(R.string.dialog_negative_button);
            alertParams.mNegativeButtonListener = this;
            setupAlert();
            getWindow().addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
            ((AlertActivity) this).mAlert.getButton(-1).setFilterTouchesWhenObscured(true);
        } catch (IllegalStateException e) {
            Log.e(TAG, "Failed to initialize.", e);
            finish();
        }
    }

    public final void onDestroy() {
        AccessDialogHelper accessDialogHelper = this.helper;
        if (accessDialogHelper == null) {
            accessDialogHelper = null;
        }
        accessDialogHelper.sendResult();
        super.onDestroy();
    }

    public final void onPause() {
        AccessDialogHelper accessDialogHelper = this.helper;
        if (accessDialogHelper == null) {
            accessDialogHelper = null;
        }
        accessDialogHelper.unregisterSerialPortDisconnectedCallback();
        super.onPause();
    }

    public final void onResume() {
        super.onResume();
        AccessDialogHelper accessDialogHelper = this.helper;
        if (accessDialogHelper == null) {
            accessDialogHelper = null;
        }
        Function0 function0 = this.onDisconnectedCallback;
        AccessDialogActivity$sam$java_lang_Runnable$0 accessDialogActivity$sam$java_lang_Runnable$0 = new AccessDialogActivity$sam$java_lang_Runnable$0();
        accessDialogActivity$sam$java_lang_Runnable$0.function = function0;
        VarHandle.storeStoreFence();
        accessDialogHelper.registerSerialPortDisconnectedCallback(accessDialogActivity$sam$java_lang_Runnable$0);
    }

    public AccessDialogActivity() {
        this(null);
    }
}
