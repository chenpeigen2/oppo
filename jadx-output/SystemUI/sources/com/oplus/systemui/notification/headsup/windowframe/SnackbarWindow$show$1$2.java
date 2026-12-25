package com.oplus.systemui.notification.headsup.windowframe;

import android.graphics.Region;
import android.os.RemoteException;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.IWindow;
import android.view.IWindowSession;
import android.view.View;
import android.view.WindowManagerGlobal;
import android.widget.FrameLayout;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SnackbarWindow$show$1$2 implements View.OnLayoutChangeListener {
    public /* synthetic */ COUISnackBar $this_apply;
    public /* synthetic */ FrameLayout $windowView;
    public /* synthetic */ SnackbarWindow this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        FrameLayout frameLayout = this.$windowView;
        COUISnackBar cOUISnackBar = this.$this_apply;
        try {
            Region region = new Region(frameLayout.getLeft(), frameLayout.getTop(), frameLayout.getRight(), frameLayout.getBottom());
            Region region2 = new Region(cOUISnackBar.getLeft(), cOUISnackBar.getTop(), cOUISnackBar.getRight(), cOUISnackBar.getBottom());
            region.op(region2, Region.Op.DIFFERENCE);
            IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "SnackbarWindow", "notifySizeOrLocationChanged:" + cOUISnackBar.getLeft() + ", " + cOUISnackBar.getTop() + ", " + cOUISnackBar.getRight() + ", " + cOUISnackBar.getBottom(), null, 8);
            StringBuilder sb = new StringBuilder("setTouchExclusionRegion:");
            sb.append(region2);
            Trace.traceBegin(8L, sb.toString());
            windowSession.updateTapExcludeRegion(IWindow.Stub.asInterface(cOUISnackBar.getWindowToken()), region);
            Trace.traceEnd(8L);
        } catch (RemoteException e) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "SnackbarWindow", FileProvider$$ExternalSyntheticOutline0.m("setTouchExclusionRegion:", e.getMessage()), null, 8);
        }
    }
}
