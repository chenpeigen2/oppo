package com.android.wm.shell.pip2.tv;

import android.content.Context;
import android.graphics.Rect;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipScheduler {
    private static final String TAG = "TvPipScheduler";
    private final Context mContext;
    private final ShellExecutor mMainExecutor;
    private final PipTransitionController mPipTransitionController;
    private final PipTransitionState mPipTransitionState;
    private final TvPipBoundsState mTvPipBoundsState;

    public TvPipScheduler(Context context, PipTransitionState pipTransitionState, PipTransitionController pipTransitionController, TvPipBoundsState tvPipBoundsState, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mPipTransitionState = pipTransitionState;
        this.mPipTransitionController = pipTransitionController;
        this.mTvPipBoundsState = tvPipBoundsState;
        this.mMainExecutor = shellExecutor;
    }

    private WindowContainerTransaction getExitPipViaExpandTransaction() {
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        if (pipTaskToken == null) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(pipTaskToken, (Rect) null);
        windowContainerTransaction.setWindowingMode(pipTaskToken, 0);
        return windowContainerTransaction;
    }

    private WindowContainerTransaction getRemovePipTransaction() {
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        if (pipTaskToken == null) {
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(pipTaskToken, (Rect) null);
        windowContainerTransaction.setWindowingMode(pipTaskToken, 0);
        windowContainerTransaction.reorder(pipTaskToken, false);
        return windowContainerTransaction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleExitPipViaExpand$1(boolean z) {
        if (this.mPipTransitionState.isInPip()) {
            this.mPipTransitionController.startExpandTransition(getExitPipViaExpandTransaction(), false, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleRemovePip$0(boolean z) {
        if (this.mPipTransitionState.isInPip()) {
            this.mPipTransitionController.startRemoveTransition(getRemovePipTransaction(), z);
        }
    }

    public void scheduleAnimateResizePip(Rect rect, int i) {
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1559488092513845057L, 0L, TAG);
        }
        if (pipTaskToken == null || !this.mPipTransitionState.isInPip()) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(pipTaskToken, rect);
        windowContainerTransaction.setCanDropDuringDisplayChange(true);
        this.mPipTransitionController.startPipBoundsChangeTransition(windowContainerTransaction, i);
    }

    public void scheduleExitPipViaExpand(boolean z) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -26758534614271886L, 0L, TAG);
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        TvPipScheduler$$ExternalSyntheticLambda0 tvPipScheduler$$ExternalSyntheticLambda0 = new TvPipScheduler$$ExternalSyntheticLambda0(i);
        tvPipScheduler$$ExternalSyntheticLambda0.f$0 = this;
        tvPipScheduler$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(tvPipScheduler$$ExternalSyntheticLambda0);
    }

    public void scheduleRemovePip(boolean z) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1734076251735211099L, 0L, TAG);
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        TvPipScheduler$$ExternalSyntheticLambda0 tvPipScheduler$$ExternalSyntheticLambda0 = new TvPipScheduler$$ExternalSyntheticLambda0(0);
        tvPipScheduler$$ExternalSyntheticLambda0.f$0 = this;
        tvPipScheduler$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        shellExecutor.execute(tvPipScheduler$$ExternalSyntheticLambda0);
    }
}
