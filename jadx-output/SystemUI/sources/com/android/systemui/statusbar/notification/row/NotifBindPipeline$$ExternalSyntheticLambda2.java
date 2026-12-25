package com.android.systemui.statusbar.notification.row;

import androidx.core.os.CancellationSignal;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotifBindPipeline$$ExternalSyntheticLambda2 implements CancellationSignal.OnCancelListener {
    public /* synthetic */ Set f$0;
    public /* synthetic */ NotifBindPipeline.BindCallback f$1;

    @Override // androidx.core.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        this.f$0.remove(this.f$1);
    }
}
