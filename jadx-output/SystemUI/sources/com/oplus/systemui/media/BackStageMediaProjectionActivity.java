package com.oplus.systemui.media;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.media.projection.MediaProjectionInfo;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.OplusBaseLayoutParamsAddon;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackStageMediaProjectionActivity extends Activity {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BackStageMediaProjectionActivity";
    private Context mContext;
    private AlertDialog mDialog;
    private MediaProjectionManager mMediaProjectionManager;
    private final DialogInterface.OnClickListener mOnclickListener;
    private final DialogInterface.OnCancelListener onCancelListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BackStageMediaProjectionActivity() {
        BackStageMediaProjectionActivity$mOnclickListener$1 backStageMediaProjectionActivity$mOnclickListener$1 = new BackStageMediaProjectionActivity$mOnclickListener$1();
        backStageMediaProjectionActivity$mOnclickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnclickListener = backStageMediaProjectionActivity$mOnclickListener$1;
        BackStageMediaProjectionActivity$onCancelListener$1 backStageMediaProjectionActivity$onCancelListener$1 = new BackStageMediaProjectionActivity$onCancelListener$1();
        backStageMediaProjectionActivity$onCancelListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onCancelListener = backStageMediaProjectionActivity$onCancelListener$1;
    }

    public static final void access$stopRecording(BackStageMediaProjectionActivity backStageMediaProjectionActivity) {
        MediaProjectionManager mediaProjectionManager = backStageMediaProjectionActivity.mMediaProjectionManager;
        if (mediaProjectionManager != null) {
            mediaProjectionManager.stopActiveProjection(4);
        }
    }

    private final void setDialogAttributes(AlertDialog alertDialog) {
        WindowManager.LayoutParams attributes;
        Window window = alertDialog.getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        OplusBaseLayoutParamsAddon.setOplusFlags(attributes, 4);
        Window window2 = alertDialog.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String strValueOf;
        Context applicationContext;
        MediaProjectionInfo activeProjectionInfo;
        super.onCreate(bundle);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        this.mContext = this;
        this.mMediaProjectionManager = (MediaProjectionManager) getSystemService("media_projection");
        Context context = this.mContext;
        AlertDialog alertDialogCreate = null;
        View viewInflate = View.inflate(context, R.layout.back_stage_media_projection_notify_dialog_title, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.notify_message);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.notify_dialog_title);
        MediaProjectionManager mediaProjectionManager = this.mMediaProjectionManager;
        if (mediaProjectionManager == null || (activeProjectionInfo = mediaProjectionManager.getActiveProjectionInfo()) == null || (strValueOf = activeProjectionInfo.getPackageName()) == null) {
            strValueOf = "";
        }
        try {
            Context context2 = this.mContext;
            PackageManager packageManager = context2 != null ? context2.getPackageManager() : null;
            strValueOf = String.valueOf(packageManager != null ? packageManager.getApplicationLabel(packageManager.getApplicationInfo(strValueOf, 0)) : null);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "getAppName", e);
        }
        String string = getString(R.string.oplus_backstage_media_projection_dialog_text, new Object[]{strValueOf});
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, strValueOf, 0, false, 6);
        if (iIndexOf$default >= 0) {
            spannableString.setSpan(new StyleSpan(1), iIndexOf$default, strValueOf.length() + iIndexOf$default, 0);
        }
        textView2.setText(getString(R.string.oplus_backstage_media_projection_dialog_title));
        textView.setText(spannableString);
        textView2.setTextColor(Utils.getColorAttr(android.R.attr.textColorPrimary, new ContextThemeWrapper(context != null ? context.getApplicationContext() : null, android.R.style.Theme.DeviceDefault.DayNight)).getDefaultColor());
        if (context != null) {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, R.style.COUIAlertDialog_Center);
            cOUIAlertDialogBuilder.setView(viewInflate).setPositiveButton(R.string.oplus_backstage_media_projection_dialog_keep_recording, this.mOnclickListener).setNegativeButton(R.string.oplus_backstage_media_projection_dialog_stop_recording, this.mOnclickListener).setOnCancelListener(this.onCancelListener);
            alertDialogCreate = cOUIAlertDialogBuilder.create();
        }
        this.mDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
            }
            if (window != null) {
                window.addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
            }
            Context context3 = this.mContext;
            if (context3 != null && (applicationContext = context3.getApplicationContext()) != null) {
                DialogDismissReceiver dialogDismissReceiver = DialogDismissReceiver.INSTANCE;
                BackStageMediaProjectionActivity$createAndShowDialog$2$1$1 backStageMediaProjectionActivity$createAndShowDialog$2$1$1 = new BackStageMediaProjectionActivity$createAndShowDialog$2$1$1();
                backStageMediaProjectionActivity$createAndShowDialog$2$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                dialogDismissReceiver.registerDismissListener(applicationContext, alertDialogCreate, backStageMediaProjectionActivity$createAndShowDialog$2$1$1);
            }
            alertDialogCreate.setCanceledOnTouchOutside(false);
            setDialogAttributes(alertDialogCreate);
            alertDialogCreate.show();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }
}
