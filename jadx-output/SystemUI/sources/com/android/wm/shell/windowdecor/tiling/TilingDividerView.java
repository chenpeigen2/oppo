package com.android.wm.shell.windowdecor.tiling;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.DeviceConfig;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.common.split.DividerHandleView;
import com.android.wm.shell.common.split.DividerRoundedCorner;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.windowdecor.DragDetector;
import com.oplus.flexibletask.utils.FlexibleUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TilingDividerView extends FrameLayout implements View.OnTouchListener, DragDetector.MotionEventHandler {
    public static final float HANDLE_ALPHA = 0.9f;
    public static final long TOUCH_ANIMATION_DURATION = 150;
    public static final long TOUCH_RELEASE_ANIMATION_DURATION = 200;
    private final Rect backgroundRect;
    private DividerMoveCallback callback;
    private boolean canResize;
    private DividerRoundedCorner corners;
    private FrameLayout dividerBar;
    private final Rect dividerBounds;
    private DragDetector dragDetector;
    private DividerHandleView handle;
    private int handleRegionHeight;
    private int handleRegionWidth;
    private IntRange handleY;
    private boolean isDarkMode;
    private int lastAcceptedPos;
    private boolean moving;
    private final Paint paint;
    private boolean resized;
    private int startPos;
    private int touchElevation;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TilingDividerView";

    public TilingDividerView(Context context) {
        super(context);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }

    private final int getDividerColor() {
        return getContext().getResources().getColor(R.color.dim_foreground_light, getContext().getTheme());
    }

    @VisibleForTesting
    public static /* synthetic */ void getHandleY$annotations() {
    }

    private final int getTilingHandleColor(boolean z) {
        return getResources().getColor(z ? com.android.wm.shell.R.color.tiling_handle_background_dark : com.android.wm.shell.R.color.tiling_handle_background_light, null);
    }

    private final void initHandleYCoordinates() {
        int iHeight = this.dividerBounds.height();
        int i = this.handleRegionHeight;
        int i2 = (iHeight - i) / 2;
        this.handleY = new IntRange(i2, i + i2, 1);
    }

    private final boolean isWithinHandleRegion(int i) {
        IntRange intRange = this.handleY;
        return i <= intRange.getLast() && intRange.getFirst() <= i;
    }

    private final void releaseTouching() {
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setTouching(false, true);
        DividerHandleView dividerHandleView2 = this.handle;
        (dividerHandleView2 != null ? dividerHandleView2 : null).animate().setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setDuration(200L).translationZ(0.0f).start();
    }

    private final void setTouching() {
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setTouching(true, true);
        DividerHandleView dividerHandleView2 = this.handle;
        (dividerHandleView2 != null ? dividerHandleView2 : null).animate().setInterpolator(Interpolators.TOUCH_RESPONSE).setDuration(150L).translationZ(this.touchElevation).start();
    }

    public final int getHandleRegionWidth() {
        return this.handleRegionWidth;
    }

    public final IntRange getHandleY() {
        return this.handleY;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleMotionEvent(android.view.View r5, android.view.MotionEvent r6) {
        /*
            r4 = this;
            float r5 = r6.getRawX()
            int r5 = (int) r5
            float r0 = r6.getY()
            int r0 = (int) r0
            int r1 = r6.getActionMasked()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L6f
            if (r1 == r3) goto L42
            r0 = 2
            if (r1 == r0) goto L1c
            r5 = 3
            if (r1 == r5) goto L42
            goto L84
        L1c:
            boolean r6 = r4.canResize
            if (r6 != 0) goto L21
            return r3
        L21:
            boolean r6 = r4.moving
            if (r6 != 0) goto L29
            r4.startPos = r5
            r4.moving = r3
        L29:
            android.graphics.Rect r6 = r4.dividerBounds
            int r6 = r6.left
            int r6 = r6 + r5
            int r0 = r4.startPos
            int r6 = r6 - r0
            com.android.wm.shell.windowdecor.tiling.DividerMoveCallback r0 = r4.callback
            if (r0 != 0) goto L36
            goto L37
        L36:
            r2 = r0
        L37:
            boolean r6 = r2.onDividerMove(r6)
            if (r6 == 0) goto L84
            r4.lastAcceptedPos = r5
            r4.resized = r3
            goto L84
        L42:
            boolean r5 = r4.canResize
            if (r5 != 0) goto L47
            return r3
        L47:
            boolean r5 = r4.moving
            if (r5 == 0) goto L64
            boolean r5 = r4.resized
            if (r5 == 0) goto L64
            android.graphics.Rect r5 = r4.dividerBounds
            int r0 = r5.left
            int r1 = r4.lastAcceptedPos
            int r0 = r0 + r1
            int r1 = r4.startPos
            int r0 = r0 - r1
            r5.left = r0
            com.android.wm.shell.windowdecor.tiling.DividerMoveCallback r5 = r4.callback
            if (r5 != 0) goto L60
            goto L61
        L60:
            r2 = r5
        L61:
            r2.onDividerMovedEnd(r0, r6)
        L64:
            r5 = 0
            r4.moving = r5
            r4.canResize = r5
            r4.resized = r5
            r4.releaseTouching()
            goto L84
        L6f:
            boolean r0 = r4.isWithinHandleRegion(r0)
            if (r0 != 0) goto L76
            return r3
        L76:
            com.android.wm.shell.windowdecor.tiling.DividerMoveCallback r0 = r4.callback
            if (r0 != 0) goto L7b
            goto L7c
        L7b:
            r2 = r0
        L7c:
            r2.onDividerMoveStart(r5, r6)
            r4.setTouching()
            r4.canResize = r3
        L84:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.tiling.TilingDividerView.handleMotionEvent(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawRect(this.backgroundRect, this.paint);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.dividerBar = (FrameLayout) requireViewById(com.android.wm.shell.R.id.divider_bar);
        this.handle = (DividerHandleView) requireViewById(com.android.wm.shell.R.id.docked_divider_handle);
        this.corners = (DividerRoundedCorner) requireViewById(com.android.wm.shell.R.id.docked_divider_rounded_corner);
        this.touchElevation = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.docked_stack_divider_lift_elevation);
        setOnTouchListener(this);
        setWillNotDraw(false);
        this.paint.setColor(getDividerColor());
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (!DeviceConfig.getBoolean("systemui", "cursor_hover_states_enabled", false)) {
            return false;
        }
        if (motionEvent.getAction() == 9) {
            setHovering();
            return true;
        }
        if (motionEvent.getAction() != 10) {
            return false;
        }
        releaseHovering();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.split_divider_bar_width);
            int width = (getWidth() - dimensionPixelSize) / 2;
            int height = getHeight();
            this.backgroundRect.set(width, 0, dimensionPixelSize + width, height);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return isWithinHandleRegion((int) motionEvent.getY()) ? PointerIcon.getSystemIcon(getContext(), FlexibleUtils.FLEXIBLE_SYSTEM_EVENT_THERMAL_LEVEL_14) : PointerIcon.getSystemIcon(getContext(), 1000);
    }

    public final void onThemeChanged() {
        int dividerColor = getDividerColor();
        if (this.paint.getColor() != dividerColor) {
            this.paint.setColor(dividerColor);
            DividerRoundedCorner dividerRoundedCorner = this.corners;
            if (dividerRoundedCorner == null) {
                dividerRoundedCorner = null;
            }
            dividerRoundedCorner.setRoundCornerColor(this.paint.getColor(), true);
            invalidate();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        DragDetector dragDetector = this.dragDetector;
        if (dragDetector == null) {
            dragDetector = null;
        }
        return dragDetector.onMotionEvent(view, motionEvent);
    }

    public final void onUiModeChange(boolean z) {
        this.isDarkMode = z;
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setColor(getTilingHandleColor(z), true);
        this.paint.setColor(getDividerColor());
        DividerRoundedCorner dividerRoundedCorner = this.corners;
        (dividerRoundedCorner != null ? dividerRoundedCorner : null).setRoundCornerColor(this.paint.getColor(), true);
        invalidate();
    }

    @VisibleForTesting
    public final void releaseHovering() {
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setHovering(false, true);
        DividerHandleView dividerHandleView2 = this.handle;
        (dividerHandleView2 != null ? dividerHandleView2 : null).animate().setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setDuration(200L).translationZ(0.0f).start();
    }

    public final void setHandleRegionWidth(int i) {
        this.handleRegionWidth = i;
    }

    public final void setHandleY(IntRange intRange) {
        this.handleY = intRange;
    }

    @VisibleForTesting
    public final void setHovering() {
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setHovering(true, true);
        DividerHandleView dividerHandleView2 = this.handle;
        (dividerHandleView2 != null ? dividerHandleView2 : null).animate().setInterpolator(Interpolators.TOUCH_RESPONSE).setDuration(150L).translationZ(this.touchElevation).start();
    }

    public final void setup(DividerMoveCallback dividerMoveCallback, Rect rect, Size size, boolean z) throws Resources.NotFoundException {
        this.callback = dividerMoveCallback;
        this.dividerBounds.set(rect);
        this.isDarkMode = z;
        this.paint.setColor(getDividerColor());
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setIsLeftRightSplit(true);
        DividerHandleView dividerHandleView2 = this.handle;
        if (dividerHandleView2 == null) {
            dividerHandleView2 = null;
        }
        dividerHandleView2.setColor(getTilingHandleColor(z), false);
        DividerHandleView dividerHandleView3 = this.handle;
        if (dividerHandleView3 == null) {
            dividerHandleView3 = null;
        }
        dividerHandleView3.setAlpha(0.9f);
        DividerRoundedCorner dividerRoundedCorner = this.corners;
        if (dividerRoundedCorner == null) {
            dividerRoundedCorner = null;
        }
        dividerRoundedCorner.setIsLeftRightSplit(true);
        DividerRoundedCorner dividerRoundedCorner2 = this.corners;
        if (dividerRoundedCorner2 == null) {
            dividerRoundedCorner2 = null;
        }
        dividerRoundedCorner2.setRadiusResource(com.android.wm.shell.shared.R.dimen.desktop_windowing_freeform_rounded_corner_radius);
        DividerRoundedCorner dividerRoundedCorner3 = this.corners;
        (dividerRoundedCorner3 != null ? dividerRoundedCorner3 : null).setRoundCornerColor(this.paint.getColor(), false);
        this.handleRegionHeight = size.getHeight();
        this.handleRegionWidth = size.getWidth();
        initHandleYCoordinates();
        this.dragDetector = new DragDetector(this, 0L, ViewConfiguration.get(((FrameLayout) this).mContext).getScaledTouchSlop());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TilingDividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }

    public TilingDividerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }

    public TilingDividerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }
}
