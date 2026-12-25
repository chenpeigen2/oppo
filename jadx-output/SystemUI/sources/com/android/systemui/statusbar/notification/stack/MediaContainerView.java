package com.android.systemui.statusbar.notification.stack;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaContainerView extends ExpandableView {
    public int clipHeight;
    private Path clipPath;
    private RectF clipRect;
    public float cornerRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaContainerViewState extends ExpandableViewState {
        public boolean shouldBeVisible;

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public void copyFrom(ViewState viewState) {
            super.copyFrom(viewState);
            if (viewState instanceof MediaContainerViewState) {
                this.shouldBeVisible = ((MediaContainerViewState) viewState).shouldBeVisible;
            }
        }

        public final boolean getShouldBeVisible() {
            return this.shouldBeVisible;
        }

        public final void setShouldBeVisible(boolean z) {
            this.shouldBeVisible = z;
        }
    }

    public MediaContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.clipRect = new RectF();
        this.clipPath = new Path();
        setWillNotDraw(false);
        this.cornerRadius = getContext().getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public ExpandableViewState createExpandableViewState() {
        return new MediaContainerViewState();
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
        return this.clipHeight;
    }

    public final Path getClipPath() {
        return this.clipPath;
    }

    public final RectF getClipRect() {
        return this.clipRect;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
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

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.cornerRadius = getContext().getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect clipBounds = canvas.getClipBounds();
        clipBounds.top = getClipTopAmount();
        clipBounds.bottom = getActualHeight() - getClipBottomAmount();
        Rect clipRect = getClipRect();
        clipBounds.top = clipRect.top;
        clipBounds.bottom = clipRect.bottom;
        clipBounds.left = clipRect.left;
        clipBounds.right = clipRect.right;
        float fMin = Math.min(Math.max(this.cornerRadius, getRoundableState().getMaxRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()), clipBounds.right / 2.0f);
        this.clipRect.set(clipBounds);
        this.clipPath.reset();
        this.clipPath.addRoundRect(this.clipRect, fMin, fMin, Path.Direction.CW);
        canvas.clipPath(this.clipPath);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable) {
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public long performRemoveAnimation(long j, long j2, float f, boolean z, boolean z2, Runnable runnable, Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        return 0L;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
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
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public void setClipHeight(int i) {
        this.clipHeight = i;
    }

    public final void setClipPath(Path path) {
        this.clipPath = path;
    }

    public final void setClipRect(RectF rectF) {
        this.clipRect = rectF;
    }

    public final void setCornerRadius(float f) {
        this.cornerRadius = f;
    }

    public final void setKeyguardVisibility(boolean z) {
        ExpandableViewState viewState = getViewState();
        if (viewState instanceof MediaContainerViewState) {
            ((MediaContainerViewState) viewState).setShouldBeVisible(z);
        }
        setVisibility(z ? 0 : 8);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        ExpandableViewState viewState = getViewState();
        MediaContainerViewState mediaContainerViewState = viewState instanceof MediaContainerViewState ? (MediaContainerViewState) viewState : null;
        if (mediaContainerViewState == null || (mediaContainerViewState.getShouldBeVisible() ? i != 8 : i == 8)) {
            super.setVisibility(i);
        }
        ExpandableViewState viewState2 = getViewState();
        if ((viewState2 instanceof MediaContainerViewState) && !((MediaContainerViewState) viewState2).getShouldBeVisible() && i == 0) {
            Log.wtf("MediaContainerView", "MediaContainerView should be GONE but its visibility changed to VISIBLE");
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void updateClipping$1() {
        if (getClipHeight() != getActualHeight()) {
            setClipHeight(getActualHeight());
        }
        super.updateClipping$1();
        invalidate();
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
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }
}
