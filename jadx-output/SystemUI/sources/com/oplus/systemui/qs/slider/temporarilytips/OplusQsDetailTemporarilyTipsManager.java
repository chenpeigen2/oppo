package com.oplus.systemui.qs.slider.temporarilytips;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.util.Log;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailTemporarilyTipsManager {
    public static final Companion Companion = new Companion();
    public static final String GROUP_NONE = "group_none";
    private static final String TAG = "OplusQsDetailTemporarilyTipsManager";
    public final ValueAnimator fadeInAnimator;
    public final ValueAnimator fadeOutAnimator;
    private Runnable hideAction;
    public boolean isDestroy;
    public boolean isShowing;
    private Element showingElement;
    private final RelativeLayout temporarilyTipsContainer;
    public final int tipsMaxLine;
    private final Lazy elements$delegate = LazyKt__LazyJVMKt.lazy(new OplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda0());
    private final IQueueDiscardStrategy queueDiscardStrategy = DefaultQueueDiscardStrategy.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Element {
        private final String groupId;
        public final int textColor;
        private final String tips;

        public Element(String str, int i, String str2) {
            this.tips = str;
            this.textColor = i;
            this.groupId = str2;
        }

        public final String component1() {
            return this.tips;
        }

        public final String component3() {
            return this.groupId;
        }

        public final Element copy(String str, int i, String str2) {
            return new Element(str, i, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Element)) {
                return false;
            }
            Element element = (Element) obj;
            return Intrinsics.areEqual(this.tips, element.tips) && this.textColor == element.textColor && Intrinsics.areEqual(this.groupId, element.groupId);
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public final String getTips() {
            return this.tips;
        }

        public final int hashCode() {
            return this.groupId.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.textColor, this.tips.hashCode() * 31, 31);
        }

        public String toString() {
            String str = this.tips;
            return DebugInfo$$ExternalSyntheticOutline0.m(ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.textColor, "Element(tips=", str, ", textColor=", ", groupId="), this.groupId, ")");
        }
    }

    /* renamed from: $r8$lambda$dIG-jCMfZ07aHhuxhqWSZvtUlIQ, reason: not valid java name */
    public static Unit m10443$r8$lambda$dIGjCMfZ07aHhuxhqWSZvtUlIQ(OplusQsDetailTemporarilyTipsManager oplusQsDetailTemporarilyTipsManager, TextView textView) throws Resources.NotFoundException {
        if (oplusQsDetailTemporarilyTipsManager.getElements().isEmpty()) {
            OplusQsDetailTemporarilyTipsManager$showElement$1$1 oplusQsDetailTemporarilyTipsManager$showElement$1$1 = new OplusQsDetailTemporarilyTipsManager$showElement$1$1();
            oplusQsDetailTemporarilyTipsManager$showElement$1$1.this$0 = oplusQsDetailTemporarilyTipsManager;
            oplusQsDetailTemporarilyTipsManager$showElement$1$1.$textView = textView;
            VarHandle.storeStoreFence();
            oplusQsDetailTemporarilyTipsManager.hideAction = oplusQsDetailTemporarilyTipsManager$showElement$1$1;
            oplusQsDetailTemporarilyTipsManager.temporarilyTipsContainer.postDelayed(oplusQsDetailTemporarilyTipsManager$showElement$1$1, 1500L);
        } else {
            oplusQsDetailTemporarilyTipsManager.isShowing = false;
            oplusQsDetailTemporarilyTipsManager.trigger("showElementAfterShowFully", oplusQsDetailTemporarilyTipsManager.showingElement);
        }
        return Unit.INSTANCE;
    }

    public OplusQsDetailTemporarilyTipsManager(RelativeLayout relativeLayout, int i) {
        this.temporarilyTipsContainer = relativeLayout;
        this.tipsMaxLine = i;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
        this.fadeOutAnimator = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.setInterpolator(new COUIEaseInterpolator());
        valueAnimatorOfFloat2.setStartDelay(100L);
        this.fadeInAnimator = valueAnimatorOfFloat2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayDeque<Element> getElements() {
        return (ArrayDeque) this.elements$delegate.getValue();
    }

    public final void destroy() {
        this.isDestroy = true;
        this.isShowing = false;
        getElements().clear();
        this.temporarilyTipsContainer.removeAllViews();
        this.temporarilyTipsContainer.removeCallbacks(this.hideAction);
        this.hideAction = null;
        this.fadeInAnimator.cancel();
        this.fadeOutAnimator.cancel();
    }

    public final void show(String str, int i, String str2) throws Resources.NotFoundException {
        getElements().offer(new Element(str, i, str2));
        if (getElements().size() == 1) {
            trigger("show", this.showingElement);
        }
    }

    public final void trigger(String str, Element element) throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQsDetailTemporarilyTipsManager-->".concat("trigger: from = " + str + ", element = " + element));
        }
        if (this.isDestroy || this.isShowing) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("trigger: isDestroy = ", ", isShowing = ", "OplusQsDetailTemporarilyTipsManager-->", this.isDestroy, this.isShowing));
                return;
            }
            return;
        }
        ((DefaultQueueDiscardStrategy) this.queueDiscardStrategy).handleDiscard(element, getElements());
        Element elementPoll = getElements().poll();
        if (elementPoll == null) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "showElement: " + elementPoll, null, 8);
        this.temporarilyTipsContainer.removeCallbacks(this.hideAction);
        String tips = elementPoll.getTips();
        int textColor = elementPoll.getTextColor();
        Object objFirstOrNull = SequencesKt___SequencesKt.firstOrNull(ConvenienceExtensionsKt.getChildren(this.temporarilyTipsContainer));
        TextView textView = objFirstOrNull instanceof TextView ? (TextView) objFirstOrNull : null;
        if (textView != null) {
            textView.setAlpha(0.0f);
            textView.setText(tips);
            textView.setTextColor(textColor);
        } else {
            textView = new TextView(this.temporarilyTipsContainer.getContext());
            textView.setAlpha(0.0f);
            textView.setText(tips);
            textView.setTextSize(2, 14.0f);
            textView.setTextColor(textColor);
            textView.setMaxLines(this.tipsMaxLine);
            int dimensionPixelSize = textView.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_temporarily_tips_padding_horizontal);
            int dimensionPixelSize2 = textView.getResources().getDimensionPixelSize(R.dimen.qs_detail_view_temporarily_tips_padding_vertical);
            textView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
            textView.setOnClickListener(OplusQsDetailTemporarilyTipsManager$createViewToParent$textView$1$1.INSTANCE);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
            layoutParams.addRule(12);
            this.temporarilyTipsContainer.addView(textView, layoutParams);
        }
        OplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda1 oplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda1 = new OplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda1();
        oplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda1.f$0 = this;
        oplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda1.f$1 = textView;
        VarHandle.storeStoreFence();
        this.fadeInAnimator.removeAllUpdateListeners();
        this.fadeInAnimator.removeAllListeners();
        this.fadeOutAnimator.removeAllUpdateListeners();
        this.fadeOutAnimator.removeAllListeners();
        ValueAnimator valueAnimator = this.fadeInAnimator;
        int i = 1;
        OplusQsDetailTemporarilyTipsManager$animateHide$1 oplusQsDetailTemporarilyTipsManager$animateHide$1 = new OplusQsDetailTemporarilyTipsManager$animateHide$1(i);
        oplusQsDetailTemporarilyTipsManager$animateHide$1.this$0 = this;
        oplusQsDetailTemporarilyTipsManager$animateHide$1.$targetTextView = textView;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(oplusQsDetailTemporarilyTipsManager$animateHide$1);
        ValueAnimator valueAnimator2 = this.fadeInAnimator;
        OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1 oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1 = new OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1(i);
        oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1.this$0 = this;
        oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1.$onEnd$inlined = oplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        valueAnimator2.addListener(oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1);
        this.fadeInAnimator.start();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "animateShow: " + textView + " start", null, 8);
        this.isShowing = true;
        this.showingElement = elementPoll;
    }
}
