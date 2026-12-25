package com.android.systemui.controls.ui;

import android.widget.BaseAdapter;
import android.widget.ListView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$showControlsView$3$2$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ ControlsUiControllerImpl$showControlsView$3$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BaseAdapter baseAdapter = ((ControlsUiControllerImpl) this.this$0).overflowMenuAdapter;
                if (baseAdapter != null) {
                    baseAdapter.notifyDataSetChanged();
                    break;
                }
                break;
            case 1:
                ListView listView = ((ControlsPopupMenu) this.this$0).getListView();
                if (listView != null) {
                    listView.requestAccessibilityFocus();
                    break;
                }
                break;
            default:
                ListView listView2 = ((ControlsPopupMenu) this.this$0).getListView();
                if (listView2 != null) {
                    listView2.requestAccessibilityFocus();
                    break;
                }
                break;
        }
    }
}
