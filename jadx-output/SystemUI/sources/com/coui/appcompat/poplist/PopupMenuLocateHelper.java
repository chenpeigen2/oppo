package com.coui.appcompat.poplist;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.PopupMenuRuleExecutor;
import com.coui.appcompat.version.COUIVersionUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PopupMenuLocateHelper {
    public static final boolean COUI_DEBUG;
    public static final Rect DEFAULT_ANCHOR_OUTSETS;
    public static final Rect EMPTY_OUTSETS;
    public final AnonymousClass7 mContextAnchorConfigRule;
    public final AnonymousClass8 mDefaultAnchorConfigRule;
    public DisplayCutout mDisplayCutout;
    public final PopupMenuDomain mDomain;
    public final PopupMenuRuleExecutor mExecutor;
    public final int mHorizontalOverlapBetweenMainAndSubMenu;
    public boolean mIgnoreBarrier;
    public boolean mIgnoreLeftCutoutBarrier;
    public boolean mIgnoreRightCutoutBarrier;
    public final AnonymousClass10 mMainMenuCenterLocateXRule;
    public final AnonymousClass10 mMainMenuCenterLocateYRule;
    public final PopupMenuLocateHelper$$ExternalSyntheticLambda0 mMainMenuGlobalOffsetRule;
    public int mMainMenuHeight;
    public final AnonymousClass10 mMainMenuLocateXRule;
    public final AnonymousClass13 mMainMenuLocateYRule;
    public final AnonymousClass10 mMainMenuRelocateRule;
    public View mMainMenuView;
    public int mMainMenuWidth;
    public final int mMinGapBetweenMainAndSubMenu;
    public final int mNavigationBarMargin;
    public ResponsiveUIModel mResponsiveUIModel;
    public final int mStatusBarMargin;
    public int mSubMenuHeight;
    public final AnonymousClass10 mSubMenuLocateRule;
    public int mSubMenuWidth;
    public final AnonymousClass9 mSubmenuAnchorConfigRule;
    public final int mVerticalOverlapBetweenMainAndSubMenu;
    public final AnonymousClass6 mWindowBottomBarrierRule;
    public final AnonymousClass1 mWindowConfigRule;
    public final AnonymousClass5 mWindowCutoutBarrierRule;
    public final AnonymousClass2 mWindowLeftBarrierRule;
    public final AnonymousClass3 mWindowRightBarrierRule;
    public final AnonymousClass4 mWindowTopBarrierRule;
    public final int[] mTempLocation = new int[2];
    public final Rect mApplicationWindow = new Rect();
    public final Rect mContentVisibleBounds = new Rect();
    public final Rect mAnchorBounds = new Rect();
    public final Rect mAvailableBounds = new Rect();
    public final Rect mSubmenuAnchorBounds = new Rect();
    public final Rect mTempContentVisibleBounds = new Rect();
    public final int[] mOffset = new int[2];
    public final int[] mAnchorOffset = new int[2];
    public final int[] mAnchorLocationInWindow = new int[2];
    public boolean mLocateFromAboveAnchorToBelow = false;
    public boolean mIsRtl = false;
    public final boolean mUseWindowBarrier = true;
    public boolean mCenterAlign = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.PopupMenuLocateHelper$10, reason: invalid class name */
    public final class AnonymousClass10 implements PopupMenuControlRule {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PopupMenuLocateHelper this$0;

        public /* synthetic */ AnonymousClass10(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[PHI: r2 r7
  0x0085: PHI (r2v33 int) = (r2v32 int), (r2v41 int) binds: [B:28:0x0092, B:24:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r7v26 int) = (r7v24 int), (r7v28 int) binds: [B:28:0x0092, B:24:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.coui.appcompat.poplist.PopupMenuControlRule
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void operation(com.coui.appcompat.poplist.PopupMenuDomain r8) {
            /*
                Method dump skipped, instructions count: 596
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.PopupMenuLocateHelper.AnonymousClass10.operation(com.coui.appcompat.poplist.PopupMenuDomain):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.PopupMenuLocateHelper$13, reason: invalid class name */
    public final class AnonymousClass13 implements PopupMenuControlRule {
        public /* synthetic */ PopupMenuLocateHelper this$0;
        public int y;

        @Override // com.coui.appcompat.poplist.PopupMenuControlRule
        public final void operation(PopupMenuDomain popupMenuDomain) {
            Rect rect = new Rect();
            popupMenuDomain.getAnchorRealRect(rect);
            PopupMenuLocateHelper popupMenuLocateHelper = this.this$0;
            int i = popupMenuLocateHelper.mAvailableBounds.top;
            this.y = i;
            int iMax = Math.max(rect.bottom, i);
            int iMin = Math.min(rect.top, popupMenuLocateHelper.mAvailableBounds.bottom);
            if (popupMenuLocateHelper.mLocateFromAboveAnchorToBelow) {
                Rect rect2 = popupMenuLocateHelper.mAvailableBounds;
                int i2 = iMin - rect2.top;
                int i3 = popupMenuLocateHelper.mMainMenuHeight;
                if (i2 >= i3) {
                    this.y = iMin - i3;
                } else if (rect2.bottom - iMax >= i3) {
                    this.y = iMax;
                }
            } else {
                Rect rect3 = popupMenuLocateHelper.mAvailableBounds;
                int i4 = rect3.bottom - iMax;
                int i5 = popupMenuLocateHelper.mMainMenuHeight;
                if (i4 >= i5) {
                    this.y = iMax;
                } else if (iMin - rect3.top >= i5) {
                    this.y = iMin - i5;
                }
            }
            if (PopupMenuLocateHelper.COUI_DEBUG) {
                StringBuilder sb = new StringBuilder("mMainMenuLocateYRule anchorBounds [left ");
                sb.append(rect.left);
                sb.append(" top ");
                sb.append(rect.top);
                sb.append(" right ");
                sb.append(rect.right);
                sb.append(" bottom ");
                sb.append(rect.bottom);
                sb.append("] mMainMenuHeight ");
                sb.append(popupMenuLocateHelper.mMainMenuHeight);
                sb.append(" mAvailableBounds [left ");
                sb.append(popupMenuLocateHelper.mAvailableBounds.left);
                sb.append(" top ");
                sb.append(popupMenuLocateHelper.mAvailableBounds.top);
                sb.append(" right ");
                sb.append(popupMenuLocateHelper.mAvailableBounds.right);
                sb.append(" bottom ");
                sb.append(popupMenuLocateHelper.mAvailableBounds.bottom);
                sb.append("] result y = ");
                Fragment$5$$ExternalSyntheticOutline0.m(this.y, "PopupMenuLocateHelper", sb);
            }
            Rect rect4 = popupMenuDomain.mMainMenu;
            int i6 = rect4.left;
            int i7 = this.y;
            rect4.set(i6, i7, rect4.right, popupMenuLocateHelper.mMainMenuHeight + i7);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DefaultPopupMenuConfigRule implements PopupMenuConfigRule {
        public boolean mEnabled = true;

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public Rect getDisplayFrame() {
            return PopupMenuLocateHelper.EMPTY_OUTSETS;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public Rect getOutsets() {
            return PopupMenuLocateHelper.EMPTY_OUTSETS;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public boolean getPopupMenuRuleEnabled() {
            return this.mEnabled;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
            return super.getPopupMenuVerticalRuleEnabled();
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getType() {
            return 2;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public void setPopupMenuRuleEnabled(boolean z) {
            this.mEnabled = z;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
            super.setPopupMenuVerticalRuleEnabled(z);
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("PopupMenuLocateHelper", 3);
        EMPTY_OUTSETS = new Rect();
        DEFAULT_ANCHOR_OUTSETS = new Rect();
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$8] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$9] */
    /* JADX WARN: Type inference failed for: r6v3, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$1] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$2] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$3] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$4] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$6] */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$5] */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.coui.appcompat.poplist.PopupMenuLocateHelper$7] */
    public PopupMenuLocateHelper(Context context) throws Resources.NotFoundException {
        this.mStatusBarMargin = 0;
        this.mNavigationBarMargin = 0;
        this.mMinGapBetweenMainAndSubMenu = 0;
        this.mHorizontalOverlapBetweenMainAndSubMenu = 0;
        this.mVerticalOverlapBetweenMainAndSubMenu = 0;
        this.mStatusBarMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_top_status_bar_margin);
        this.mNavigationBarMargin = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_bottom_navigation_bar_margin);
        this.mMinGapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_min_gap_to_top);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_main_menu_shrink_width);
        this.mHorizontalOverlapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_horizontal_overlap_between_main_and_sub_menu);
        this.mVerticalOverlapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_vertical_overlap_between_main_and_sub_menu);
        PopupMenuDomain popupMenuDomain = new PopupMenuDomain();
        popupMenuDomain.mWindow = new Rect();
        popupMenuDomain.mAnchor = new Rect();
        popupMenuDomain.mMainMenu = new Rect();
        popupMenuDomain.mMainMenuRelocated = new Rect();
        popupMenuDomain.mSubMenu = new Rect();
        popupMenuDomain.mPopup = new Rect();
        popupMenuDomain.mSubMenuAnchor = new Rect();
        popupMenuDomain.mAnchorOutsets = new Rect();
        popupMenuDomain.mWindowBarriers = new Rect();
        new Rect();
        popupMenuDomain.mMainMenuCenterAlign = false;
        popupMenuDomain.mMainMenuPopupSide = 0;
        popupMenuDomain.mPathAnchorMode = 0;
        popupMenuDomain.mResolvedPathAnchorSlot = 1;
        popupMenuDomain.mLastPathAnchorX = 0.0f;
        popupMenuDomain.mLastPathAnchorY = 0.0f;
        popupMenuDomain.mPathAnchorModeOverride = -1;
        popupMenuDomain.mPathAnchorAutoPaddingOverride = Float.NaN;
        this.mDomain = popupMenuDomain;
        PopupMenuRuleExecutor popupMenuRuleExecutor = new PopupMenuRuleExecutor();
        popupMenuRuleExecutor.mPopupMenuControlRuleExecutor = new PopupMenuRuleExecutor.AnonymousClass1();
        PopupMenuRuleExecutor.AnonymousClass2 anonymousClass2 = new PopupMenuRuleExecutor.AnonymousClass2();
        anonymousClass2.this$0 = popupMenuRuleExecutor;
        VarHandle.storeStoreFence();
        popupMenuRuleExecutor.mPopupMenuConfigRuleExecutor = anonymousClass2;
        VarHandle.storeStoreFence();
        this.mExecutor = popupMenuRuleExecutor;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_default_vertical_gap_to_anchor);
        DEFAULT_ANCHOR_OUTSETS.set(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        this.mWindowConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.1
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mApplicationWindow;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 0;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mWindowLeftBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.2
            public final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 0;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                Rect rect = this.mDisplayFrame;
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                rect.set(0, 0, Math.max(popupMenuLocateHelper.mResponsiveUIModel.margin(), popupMenuLocateHelper.mContentVisibleBounds.left), Math.abs(popupMenuLocateHelper.mApplicationWindow.height()));
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mWindowRightBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.3
            public final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 2;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                int iMax = Math.max(popupMenuLocateHelper.mResponsiveUIModel.margin(), popupMenuLocateHelper.mApplicationWindow.right - popupMenuLocateHelper.mContentVisibleBounds.right);
                Rect rect = this.mDisplayFrame;
                Rect rect2 = popupMenuLocateHelper.mApplicationWindow;
                int i = rect2.right;
                rect.set(i - iMax, 0, i, Math.abs(rect2.height()));
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mWindowTopBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.4
            public final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                Rect rect = this.mDisplayFrame;
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                rect.set(0, 0, Math.abs(popupMenuLocateHelper.mApplicationWindow.width()), popupMenuLocateHelper.mContentVisibleBounds.top + popupMenuLocateHelper.mStatusBarMargin);
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mWindowBottomBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.6
            public final Rect mDisplayFrame = new Rect();
            public final Rect mDisplayFrameOutsets;

            {
                this.mDisplayFrameOutsets = new Rect(0, PopupMenuLocateHelper.this.mNavigationBarMargin, 0, 0);
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 3;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                Rect rect = popupMenuLocateHelper.mApplicationWindow;
                int i = rect.bottom;
                this.mDisplayFrame.set(0, i - (i - popupMenuLocateHelper.mContentVisibleBounds.bottom), Math.abs(rect.width()), popupMenuLocateHelper.mApplicationWindow.bottom);
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return this.mDisplayFrameOutsets;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mWindowCutoutBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.5
            public final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                DisplayCutout displayCutout = popupMenuLocateHelper.mDisplayCutout;
                if (displayCutout == null) {
                    return -1;
                }
                if (!displayCutout.getBoundingRectTop().isEmpty()) {
                    return 1;
                }
                if (popupMenuLocateHelper.mDisplayCutout.getBoundingRectBottom().isEmpty()) {
                    return !popupMenuLocateHelper.mDisplayCutout.getBoundingRectLeft().isEmpty() ? popupMenuLocateHelper.mIgnoreLeftCutoutBarrier ? -1 : 0 : (popupMenuLocateHelper.mDisplayCutout.getBoundingRectRight().isEmpty() || popupMenuLocateHelper.mIgnoreRightCutoutBarrier) ? -1 : 2;
                }
                return 3;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                this.mDisplayFrame.setEmpty();
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                DisplayCutout displayCutout = popupMenuLocateHelper.mDisplayCutout;
                if (displayCutout == null) {
                    return this.mDisplayFrame;
                }
                if (!displayCutout.getBoundingRectTop().isEmpty()) {
                    this.mDisplayFrame.set(0, 0, popupMenuLocateHelper.mApplicationWindow.width(), Math.max(popupMenuLocateHelper.mContentVisibleBounds.top, popupMenuLocateHelper.mDisplayCutout.getBoundingRectTop().bottom));
                } else if (!popupMenuLocateHelper.mDisplayCutout.getBoundingRectBottom().isEmpty()) {
                    this.mDisplayFrame.set(0, popupMenuLocateHelper.mDisplayCutout.getBoundingRectBottom().top, Math.abs(popupMenuLocateHelper.mApplicationWindow.width()), popupMenuLocateHelper.mApplicationWindow.bottom);
                } else if (!popupMenuLocateHelper.mDisplayCutout.getBoundingRectLeft().isEmpty()) {
                    boolean z = popupMenuLocateHelper.mIgnoreLeftCutoutBarrier;
                    Rect rect = this.mDisplayFrame;
                    if (z) {
                        return rect;
                    }
                    rect.set(0, 0, popupMenuLocateHelper.mDisplayCutout.getBoundingRectLeft().right, Math.abs(popupMenuLocateHelper.mApplicationWindow.height()));
                } else if (!popupMenuLocateHelper.mDisplayCutout.getBoundingRectRight().isEmpty()) {
                    boolean z2 = popupMenuLocateHelper.mIgnoreRightCutoutBarrier;
                    Rect rect2 = this.mDisplayFrame;
                    if (z2) {
                        return rect2;
                    }
                    int i = popupMenuLocateHelper.mDisplayCutout.getBoundingRectRight().left;
                    Rect rect3 = popupMenuLocateHelper.mApplicationWindow;
                    rect2.set(i, 0, rect3.right, Math.abs(rect3.height()));
                }
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mContextAnchorConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.7
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mAnchorBounds;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mDefaultAnchorConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.8
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mAnchorBounds;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.DEFAULT_ANCHOR_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        this.mSubmenuAnchorConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.9
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mSubmenuAnchorBounds;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ boolean getPopupMenuVerticalRuleEnabled() {
                return super.getPopupMenuVerticalRuleEnabled();
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 3;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public /* bridge */ /* synthetic */ void setPopupMenuVerticalRuleEnabled(boolean z) {
                super.setPopupMenuVerticalRuleEnabled(z);
            }
        };
        AnonymousClass10 anonymousClass10 = new AnonymousClass10(2);
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMainMenuLocateXRule = anonymousClass10;
        AnonymousClass13 anonymousClass13 = new AnonymousClass13();
        anonymousClass13.this$0 = this;
        anonymousClass13.y = 0;
        VarHandle.storeStoreFence();
        this.mMainMenuLocateYRule = anonymousClass13;
        PopupMenuLocateHelper$$ExternalSyntheticLambda0 popupMenuLocateHelper$$ExternalSyntheticLambda0 = new PopupMenuLocateHelper$$ExternalSyntheticLambda0();
        popupMenuLocateHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMainMenuGlobalOffsetRule = popupMenuLocateHelper$$ExternalSyntheticLambda0;
        AnonymousClass10 anonymousClass102 = new AnonymousClass10(3);
        anonymousClass102.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMainMenuRelocateRule = anonymousClass102;
        AnonymousClass10 anonymousClass103 = new AnonymousClass10(4);
        anonymousClass103.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubMenuLocateRule = anonymousClass103;
        AnonymousClass10 anonymousClass104 = new AnonymousClass10(0);
        anonymousClass104.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMainMenuCenterLocateXRule = anonymousClass104;
        AnonymousClass10 anonymousClass105 = new AnonymousClass10(1);
        anonymousClass105.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMainMenuCenterLocateYRule = anonymousClass105;
    }

    private void setSubmenuAnchor(View view) {
        PopupMenuDomain popupMenuDomain = this.mDomain;
        popupMenuDomain.mAnchorView = view;
        if (this.mMainMenuView != null) {
            int left = 0;
            View view2 = view;
            int top = 0;
            while (view2 != null && view2 != this.mMainMenuView) {
                left += view2.getLeft();
                top += view2.getTop();
                if (!(view2.getParent() instanceof View)) {
                    break;
                }
                view2 = (View) view2.getParent();
                left -= view2.getScrollX();
                top -= view2.getScrollY();
            }
            if (view2 == this.mMainMenuView) {
                Rect rect = this.mSubmenuAnchorBounds;
                Rect rect2 = popupMenuDomain.mMainMenu;
                int i = rect2.left;
                rect.set(i + left, rect2.top + top, view.getWidth() + i + left, view.getHeight() + popupMenuDomain.mMainMenu.top + top);
                if (COUI_DEBUG) {
                    Rect rect3 = new Rect();
                    view.getGlobalVisibleRect(rect3);
                    StringBuilder sb = new StringBuilder("setSubmenuAnchor: pure layout bounds=");
                    sb.append(this.mSubmenuAnchorBounds);
                    sb.append(", transformed bounds=");
                    sb.append(rect3);
                    sb.append(", relativeLeft=");
                    RectList$$ExternalSyntheticOutline0.m(left, top, ", relativeTop=", ", mainMenu=", sb);
                    sb.append(popupMenuDomain.mMainMenu);
                    sb.append(", mainMenuTY=");
                    sb.append(this.mMainMenuView.getTranslationY());
                    sb.append(", mainMenuSY=");
                    sb.append(this.mMainMenuView.getScaleY());
                    Log.d("PopupMenuLocateHelper", sb.toString());
                    return;
                }
                return;
            }
        }
        view.getGlobalVisibleRect(this.mSubmenuAnchorBounds);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void findAllBarrierRulesAndExecute(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof PopupMenuConfigRule) {
            PopupMenuConfigRule popupMenuConfigRule = (PopupMenuConfigRule) view;
            if (popupMenuConfigRule.getType() == 2) {
                this.mExecutor.execute$1(popupMenuConfigRule, this.mDomain);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                findAllBarrierRulesAndExecute(viewGroup.getChildAt(i));
            }
        }
    }

    public PopupMenuDomain getDomain() {
        return this.mDomain;
    }

    public int getMainMenuHeight() {
        return this.mMainMenuHeight;
    }

    public int getMainMenuWidth() {
        return this.mMainMenuWidth;
    }

    public int getMaxMainMenuHeight() {
        return this.mDomain.getAvailableRectHeight();
    }

    public int getMaxSubMenuHeight() {
        boolean zIsCurrentContainerSmallScreen = isCurrentContainerSmallScreen();
        PopupMenuDomain popupMenuDomain = this.mDomain;
        return zIsCurrentContainerSmallScreen ? popupMenuDomain.getAvailableRectHeight() : popupMenuDomain.getAvailableRectHeight() - this.mMinGapBetweenMainAndSubMenu;
    }

    public int getSubMenuHeight() {
        return this.mSubMenuHeight;
    }

    public int getSubMenuWidth() {
        return this.mSubMenuWidth;
    }

    public final int getWindowLeft(View view) {
        int[] iArr = this.mTempLocation;
        if (view == null) {
            Log.e("UIUtil", "getLocationOnScreen error, view = " + view + ", position = " + iArr);
        } else if (COUIVersionUtil.checkOPlusViewSubSDK(37, 4)) {
            int[] locationOnScreen = com.oplus.wrapper.view.View.getLocationOnScreen(view);
            iArr[0] = locationOnScreen[0];
            iArr[1] = locationOnScreen[1];
        } else {
            view.getLocationOnScreen(iArr);
        }
        int i = iArr[0];
        view.getLocationInWindow(iArr);
        return i - iArr[0];
    }

    public final boolean isCurrentContainerSmallScreen() {
        ResponsiveUIModel responsiveUIModel = this.mResponsiveUIModel;
        return responsiveUIModel != null && responsiveUIModel.windowSizeClass().getWindowTotalSizeClass() == WindowTotalSizeClass.Compact;
    }

    public final void prepareShowMainMenu(int i, int i2, boolean z) {
        this.mLocateFromAboveAnchorToBelow = z;
        PopupMenuDomain popupMenuDomain = this.mDomain;
        popupMenuDomain.getAvailableRect(this.mAvailableBounds);
        this.mMainMenuWidth = Math.min(i, Math.abs(this.mAvailableBounds.width()));
        this.mMainMenuHeight = Math.min(i2, Math.abs(this.mAvailableBounds.height()));
        boolean z2 = this.mCenterAlign;
        PopupMenuRuleExecutor popupMenuRuleExecutor = this.mExecutor;
        if (z2) {
            popupMenuRuleExecutor.execute$1(this.mMainMenuCenterLocateXRule, popupMenuDomain);
            popupMenuRuleExecutor.execute$1(this.mMainMenuCenterLocateYRule, popupMenuDomain);
        } else {
            popupMenuRuleExecutor.execute$1(this.mMainMenuLocateXRule, popupMenuDomain);
            popupMenuRuleExecutor.execute$1(this.mMainMenuLocateYRule, popupMenuDomain);
        }
        popupMenuRuleExecutor.execute$1(this.mMainMenuGlobalOffsetRule, popupMenuDomain);
        popupMenuDomain.dump();
        StringBuilder sb = popupMenuRuleExecutor.mConfigRulesRecord;
        if (sb != null) {
            COUILog.i("PopupMenuRuleExecutor", sb.toString());
        } else {
            COUILog.e("PopupMenuRuleExecutor", "No config rules record! Not initialized!");
        }
    }

    public final void prepareShowSubMenu(View view, View view2, int i, int i2, boolean z) {
        PopupMenuDomain popupMenuDomain = this.mDomain;
        this.mMainMenuView = view;
        this.mIsRtl = z;
        boolean zIsCurrentContainerSmallScreen = isCurrentContainerSmallScreen();
        setSubmenuAnchor(view2);
        this.mSubMenuWidth = Math.min(i, Math.abs(this.mAvailableBounds.width()));
        this.mSubMenuHeight = Math.min(i2, Math.abs(this.mAvailableBounds.height()) - (zIsCurrentContainerSmallScreen ? this.mMinGapBetweenMainAndSubMenu : 0));
        AnonymousClass9 anonymousClass9 = this.mSubmenuAnchorConfigRule;
        PopupMenuRuleExecutor popupMenuRuleExecutor = this.mExecutor;
        popupMenuRuleExecutor.execute$1(anonymousClass9, popupMenuDomain);
        popupMenuRuleExecutor.execute$1(this.mMainMenuRelocateRule, popupMenuDomain);
        popupMenuRuleExecutor.execute$1(this.mSubMenuLocateRule, popupMenuDomain);
        popupMenuDomain.dump();
    }

    public void setCenterAlign(boolean z) {
        this.mCenterAlign = z;
        this.mDomain.mMainMenuCenterAlign = z;
    }

    public void setSubMenuAnchorIsFirstItem(boolean z) {
        this.mDomain.getClass();
    }
}
