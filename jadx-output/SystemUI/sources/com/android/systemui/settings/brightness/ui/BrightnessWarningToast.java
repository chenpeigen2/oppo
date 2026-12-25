package com.android.systemui.settings.brightness.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.android.systemui.toast.SystemUIToast;
import com.android.systemui.toast.ToastFactory;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BrightnessWarningToast {
    public static final Companion Companion = new Companion();
    private final ToastFactory toastFactory;
    private View toastView;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.settings.brightness.ui.BrightnessWarningToast$show$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SystemUIToast $systemUIToast;
        public /* synthetic */ BrightnessWarningToast this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Animator outAnimation = this.$systemUIToast.getOutAnimation();
            if (outAnimation != null) {
                outAnimation.start();
                final BrightnessWarningToast brightnessWarningToast = this.this$0;
                outAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.settings.brightness.ui.BrightnessWarningToast.show.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (brightnessWarningToast.isToastActive()) {
                            brightnessWarningToast.windowManager.removeViewImmediate(brightnessWarningToast.toastView);
                        }
                        brightnessWarningToast.toastView = null;
                    }
                });
            }
        }
    }

    public BrightnessWarningToast(ToastFactory toastFactory, WindowManager windowManager) {
        this.toastFactory = toastFactory;
        this.windowManager = windowManager;
    }

    public final boolean isToastActive() {
        View view = this.toastView;
        return view != null && view.isAttachedToWindow();
    }

    public final void show(Context context, int i) {
        if (isToastActive()) {
            return;
        }
        Resources resources = context.getResources();
        SystemUIToast systemUIToastCreateToast = this.toastFactory.createToast(context, context, resources.getString(i), context.getPackageName(), context.getUserId(), resources.getConfiguration().orientation);
        this.toastView = systemUIToastCreateToast.getView();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.setTitle("Brightness warning toast");
        layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT;
        layoutParams.flags = 152;
        layoutParams.y = systemUIToastCreateToast.getYOffset().intValue();
        int absoluteGravity = Gravity.getAbsoluteGravity(systemUIToastCreateToast.getGravity().intValue(), resources.getConfiguration().getLayoutDirection());
        layoutParams.gravity = absoluteGravity;
        if ((absoluteGravity & 7) == 7) {
            layoutParams.horizontalWeight = 1.0f;
        }
        if ((absoluteGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 112) {
            layoutParams.verticalWeight = 1.0f;
        }
        this.windowManager.addView(this.toastView, layoutParams);
        Animator inAnimation = systemUIToastCreateToast.getInAnimation();
        if (inAnimation != null) {
            inAnimation.start();
        }
        View view = this.toastView;
        if (view != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$systemUIToast = systemUIToastCreateToast;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            view.postDelayed(anonymousClass1, 3000L);
        }
    }
}
