package com.oplus.systemui.notification.row.menupanel.overlay;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.blurability.motion.BlurUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPanelView extends FrameLayout {
    private static final String TAG = "OverlayMenuPanelView";
    private final View backgroundView;
    public final boolean interceptTouches;
    public static final Companion Companion = new Companion();
    private static final COUIEaseInterpolator interpolator = new COUIEaseInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPanelView$dismissOverlay$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ Function0 $onEnd;

        @Override // java.lang.Runnable
        public final void run() {
            this.$onEnd.invoke();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPanelView$showOverlay$2, reason: invalid class name */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ int $backgroundColor;
        public /* synthetic */ BlurUtils $blurUtils;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OverlayMenuPanelView this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    BlurUtils.applyBlur$default(this.$blurUtils, this.this$0.getViewRootImpl(), (int) (this.this$0.backgroundView.getAlpha() * 300.0f), this.$backgroundColor, true, false, this.this$0.backgroundView.getAlpha(), 32);
                    break;
                default:
                    BlurUtils.applyBlur$default(this.$blurUtils, this.this$0.getViewRootImpl(), (int) (this.this$0.backgroundView.getAlpha() * 300.0f), this.$backgroundColor, true, false, this.this$0.backgroundView.getAlpha(), 32);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.overlay.OverlayMenuPanelView$showOverlay$3, reason: invalid class name and case insensitive filesystem */
    public final class C21263 implements Animator.AnimatorListener {
        public /* synthetic */ Function0 $onEnd;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OverlayMenuPanelView-->overlay show animation canceled");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OverlayMenuPanelView-->overlay show animation end");
            }
            this.$onEnd.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public OverlayMenuPanelView(Context context, boolean z) {
        super(context);
        this.interceptTouches = z;
        View view = new View(context);
        view.setAlpha(0.0f);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        this.backgroundView = view;
    }

    public final void cancelOverlayAnimation() {
        this.backgroundView.animate().cancel();
    }

    public final void dismissOverlay(int i, BlurUtils blurUtils, long j, Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(j, "dismissOverlay duration=", "OverlayMenuPanelView-->", "SystemUi--Notification");
        }
        ViewPropertyAnimator duration = this.backgroundView.animate().setInterpolator(interpolator).alpha(0.0f).setDuration(j);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.$blurUtils = blurUtils;
        anonymousClass2.this$0 = this;
        anonymousClass2.$backgroundColor = i;
        VarHandle.storeStoreFence();
        ViewPropertyAnimator updateListener = duration.setUpdateListener(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$onEnd = function0;
        VarHandle.storeStoreFence();
        updateListener.withEndAction(anonymousClass3).start();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.interceptTouches || super.onInterceptTouchEvent(motionEvent);
    }

    public final void showOverlay(int i, BlurUtils blurUtils, Function0 function0) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OverlayMenuPanelView-->showOverlay");
        }
        this.backgroundView.setBackgroundColor(i);
        ViewPropertyAnimator duration = this.backgroundView.animate().setInterpolator(interpolator).alpha(1.0f).setDuration(400L);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.$blurUtils = blurUtils;
        anonymousClass2.this$0 = this;
        anonymousClass2.$backgroundColor = i;
        VarHandle.storeStoreFence();
        ViewPropertyAnimator updateListener = duration.setUpdateListener(anonymousClass2);
        C21263 c21263 = new C21263();
        c21263.$onEnd = function0;
        VarHandle.storeStoreFence();
        updateListener.setListener(c21263).start();
    }
}
