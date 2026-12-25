package com.oplus.flexibletask;

import android.app.ActivityManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FlexibleThermalDialogManager {
    private static final long MIN_INTERVAL = 300000;
    private static final String TAG = "FlexibleThermalDialog";
    private static volatile FlexibleThermalDialogManager sThermalDialog;
    private boolean hasShown = false;
    private Context mContext;
    private Handler mMainHandler;
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static long lastShowTime = 0;

    public static FlexibleThermalDialogManager getInstance() {
        if (sThermalDialog == null) {
            synchronized (FlexibleThermalDialogManager.class) {
                try {
                    if (sThermalDialog == null) {
                        sThermalDialog = new FlexibleThermalDialogManager();
                    }
                } finally {
                }
            }
        }
        return sThermalDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifySystemEvent$0(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null) {
            showDialogToExitTask(runningTaskInfo.taskId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifySystemEvent$1() {
        Toast.makeText(this.mContext, R.string.high_thermal_exit_task_hint, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showDialogToExitTask$2(int i, DialogInterface dialogInterface, int i2) {
        dialogInterface.dismiss();
        FlexibleUtils.notifyFlexibleTaskEvent(i, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDialogToExitTask$4(DialogInterface dialogInterface) {
        this.hasShown = false;
    }

    private void showDialogToExitTask(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastShowTime < MIN_INTERVAL || this.hasShown) {
            ChildHelper$$ExternalSyntheticOutline0.m(TAG, new StringBuilder("Dialog has shown within 5 minutes, show:"), this.hasShown);
            return;
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        COUIAlertDialogBuilder message = cOUIAlertDialogBuilder.setWindowType(2008).setTitle(R.string.high_thermal_title).setMessage(R.string.high_thermal_message);
        int i2 = R.string.high_thermal_positive_button;
        FlexibleThermalDialogManager$$ExternalSyntheticLambda0 flexibleThermalDialogManager$$ExternalSyntheticLambda0 = new FlexibleThermalDialogManager$$ExternalSyntheticLambda0();
        flexibleThermalDialogManager$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        message.m8901setPositiveButton(i2, (DialogInterface.OnClickListener) flexibleThermalDialogManager$$ExternalSyntheticLambda0);
        message.m8897setNegativeButton(R.string.high_thermal_negative_button, (DialogInterface.OnClickListener) new FlexibleThermalDialogManager$$ExternalSyntheticLambda1());
        FlexibleThermalDialogManager$$ExternalSyntheticLambda2 flexibleThermalDialogManager$$ExternalSyntheticLambda2 = new FlexibleThermalDialogManager$$ExternalSyntheticLambda2();
        flexibleThermalDialogManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        message.setOnDismissListener(flexibleThermalDialogManager$$ExternalSyntheticLambda2);
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        Log.d(TAG, "High temperature! Hint for close all task");
        if (alertDialogCreate.getWindow() != null) {
            if (FlexibleUtils.isFoldDevice() && !FlexibleUtils.isFlipDevice() && FlexibleUtils.isFoldOpenMode(this.mContext)) {
                alertDialogCreate.getWindow().setGravity(80);
            }
            alertDialogCreate.getWindow().addPrivateFlags(16);
            alertDialogCreate.show();
            cOUIAlertDialogBuilder.updateViewAfterShown();
            this.hasShown = true;
            lastShowTime = jCurrentTimeMillis;
            Log.d(TAG, "Dialog shown");
        }
    }

    public void init(Context context, Handler handler) {
        this.mContext = context;
        this.mMainHandler = handler;
    }

    public void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        if (i == 1013) {
            Handler handler = this.mMainHandler;
            FlexibleThermalDialogManager$$ExternalSyntheticLambda3 flexibleThermalDialogManager$$ExternalSyntheticLambda3 = new FlexibleThermalDialogManager$$ExternalSyntheticLambda3();
            flexibleThermalDialogManager$$ExternalSyntheticLambda3.f$0 = this;
            flexibleThermalDialogManager$$ExternalSyntheticLambda3.f$1 = runningTaskInfo;
            VarHandle.storeStoreFence();
            handler.post(flexibleThermalDialogManager$$ExternalSyntheticLambda3);
            return;
        }
        if (i != 1014) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "another event", TAG);
            return;
        }
        Handler handler2 = this.mMainHandler;
        FlexibleThermalDialogManager$$ExternalSyntheticLambda4 flexibleThermalDialogManager$$ExternalSyntheticLambda4 = new FlexibleThermalDialogManager$$ExternalSyntheticLambda4();
        flexibleThermalDialogManager$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        handler2.post(flexibleThermalDialogManager$$ExternalSyntheticLambda4);
    }
}
