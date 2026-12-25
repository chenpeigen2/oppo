package com.oplus.systemui.notification.blur;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.oplusos.systemui.common.blurability.DebugTool;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewBlurManager$notifTracker$1 implements OnBeforeRenderListListener {
    public /* synthetic */ ViewBlurManager this$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList(List list) {
        ViewBlurManager viewBlurManager = this.this$0;
        viewBlurManager.entries = list;
        LogBuffer logBuffer = DebugTool.INSTANCE.getLogBuffer();
        if (logBuffer != null) {
            logBuffer.log("ViewBlurManager", LogLevel.DEBUG, KeyguardLogger$$ExternalSyntheticOutline0.m("onBeforeRenderList isOnKeyGuard=", ViewBlurManager.isOnKeyGuard$default(viewBlurManager), ",entries.size=", list.size()), (Throwable) null);
        }
        if (Intrinsics.areEqual(ViewBlurProxy.BlurType.BlurTypeStatic.INSTANCE, viewBlurManager.decideBlurType()) && viewBlurManager.statusBarStateController.getState() == 2) {
            ViewBlurManager.access$delaySetStaticBlur(viewBlurManager);
        } else {
            viewBlurManager.updateRowsBlur();
        }
    }
}
