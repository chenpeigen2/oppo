package com.android.systemui.selectiontoolbar.app.ui;

import android.os.Handler;
import android.service.selectiontoolbar.SelectionToolbarRenderService;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.selectiontoolbar.WidgetInfo;
import android.widget.ImageButton;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$createOverflowButton$1 implements View.OnClickListener {
    public /* synthetic */ Object $overflowButton;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteSelectionToolbar this$0;

    public /* synthetic */ RemoteSelectionToolbar$createOverflowButton$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                RemoteSelectionToolbar remoteSelectionToolbar = this.this$0;
                if (remoteSelectionToolbar.state == 1) {
                    remoteSelectionToolbar.preparePopupContent();
                    WidgetInfo widgetInfoCreateWidgetInfo = this.this$0.createWidgetInfo();
                    SurfaceControlViewHost surfaceControlViewHost = this.this$0.surfaceControlViewHost;
                    surfaceControlViewHost.getClass();
                    RemoteSelectionToolbar remoteSelectionToolbar2 = this.this$0;
                    surfaceControlViewHost.relayout(remoteSelectionToolbar2.popupWidth, remoteSelectionToolbar2.popupHeight);
                    this.this$0.callbackWrapper.onWidgetUpdated(widgetInfoCreateWidgetInfo);
                }
                RemoteSelectionToolbar remoteSelectionToolbar3 = this.this$0;
                boolean z = remoteSelectionToolbar3.isOverflowOpen;
                ImageButton imageButton = (ImageButton) this.$overflowButton;
                if (!z) {
                    imageButton.setImageDrawable(remoteSelectionToolbar3.toArrow);
                    this.this$0.toArrow.start();
                    RemoteSelectionToolbar.access$openOverflow(this.this$0);
                    break;
                } else {
                    imageButton.setImageDrawable(remoteSelectionToolbar3.toOverflow);
                    this.this$0.toOverflow.start();
                    RemoteSelectionToolbar.access$closeOverflow(this.this$0);
                    break;
                }
            default:
                Handler handler = this.this$0.handler;
                SelectionToolbarRenderService.OnPasteActionCallback onPasteActionCallback = (SelectionToolbarRenderService.OnPasteActionCallback) this.$overflowButton;
                RemoteSelectionToolbar remoteSelectionToolbar4 = this.this$0;
                RemoteSelectionToolbar$menuItemButtonOnClickListener$1$1 remoteSelectionToolbar$menuItemButtonOnClickListener$1$1 = new RemoteSelectionToolbar$menuItemButtonOnClickListener$1$1();
                remoteSelectionToolbar$menuItemButtonOnClickListener$1$1.$v = view;
                remoteSelectionToolbar$menuItemButtonOnClickListener$1$1.$onPasteActionCallback = onPasteActionCallback;
                remoteSelectionToolbar$menuItemButtonOnClickListener$1$1.this$0 = remoteSelectionToolbar4;
                VarHandle.storeStoreFence();
                handler.post(remoteSelectionToolbar$menuItemButtonOnClickListener$1$1);
                break;
        }
    }
}
