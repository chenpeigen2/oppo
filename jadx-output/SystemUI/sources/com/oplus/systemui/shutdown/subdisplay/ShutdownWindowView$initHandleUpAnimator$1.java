package com.oplus.systemui.shutdown.subdisplay;

import android.animation.AnimatorSet;
import android.os.RemoteException;
import android.util.Log;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialogSubDisplay;
import com.oplus.systemui.shutdown.subdisplay.ShutdownWindowView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownWindowView$initHandleUpAnimator$1 implements DynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShutdownWindowView this$0;

    public /* synthetic */ ShutdownWindowView$initHandleUpAnimator$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        ShutdownWindowView.AuthenticationListener authenticationListener;
        ShutdownWindowView.AuthenticationListener authenticationListener2;
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ShutdownWindowView.access$animateWhenToBase(this.this$0);
                break;
            case 1:
                ShutdownWindowView shutdownWindowView = this.this$0;
                ShutdownWindowView shutdownWindowView2 = ((ShutdownWindowView$onRebootListener$1) shutdownWindowView.onRebootListener).this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
                    Log.d("SystemUi--GlobalActions", "ShutdownWindowView-->onReboot");
                }
                try {
                    ShutdownWindowView$onRebootListener$1$onReboot$action$1 shutdownWindowView$onRebootListener$1$onReboot$action$1 = new ShutdownWindowView$onRebootListener$1$onReboot$action$1(0);
                    shutdownWindowView$onRebootListener$1$onReboot$action$1.this$0 = shutdownWindowView2;
                    VarHandle.storeStoreFence();
                    new ShutdownWindowView$onRebootListener$1$onReboot$action$1(i).this$0 = shutdownWindowView2;
                    VarHandle.storeStoreFence();
                    if (shutdownWindowView2.subDisplayAuthListener == null || ((authenticationListener = shutdownWindowView2.subDisplayAuthListener) != null && (!((OplusGlobalActionsDialogSubDisplay.AnonymousClass2) authenticationListener).handleAuthentication(shutdownWindowView$onRebootListener$1$onReboot$action$1, r6)))) {
                        shutdownWindowView$onRebootListener$1$onReboot$action$1.run();
                    }
                } catch (RemoteException e) {
                    Log.e(ShutdownWindowView.TAG, "reboot occur error:" + e.getMessage());
                }
                AnimatorSet animatorSet = shutdownWindowView.shutdownAnimator;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            default:
                ShutdownWindowView shutdownWindowView3 = this.this$0;
                ShutdownWindowView shutdownWindowView4 = ((ShutdownWindowView$onRebootListener$1) shutdownWindowView3.onShutdownListener).this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
                    Log.d("SystemUi--GlobalActions", "ShutdownWindowView-->onShutdown");
                }
                try {
                    ShutdownWindowView$onRebootListener$1$onReboot$action$1 shutdownWindowView$onRebootListener$1$onReboot$action$12 = new ShutdownWindowView$onRebootListener$1$onReboot$action$1(2);
                    shutdownWindowView$onRebootListener$1$onReboot$action$12.this$0 = shutdownWindowView4;
                    VarHandle.storeStoreFence();
                    new ShutdownWindowView$onRebootListener$1$onReboot$action$1(3).this$0 = shutdownWindowView4;
                    VarHandle.storeStoreFence();
                    if (shutdownWindowView4.subDisplayAuthListener == null || ((authenticationListener2 = shutdownWindowView4.subDisplayAuthListener) != null && (!((OplusGlobalActionsDialogSubDisplay.AnonymousClass2) authenticationListener2).handleAuthentication(shutdownWindowView$onRebootListener$1$onReboot$action$12, r6)))) {
                        shutdownWindowView$onRebootListener$1$onReboot$action$12.run();
                    }
                } catch (RemoteException e2) {
                    Log.e(ShutdownWindowView.TAG, "shutdown occur error:" + e2.getMessage());
                }
                AnimatorSet animatorSet2 = shutdownWindowView3.shutdownAnimator;
                if (animatorSet2 != null) {
                    animatorSet2.start();
                    break;
                }
                break;
        }
    }
}
