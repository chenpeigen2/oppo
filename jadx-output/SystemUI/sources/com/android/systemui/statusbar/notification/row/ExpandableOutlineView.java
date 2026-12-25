package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl;
import com.oplusos.systemui.common.BaseViewBinder;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ExpandableOutlineView extends ExpandableView {
    public static final Path EMPTY_PATH = new Path();
    public boolean mAlwaysRoundBothCorners;
    public boolean mDismissUsingRowTranslationX;
    public boolean mHasCustomOutline;
    public float mOutlineAlpha;
    public final Rect mOutlineRect;
    public OplusExpandableOutlineViewEx mOutlineViewEx;
    public final AnonymousClass1 mProvider;
    public RoundableState mRoundableState;
    public final float[] mTmpCornerRadii;
    public final Path mTmpPath;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.ViewOutlineProvider, com.android.systemui.statusbar.notification.row.ExpandableOutlineView$1] */
    public ExpandableOutlineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOutlineRect = new Rect();
        this.mOutlineAlpha = -1.0f;
        this.mTmpPath = new Path();
        this.mDismissUsingRowTranslationX = true;
        this.mTmpCornerRadii = new float[8];
        ?? r1 = new ViewOutlineProvider() { // from class: com.android.systemui.statusbar.notification.row.ExpandableOutlineView.1
            /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
            @Override // android.view.ViewOutlineProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void getOutline(android.view.View r5, android.graphics.Outline r6) {
                /*
                    r4 = this;
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r5 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    boolean r0 = r5.mHasCustomOutline
                    r1 = 0
                    if (r0 != 0) goto L66
                    boolean r5 = r5.hasRoundedCorner()
                    if (r5 != 0) goto L66
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r5 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    boolean r0 = r5.mAlwaysRoundBothCorners
                    if (r0 != 0) goto L66
                    boolean r0 = r5.mDismissUsingRowTranslationX
                    if (r0 != 0) goto L1d
                    float r5 = r5.getTranslation()
                    int r5 = (int) r5
                    goto L1e
                L1d:
                    r5 = r1
                L1e:
                    int r0 = java.lang.Math.max(r5, r1)
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r2 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    com.android.systemui.statusbar.notification.row.OplusExpandableViewEx r2 = r2.mExpandableViewEx
                    int r2 = r2.getClipWidth()
                    int r2 = r2 / 2
                    int r2 = r2 + r0
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r0 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    int r3 = r0.mClipTopAmount
                    int r0 = r0.mTopOverlap
                    int r0 = java.lang.Math.max(r3, r0)
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r3 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    int r3 = r3.getWidth()
                    int r5 = java.lang.Math.min(r5, r1)
                    int r5 = r5 + r3
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r1 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    com.android.systemui.statusbar.notification.row.OplusExpandableViewEx r1 = r1.mExpandableViewEx
                    int r1 = r1.getClipWidth()
                    int r1 = r1 / 2
                    int r5 = r5 - r1
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r1 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    int r3 = r1.mClipBottomAmount
                    int r1 = r1.mBottomOverlap
                    int r1 = java.lang.Math.max(r3, r1)
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r3 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    int r3 = r3.getActualHeight()
                    int r3 = r3 - r1
                    int r1 = java.lang.Math.max(r3, r0)
                    r6.setRect(r2, r0, r5, r1)
                    goto L8e
                L66:
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r5 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    android.graphics.Path r5 = r5.getClipPath(r1)
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r0 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx r0 = r0.mOutlineViewEx
                    com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r0 = (com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl) r0
                    r0.getClass()
                    java.lang.Class<com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt> r0 = com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt.class
                    com.android.systemui.DependencyEx r1 = com.android.systemui.DependencyEx.sDependency
                    java.lang.Object r0 = r1.getDependency(r0)
                    com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt r0 = (com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt) r0
                    if (r0 == 0) goto L89
                    com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl r0 = (com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl) r0
                    boolean r0 = r0.isHorizontalSwitch
                    r1 = 1
                    if (r0 != r1) goto L89
                    r5 = 0
                L89:
                    if (r5 == 0) goto L8e
                    r6.setPath(r5)
                L8e:
                    com.android.systemui.statusbar.notification.row.ExpandableOutlineView r4 = com.android.systemui.statusbar.notification.row.ExpandableOutlineView.this
                    float r4 = r4.mOutlineAlpha
                    r6.setAlpha(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.ExpandableOutlineView.AnonymousClass1.getOutline(android.view.View, android.graphics.Outline):void");
            }
        };
        this.mProvider = r1;
        this.mOutlineViewEx = (OplusExpandableOutlineViewEx) makeEx();
        setOutlineProvider(r1);
        this.mAlwaysRoundBothCorners = getResources().getBoolean(R.bool.config_clipNotificationsToOutline);
        float fCalculateMaxRadius = calculateMaxRadius();
        RoundableState roundableState = this.mRoundableState;
        if (roundableState == null) {
            this.mRoundableState = new RoundableState(this, this, fCalculateMaxRadius);
        } else {
            roundableState.setMaxRadius(fCalculateMaxRadius);
        }
        setClipToOutline(this.mAlwaysRoundBothCorners);
    }

    public void applyRoundnessAndInvalidate() {
        ExpandableOutlineView expandableOutlineView;
        if (this.mOutlineViewEx.getOplusStyle() && (expandableOutlineView = (ExpandableOutlineView) this.mOutlineViewEx.getView()) != null) {
            int clipTopAmount = expandableOutlineView.getClipTopAmount();
            int actualHeight = expandableOutlineView.getActualHeight() - expandableOutlineView.getClipBottomAmount();
            if (actualHeight < clipTopAmount) {
                actualHeight = clipTopAmount;
            }
            int minimumHeightForClipping = expandableOutlineView.getMinimumHeightForClipping();
            if (actualHeight < minimumHeightForClipping) {
                actualHeight = minimumHeightForClipping;
            }
            if (clipTopAmount >= actualHeight) {
                return;
            }
        }
        invalidateOutline();
        super.applyRoundnessAndInvalidate();
    }

    public float calculateMaxRadius() {
        return this.mAlwaysRoundBothCorners ? getResources().getDimension(R.dimen.notification_shadow_radius) : r0.getDimensionPixelSize(R.dimen.notification_corner_radius);
    }

    public boolean childNeedsClipping(View view) {
        return this.mExpandableViewEx.childNeedsClipping(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[PHI: r0
  0x001d: PHI (r0v12 android.graphics.Path) = (r0v4 android.graphics.Path), (r0v14 android.graphics.Path) binds: [B:21:0x0037, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f A[PHI: r0
  0x001f: PHI (r0v7 android.graphics.Path) = 
  (r0v4 android.graphics.Path)
  (r0v4 android.graphics.Path)
  (r0v14 android.graphics.Path)
  (r0v14 android.graphics.Path)
 binds: [B:19:0x0033, B:21:0x0037, B:8:0x0017, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean drawChild(android.graphics.Canvas r6, android.view.View r7, long r8) {
        /*
            r5 = this;
            r6.save()
            boolean r0 = r5.childNeedsClipping(r7)
            r1 = 0
            if (r0 == 0) goto L22
            android.graphics.Path r0 = r5.getCustomClipPath(r7)
            if (r0 != 0) goto L15
            r0 = 0
            android.graphics.Path r0 = r5.getClipPath(r0)
        L15:
            boolean r2 = r5.mDismissUsingRowTranslationX
            if (r2 == 0) goto L1f
            boolean r2 = r7 instanceof com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer
            if (r2 == 0) goto L1f
        L1d:
            r2 = r1
            goto L3c
        L1f:
            r2 = r0
            r0 = r1
            goto L3c
        L22:
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.row.NotificationContentView
            if (r0 == 0) goto L3a
            android.graphics.Path r0 = r5.getCustomClipPath(r7)
            if (r0 != 0) goto L31
            r0 = 1
            android.graphics.Path r0 = r5.getClipPath(r0)
        L31:
            boolean r2 = r5.mDismissUsingRowTranslationX
            if (r2 == 0) goto L1f
            boolean r2 = r7 instanceof com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer
            if (r2 == 0) goto L1f
            goto L1d
        L3a:
            r0 = r1
            r2 = r0
        L3c:
            boolean r3 = r7 instanceof com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer
            if (r3 == 0) goto L4f
            r3 = r7
            com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r3 = (com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer) r3
            com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx r4 = r5.mOutlineViewEx
            com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl r4 = (com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl) r4
            boolean r4 = r4.isSkipClipForCapture
            if (r4 != 0) goto L4c
            r1 = r0
        L4c:
            r3.setChildClipPath(r1)
        L4f:
            if (r2 == 0) goto L5c
            com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx r0 = r5.mOutlineViewEx
            boolean r0 = r0.noChangeClipPath(r7, r5)
            if (r0 == 0) goto L5c
            r6.clipPath(r2)
        L5c:
            boolean r5 = super.drawChild(r6, r7, r8)
            r6.restore()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.ExpandableOutlineView.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        super.dump(indentingPrintWriterAsIndenting, strArr);
        ExpandableOutlineView$$ExternalSyntheticLambda0 expandableOutlineView$$ExternalSyntheticLambda0 = new ExpandableOutlineView$$ExternalSyntheticLambda0();
        expandableOutlineView$$ExternalSyntheticLambda0.f$0 = this;
        expandableOutlineView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, expandableOutlineView$$ExternalSyntheticLambda0);
    }

    public int getBackgroundBottom() {
        return this.mHasCustomOutline ? this.mOutlineRect.bottom : getActualHeight() - getClipBottomAmount();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public int getClipHeight() {
        return this.mHasCustomOutline ? this.mOutlineRect.height() : super.getClipHeight();
    }

    public final Path getClipPath(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        float maxRadius = this.mAlwaysRoundBothCorners ? getMaxRadius() : getTopCornerRadius();
        if (this.mHasCustomOutline) {
            Rect rect = this.mOutlineRect;
            int i5 = rect.left;
            int i6 = rect.top;
            int i7 = rect.right;
            i = i6;
            i2 = i5;
            i3 = rect.bottom;
            i4 = i7;
        } else {
            int translation = (this.mDismissUsingRowTranslationX || z) ? 0 : (int) getTranslation();
            int i8 = (int) (this.mExtraWidthForClipping / 2.0f);
            int clipWidth = ((this.mExpandableViewEx.getClipWidth() / 2) + Math.max(translation, 0)) - i8;
            int iMax = Math.max(this.mClipTopAmount, this.mTopOverlap);
            int iMin = (Math.min(translation, 0) + (getWidth() + i8)) - (this.mExpandableViewEx.getClipWidth() / 2);
            Math.max(this.mClipBottomAmount, this.mBottomOverlap);
            int iMax2 = Math.max(this.mMinimumHeightForClipping, Math.max((getActualHeight() - this.mClipBottomAmount) - this.mExpandableViewEx.getActualClipHeight(), (int) (iMax + maxRadius)));
            i = iMax;
            i2 = clipWidth;
            i4 = iMin;
            i3 = iMax2;
        }
        if (i3 - i == 0) {
            this.mOutlineViewEx.syncClipCanvasToBgView(maxRadius, i2, i, 0.0f, i4, i3);
            return EMPTY_PATH;
        }
        float maxRadius2 = this.mAlwaysRoundBothCorners ? getMaxRadius() : getBottomCornerRadius();
        int i9 = i4;
        int i10 = i2;
        int i11 = i;
        int i12 = i3;
        getRoundedRectPath(i10, i11, i9, i12, maxRadius, maxRadius2, this.mTmpPath);
        this.mOutlineViewEx.syncClipCanvasToBgView(maxRadius, i10, i11, maxRadius2, i9, i12);
        return this.mTmpPath;
    }

    public Path getCustomClipPath(View view) {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public float getOutlineAlpha() {
        return this.mOutlineAlpha;
    }

    public Rect getOutlineRect() {
        return this.mOutlineRect;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getOutlineTranslation() {
        if (this.mHasCustomOutline) {
            return this.mOutlineRect.left;
        }
        if (this.mDismissUsingRowTranslationX) {
            return 0;
        }
        return (int) getTranslation();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public RoundableState getRoundableState() {
        return this.mRoundableState;
    }

    public final void getRoundedRectPath(int i, int i2, int i3, int i4, float f, float f2, Path path) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            LogUtil.w(LogUtil.TAG_COMMON, "ExpandableOutlineView", "getRoundedRectPath Not running on the main thread!");
        }
        path.reset();
        float[] fArr = this.mTmpCornerRadii;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f;
        fArr[3] = f;
        fArr[4] = f2;
        fArr[5] = f2;
        fArr[6] = f2;
        fArr[7] = f2;
        OplusExpandableOutlineViewEx oplusExpandableOutlineViewEx = this.mOutlineViewEx;
        oplusExpandableOutlineViewEx.getRoundedRectPath(i, i2, i3, i4, fArr, path, oplusExpandableOutlineViewEx.shouldUseSmoothClip());
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    public final boolean isClippingNeeded() {
        return this.mAlwaysRoundBothCorners || this.mHasCustomOutline || ((getTranslation() > 0.0f ? 1 : (getTranslation() == 0.0f ? 0 : -1)) != 0 && !this.mDismissUsingRowTranslationX);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public BaseViewBinder makeEx() {
        if (this.mOutlineViewEx == null) {
            OplusExpandableOutlineViewEx oplusExpandableOutlineViewEx = (OplusExpandableOutlineViewEx) DependencyEx.sDependency.createNewInstance(OplusExpandableOutlineViewEx.class);
            this.mOutlineViewEx = oplusExpandableOutlineViewEx;
            oplusExpandableOutlineViewEx.bind(this);
        }
        return this.mOutlineViewEx;
    }

    public boolean needsOutline() {
        return isChildInGroup() ? isGroupExpanded() && !isGroupExpansionChanging() : (isSummaryWithChildren() && isGroupExpanded() && !isGroupExpansionChanging()) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public final boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return this.mOutlineViewEx.getOplusStyle() ? this.mOutlineViewEx.requestBottomRoundness(f, sourceType, z) : super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public final boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return this.mOutlineViewEx.getOplusStyle() ? this.mOutlineViewEx.requestTopRoundness(f, sourceType, z) : super.requestTopRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setActualHeight(int i, boolean z) {
        int actualHeight = getActualHeight();
        super.setActualHeight(i, z);
        if (actualHeight != i) {
            applyRoundnessAndInvalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setBottomOverlap(int i) {
        int i2 = this.mBottomOverlap;
        super.setBottomOverlap(i);
        if (i2 != i) {
            applyRoundnessAndInvalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipBottomAmount(int i) {
        int clipBottomAmount = getClipBottomAmount();
        super.setClipBottomAmount(i);
        if (clipBottomAmount != i) {
            applyRoundnessAndInvalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipTopAmount(int i) {
        int clipTopAmount = getClipTopAmount();
        super.setClipTopAmount(i);
        if (clipTopAmount != i) {
            applyRoundnessAndInvalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setExtraWidthForClipping(float f) {
        super.setExtraWidthForClipping(f);
        invalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setMinimumHeightForClipping(int i) {
        super.setMinimumHeightForClipping(i);
        invalidate();
    }

    public void setOutlineAlpha(float f) {
        if (f != this.mOutlineAlpha) {
            this.mOutlineAlpha = f;
            applyRoundnessAndInvalidate();
        }
    }

    public final void setOutlineRect(float f, float f2, float f3, float f4) {
        OplusExpandableOutlineViewEx oplusExpandableOutlineViewEx = this.mOutlineViewEx;
        boolean z = this.mDismissUsingRowTranslationX;
        int translation = (int) getTranslation();
        ((OplusExpandableOutlineViewExImpl) oplusExpandableOutlineViewEx).getClass();
        this.mHasCustomOutline = true ^ ((z || translation == 0) ? false : true);
        this.mOutlineRect.set((int) f, (int) f2, (int) f3, (int) f4);
        this.mOutlineRect.bottom = (int) Math.max(f2, r6.bottom);
        this.mOutlineRect.right = (int) Math.max(f, r5.right);
        applyRoundnessAndInvalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setTopOverlap(int i) {
        int i2 = this.mTopOverlap;
        super.setTopOverlap(i);
        if (i2 != i) {
            applyRoundnessAndInvalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public void setOutlineRect(RectF rectF) {
        if (rectF != null) {
            setOutlineRect(rectF.left, rectF.top, rectF.right, rectF.bottom);
        } else {
            this.mHasCustomOutline = false;
            applyRoundnessAndInvalidate();
        }
    }
}
