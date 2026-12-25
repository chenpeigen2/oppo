package com.oplus.splitscreen;

import android.view.View;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class GestureSplitScreenNotSupportActivity$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ GestureSplitScreenNotSupportActivity f$0;
    public /* synthetic */ View f$1;

    @Override // java.lang.Runnable
    public final void run() {
        GestureSplitScreenNotSupportActivity gestureSplitScreenNotSupportActivity = this.f$0;
        View view = this.f$1;
        int i = GestureSplitScreenNotSupportActivity.$r8$clinit;
        if (view != null) {
            view.setBackgroundColor(gestureSplitScreenNotSupportActivity.getResources().getColor(R.color.color_dialog_root_view_background, null));
        }
    }
}
