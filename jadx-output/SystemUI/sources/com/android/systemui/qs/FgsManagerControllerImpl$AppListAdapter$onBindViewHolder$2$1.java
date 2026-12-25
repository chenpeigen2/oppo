package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.R;
import com.android.systemui.qs.FgsManagerControllerImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1 implements View.OnClickListener {
    public /* synthetic */ Ref$ObjectRef $runningApp;
    public /* synthetic */ FgsManagerControllerImpl.AppItemViewHolder $this_with;
    public /* synthetic */ FgsManagerControllerImpl this$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$this_with.getStopButton().setText(R.string.fgs_manager_app_item_stop_button_stopped_label);
        FgsManagerControllerImpl.access$stopPackage(this.this$0, ((FgsManagerControllerImpl.RunningApp) this.$runningApp.element).getUserId(), ((FgsManagerControllerImpl.RunningApp) this.$runningApp.element).getPackageName(), ((FgsManagerControllerImpl.RunningApp) this.$runningApp.element).getTimeStarted());
    }
}
