package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.MathUtils;
import android.view.animation.PathInterpolator;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SplitShadeLockScreenOverScroller implements LockScreenShadeOverScroller {
    public static final Companion Companion = new Companion();
    private static final PathInterpolator RELEASE_OVER_SCROLL_INTERPOLATOR = new PathInterpolator(0.17f, 0.0f, 0.0f, 1.0f);
    private final Context context;
    public float expansionDragDownAmount;
    public int maxOverScrollAmount;
    private final Function0 nsslControllerProvider;
    public int previousOverscrollAmount;
    private final Function0 qSProvider;
    private Animator releaseOverScrollAnimator;
    public long releaseOverScrollDuration;
    private final Lazy scrimController;
    private final SysuiStatusBarStateController statusBarStateController;
    public int transitionToFullShadeDistance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.SplitShadeLockScreenOverScroller$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ SplitShadeLockScreenOverScroller this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            SplitShadeLockScreenOverScroller splitShadeLockScreenOverScroller = this.this$0;
            Companion companion = SplitShadeLockScreenOverScroller.Companion;
            splitShadeLockScreenOverScroller.updateResources$1();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.SplitShadeLockScreenOverScroller$2, reason: invalid class name */
    public final class AnonymousClass2 implements Dumpable {
        public /* synthetic */ SplitShadeLockScreenOverScroller this$0;

        @Override // com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            SplitShadeLockScreenOverScroller splitShadeLockScreenOverScroller = this.this$0;
            int i = splitShadeLockScreenOverScroller.transitionToFullShadeDistance;
            int i2 = splitShadeLockScreenOverScroller.maxOverScrollAmount;
            long j = splitShadeLockScreenOverScroller.releaseOverScrollDuration;
            int i3 = splitShadeLockScreenOverScroller.previousOverscrollAmount;
            float expansionDragDownAmount = splitShadeLockScreenOverScroller.getExpansionDragDownAmount();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("\n            SplitShadeLockScreenOverScroller:\n                Resources:\n                    transitionToFullShadeDistance: ", i, i2, "\n                    maxOverScrollAmount: ", "\n                    releaseOverScrollDuration: ");
            sbM.append(j);
            sbM.append("\n                State:\n                    previousOverscrollAmount: ");
            sbM.append(i3);
            sbM.append("\n                    expansionDragDownAmount: ");
            sbM.append(expansionDragDownAmount);
            sbM.append("\n            ");
            printWriter.println(StringsKt__IndentKt.trimIndent(sbM.toString()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SplitShadeLockScreenOverScroller create(Function0 function0, Function0 function02);
    }

    public SplitShadeLockScreenOverScroller(ConfigurationController configurationController, DumpManager dumpManager, Context context, Lazy lazy, SysuiStatusBarStateController sysuiStatusBarStateController, Function0 function0, Function0 function02) {
        this.context = context;
        this.scrimController = lazy;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.qSProvider = function0;
        this.nsslControllerProvider = function02;
        updateResources$1();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerCriticalDumpable("SplitShadeLockscreenOverScroller", anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationStackScrollLayoutController getNsslController() {
        return (NotificationStackScrollLayoutController) this.nsslControllerProvider.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QS getQS() {
        return (QS) this.qSProvider.invoke();
    }

    @VisibleForTesting
    public final void finishAnimations$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        Animator animator = this.releaseOverScrollAnimator;
        if (animator != null) {
            animator.end();
        }
        this.releaseOverScrollAnimator = null;
    }

    @Override // com.android.systemui.statusbar.LockScreenShadeOverScroller
    public float getExpansionDragDownAmount() {
        return this.expansionDragDownAmount;
    }

    @Override // com.android.systemui.statusbar.LockScreenShadeOverScroller
    public void setExpansionDragDownAmount(float f) {
        int i;
        if (this.expansionDragDownAmount == f) {
            return;
        }
        this.expansionDragDownAmount = f;
        if (this.statusBarStateController.getState() == 1) {
            float height = getNsslController().getHeight();
            int overshootInterpolation = (int) (Interpolators.getOvershootInterpolation(MathUtils.saturate(f / height), this.transitionToFullShadeDistance / height) * this.maxOverScrollAmount);
            QS qs = getQS();
            if (qs != null) {
                qs.setOverScrollAmount(overshootInterpolation);
            }
            ((ScrimController) this.scrimController.get()).setNotificationsOverScrollAmount(overshootInterpolation);
            getNsslController().setOverScrollAmount(overshootInterpolation);
            this.previousOverscrollAmount = overshootInterpolation;
            return;
        }
        if (this.statusBarStateController.getState() == 1 || (i = this.previousOverscrollAmount) == 0) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 0);
        SplitShadeLockScreenOverScroller$releaseOverScroll$1 splitShadeLockScreenOverScroller$releaseOverScroll$1 = new SplitShadeLockScreenOverScroller$releaseOverScroll$1();
        splitShadeLockScreenOverScroller$releaseOverScroll$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(splitShadeLockScreenOverScroller$releaseOverScroll$1);
        valueAnimatorOfInt.setInterpolator(RELEASE_OVER_SCROLL_INTERPOLATOR);
        valueAnimatorOfInt.setDuration(this.releaseOverScrollDuration);
        valueAnimatorOfInt.start();
        this.releaseOverScrollAnimator = valueAnimatorOfInt;
        this.previousOverscrollAmount = 0;
    }

    public final void updateResources$1() {
        Resources resources = this.context.getResources();
        this.transitionToFullShadeDistance = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_full_transition_distance);
        this.maxOverScrollAmount = resources.getDimensionPixelSize(R.dimen.lockscreen_shade_max_over_scroll_amount);
        this.releaseOverScrollDuration = resources.getInteger(R.integer.lockscreen_shade_over_scroll_release_duration);
    }
}
