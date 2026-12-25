package com.android.wm.shell.hidedisplaycutout;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemProperties;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class HideDisplayCutoutController implements ConfigurationChangeListener {
    private static final String TAG = "HideDisplayCutoutController";
    private final Context mContext;
    boolean mEnabled;
    private final HideDisplayCutoutOrganizer mOrganizer;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;

    public HideDisplayCutoutController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, HideDisplayCutoutOrganizer hideDisplayCutoutOrganizer) {
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mOrganizer = hideDisplayCutoutOrganizer;
        HideDisplayCutoutController$$ExternalSyntheticLambda1 hideDisplayCutoutController$$ExternalSyntheticLambda1 = new HideDisplayCutoutController$$ExternalSyntheticLambda1();
        hideDisplayCutoutController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(hideDisplayCutoutController$$ExternalSyntheticLambda1, this);
    }

    public static HideDisplayCutoutController create(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, ShellExecutor shellExecutor) {
        if (SystemProperties.getBoolean("ro.support_hide_display_cutout", false)) {
            return new HideDisplayCutoutController(context, shellInit, shellCommandHandler, shellController, new HideDisplayCutoutOrganizer(context, displayController, shellExecutor));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() throws Resources.NotFoundException {
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        HideDisplayCutoutController$$ExternalSyntheticLambda0 hideDisplayCutoutController$$ExternalSyntheticLambda0 = new HideDisplayCutoutController$$ExternalSyntheticLambda0();
        hideDisplayCutoutController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(hideDisplayCutoutController$$ExternalSyntheticLambda0, this);
        updateStatus();
        this.mShellController.addConfigurationChangeListener(this);
    }

    public void dump(PrintWriter printWriter, String str) {
        printWriter.print(TAG);
        printWriter.println(" states: ");
        printWriter.print("  ");
        printWriter.print("mEnabled=");
        printWriter.println(this.mEnabled);
        this.mOrganizer.dump(printWriter);
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        updateStatus();
    }

    public void updateStatus() throws Resources.NotFoundException {
        boolean z = this.mContext.getResources().getBoolean(R.bool.config_performantAuthDefault);
        if (z == this.mEnabled) {
            return;
        }
        this.mEnabled = z;
        HideDisplayCutoutOrganizer hideDisplayCutoutOrganizer = this.mOrganizer;
        if (z) {
            hideDisplayCutoutOrganizer.enableHideDisplayCutout();
        } else {
            hideDisplayCutoutOrganizer.disableHideDisplayCutout();
        }
    }
}
