package com.oplus.systemui.plugins.qs.guide;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualViewController;
import com.oplus.systemui.qs.base.util.DeviceUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsGuideSpiritualView extends ConstraintLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsGuideSpiritualView";
    public static boolean isDebug;
    private final COUIEaseInterpolator alphaInterpolator;
    private AnimationCallBack animationCallBack;
    private final FloatEvaluator floatEvaluator;
    public boolean isNotifAnimationPlaying;
    public boolean isQsAnimationPlaying;
    public boolean isQsScenarioAssistantAnimationPlaying;
    private final COUIMoveEaseInterpolator moveInterpolator;
    private Animator notifAnimator;
    private TextView notificationTextView;
    private OplusQSEffectView notificationView;
    private Animator qsAnimator;
    private View qsScenarioAssistantMask;
    private OplusQSEffectView qsScenarioAssistantView;
    private TextView qsTextView;
    private OplusQSEffectView qsView;
    public final float textOffset;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface AnimationCallBack {
        void onAnimationCancel(AnimationType animationType);

        void onAnimationEnd(AnimationType animationType);

        void onAnimationStart(AnimationType animationType);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AnimationType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimationType[] $VALUES;
        public static final AnimationType NOTIFICATION;
        public static final AnimationType QS;
        public static final AnimationType SCENARIO_ASSISTANT;

        static {
            AnimationType animationType = new AnimationType("NOTIFICATION", 0);
            NOTIFICATION = animationType;
            AnimationType animationType2 = new AnimationType("QS", 1);
            QS = animationType2;
            AnimationType animationType3 = new AnimationType("SCENARIO_ASSISTANT", 2);
            SCENARIO_ASSISTANT = animationType3;
            AnimationType[] animationTypeArr = {animationType, animationType2, animationType3};
            $VALUES = animationTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animationTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AnimationType valueOf(String str) {
            return (AnimationType) Enum.valueOf(AnimationType.class, str);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void setDebug(boolean z) {
            OplusQsGuideSpiritualView.isDebug = z;
        }
    }

    public OplusQsGuideSpiritualView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.alphaInterpolator = new COUIEaseInterpolator();
        this.moveInterpolator = new COUIMoveEaseInterpolator();
        this.floatEvaluator = new FloatEvaluator();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQsGuideSpiritualView--> init");
        }
        LayoutInflater.from(context).inflate(R.layout.oplus_qs_guide_spiritual_view_layout, this);
        setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        setClickable(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.notificationView = (OplusQSEffectView) findViewById(R.id.guide_notification_view);
        this.notificationTextView = (TextView) findViewById(R.id.guide_notification_text);
        this.qsTextView = (TextView) findViewById(R.id.guide_qs_text);
        this.qsView = (OplusQSEffectView) findViewById(R.id.guide_qs_view);
        this.textOffset = DeviceUtil.dp2px(context, 3.0f);
        AnimationType animationType = AnimationType.NOTIFICATION;
        initView(animationType);
        initAnimator(animationType);
        AnimationType animationType2 = AnimationType.QS;
        initView(animationType2);
        initAnimator(animationType2);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isSupportScenarioAssistant()) {
            this.qsScenarioAssistantView = (OplusQSEffectView) findViewById(R.id.guide_qs_scenario_assistant_view);
            this.qsScenarioAssistantMask = findViewById(R.id.guide_qs_scenario_assistant_view_mask);
            AnimationType animationType3 = AnimationType.SCENARIO_ASSISTANT;
            initView(animationType3);
            initAnimator(animationType3);
        }
    }

    public static final void access$setAnimationPlaying(OplusQsGuideSpiritualView oplusQsGuideSpiritualView, AnimationType animationType, boolean z) {
        int iOrdinal = animationType.ordinal();
        if (iOrdinal == 0) {
            oplusQsGuideSpiritualView.isNotifAnimationPlaying = z;
            return;
        }
        if (iOrdinal == 1) {
            oplusQsGuideSpiritualView.isQsAnimationPlaying = z;
        } else if (iOrdinal == 2) {
            oplusQsGuideSpiritualView.isQsScenarioAssistantAnimationPlaying = z;
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    private final int getScreenHeight() {
        return getContext().getResources().getConfiguration().windowConfiguration.getBounds().height();
    }

    private final int getScreenWidth() {
        return getContext().getResources().getConfiguration().windowConfiguration.getBounds().width();
    }

    public final void cancelAnimation(OplusQsGuideSpiritualViewController.GuideFlag guideFlag) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "cancelAnimation guideFlag=" + guideFlag, null, 8);
        if (guideFlag == OplusQsGuideSpiritualViewController.GuideFlag.FLAG_SCENARIO_ASSISTANT_CANCEL) {
            cancelAnimation(AnimationType.SCENARIO_ASSISTANT);
            return;
        }
        cancelAnimation(AnimationType.NOTIFICATION);
        cancelAnimation(AnimationType.QS);
        if (guideFlag == OplusQsGuideSpiritualViewController.GuideFlag.FLAG_SCENARIO_ASSISTANT || guideFlag != OplusQsGuideSpiritualViewController.GuideFlag.FLAG_SCENARIO_ASSISTANT_KEEP) {
            cancelAnimation(AnimationType.SCENARIO_ASSISTANT);
        }
    }

    public final OplusQSEffectView effectView(AnimationType animationType) {
        int iOrdinal = animationType.ordinal();
        if (iOrdinal == 0) {
            return this.notificationView;
        }
        if (iOrdinal == 1) {
            return this.qsView;
        }
        if (iOrdinal == 2) {
            return this.qsScenarioAssistantView;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final void initAnimator(final AnimationType animationType) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "initAnimator: " + animationType, null, 8);
        final OplusQSEffectView oplusQSEffectViewEffectView = effectView(animationType);
        if (oplusQSEffectViewEffectView != null) {
            oplusQSEffectViewEffectView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView$initAnimator$1$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    LogUtil.i$default(LogUtil.TAG_QS, "OplusQsGuideSpiritualView", "onAnimationCancel: " + animationType, null, 8);
                    OplusQsGuideSpiritualView oplusQsGuideSpiritualView = this;
                    OplusQsGuideSpiritualView.AnimationType animationType2 = animationType;
                    OplusQsGuideSpiritualView.Companion companion = OplusQsGuideSpiritualView.Companion;
                    TextView textView = oplusQsGuideSpiritualView.textView(animationType2);
                    if (textView != null) {
                        textView.setAlpha(0.0f);
                    }
                    oplusQSEffectViewEffectView.setAlpha(0.0f);
                    OplusQsGuideSpiritualView.AnimationCallBack animationCallBack = this.animationCallBack;
                    if (animationCallBack != null) {
                        ((OplusQsGuideSpiritualViewController$animationCallBack$1) animationCallBack).onAnimationCancel(animationType);
                    }
                    OplusQsGuideSpiritualView.access$setAnimationPlaying(this, animationType, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    OplusQsGuideSpiritualView.AnimationCallBack animationCallBack;
                    super.onAnimationEnd(animator);
                    LogUtil.i$default(LogUtil.TAG_QS, "OplusQsGuideSpiritualView", "onAnimationEnd: " + animationType, null, 8);
                    OplusQsGuideSpiritualView oplusQsGuideSpiritualView = this;
                    OplusQsGuideSpiritualView.AnimationType animationType2 = animationType;
                    OplusQsGuideSpiritualView.Companion companion = OplusQsGuideSpiritualView.Companion;
                    TextView textView = oplusQsGuideSpiritualView.textView(animationType2);
                    if (textView != null) {
                        textView.setAlpha(0.0f);
                    }
                    oplusQSEffectViewEffectView.setAlpha(0.0f);
                    if (this.isAnimationPlaying(animationType) && (animationCallBack = this.animationCallBack) != null) {
                        ((OplusQsGuideSpiritualViewController$animationCallBack$1) animationCallBack).onAnimationEnd(animationType);
                    }
                    OplusQsGuideSpiritualView.access$setAnimationPlaying(this, animationType, false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    LogUtil.i$default(LogUtil.TAG_QS, "OplusQsGuideSpiritualView", "onAnimationStart: " + animationType, null, 8);
                    oplusQSEffectViewEffectView.setAlpha(1.0f);
                    OplusQsGuideSpiritualView.AnimationCallBack animationCallBack = this.animationCallBack;
                    if (animationCallBack != null) {
                        ((OplusQsGuideSpiritualViewController$animationCallBack$1) animationCallBack).onAnimationStart(animationType);
                    }
                    OplusQsGuideSpiritualView.access$setAnimationPlaying(this, animationType, true);
                }
            });
            OplusQsGuideSpiritualView$initAnimator$1$2 oplusQsGuideSpiritualView$initAnimator$1$2 = new OplusQsGuideSpiritualView$initAnimator$1$2();
            oplusQsGuideSpiritualView$initAnimator$1$2.this$0 = this;
            oplusQsGuideSpiritualView$initAnimator$1$2.$effectView = oplusQSEffectViewEffectView;
            oplusQsGuideSpiritualView$initAnimator$1$2.$type = animationType;
            VarHandle.storeStoreFence();
            oplusQSEffectViewEffectView.addPositionListener(oplusQsGuideSpiritualView$initAnimator$1$2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initView(com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView.AnimationType r14) throws android.content.res.Resources.NotFoundException {
        /*
            r13 = this;
            java.lang.String r0 = r14.name()
            java.lang.String r1 = "initView: "
            java.lang.String r0 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r1, r0)
            java.lang.String r1 = "QuickSettings"
            java.lang.String r2 = "OplusQsGuideSpiritualView"
            r3 = 0
            r4 = 8
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r2, r0, r3, r4)
            int r0 = r13.getScreenWidth()
            float r5 = (float) r0
            r6 = 1048576000(0x3e800000, float:0.25)
            float r6 = r6 * r5
            android.content.Context r7 = r13.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131172178(0x7f071b52, float:1.7958763E38)
            int r7 = r7.getDimensionPixelSize(r8)
            com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView$AnimationType r8 = com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView.AnimationType.SCENARIO_ASSISTANT
            if (r14 != r8) goto L38
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            r6 = 1123024896(0x42f00000, float:120.0)
            float r5 = r5 - r6
            float r6 = (float) r7
            float r6 = r5 - r6
        L38:
            android.content.Context r5 = r13.getContext()
            android.content.res.Resources r5 = r5.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            int r5 = r5.getLayoutDirection()
            r8 = 1
            if (r5 != r8) goto L4d
            r5 = r8
            goto L4e
        L4d:
            r5 = 0
        L4e:
            int r9 = r14.ordinal()
            r10 = 2
            if (r9 == 0) goto L64
            if (r9 == r8) goto L61
            if (r9 != r10) goto L5d
            if (r5 == 0) goto L66
        L5b:
            float r6 = -r6
            goto L66
        L5d:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return
        L61:
            if (r5 == 0) goto L66
            goto L5b
        L64:
            if (r5 == 0) goto L5b
        L66:
            java.lang.String r5 = r14.name()
            java.lang.String r9 = "getTranslationX:"
            java.lang.String r11 = " screenWidth="
            java.lang.String r12 = " -- "
            java.lang.StringBuilder r5 = androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0.m(r9, r5, r12, r6, r11)
            java.lang.String r9 = " marginToRight="
            java.lang.String r0 = androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r5, r0, r7, r9)
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r2, r0, r3, r4)
            int r0 = r14.ordinal()
            if (r0 == 0) goto L8c
            if (r0 == r8) goto L8c
            if (r0 != r10) goto L88
            goto L8c
        L88:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return
        L8c:
            r0 = -1023082496(0xffffffffc3050000, float:-133.0)
            android.content.Context r5 = r13.getContext()
            int r0 = com.oplus.systemui.qs.base.util.DeviceUtil.dp2px(r5, r0)
            float r0 = (float) r0
            java.lang.String r5 = r14.name()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "getTranslationY:"
            r7.<init>(r8)
            r7.append(r5)
            r7.append(r12)
            r7.append(r0)
            java.lang.String r5 = r7.toString()
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r2, r5, r3, r4)
            com.oplus.systemui.plugins.qs.guide.OplusQSEffectView r1 = r13.effectView(r14)
            r2 = 0
            if (r1 == 0) goto Lc2
            r1.setAlpha(r2)
            r1.setTranslationX(r6)
            r1.setTranslationY(r0)
        Lc2:
            android.widget.TextView r14 = r13.textView(r14)
            if (r14 == 0) goto Lda
            r14.setAlpha(r2)
            r14.setTranslationX(r6)
            r14.setTranslationY(r0)
            int r13 = r13.getScreenWidth()
            int r13 = r13 / 3
            r14.setMaxWidth(r13)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView.initView(com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView$AnimationType):void");
    }

    public final boolean isAnimationPlaying(AnimationType animationType) {
        int iOrdinal = animationType.ordinal();
        if (iOrdinal == 0) {
            return this.isNotifAnimationPlaying;
        }
        if (iOrdinal == 1) {
            return this.isQsAnimationPlaying;
        }
        if (iOrdinal == 2) {
            return this.isQsScenarioAssistantAnimationPlaying;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("onSizeChanged ", i, i2, ", ", ", "), i3, i4, ", "), null, 8);
    }

    public final void playAnimation(AnimationType animationType) {
        CharSequence text;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "playAnimation: " + animationType, null, 8);
        AnimationType animationType2 = AnimationType.SCENARIO_ASSISTANT;
        OplusQSEffectView oplusQSEffectViewEffectView = effectView(animationType2);
        AnimatorSet animators = oplusQSEffectViewEffectView != null ? oplusQSEffectViewEffectView.getAnimators() : null;
        OplusQSEffectView oplusQSEffectViewEffectView2 = effectView(AnimationType.NOTIFICATION);
        AnimatorSet animators2 = oplusQSEffectViewEffectView2 != null ? oplusQSEffectViewEffectView2.getAnimators() : null;
        OplusQSEffectView oplusQSEffectViewEffectView3 = effectView(AnimationType.QS);
        AnimatorSet animators3 = oplusQSEffectViewEffectView3 != null ? oplusQSEffectViewEffectView3.getAnimators() : null;
        if (animators == null || !animators.isStarted()) {
            if (animators == null || !animators.isRunning()) {
                if (animators2 == null || !animators2.isStarted()) {
                    if (animators2 == null || !animators2.isRunning()) {
                        if (animators3 == null || !animators3.isStarted()) {
                            if ((animators3 != null && animators3.isRunning()) || this.isNotifAnimationPlaying || this.isQsAnimationPlaying || this.isQsScenarioAssistantAnimationPlaying) {
                                return;
                            }
                            View view = this.qsScenarioAssistantMask;
                            if (view != null) {
                                view.setVisibility(animationType == animationType2 ? 0 : 8);
                            }
                            OplusQSEffectView oplusQSEffectViewEffectView4 = effectView(animationType);
                            if (oplusQSEffectViewEffectView4 != null) {
                                oplusQSEffectViewEffectView4.startEffect();
                            }
                            LogUtil.i$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m(" announceForAccessibility: ", animationType.name()), null, 8);
                            OplusQSEffectView oplusQSEffectViewEffectView5 = effectView(animationType);
                            if (oplusQSEffectViewEffectView5 != null) {
                                int iOrdinal = animationType.ordinal();
                                if (iOrdinal == 0) {
                                    text = getContext().getText(R.string.oplus_notification_center_guide_tts);
                                } else {
                                    if (iOrdinal != 1 && iOrdinal != 2) {
                                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                        return;
                                    }
                                    text = getContext().getText(R.string.oplus_qs_center_guide_tts);
                                }
                                text.getClass();
                                oplusQSEffectViewEffectView5.sendAccessibilityEvent(8);
                                oplusQSEffectViewEffectView5.announceForAccessibility(text);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void release() {
        View view = this.qsScenarioAssistantMask;
        if (view != null) {
            view.setVisibility(8);
        }
        OplusQSEffectView oplusQSEffectView = this.qsView;
        if (oplusQSEffectView != null) {
            oplusQSEffectView.releaseEffect();
        }
        OplusQSEffectView oplusQSEffectView2 = this.notificationView;
        if (oplusQSEffectView2 != null) {
            oplusQSEffectView2.releaseEffect();
        }
        OplusQSEffectView oplusQSEffectView3 = this.qsScenarioAssistantView;
        if (oplusQSEffectView3 != null) {
            oplusQSEffectView3.releaseEffect();
        }
    }

    public final void setCallBack(AnimationCallBack animationCallBack) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "setCallBack:", null, 8);
        this.animationCallBack = animationCallBack;
    }

    public final TextView textView(AnimationType animationType) {
        int iOrdinal = animationType.ordinal();
        if (iOrdinal == 0) {
            return this.notificationTextView;
        }
        if (iOrdinal == 1) {
            return this.qsTextView;
        }
        if (iOrdinal == 2) {
            return null;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final void cancelAnimation(AnimationType animationType) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "cancelAnimation: " + animationType, null, 8);
        View view = this.qsScenarioAssistantMask;
        if (view != null) {
            view.setVisibility(8);
        }
        OplusQSEffectView oplusQSEffectViewEffectView = effectView(animationType);
        if (oplusQSEffectViewEffectView != null) {
            oplusQSEffectViewEffectView.cancelEffect();
        }
    }

    public OplusQsGuideSpiritualView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public OplusQsGuideSpiritualView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ OplusQsGuideSpiritualView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public OplusQsGuideSpiritualView(Context context) {
        this(context, null, 0, 14, 0);
    }
}
