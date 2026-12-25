package com.android.systemui.media.taptotransfer.sender;

import android.media.MediaRoute2Info;
import android.view.View;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IUndoMediaTransferCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTttSenderCoordinator$getUndoButton$onClickListener$1 implements View.OnClickListener {
    public /* synthetic */ InstanceId $instanceId;
    public /* synthetic */ int $newState;
    public /* synthetic */ MediaRoute2Info $routeInfo;
    public /* synthetic */ UiEventLogger.UiEventEnum $uiEvent;
    public /* synthetic */ IUndoMediaTransferCallback $undoCallback;
    public /* synthetic */ MediaTttSenderCoordinator this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        this.this$0.uiEventLogger.logUndoClicked(this.$uiEvent, this.$instanceId);
        this.$undoCallback.onUndoTriggered();
        MediaTttSenderCoordinator.access$updateMediaTapToTransferSenderDisplay(this.this$0, this.$newState, this.$routeInfo, null);
    }
}
