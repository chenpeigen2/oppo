package com.android.systemui.display.ui.viewmodel;

import android.view.View;
import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConnectingDisplayViewModel$showConnectionDialog$delegate$2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$BooleanRef $saveChoice;
    public /* synthetic */ ConnectedDisplayInteractor.PendingDisplay $this_showConnectionDialog;
    public /* synthetic */ ConnectingDisplayViewModel this$0;

    public /* synthetic */ ConnectingDisplayViewModel$showConnectionDialog$delegate$2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ConnectingDisplayViewModel.access$enableFor(this.this$0, this.$this_showConnectionDialog, ExternalDisplayConnectionType.DESKTOP, this.$saveChoice.element);
                this.this$0.handleA11y(true);
                break;
            default:
                ConnectingDisplayViewModel.access$enableFor(this.this$0, this.$this_showConnectionDialog, ExternalDisplayConnectionType.MIRROR, this.$saveChoice.element);
                break;
        }
    }
}
