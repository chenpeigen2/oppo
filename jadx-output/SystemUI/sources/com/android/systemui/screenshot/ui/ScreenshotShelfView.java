package com.android.systemui.screenshot.ui;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx;
import com.android.systemui.clipboardoverlay.ClipboardOverlayUtils;
import com.android.systemui.screenshot.FloatingWindowUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public View actionsContainer;
    public View actionsContainerBackground;
    public ImageView blurredScreenshotPreview;
    private WindowInsets currentWindowInsets;
    public final DisplayMetrics displayMetrics;
    private final GestureDetector gestureDetector;
    private Function1 onTouchInterceptListener;
    public ImageView screenshotPreview;
    public ViewGroup screenshotStatic;
    private final Rect tmpRect;
    private Function0 userInteractionCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.ScreenshotShelfView$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ScreenshotShelfView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            switch (this.$r8$classId) {
                case 0:
                    Function0 userInteractionCallback = this.this$0.getUserInteractionCallback();
                    if (userInteractionCallback != null) {
                        userInteractionCallback.invoke();
                    }
                    Function1 onTouchInterceptListener = this.this$0.getOnTouchInterceptListener();
                    if (onTouchInterceptListener != null) {
                        return ((Boolean) onTouchInterceptListener.invoke(motionEvent)).booleanValue();
                    }
                    return false;
                default:
                    Function0 userInteractionCallback2 = this.this$0.getUserInteractionCallback();
                    if (userInteractionCallback2 != null) {
                        userInteractionCallback2.invoke();
                    }
                    return false;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.ScreenshotShelfView$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewTreeObserver.OnComputeInternalInsetsListener {
        public /* synthetic */ ScreenshotShelfView this$0;

        public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
            internalInsetsInfo.setTouchableInsets(3);
            internalInsetsInfo.touchableRegion.set(this.this$0.getTouchRegion());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenshotShelfView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.displayMetrics = context.getResources().getDisplayMetrics();
        this.tmpRect = new Rect();
        this.currentWindowInsets = new WindowInsets(new Rect());
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.screenshot.ui.ScreenshotShelfView$gestureDetector$1
            /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onScroll(android.view.MotionEvent r2, android.view.MotionEvent r3, float r4, float r5) {
                /*
                    r1 = this;
                    com.android.systemui.screenshot.ui.ScreenshotShelfView r2 = r1.this$0
                    android.view.View r5 = r2.actionsContainer
                    r0 = 0
                    if (r5 != 0) goto L8
                    r5 = r0
                L8:
                    android.graphics.Rect r2 = com.android.systemui.screenshot.ui.ScreenshotShelfView.access$getTmpRect$p(r2)
                    r5.getBoundsOnScreen(r2)
                    com.android.systemui.screenshot.ui.ScreenshotShelfView r2 = r1.this$0
                    android.graphics.Rect r2 = com.android.systemui.screenshot.ui.ScreenshotShelfView.access$getTmpRect$p(r2)
                    float r5 = r3.getRawX()
                    int r5 = (int) r5
                    float r3 = r3.getRawY()
                    int r3 = (int) r3
                    boolean r2 = r2.contains(r5, r3)
                    r3 = 1
                    if (r2 == 0) goto L37
                    com.android.systemui.screenshot.ui.ScreenshotShelfView r1 = r1.this$0
                    android.view.View r1 = r1.actionsContainer
                    if (r1 != 0) goto L2d
                    goto L2e
                L2d:
                    r0 = r1
                L2e:
                    int r1 = (int) r4
                    boolean r1 = r0.canScrollHorizontally(r1)
                    if (r1 == 0) goto L37
                    r1 = r3
                    goto L38
                L37:
                    r1 = 0
                L38:
                    r1 = r1 ^ r3
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ui.ScreenshotShelfView$gestureDetector$1.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
            }
        });
        this.gestureDetector = gestureDetector;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        setOnTouchListener(anonymousClass1);
        gestureDetector.setIsLongpressEnabled(false);
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnComputeInternalInsetsListener(anonymousClass2);
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.screenshot.ui.ScreenshotShelfView.3
            @Override // android.view.View.AccessibilityDelegate
            public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                Function0 userInteractionCallback = ScreenshotShelfView.this.getUserInteractionCallback();
                if (userInteractionCallback != null) {
                    userInteractionCallback.invoke();
                }
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
        });
    }

    private final Region getSwipeRegion() {
        Region region = new Region();
        int iDpToPx = (int) FloatingWindowUtil.dpToPx(this.displayMetrics, -12.0f);
        addInsetView(region, getScreenshotPreview(), iDpToPx);
        View view = this.actionsContainerBackground;
        if (view == null) {
            view = null;
        }
        addInsetView(region, view, iDpToPx);
        View viewFindViewById = findViewById(R.id.screenshot_message_container);
        if (viewFindViewById != null) {
            addInsetView(region, viewFindViewById, iDpToPx);
        }
        return region;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Region getTouchRegion() {
        Region swipeRegion = getSwipeRegion();
        if (hasWindowFocus() && getResources().getInteger(android.R.integer.config_satellite_modem_image_switching_duration_millis) == 2) {
            Insets insets = this.currentWindowInsets.getInsets(WindowInsets.Type.systemGestures());
            Rect rect = new Rect(0, 0, insets.left, this.displayMetrics.heightPixels);
            Region.Op op = Region.Op.UNION;
            swipeRegion.op(rect, op);
            DisplayMetrics displayMetrics = this.displayMetrics;
            int i = displayMetrics.widthPixels;
            rect.set(i - insets.right, 0, i, displayMetrics.heightPixels);
            swipeRegion.op(rect, op);
        }
        return swipeRegion;
    }

    public static int max(int i, int i2, int... iArr) {
        if (i <= i2) {
            i = i2;
        }
        for (int i3 : iArr) {
            if (i3 > i) {
                i = i3;
            }
        }
        return i;
    }

    public final void addInsetView(Region region, View view, int i) {
        view.getBoundsOnScreen(this.tmpRect);
        this.tmpRect.inset(i, i);
        region.op(this.tmpRect, Region.Op.UNION);
    }

    public final ImageView getBlurredScreenshotPreview() {
        ImageView imageView = this.blurredScreenshotPreview;
        if (imageView != null) {
            return imageView;
        }
        return null;
    }

    public final Region getObservedRegion() {
        Region touchRegion = getTouchRegion();
        if (getResources().getInteger(android.R.integer.config_satellite_modem_image_switching_duration_millis) != 2) {
            List boundingRects = this.currentWindowInsets.getBoundingRects(WindowInsets.Type.navigationBars());
            if (!boundingRects.isEmpty()) {
                touchRegion.op((Rect) CollectionsKt___CollectionsKt.first(boundingRects), Region.Op.UNION);
            }
        }
        return touchRegion;
    }

    public final Function1 getOnTouchInterceptListener() {
        return this.onTouchInterceptListener;
    }

    public final ImageView getScreenshotPreview() {
        ImageView imageView = this.screenshotPreview;
        if (imageView != null) {
            return imageView;
        }
        return null;
    }

    public final Function0 getUserInteractionCallback() {
        return this.userInteractionCallback;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = 1;
        setFocusableInTouchMode(true);
        setScreenshotPreview((ImageView) requireViewById(R.id.screenshot_preview));
        setBlurredScreenshotPreview((ImageView) requireViewById(R.id.screenshot_preview_blur));
        this.screenshotStatic = (ViewGroup) requireViewById(R.id.screenshot_static);
        this.actionsContainerBackground = requireViewById(R.id.actions_container_background);
        View viewRequireViewById = requireViewById(R.id.actions_container);
        this.actionsContainer = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnTouchListener(anonymousClass1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        Function0 function0 = this.userInteractionCallback;
        if (function0 != null) {
            function0.invoke();
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Function1 function1;
        Function0 function0 = this.userInteractionCallback;
        if (function0 != null) {
            function0.invoke();
        }
        if (motionEvent.getActionMasked() == 0 && (function1 = this.onTouchInterceptListener) != null) {
        }
        return this.gestureDetector.onTouchEvent(motionEvent);
    }

    public final void setBlurredScreenshotPreview(ImageView imageView) {
        this.blurredScreenshotPreview = imageView;
    }

    public final void setOnTouchInterceptListener(Function1 function1) {
        this.onTouchInterceptListener = function1;
    }

    public final void setSavingAnnouncement(String str) {
        View viewFindViewById = findViewById(R.id.screenshot_saving_live_region);
        viewFindViewById.setContentDescription("");
        viewFindViewById.setContentDescription(str);
    }

    public final void setScreenshotPreview(ImageView imageView) {
        this.screenshotPreview = imageView;
    }

    public final void setUserInteractionCallback(Function0 function0) {
        this.userInteractionCallback = function0;
    }

    public final void updateInsets(WindowInsets windowInsets) {
        this.currentWindowInsets = windowInsets;
        boolean z = ((FrameLayout) this).mContext.getResources().getConfiguration().orientation == 1;
        DisplayCutout displayCutout = this.currentWindowInsets.getDisplayCutout();
        Insets insets = this.currentWindowInsets.getInsets(WindowInsets.Type.navigationBars());
        int dimensionPixelOffset = ((FrameLayout) this).mContext.getResources().getDimensionPixelOffset(R.dimen.screenshot_shelf_vertical_margin);
        int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.overlay_action_container_minimum_edge_spacing);
        if (displayCutout == null) {
            ViewGroup viewGroup = this.screenshotStatic;
            if (viewGroup == null) {
                viewGroup = null;
            }
            viewGroup.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        } else {
            Insets waterfallInsets = displayCutout.getWaterfallInsets();
            ViewGroup viewGroup2 = this.screenshotStatic;
            if (z) {
                if (viewGroup2 == null) {
                    viewGroup2 = null;
                }
                viewGroup2.setPadding(waterfallInsets.left, max(displayCutout.getSafeInsetTop(), waterfallInsets.top, new int[0]), waterfallInsets.right, max(insets.bottom + dimensionPixelOffset, displayCutout.getSafeInsetBottom() + dimensionPixelOffset, waterfallInsets.bottom + dimensionPixelOffset, dimensionPixelOffset2));
            } else {
                if (viewGroup2 == null) {
                    viewGroup2 = null;
                }
                viewGroup2.setPadding(max(displayCutout.getSafeInsetLeft(), waterfallInsets.left, insets.left), waterfallInsets.top, max(displayCutout.getSafeInsetRight(), waterfallInsets.right, insets.right), max(insets.bottom + dimensionPixelOffset, waterfallInsets.bottom + dimensionPixelOffset, dimensionPixelOffset2));
            }
        }
        ViewGroup viewGroup3 = this.screenshotStatic;
        ViewGroup viewGroup4 = viewGroup3 == null ? null : viewGroup3;
        if (viewGroup3 == null) {
            viewGroup3 = null;
        }
        int paddingLeft = viewGroup3.getPaddingLeft();
        ViewGroup viewGroup5 = this.screenshotStatic;
        if (viewGroup5 == null) {
            viewGroup5 = null;
        }
        int paddingTop = viewGroup5.getPaddingTop();
        ViewGroup viewGroup6 = this.screenshotStatic;
        if (viewGroup6 == null) {
            viewGroup6 = null;
        }
        int paddingRight = viewGroup6.getPaddingRight();
        ClipboardOverlayControllerEx clipboardOverlayControllerEx = ClipboardOverlayUtils.getClipboardOverlayControllerEx();
        ViewGroup viewGroup7 = this.screenshotStatic;
        (viewGroup7 != null ? viewGroup7 : null).getPaddingBottom();
        viewGroup4.setPadding(paddingLeft, paddingTop, paddingRight, clipboardOverlayControllerEx.getMarginsBottom());
    }

    public /* synthetic */ ScreenshotShelfView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
