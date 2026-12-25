package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NormalAppLayerHandler implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "NormalAppLayer";
    private final NormalAppLayerController normalAppLayerController;
    private final Transitions transitions;

    public NormalAppLayerHandler(ShellInit shellInit, Transitions transitions, NormalAppLayerController normalAppLayerController) {
        this.transitions = transitions;
        this.normalAppLayerController = normalAppLayerController;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.NormalAppLayerHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                NormalAppLayerHandler.this.onInit();
            }
        }, this);
    }

    private final boolean isNormalLayerRequest(TransitionRequestInfo.WindowingLayerChange windowingLayerChange) {
        return windowingLayerChange != null && windowingLayerChange.getWindowingLayer() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.transitions.addHandler(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        TransitionRequestInfo.WindowingLayerChange windowingLayerChange;
        ActivityManager.RunningTaskInfo triggerTask = transitionRequestInfo.getTriggerTask();
        if (triggerTask == null || (windowingLayerChange = transitionRequestInfo.getWindowingLayerChange()) == null || !isNormalLayerRequest(windowingLayerChange)) {
            return null;
        }
        return this.normalAppLayerController.moveTaskToNormalLayer(iBinder, triggerTask, windowingLayerChange.getRemoteCallback());
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void logE$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOWING_LAYER;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, NormalAppLayerHandler.TAG, objArr);
            ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        public final void logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOWING_LAYER;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, NormalAppLayerHandler.TAG, objArr);
            ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        public final void logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOWING_LAYER;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, NormalAppLayerHandler.TAG, objArr);
            ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        private Companion() {
        }
    }
}
