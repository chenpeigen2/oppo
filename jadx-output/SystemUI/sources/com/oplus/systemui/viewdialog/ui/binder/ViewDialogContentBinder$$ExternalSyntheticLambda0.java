package com.oplus.systemui.viewdialog.ui.binder;

import android.view.SurfaceControlViewHost;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.viewdialog.ui.viewmodel.ViewDialogContentViewModel;
import com.oplus.sysuiinlineview.host.view.SysUiInlineSurfaceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ViewDialogContentBinder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ViewDialogContentBinder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                SysUiInlineSurfaceView sysUiInlineSurfaceView = (SysUiInlineSurfaceView) ((View) obj).findViewById(R.id.sysui_inline_surfaceview);
                if (sysUiInlineSurfaceView == null || (surfacePackage = sysUiInlineSurfaceView.getSurfacePackage()) == null) {
                    return null;
                }
                return surfacePackage.getSurfaceControl();
            default:
                ViewDialogContentBinder.INSTANCE.getClass();
                ((ViewDialogContentViewModel) obj).onDestroy();
                return Unit.INSTANCE;
        }
    }
}
