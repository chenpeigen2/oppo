package com.oplus.systemui.shade;

import android.content.Context;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.SeparateModeHelper;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelChildAppearAnimationManagerImpl implements NotificationPanelChildAppearAnimationManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationPanelChildAppearAnimationManager";
    public final boolean forbidDelayWhenInterrupt;
    private final Lazy panelAnimationEx$delegate = LazyKt__LazyJVMKt.lazy(new NotificationPanelChildAppearAnimationManagerImpl$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManagerImpl$hide$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ View $view;
        public /* synthetic */ NotificationPanelChildAppearAnimationManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUISpringAnimation hideAnimation = NotificationPanelChildAppearAnimationManagerImpl.getHideAnimation(this.$view);
            if (hideAnimation != null) {
                hideAnimation.animateToFinalPosition(1.0f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManagerImpl$show$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC22481 implements Runnable {
        public /* synthetic */ boolean $isFirst;
        public /* synthetic */ View $view;
        public /* synthetic */ NotificationPanelChildAppearAnimationManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUISpringAnimation showAnimation = NotificationPanelChildAppearAnimationManagerImpl.getShowAnimation(this.$view);
            if (showAnimation == null || !showAnimation.mRunning) {
                if (this.$isFirst) {
                    NotificationPanelChildAppearAnimationManagerImpl.access$startStatusBarElementShow(this.this$0, this.$view.getContext());
                }
                COUISpringAnimation showAnimation2 = NotificationPanelChildAppearAnimationManagerImpl.getShowAnimation(this.$view);
                if (showAnimation2 != null) {
                    showAnimation2.animateToFinalPosition(1.0f);
                }
            }
        }
    }

    public NotificationPanelChildAppearAnimationManagerImpl(boolean z) {
        this.forbidDelayWhenInterrupt = z;
    }

    public static final void access$startStatusBarElementShow(NotificationPanelChildAppearAnimationManagerImpl notificationPanelChildAppearAnimationManagerImpl, Context context) {
        if (notificationPanelChildAppearAnimationManagerImpl.getPanelAnimationEx().isStarPullDown()) {
            SeparateModeHelper separateModeHelper = SeparateModeHelper.INSTANCE;
            JankUtils.gfxSceneBegin(context, separateModeHelper.getSeparateMode() ? 6 : 1, separateModeHelper.getSeparateMode() ? JankUtils.PULL_DOWN_SEPARATE_NOTIFICATION_DESC : JankUtils.PULL_DOWN_STATUS_BAR_DESC, 0L, 4L, false);
        }
    }

    public static void cancelAllAnimation(View view) {
        COUISpringAnimation hideAnimation = getHideAnimation(view);
        if (hideAnimation != null) {
            hideAnimation.cancel();
        }
        view.setTag(R.id.tag_notification_hide_animation, null);
        COUISpringAnimation showAnimation = getShowAnimation(view);
        if (showAnimation != null) {
            showAnimation.cancel();
        }
        view.setTag(R.id.tag_notification_show_animation, null);
    }

    public static COUISpringAnimation getHideAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_hide_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    private final PanelAnimationEx getPanelAnimationEx() {
        return (PanelAnimationEx) this.panelAnimationEx$delegate.getValue();
    }

    public static COUISpringAnimation getShowAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_show_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    public final COUISpringAnimation animateTo(View view, boolean z, int i, float f, Function1 function1, Function2 function2) {
        Pair pair = (Pair) function1.invoke(view);
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        float f2 = z ? 1.0f : 0.0f;
        float f3 = z ? 1.0f : 0.8f;
        if (fFloatValue == f2 && fFloatValue2 == f3) {
            return null;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        float fMin = Math.min(1.0f, Math.max(0.0f, Math.abs(f) / 12000.0f));
        float f4 = (3.0f - (2.0f * fMin)) * fMin * fMin;
        float f5 = ((i * 0.01f) + (z ? 0.2f : 0.15f)) - (0.1f * f4);
        float f6 = (0.2f * f4) + 0.0f;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("[animateTo] isShow=", i, ", delayIndex=", " finalResponse=", z);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f5, ", finalBounce=", f6, " endMotionVel=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, " s=", f4, ", ");
        sbM.append(view);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(1.0f).setBounce(f6).setResponse(f5));
        cOUISpringAnimation.setMinimumVisibleChange(0.001f);
        cOUISpringAnimation.setStartValue(0.0f);
        NotificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1 notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1 = new NotificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1();
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1.$startAlpha = fFloatValue;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1.$endAlpha = f2;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1.$startScale = fFloatValue2;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1.$endScale = f3;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1.$update = function2;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1.this$0 = this;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1.$view = view;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1);
        NotificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2 notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2 = new NotificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2();
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2.$isShow = z;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2.$view = view;
        notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(notificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2);
        return cOUISpringAnimation;
    }

    @Override // com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager
    public void cancelViewAnimation(View view, boolean z, String str) {
        StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("cancelViewAnimation, isShowAnimation: ", ", reason: ", str, z, ", ");
        sbM.append(view);
        sbM.append(" ");
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        if (z) {
            COUISpringAnimation showAnimation = getShowAnimation(view);
            if (showAnimation != null) {
                showAnimation.cancel();
            }
            view.setTag(R.id.tag_notification_show_animation, null);
            return;
        }
        COUISpringAnimation hideAnimation = getHideAnimation(view);
        if (hideAnimation != null) {
            hideAnimation.cancel();
        }
        view.setTag(R.id.tag_notification_hide_animation, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    @Override // com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void hide(android.view.View r10, boolean r11, long r12, int r14, float r15, kotlin.jvm.functions.Function1 r16, kotlin.jvm.functions.Function2 r17) {
        /*
            r9 = this;
            if (r11 == 0) goto L5d
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r11 = getHideAnimation(r10)
            if (r11 == 0) goto L9
            goto L5c
        L9:
            boolean r11 = r9.forbidDelayWhenInterrupt
            r0 = 0
            if (r11 == 0) goto L1a
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r11 = getShowAnimation(r10)
            if (r11 == 0) goto L1a
            boolean r11 = r11.mRunning
            r1 = 1
            if (r11 != r1) goto L1a
            goto L1b
        L1a:
            r1 = r0
        L1b:
            com.android.systemui.util.SeparateModeHelper r11 = com.android.systemui.util.SeparateModeHelper.INSTANCE
            boolean r11 = r11.getSeparateMode()
            r2 = 0
            if (r11 != 0) goto L2a
            if (r1 == 0) goto L28
            goto L2a
        L28:
            r7 = r12
            goto L2b
        L2a:
            r7 = r2
        L2b:
            int r11 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r11 != 0) goto L31
            r3 = r14
            goto L32
        L31:
            r3 = r0
        L32:
            cancelAllAnimation(r10)
            r2 = 0
            r0 = r9
            r1 = r10
            r4 = r15
            r5 = r16
            r6 = r17
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r11 = r0.animateTo(r1, r2, r3, r4, r5, r6)
            r12 = 2131365577(0x7f0a0ec9, float:1.8351023E38)
            r10.setTag(r12, r11)
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r11 = getHideAnimation(r10)
            if (r11 == 0) goto L5c
            com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManagerImpl$hide$1 r11 = new com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManagerImpl$hide$1
            r11.<init>()
            r11.this$0 = r9
            r11.$view = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.postDelayed(r11, r7)
        L5c:
            return
        L5d:
            r6 = r17
            cancelAllAnimation(r10)
            r9 = 1061997773(0x3f4ccccd, float:0.8)
            r11 = 0
            if (r6 != 0) goto L72
            r10.setScaleX(r9)
            r10.setScaleY(r9)
            r10.setTransitionAlpha(r11)
            return
        L72:
            java.lang.Float r10 = java.lang.Float.valueOf(r11)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r6.invoke(r10, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManagerImpl.hide(android.view.View, boolean, long, int, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2):void");
    }

    @Override // com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager
    public void show(View view, boolean z, long j, int i, boolean z2, float f, Function1 function1, Function2 function2) {
        COUISpringAnimation hideAnimation;
        Float fValueOf = Float.valueOf(1.0f);
        if (!z) {
            cancelAllAnimation(view);
            if (function2 != null) {
                function2.invoke(fValueOf, fValueOf);
                return;
            }
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setTransitionAlpha(1.0f);
            return;
        }
        if (getShowAnimation(view) != null) {
            return;
        }
        long j2 = (this.forbidDelayWhenInterrupt && (hideAnimation = getHideAnimation(view)) != null && hideAnimation.mRunning) ? 0L : j;
        if (j != 0) {
            i = 0;
        }
        int i2 = i;
        cancelAllAnimation(view);
        view.setTag(R.id.tag_notification_show_animation, animateTo(view, true, i2, f, function1, function2));
        if (getShowAnimation(view) != null) {
            RunnableC22481 runnableC22481 = new RunnableC22481();
            runnableC22481.this$0 = this;
            runnableC22481.$view = view;
            runnableC22481.$isFirst = z2;
            VarHandle.storeStoreFence();
            view.postDelayed(runnableC22481, j2);
        }
    }
}
