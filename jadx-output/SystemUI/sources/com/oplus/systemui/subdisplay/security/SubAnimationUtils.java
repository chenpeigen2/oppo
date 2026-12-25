package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.android.systemui.statusbar.BlurUtils;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubAnimationUtils {
    private static final String TAG = "SubAnimationUtils";
    public static final SubAnimationUtils INSTANCE = new SubAnimationUtils();
    private static final Lazy blurUtils$delegate = LazyKt__LazyJVMKt.lazy(new SubAnimationUtils$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubAnimationUtils$animatorAlpha$1, reason: invalid class name */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public /* synthetic */ float $from;
        public /* synthetic */ Function0 $onCompleted;
        public /* synthetic */ float $to;
        public /* synthetic */ View $view;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.$view.setAlpha(this.$to);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.$view.setAlpha(this.$to);
            Function0 function0 = this.$onCompleted;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.$view.setAlpha(this.$from);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubAnimationUtils$bgAndLockViewAnimationExit$1, reason: invalid class name and case insensitive filesystem */
    public final class C22911 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ View $containerView;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ C22911(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    SubAnimationUtils.access$motionBlur(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.$containerView);
                    int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                    Drawable background = this.$containerView.getBackground();
                    if (background != null) {
                        background.setAlpha(iFloatValue);
                        break;
                    }
                    break;
                default:
                    SubAnimationUtils.access$motionBlur(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.$containerView);
                    int iFloatValue2 = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                    Drawable background2 = this.$containerView.getBackground();
                    if (background2 != null) {
                        background2.setAlpha(iFloatValue2);
                        break;
                    }
                    break;
            }
        }
    }

    public static final void access$motionBlur(float f, View view) {
        SubAnimationUtils$motionBlur$1 subAnimationUtils$motionBlur$1 = new SubAnimationUtils$motionBlur$1();
        subAnimationUtils$motionBlur$1.$fraction = f;
        subAnimationUtils$motionBlur$1.$targetView = view;
        VarHandle.storeStoreFence();
        view.post(subAnimationUtils$motionBlur$1);
    }

    public static final ObjectAnimator animationTranY(View view, float f, float f2, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new COUIMoveEaseInterpolator());
        return objectAnimatorOfFloat;
    }

    public static final ObjectAnimator animatorAlpha(View view, float f, float f2, long j, Function0 function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new COUIMoveEaseInterpolator());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$view = view;
        anonymousClass1.$to = f2;
        anonymousClass1.$onCompleted = function0;
        anonymousClass1.$from = f;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat.addListener(anonymousClass1);
        return objectAnimatorOfFloat;
    }

    public static final Animator bgAndLockViewAnimationEnter(View view, View view2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        C22911 c22911 = new C22911(1);
        c22911.$containerView = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(c22911);
        valueAnimatorOfFloat.addListener(new AnonymousClass2(view, 0));
        valueAnimatorOfFloat.setInterpolator(new COUIMoveEaseInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animatorAlpha(view2, 0.0f, 1.0f, 300L, null), valueAnimatorOfFloat);
        return animatorSet;
    }

    public static final Animator bgAndLockViewAnimationExit(View view, View view2, long j, Function0 function0) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        C22911 c22911 = new C22911(0);
        c22911.$containerView = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(c22911);
        valueAnimatorOfFloat.addListener(new AnonymousClass3(view, function0, 1));
        valueAnimatorOfFloat.setInterpolator(new COUIMoveEaseInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setStartDelay(j);
        ObjectAnimator objectAnimatorAnimatorAlpha = animatorAlpha(view2, 1.0f, 0.0f, 300L, null);
        objectAnimatorAnimatorAlpha.setStartDelay(j);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorAnimatorAlpha, valueAnimatorOfFloat);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BlurUtils getBlurUtils() {
        return (BlurUtils) blurUtils$delegate.getValue();
    }

    public static final Animator keyguardNumViewEnterAnim(View view, SubNumericKeyboardWidget subNumericKeyboardWidget, View view2, View view3, Function0 function0) {
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet enterAnim = subNumericKeyboardWidget.getEnterAnim();
        enterAnim.setStartDelay(16L);
        animatorSet.playTogether(animationTranY(view2, 37.0f, 0.0f, 400L), animatorAlpha(view2, 0.0f, 1.0f, 400L, null), animationTranY(view3, 37.0f, 0.0f, 400L), animatorAlpha(view3, 0.0f, 1.0f, 400L, null), enterAnim);
        animatorSet.addListener(new AnonymousClass3(view, function0, 2));
        return animatorSet;
    }

    public static final Animator keyguardNumViewExitAnim(boolean z, View view, SubNumericKeyboardWidget subNumericKeyboardWidget, View view2, View view3) {
        AnimatorSet animatorSet = new AnimatorSet();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(view, 1);
        if (!z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "SubAnimationUtils-->animationExit lock");
            }
            animatorSet.playTogether(animatorAlpha(view, 1.0f, 0.0f, 400L, null), animationTranY(view, 0.0f, 37.0f, 400L));
            animatorSet.addListener(anonymousClass2);
            return animatorSet;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "SubAnimationUtils-->animationExit isUnlock");
        }
        AnimatorSet exitAnim = subNumericKeyboardWidget.getExitAnim();
        exitAnim.setStartDelay(16L);
        animatorSet.playTogether(animationTranY(view2, 0.0f, -37.0f, 400L), animatorAlpha(view2, 1.0f, 0.0f, 400L, null), animationTranY(view3, 0.0f, -37.0f, 400L), animatorAlpha(view3, 1.0f, 0.0f, 400L, null), exitAnim);
        animatorSet.addListener(anonymousClass2);
        return animatorSet;
    }

    public static final Animator keyguardPatternViewEnterAnim(final View view, SubCOUILockPatternView subCOUILockPatternView, View view2, final View view3, final Function0 function0) {
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet enterAnim = subCOUILockPatternView.getEnterAnim();
        enterAnim.setStartDelay(16L);
        ObjectAnimator objectAnimatorAnimationTranY = animationTranY(view3, 37.0f, 0.0f, 400L);
        objectAnimatorAnimationTranY.setStartDelay(64L);
        ObjectAnimator objectAnimatorAnimatorAlpha = animatorAlpha(view3, 0.0f, 1.0f, 400L, null);
        objectAnimatorAnimatorAlpha.setStartDelay(64L);
        animatorSet.playTogether(animationTranY(view2, 37.0f, 0.0f, 400L), animatorAlpha(view2, 0.0f, 1.0f, 400L, null), enterAnim, objectAnimatorAnimationTranY, objectAnimatorAnimatorAlpha);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.security.SubAnimationUtils$keyguardPatternViewEnterAnim$1$4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                view.setVisibility(0);
                view.setAlpha(1.0f);
                view.setTranslationY(0.0f);
                view3.setVisibility(0);
                view3.setAlpha(0.0f);
            }
        });
        return animatorSet;
    }

    public static final Animator keyguardPatternViewExitAnim(boolean z, View view, SubCOUILockPatternView subCOUILockPatternView, View view2, View view3) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            animatorSet.playTogether(animatorAlpha(view, 1.0f, 0.0f, 400L, null), animationTranY(view, 0.0f, -37.0f, 400L));
            animatorSet.addListener(new AnonymousClass2(view, 2));
            return animatorSet;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "SubAnimationUtils-->animationExit lock");
        }
        animatorSet.playTogether(animatorAlpha(view, 1.0f, 0.0f, 400L, null), animationTranY(view, 0.0f, 37.0f, 400L));
        animatorSet.addListener(new AnonymousClass2(view, 3));
        return animatorSet;
    }

    public static final Animator keyguardTipViewEnterAnim(View view, Function0 function0) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animatorAlpha(view, 0.0f, 1.0f, 300L, null), animationTranY(view, 37.0f, 0.0f, 300L));
        animatorSet.addListener(new AnonymousClass3(view, function0, 3));
        return animatorSet;
    }

    public static final Animator keyguardTipViewExitAnim(boolean z, View view, Function0 function0) {
        View view2;
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            view2 = view;
            animatorSet.playTogether(animatorAlpha(view2, 1.0f, 0.0f, 300L, null), animationTranY(view2, 0.0f, -37.0f, 300L));
        } else {
            view2 = view;
            animatorSet.playTogether(animatorAlpha(view2, 1.0f, 0.0f, 300L, null), animationTranY(view2, 0.0f, 37.0f, 300L));
        }
        animatorSet.addListener(new AnonymousClass3(view2, function0));
        return animatorSet;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubAnimationUtils$keyguardTipViewExitAnim$3, reason: invalid class name */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public final /* synthetic */ View $containView;
        public final /* synthetic */ Function0 $onCompleted;
        public final /* synthetic */ int $r8$classId;

        public AnonymousClass3(View view, Function0 function0) {
            this.$r8$classId = 0;
            this.$onCompleted = function0;
            this.$containView = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    super.onAnimationCancel(animator);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "SubAnimationUtils-->animationExit onAnimationCancel");
                    }
                    SubAnimationUtils.access$motionBlur(0.0f, this.$containView);
                    Drawable background = this.$containView.getBackground();
                    if (background != null) {
                        background.setAlpha(0);
                    }
                    Function0 function0 = this.$onCompleted;
                    if (function0 != null) {
                        function0.invoke();
                        break;
                    }
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "SubAnimationUtils-->keyguardTipViewExitAnim onAnimationEnd");
                    }
                    Function0 function0 = this.$onCompleted;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    this.$containView.setVisibility(8);
                    break;
                case 3:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "SubAnimationUtils-->keyguardTipViewEnterAnim onAnimationEnd");
                    }
                    Function0 function02 = this.$onCompleted;
                    if (function02 != null) {
                        function02.invoke();
                        break;
                    }
                    break;
                default:
                    super.onAnimationEnd(animator, z);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    Drawable background = this.$containView.getBackground();
                    if (background != null) {
                        background.setAlpha(255);
                        break;
                    }
                    break;
                case 2:
                    this.$containView.setVisibility(0);
                    this.$containView.setAlpha(1.0f);
                    this.$containView.setTranslationY(0.0f);
                    break;
                case 3:
                    this.$containView.setVisibility(0);
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }

        public /* synthetic */ AnonymousClass3(View view, Function0 function0, int i) {
            this.$r8$classId = i;
            this.$containView = view;
            this.$onCompleted = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "SubAnimationUtils-->animationExit onAnimationEnd");
                    }
                    SubAnimationUtils.access$motionBlur(0.0f, this.$containView);
                    Drawable background = this.$containView.getBackground();
                    if (background != null) {
                        background.setAlpha(0);
                    }
                    Function0 function0 = this.$onCompleted;
                    if (function0 != null) {
                        function0.invoke();
                        break;
                    }
                    break;
                case 2:
                    Function0 function02 = this.$onCompleted;
                    if (function02 != null) {
                        function02.invoke();
                        break;
                    }
                    break;
                default:
                    super.onAnimationEnd(animator);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.SubAnimationUtils$bgAndLockViewAnimationEnter$2, reason: invalid class name */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ View $containerView;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(View view, int i) {
            this.$r8$classId = i;
            this.$containerView = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationCancel(animator);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "SubAnimationUtils-->animationEnter onAnimationCancel");
                    }
                    SubAnimationUtils.access$motionBlur(1.0f, this.$containerView);
                    Drawable background = this.$containerView.getBackground();
                    if (background != null) {
                        background.setAlpha(255);
                        break;
                    }
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            switch (this.$r8$classId) {
                case 1:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "SubAnimationUtils-->keyguardNumViewExitAnim onAnimationEnd");
                    }
                    this.$containerView.setVisibility(8);
                    break;
                case 2:
                    this.$containerView.setVisibility(8);
                    break;
                case 3:
                    this.$containerView.setVisibility(8);
                    break;
                default:
                    super.onAnimationEnd(animator, z);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    Drawable background = this.$containerView.getBackground();
                    if (background != null) {
                        background.setAlpha(0);
                        break;
                    }
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "SubAnimationUtils-->animationEnter onAnimationEnd");
                    }
                    SubAnimationUtils.access$motionBlur(1.0f, this.$containerView);
                    Drawable background = this.$containerView.getBackground();
                    if (background != null) {
                        background.setAlpha(255);
                        break;
                    }
                    break;
                default:
                    super.onAnimationEnd(animator);
                    break;
            }
        }
    }
}
