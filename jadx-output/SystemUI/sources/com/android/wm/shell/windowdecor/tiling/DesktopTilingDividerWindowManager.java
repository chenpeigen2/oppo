package com.android.wm.shell.windowdecor.tiling;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import java.util.function.Supplier;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTilingDividerWindowManager extends WindowlessWindowManager implements DividerMoveCallback, View.OnLayoutChangeListener {
    private static final long DIVIDER_FADE_IN_ALPHA_DURATION = 300;
    private static final long DIVIDER_FADE_IN_ALPHA_SLOW_DURATION = 900;
    private final Context displayContext;
    private Rect dividerBounds;
    private boolean dividerShown;
    private Size handleRegionSize;
    private final InteractionJankMonitor interactionJankMonitor;
    private final boolean isDarkMode;
    private final SurfaceControl leash;
    private final int maxRoundedCornerRadius;
    private ValueAnimator runningAnimator;
    private boolean setTouchRegion;
    private TilingDividerView tilingDividerView;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;
    private final DesktopTilingWindowDecoration transitionHandler;
    private SurfaceControlViewHost viewHost;
    private final String windowName;
    public static final Companion Companion = new Companion(null);
    private static final long LONG_CUJ_TIMEOUT_MS = 10000;
    private static final String TAG = "DesktopTilingDividerWindowManager";

    public DesktopTilingDividerWindowManager(Configuration configuration, String str, SurfaceControl surfaceControl, DesktopTilingWindowDecoration desktopTilingWindowDecoration, Supplier<SurfaceControl.Transaction> supplier, Rect rect, Context context, boolean z, InteractionJankMonitor interactionJankMonitor) {
        super(configuration, surfaceControl, (InputTransferToken) null);
        this.windowName = str;
        this.leash = surfaceControl;
        this.transitionHandler = desktopTilingWindowDecoration;
        this.transactionSupplier = supplier;
        this.dividerBounds = rect;
        this.displayContext = context;
        this.isDarkMode = z;
        this.interactionJankMonitor = interactionJankMonitor;
        this.handleRegionSize = new Size(context.getResources().getDimensionPixelSize(R.dimen.split_divider_handle_region_height), context.getResources().getDimensionPixelSize(R.dimen.split_divider_handle_region_width));
        this.setTouchRegion = true;
        this.maxRoundedCornerRadius = getMaxRoundedCornerRadius();
    }

    private final void beginJankMonitoring() {
        TilingDividerView tilingDividerView = this.tilingDividerView;
        if (tilingDividerView == null) {
            logE("Attempting to monitor tiling jank without a tiling divider is not possible.", new Object[0]);
        } else {
            this.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(ThemeUtilsKt.OPACITY_55, tilingDividerView).setTimeout(LONG_CUJ_TIMEOUT_MS));
        }
    }

    private final void endJankMonitoring() {
        this.interactionJankMonitor.end(ThemeUtilsKt.OPACITY_55);
    }

    private final int getMaxRoundedCornerRadius() {
        return this.displayContext.getResources().getDimensionPixelSize(com.android.wm.shell.shared.R.dimen.desktop_windowing_freeform_rounded_corner_radius);
    }

    private final WindowManager.LayoutParams getWindowManagerParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(this.dividerBounds.width() + (this.maxRoundedCornerRadius * 2), this.dividerBounds.height(), 2034, 537133096, -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle(this.windowName);
        layoutParams.privateFlags |= 536870976;
        return layoutParams;
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void setSlippery(boolean z) {
        TilingDividerView tilingDividerView = this.tilingDividerView;
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) (tilingDividerView != null ? tilingDividerView.getLayoutParams() : null);
        int i = layoutParams.flags;
        if (((i & 536870912) != 0) == z) {
            return;
        }
        if (z) {
            layoutParams.flags = i | 536870912;
        } else {
            layoutParams.flags = (-536870913) & i;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        (surfaceControlViewHost != null ? surfaceControlViewHost : null).relayout(layoutParams);
    }

    private final void updateTouchRegion() {
        int i = (-this.handleRegionSize.getWidth()) / 2;
        setTouchRegion(new Rect(i, 0, this.handleRegionSize.getWidth() + i, this.handleRegionSize.getHeight()), this.dividerBounds, this.maxRoundedCornerRadius);
    }

    public final void cancelAnimation() {
        ValueAnimator valueAnimator = this.runningAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.runningAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.runningAnimator = null;
    }

    public final void generateViewHost(final SurfaceControl surfaceControl) {
        logV("Generating tiling view host.", new Object[0]);
        Context context = this.displayContext;
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this, "DesktopTilingManager");
        TilingDividerView tilingDividerView = (TilingDividerView) LayoutInflater.from(this.displayContext).inflate(R.layout.tiling_split_divider, (ViewGroup) null);
        surfaceControlViewHost.setView(tilingDividerView, getWindowManagerParams());
        Rect rect = new Rect();
        getDividerBounds(rect);
        tilingDividerView.setup(this, rect, this.handleRegionSize, this.isDarkMode);
        final SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager$generateViewHost$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                transaction.setAlpha(this.leash, ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue()).apply();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager$generateViewHost$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                transaction.setAlpha(this.leash, 1.0f).apply();
                this.runningAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                transaction.setRelativeLayer(this.leash, surfaceControl, 1).setPosition(this.leash, this.dividerBounds.left - this.maxRoundedCornerRadius, this.dividerBounds.top).setAlpha(this.leash, 0.0f).show(this.leash).apply();
            }
        });
        this.runningAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        this.dividerShown = true;
        this.viewHost = surfaceControlViewHost;
        this.tilingDividerView = tilingDividerView;
        updateTouchRegion();
        tilingDividerView.addOnLayoutChangeListener(this);
    }

    public final void getDividerBounds(Rect rect) {
        rect.set(this.dividerBounds);
    }

    public final void hideDividerBar() {
        if (this.dividerShown) {
            logD("Hiding tiling divider bar.", new Object[0]);
            cancelAnimation();
            SurfaceControl.Transaction transaction = this.transactionSupplier.get();
            transaction.hide(this.leash);
            transaction.apply();
            this.dividerShown = false;
        }
    }

    @Override // com.android.wm.shell.windowdecor.tiling.DividerMoveCallback
    public boolean onDividerMove(int i) {
        SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        transaction.setPosition(this.leash, i - this.maxRoundedCornerRadius, this.dividerBounds.top);
        int iWidth = this.dividerBounds.width();
        Rect rect = this.dividerBounds;
        rect.set(i, rect.top, iWidth + i, rect.bottom);
        return this.transitionHandler.onDividerHandleMoved(this.dividerBounds, transaction);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.DividerMoveCallback
    public void onDividerMoveStart(int i, MotionEvent motionEvent) {
        logD("Tiling divider move start.", new Object[0]);
        setSlippery(false);
        beginJankMonitoring();
        this.transitionHandler.onDividerHandleDragStart(motionEvent);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.DividerMoveCallback
    public void onDividerMovedEnd(int i, MotionEvent motionEvent) {
        logD("Tiling divider move end.", new Object[0]);
        setSlippery(true);
        endJankMonitoring();
        SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        transaction.setPosition(this.leash, i - this.maxRoundedCornerRadius, this.dividerBounds.top);
        int iWidth = this.dividerBounds.width();
        Rect rect = this.dividerBounds;
        rect.set(i, rect.top, iWidth + i, rect.bottom);
        this.transitionHandler.onDividerHandleDragEnd(this.dividerBounds, transaction, motionEvent);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.setTouchRegion) {
            updateTouchRegion();
            this.setTouchRegion = false;
        }
    }

    public final void onRelativeLeashChanged(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        transaction.setRelativeLayer(this.leash, surfaceControl, 1);
    }

    public final void onThemeChange() {
        TilingDividerView tilingDividerView = this.tilingDividerView;
        if (tilingDividerView != null) {
            tilingDividerView.onThemeChanged();
        }
    }

    public final void onUiModeChange(boolean z) {
        TilingDividerView tilingDividerView = this.tilingDividerView;
        if (tilingDividerView != null) {
            tilingDividerView.onUiModeChange(z);
        }
    }

    public final void release() {
        cancelAnimation();
        this.tilingDividerView = null;
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        (surfaceControlViewHost != null ? surfaceControlViewHost : null).release();
        this.transactionSupplier.get().hide(this.leash).remove(this.leash).apply();
    }

    public final void setTouchRegion(Rect rect, Rect rect2, float f) {
        Path path = new Path();
        path.setFillType(Path.FillType.WINDING);
        float fWidth = (rect2.width() / 2.0f) + f;
        float fWidth2 = fWidth - (rect.width() / 2.0f);
        float fWidth3 = rect.width() + fWidth2;
        float fWidth4 = fWidth - (rect2.width() / 2.0f);
        float fWidth5 = fWidth4 + rect2.width();
        float fHeight = (rect2.height() / 2.0f) - (rect.height() / 2.0f);
        float fHeight2 = rect2.height() - f;
        Path.Direction direction = Path.Direction.CCW;
        path.addRect(fWidth2, fHeight, fWidth3, rect.height() + fHeight, direction);
        path.addRect(fWidth4, f, fWidth5, fHeight2, direction);
        Rect rect3 = new Rect((int) fWidth2, (int) f, (int) fWidth3, (int) fHeight2);
        Region region = new Region();
        region.setPath(path, new Region(rect3));
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost == null) {
            surfaceControlViewHost = null;
        }
        setTouchRegion(surfaceControlViewHost.getWindowToken().asBinder(), region);
    }

    public final void showDividerBar(boolean z) {
        if (this.dividerShown || this.runningAnimator != null) {
            return;
        }
        logD("Showing tiling divider bar.", new Object[0]);
        final SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        long j = z ? DIVIDER_FADE_IN_ALPHA_SLOW_DURATION : 300L;
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager$showDividerBar$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                transaction.setAlpha(this.leash, ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue()).apply();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager$showDividerBar$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                transaction.setAlpha(this.leash, 1.0f).apply();
                this.runningAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                transaction.setAlpha(this.leash, 0.0f).show(this.leash).apply();
            }
        });
        this.runningAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
        this.dividerShown = true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
