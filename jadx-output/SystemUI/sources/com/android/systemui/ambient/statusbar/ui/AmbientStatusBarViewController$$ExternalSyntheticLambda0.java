package com.android.systemui.ambient.statusbar.ui;

import android.content.res.Resources;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AmbientStatusBarViewController f$0;

    public /* synthetic */ AmbientStatusBarViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                obj.getClass();
                throw new ClassCastException();
            case 1:
                this.f$0.updateWifiUnavailableStatusIcon(((WifiNetworkModel) obj) instanceof WifiNetworkModel.Active);
                return;
            case 2:
                AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
                ambientStatusBarViewController.mCommunalVisible = ((Boolean) obj).booleanValue();
                ambientStatusBarViewController.updateVisibility$7();
                return;
            default:
                obj.getClass();
                throw new ClassCastException();
        }
    }
}
