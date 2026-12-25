package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.android.keyguard.AlphaOptimizedLinearLayout;
import com.android.systemui.R;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class StatusIconContainer extends AlphaOptimizedLinearLayout {
    public static final AnimationProperties ADD_ICON_PROPERTIES;
    public static final AnimationProperties ANIMATE_ALL_PROPERTIES;
    public static final AnimationProperties REMOVE_ICON_PROPERTIES;
    public static final AnimationProperties X_ANIMATION_PROPERTIES;
    public static final AnonymousClass1 mRunnable = new AnonymousClass1();
    public static int mSetUXCount;
    public final Configuration mConfiguration;
    public boolean mForceDisappearAnimateOnce;
    public StatusBarLocation mHiddenDispatcherRegisterLocation;
    public final Set mIgnoredSlots;
    public boolean mIsEnableAnimation;
    public boolean mIsMeasureSlotVisibleWidth;
    public boolean mIsPostUpdateStates;
    public final ArrayList mLayoutStates;
    public final ArrayList mMeasureViews;
    public boolean mNeedsUnderflow;
    public boolean mQsExpansionTransitioning;
    public int mRealNeedWidth;
    public boolean mShouldRestrictIcons;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusIconContainer$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            OplusSysUiSchedMgr.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEM_STATUS_ICON_ADDING);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusIconContainer$2, reason: invalid class name */
    public final class AnonymousClass2 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusIconContainer$3, reason: invalid class name */
    public final class AnonymousClass3 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusIconContainer$4, reason: invalid class name */
    public final class AnonymousClass4 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusIconContainer$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class StatusIconState extends ViewState {
        public boolean allowIndependentAlphaAnimation;
        public float distanceToViewEnd;
        public boolean isEnableAnimation;
        public boolean justAdded;
        public boolean qsExpansionTransitioning;
        public int visibleState;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0123  */
        @Override // com.android.systemui.statusbar.notification.stack.ViewState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void applyToView(android.view.View r11) {
            /*
                Method dump skipped, instructions count: 301
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusIconContainer.StatusIconState.applyToView(android.view.View):void");
        }
    }

    static {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateAlpha = true;
        anonymousClass2.mAnimationFilter = animationFilter;
        ADD_ICON_PROPERTIES = anonymousClass2.setDuration(200L).setDelay(50L);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        AnimationFilter animationFilter2 = new AnimationFilter();
        animationFilter2.animateX = true;
        anonymousClass3.mAnimationFilter = animationFilter2;
        X_ANIMATION_PROPERTIES = anonymousClass3.setDuration(200L);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        AnimationFilter animationFilter3 = new AnimationFilter();
        animationFilter3.animateAlpha = true;
        anonymousClass4.mAnimationFilter = animationFilter3;
        REMOVE_ICON_PROPERTIES = anonymousClass4.setDuration(200L);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        AnimationFilter animationFilter4 = new AnimationFilter();
        animationFilter4.animateX = true;
        animationFilter4.animateY = true;
        animationFilter4.animateAlpha = true;
        animationFilter4.animateScale();
        anonymousClass5.mAnimationFilter = animationFilter4;
        ANIMATE_ALL_PROPERTIES = anonymousClass5.setDuration(200L);
    }

    public StatusIconContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mShouldRestrictIcons = true;
        this.mLayoutStates = new ArrayList();
        this.mMeasureViews = new ArrayList();
        this.mIgnoredSlots = new HashSet();
        this.mIsEnableAnimation = true;
        this.mIsMeasureSlotVisibleWidth = false;
        this.mHiddenDispatcherRegisterLocation = null;
        this.mIsPostUpdateStates = false;
        this.mForceDisappearAnimateOnce = false;
        this.mRealNeedWidth = 0;
        this.mConfiguration = new Configuration(context.getResources().getConfiguration());
        ScrimUtil.isLowGaussianLevel(context, false);
        setWillNotDraw(true);
    }

    public final void addIgnoredSlot(String str) {
        if (this.mIgnoredSlots.add(str)) {
            requestLayout();
        }
    }

    public final void addIgnoredSlots(List list) {
        Iterator it = list.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= this.mIgnoredSlots.add((String) it.next());
        }
        if (zAdd) {
            requestLayout();
        }
    }

    public int getRealNeedWidth() {
        return this.mRealNeedWidth;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float height = getHeight() / 2.0f;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = (int) (height - (measuredHeight / 2.0f));
            childAt.layout(0, i6, measuredWidth, measuredHeight + i6);
        }
        updateStates();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b A[SYNTHETIC] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusIconContainer.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        StatusIconState statusIconState = new StatusIconState(false);
        statusIconState.visibleState = 0;
        statusIconState.qsExpansionTransitioning = false;
        statusIconState.isEnableAnimation = true;
        statusIconState.allowIndependentAlphaAnimation = false;
        statusIconState.distanceToViewEnd = -1.0f;
        statusIconState.justAdded = true;
        view.setTag(R.id.status_bar_view_state_tag, statusIconState);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        view.setTag(R.id.status_bar_view_state_tag, null);
    }

    public final void removeIgnoredSlot(String str) {
        if (this.mIgnoredSlots.remove(str)) {
            requestLayout();
        }
    }

    public final void removeIgnoredSlots(List list) {
        Iterator it = list.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= this.mIgnoredSlots.remove((String) it.next());
        }
        if (zRemove) {
            requestLayout();
        }
    }

    public void setEnableAnimation(boolean z) {
        this.mIsEnableAnimation = z;
    }

    public void setHiddenDispatcherRegisterLocation(StatusBarLocation statusBarLocation) {
        this.mHiddenDispatcherRegisterLocation = statusBarLocation;
    }

    public void setIsMeasureSlotVisibleWidth(boolean z) {
        this.mIsMeasureSlotVisibleWidth = z;
    }

    public void setQsExpansionTransitioning(boolean z) {
        this.mQsExpansionTransitioning = z;
    }

    public void setShouldRestrictIcons(boolean z) {
        this.mShouldRestrictIcons = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateStates() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            StatusIconState statusIconState = (StatusIconState) childAt.getTag(R.id.status_bar_view_state_tag);
            if (statusIconState != null) {
                statusIconState.initFrom(childAt);
                statusIconState.setAlpha(1.0f, "statusIconContainer reset");
                statusIconState.hidden = false;
            }
        }
        this.mLayoutStates.clear();
        float width = getWidth();
        float paddingEnd = width - getPaddingEnd();
        float paddingStart = getPaddingStart();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            View childAt2 = getChildAt(i2);
            StatusIconDisplayable statusIconDisplayable = (StatusIconDisplayable) childAt2;
            StatusIconState statusIconState2 = (StatusIconState) childAt2.getTag(R.id.status_bar_view_state_tag);
            if (!statusIconDisplayable.isIconVisible() || statusIconDisplayable.isIconBlocked() || this.mIgnoredSlots.contains(statusIconDisplayable.getSlot())) {
                statusIconState2.visibleState = 2;
            } else {
                float paddingEnd2 = paddingEnd - (childAt2.getPaddingEnd() + (childAt2.getPaddingStart() + childAt2.getWidth()));
                statusIconState2.visibleState = 0;
                statusIconState2.setXTranslation(paddingEnd2);
                this.mLayoutStates.add(0, statusIconState2);
                paddingEnd = paddingEnd2 - 0.0f;
            }
        }
        int size = this.mLayoutStates.size();
        Math.max(paddingStart, (width - getPaddingEnd()) - 0.0f);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i3 < 0) {
                i3 = -1;
                break;
            }
            StatusIconState statusIconState3 = (StatusIconState) this.mLayoutStates.get(i3);
            if ((this.mNeedsUnderflow && statusIconState3.getXTranslation() < paddingStart + 0.0f) || (this.mShouldRestrictIcons && i4 >= 14)) {
                break;
            }
            Math.max(paddingStart, (statusIconState3.getXTranslation() - 0.0f) - 0.0f);
            i4++;
            i3--;
        }
        if (i3 != -1) {
            while (i3 >= 0) {
                ((StatusIconState) this.mLayoutStates.get(i3)).visibleState = 2;
                i3--;
            }
        }
        if (isLayoutRtl()) {
            for (int i5 = 0; i5 < childCount; i5++) {
                StatusIconState statusIconState4 = (StatusIconState) getChildAt(i5).getTag(R.id.status_bar_view_state_tag);
                statusIconState4.setXTranslation((width - statusIconState4.getXTranslation()) - r4.getWidth());
            }
        }
        if (this.mHiddenDispatcherRegisterLocation != null) {
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusSeedingCardControllerEx().calculateIconTranslations(this.mHiddenDispatcherRegisterLocation, this, this.mForceDisappearAnimateOnce);
        }
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt3 = getChildAt(i6);
            StatusIconState statusIconState5 = (StatusIconState) childAt3.getTag(R.id.status_bar_view_state_tag);
            if (statusIconState5 != null) {
                statusIconState5.isEnableAnimation = this.mIsEnableAnimation && isShown();
                statusIconState5.applyToView(childAt3);
                statusIconState5.qsExpansionTransitioning = this.mQsExpansionTransitioning;
            }
        }
        this.mIsPostUpdateStates = false;
        this.mForceDisappearAnimateOnce = false;
    }

    public StatusIconContainer(Context context) {
        this(context, null);
    }
}
