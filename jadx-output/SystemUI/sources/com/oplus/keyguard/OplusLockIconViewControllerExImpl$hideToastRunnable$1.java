package com.oplus.keyguard;

import android.animation.Animator;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.android.keyguard.OplusLockIconView;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.ToastPlugin;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.keyguard.OplusLockIconViewControllerExImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.toast.OplusSystemUIToast;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockIconViewControllerExImpl$hideToastRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    public /* synthetic */ OplusLockIconViewControllerExImpl$hideToastRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Animator outAnimation;
        EffectiveAnimationView lockIcon;
        ToastPlugin.Toast toast;
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ToastPlugin.Toast toast2 = this.this$0.systemUIToast;
                if (toast2 != null && (outAnimation = toast2.getOutAnimation()) != null) {
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
                    outAnimation.start();
                    outAnimation.removeListener(oplusLockIconViewControllerExImpl.outAnimationListener);
                    outAnimation.addListener(oplusLockIconViewControllerExImpl.outAnimationListener);
                    break;
                } else {
                    this.this$0.hideHint();
                    break;
                }
                break;
            case 1:
                OplusLockIconView oplusLockIconView = this.this$0.lockIconView;
                if (oplusLockIconView != null && (lockIcon = oplusLockIconView.getLockIcon()) != null) {
                    RepeatWhenAttachedKt.repeatWhenAttached$default(lockIcon, Dispatchers.getMain().getImmediate(), new OplusLockIconViewControllerExImpl$updateLockIconBackgroundShadow$1$1$1$1(this.this$0, null), 2);
                    break;
                }
                break;
            case 2:
                OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl2 = this.this$0;
                boolean z = oplusLockIconViewControllerExImpl2.isLightMode;
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                OplusLockIconViewControllerExImpl.RunnableC19781 runnableC19781 = new OplusLockIconViewControllerExImpl.RunnableC19781(i);
                runnableC19781.this$0 = oplusLockIconViewControllerExImpl2;
                runnableC19781.$isLight = z;
                VarHandle.storeStoreFence();
                companion.runOnIOThread(runnableC19781);
                this.this$0.isUpdateShadow = true;
                break;
            case 3:
                this.this$0.updateDisplaySize();
                break;
            case 4:
                this.this$0.showImmersiveToastIfNeed();
                break;
            default:
                if (!this.this$0.isSleep && (toast = this.this$0.systemUIToast) != null) {
                    OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl3 = this.this$0;
                    View view = oplusLockIconViewControllerExImpl3.toastView;
                    TextView textView = view != null ? (TextView) view.findViewById(R.id.text) : null;
                    if (textView != null) {
                        textView.setMaxLines(2);
                    }
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -2;
                    layoutParams.width = -2;
                    layoutParams.format = -3;
                    layoutParams.type = 2020;
                    layoutParams.flags = 152;
                    layoutParams.y = toast.getYOffset().intValue();
                    int absoluteGravity = Gravity.getAbsoluteGravity(toast.getGravity().intValue(), oplusLockIconViewControllerExImpl3.context.getResources().getConfiguration().getLayoutDirection());
                    layoutParams.gravity = absoluteGravity;
                    if ((absoluteGravity & 7) == 7) {
                        layoutParams.horizontalWeight = 1.0f;
                    }
                    if ((absoluteGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 112) {
                        layoutParams.verticalWeight = 1.0f;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusLockIconViewController-->showToast");
                    }
                    if (oplusLockIconViewControllerExImpl3.windowManager == null) {
                        Object systemService = oplusLockIconViewControllerExImpl3.context.getSystemService("window");
                        oplusLockIconViewControllerExImpl3.windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
                    }
                    OplusSystemUIToast oplusSystemUIToast = toast instanceof OplusSystemUIToast ? (OplusSystemUIToast) toast : null;
                    if (oplusSystemUIToast != null) {
                        oplusSystemUIToast.startInAnimation();
                    }
                    WindowManager windowManager = oplusLockIconViewControllerExImpl3.windowManager;
                    if (windowManager != null) {
                        windowManager.addView(oplusLockIconViewControllerExImpl3.toastView, layoutParams);
                    }
                    oplusLockIconViewControllerExImpl3.lastToastShowTime = System.currentTimeMillis();
                    oplusLockIconViewControllerExImpl3.mainHandler.postDelayed(oplusLockIconViewControllerExImpl3.hideToastRunnable, 2000L);
                    KeyguardUtils.Companion companion2 = KeyguardUtils.Companion;
                    companion2.setIntSpValues(oplusLockIconViewControllerExImpl3.context, "immersive_exit_tips_times", companion2.getIntSpValues(oplusLockIconViewControllerExImpl3.context, "immersive_exit_tips_times", 0) + 1);
                    break;
                }
                break;
        }
    }
}
