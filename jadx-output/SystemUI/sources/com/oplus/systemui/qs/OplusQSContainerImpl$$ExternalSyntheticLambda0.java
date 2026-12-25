package com.oplus.systemui.qs;

import android.os.Trace;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.qs.deprecated.QSPanel;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSContainerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OplusQSContainerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQSContainerImpl oplusQSContainerImpl = this.f$0;
        int i = OplusQSContainerImpl.$r8$clinit;
        Trace.traceBegin(8L, "dispatchConfigurationChanged");
        int iDiffPublicOnly = oplusQSContainerImpl.mInflateConfiguration.diffPublicOnly(oplusQSContainerImpl.getResources().getConfiguration());
        QSPanel.QSTileLayout qSTileLayout = oplusQSContainerImpl.mQSPanel.mTileLayout;
        boolean zNeedUpdateResources = qSTileLayout != null ? qSTileLayout.needUpdateResources() : false;
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, "OplusQSContainerImpl", KeyguardLogger$$ExternalSyntheticOutline0.m("mDispatchConfigRunnable diff= ", iDiffPublicOnly, ", needUpdateResources = ", ", mIsMediaModeChangeInDiffConfig=", zNeedUpdateResources), oplusQSContainerImpl.mIsMediaModeChangeInDiffConfig);
        if (oplusQSContainerImpl.mIsMediaModeChangeInDiffConfig || iDiffPublicOnly != 0 || zNeedUpdateResources) {
            OplusNotificationLogger.logMediaPanel("OplusQSContainerImpl", "dispatchConfigurationChangedRun: diff=" + iDiffPublicOnly);
            oplusQSContainerImpl.dispatchConfigurationChanged(oplusQSContainerImpl.getResources().getConfiguration());
            oplusQSContainerImpl.mHasDispatchConfig = true;
        } else {
            QSFragmentHelper qSFragmentHelper = QSFragmentHelper.getInstance();
            LogUtil.i(LogUtil.TAG_QS, "QSFragmentHelper", "QSFragmentHelper mLastAccentColorConfigChanged=" + qSFragmentHelper.mLastAccentColorConfigChanged + ", mLastActiveColor= " + Integer.toHexString(qSFragmentHelper.mLastActiveColor));
            if (qSFragmentHelper.mLastAccentColorConfigChanged) {
                qSFragmentHelper.mLastAccentColorConfigChanged = false;
                OplusNotificationLogger.logMediaPanel("OplusQSContainerImpl", "dispatchConfigurationChangedRun: diff=" + iDiffPublicOnly);
                oplusQSContainerImpl.dispatchConfigurationChanged(oplusQSContainerImpl.getResources().getConfiguration());
                oplusQSContainerImpl.mHasDispatchConfig = true;
            }
        }
        Trace.traceEnd(8L);
    }
}
