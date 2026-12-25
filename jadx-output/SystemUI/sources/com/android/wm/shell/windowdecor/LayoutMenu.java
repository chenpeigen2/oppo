package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.util.Property;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.TextView;
import android.window.InputTransferToken;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewHostViewContainer;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LayoutMenu {
    private static final long ALPHA_ANIMATION_DURATION_MS = 50;
    private static final long CLOSE_MENU_HEIGHT_ANIMATION_DURATION_MS = 200;
    private static final long CONTAINER_ALPHA_CLOSE_MENU_ANIMATION_DELAY_MS = 33;
    private static final long CONTROLS_ALPHA_OPEN_MENU_ANIMATION_DELAY_MS = 33;
    public static final Companion Companion = new Companion(null);
    private static final long ELEVATION_ANIMATION_DURATION_MS = 50;
    private static final int MAX_DRAWABLE_ALPHA_VALUE = 255;
    private static final float MENU_Z_TRANSLATION = 1.0f;
    private static final long OPEN_MENU_HEIGHT_ANIMATION_DURATION_MS = 300;
    private static final float STARTING_MENU_HEIGHT_SCALE = 0.8f;
    private final float cornerRadius;
    private final Context decorWindowContext;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final DisplayController displayController;
    private AdditionalViewHostViewContainer layoutMenu;
    private LayoutMenuView layoutMenuView;
    private SurfaceControl leash;
    private final int menuPadding;
    private Point menuPosition;
    private final Function2 positionSupplier;
    private final RootTaskDisplayAreaOrganizer rootTdaOrganizer;
    private final SplitScreenController splitScreenController;
    private final SyncTransactionQueue syncQueue;
    private final ActivityManager.RunningTaskInfo taskInfo;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;
    private SurfaceControlViewHost viewHost;
    private final WindowDecorationActions windowDecorationActions;

    public LayoutMenu(SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, WindowDecorationActions windowDecorationActions, ActivityManager.RunningTaskInfo runningTaskInfo, Context context, Function2 function2, Supplier<SurfaceControl.Transaction> supplier, DesktopModeUiEventLogger desktopModeUiEventLogger, SplitScreenController splitScreenController) {
        this.syncQueue = syncTransactionQueue;
        this.rootTdaOrganizer = rootTaskDisplayAreaOrganizer;
        this.displayController = displayController;
        this.windowDecorationActions = windowDecorationActions;
        this.taskInfo = runningTaskInfo;
        this.decorWindowContext = context;
        this.positionSupplier = function2;
        this.transactionSupplier = supplier;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.splitScreenController = splitScreenController;
        this.cornerRadius = loadDimensionPixelSize(R.dimen.desktop_mode_layout_menu_corner_radius);
        this.menuPadding = loadDimensionPixelSize(R.dimen.desktop_mode_menu_padding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit close$lambda$2(AdditionalViewHostViewContainer additionalViewHostViewContainer, Function0 function0) {
        if (additionalViewHostViewContainer != null) {
            additionalViewHostViewContainer.releaseView();
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void createLayoutMenu(boolean z, boolean z2, boolean z3, WindowDecorationActions windowDecorationActions, Function1 function1, Function0 function0, Function0 function02) {
        final SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        SurfaceControl.Builder builder = new SurfaceControl.Builder();
        this.rootTdaOrganizer.attachToDisplayArea(this.taskInfo.displayId, builder);
        this.leash = builder.setName("Maximize Menu").setContainerLayer().build();
        Configuration configuration = this.taskInfo.configuration;
        SurfaceControl surfaceControl = this.leash;
        if (surfaceControl == null) {
            surfaceControl = null;
        }
        this.viewHost = new SurfaceControlViewHost(this.decorWindowContext, this.displayController.getDisplay(this.taskInfo.displayId), new WindowlessWindowManager(configuration, surfaceControl, (InputTransferToken) null), "LayoutMenu");
        LayoutMenuView layoutMenuView = new LayoutMenuView(this.decorWindowContext, windowDecorationActions, this.desktopModeUiEventLogger, getSizeToggleDirection(), z2 ? new LayoutMenuView.ImmersiveConfig.Visible(getImmersiveToggleDirection(z)) : LayoutMenuView.ImmersiveConfig.Hidden.INSTANCE, z3, this.menuPadding, this.splitScreenController);
        layoutMenuView.bind(this.taskInfo);
        layoutMenuView.setOnMenuHoverListener(function1);
        layoutMenuView.setOnOutsideTouchListener(function0);
        layoutMenuView.setOnLayoutMenuClickedListener(function02);
        int iMeasureWidth = layoutMenuView.measureWidth();
        int iMeasureHeight = layoutMenuView.measureHeight();
        this.menuPosition = (Point) this.positionSupplier.invoke(Integer.valueOf(iMeasureWidth), Integer.valueOf(iMeasureHeight));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iMeasureWidth, iMeasureHeight, 2, 262152, -2);
        layoutParams.setTitle("Maximize Menu for Task=" + this.taskInfo.taskId);
        layoutParams.setTrustedOverlay();
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost == null) {
            surfaceControlViewHost = null;
        }
        surfaceControlViewHost.setView(layoutMenuView.getRootView(), layoutParams);
        this.layoutMenuView = layoutMenuView;
        SurfaceControl surfaceControl2 = this.leash;
        if (surfaceControl2 == null) {
            surfaceControl2 = null;
        }
        SurfaceControl.Transaction layer = transaction.setLayer(surfaceControl2, 80000);
        SurfaceControl surfaceControl3 = this.leash;
        if (surfaceControl3 == null) {
            surfaceControl3 = null;
        }
        Point point = this.menuPosition;
        float f = (point == null ? null : point).x;
        if (point == null) {
            point = null;
        }
        SurfaceControl.Transaction position = layer.setPosition(surfaceControl3, f, point.y);
        SurfaceControl surfaceControl4 = this.leash;
        if (surfaceControl4 == null) {
            surfaceControl4 = null;
        }
        SurfaceControl.Transaction cornerRadius = position.setCornerRadius(surfaceControl4, this.cornerRadius);
        SurfaceControl surfaceControl5 = this.leash;
        if (surfaceControl5 == null) {
            surfaceControl5 = null;
        }
        cornerRadius.show(surfaceControl5);
        SurfaceControl surfaceControl6 = this.leash;
        if (surfaceControl6 == null) {
            surfaceControl6 = null;
        }
        SurfaceControlViewHost surfaceControlViewHost2 = this.viewHost;
        this.layoutMenu = new AdditionalViewHostViewContainer(surfaceControl6, surfaceControlViewHost2 != null ? surfaceControlViewHost2 : null, this.transactionSupplier);
        this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.windowdecor.LayoutMenu.createLayoutMenu.2
            @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
            public final void runWithTransaction(SurfaceControl.Transaction transaction2) {
                transaction2.merge(transaction);
                transaction.close();
            }
        });
    }

    private final LayoutMenuView.ImmersiveToggleDirection getImmersiveToggleDirection(boolean z) {
        return z ? LayoutMenuView.ImmersiveToggleDirection.EXIT : LayoutMenuView.ImmersiveToggleDirection.ENTER;
    }

    private final LayoutMenuView.SizeToggleDirection getSizeToggleDirection() {
        int i = this.taskInfo.displayId;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        if (displayLayout != null) {
            return DesktopModeUtils.isTaskMaximized(this.taskInfo, displayLayout) ? LayoutMenuView.SizeToggleDirection.RESTORE : LayoutMenuView.SizeToggleDirection.MAXIMIZE;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "Could not get display layout for display="));
        return null;
    }

    private final int loadDimensionPixelSize(int i) {
        if (i == 0) {
            return 0;
        }
        return this.decorWindowContext.getResources().getDimensionPixelSize(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$1$lambda$0(LayoutMenuView layoutMenuView) {
        layoutMenuView.requestAccessibilityFocus();
        return Unit.INSTANCE;
    }

    public final void close(Function0 function0) {
        LayoutMenuView layoutMenuView = this.layoutMenuView;
        AdditionalViewHostViewContainer additionalViewHostViewContainer = this.layoutMenu;
        if (layoutMenuView != null) {
            LayoutMenu$$ExternalSyntheticLambda1 layoutMenu$$ExternalSyntheticLambda1 = new LayoutMenu$$ExternalSyntheticLambda1();
            layoutMenu$$ExternalSyntheticLambda1.f$0 = additionalViewHostViewContainer;
            layoutMenu$$ExternalSyntheticLambda1.f$1 = function0;
            VarHandle.storeStoreFence();
            layoutMenuView.animateCloseMenu(layoutMenu$$ExternalSyntheticLambda1);
        } else if (additionalViewHostViewContainer != null) {
            additionalViewHostViewContainer.releaseView();
        }
        this.layoutMenu = null;
        this.layoutMenuView = null;
    }

    public final void positionMenu(SurfaceControl.Transaction transaction) {
        Function2 function2 = this.positionSupplier;
        LayoutMenuView layoutMenuView = this.layoutMenuView;
        Integer numValueOf = Integer.valueOf(layoutMenuView != null ? layoutMenuView.measureWidth() : 0);
        LayoutMenuView layoutMenuView2 = this.layoutMenuView;
        Point point = (Point) function2.invoke(numValueOf, Integer.valueOf(layoutMenuView2 != null ? layoutMenuView2.measureHeight() : 0));
        this.menuPosition = point;
        SurfaceControl surfaceControl = this.leash;
        if (surfaceControl == null) {
            surfaceControl = null;
        }
        float f = (point == null ? null : point).x;
        if (point == null) {
            point = null;
        }
        transaction.setPosition(surfaceControl, f, point.y);
    }

    public final void show(boolean z, boolean z2, boolean z3, Function1 function1, Function0 function0, Function0 function02) {
        if (this.layoutMenu != null) {
            return;
        }
        createLayoutMenu(z, z2, z3, this.windowDecorationActions, function1, function0, function02);
        LayoutMenuView layoutMenuView = this.layoutMenuView;
        if (layoutMenuView != null) {
            LayoutMenu$$ExternalSyntheticLambda0 layoutMenu$$ExternalSyntheticLambda0 = new LayoutMenu$$ExternalSyntheticLambda0();
            layoutMenu$$ExternalSyntheticLambda0.f$0 = layoutMenuView;
            VarHandle.storeStoreFence();
            layoutMenuView.animateOpenMenu(layoutMenu$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutMenuView implements View.OnClickListener, View.OnTouchListener {
        private final View container;
        private final DecorThemeUtil decorThemeUtil;
        private final DesktopModeUiEventLogger desktopModeUiEventLogger;
        private final int fillRadius;
        private final Rect hoverTempRect;
        private final int immersiveFillPadding;
        private final Rect immersiveFillPaddingRect;
        private final Button immersiveToggleButton;
        private final TextView immersiveToggleButtonText;
        private final View immersiveToggleContainer;
        private final boolean isRtl;
        private DesktopModeEventLogger.Companion.InputMethod lastInputMethod;
        private final int maximizeFillPaddingDefault;
        private final Rect maximizeFillPaddingRect;
        private final int maximizeRestoreFillPaddingHorizontal;
        private final Rect maximizeRestoreFillPaddingRect;
        private final int maximizeRestoreFillPaddingVertical;
        private AnimatorSet menuAnimatorSet;
        private final List<Button> menuButtons;
        private final int menuPadding;
        private Function0 onLayoutMenuClickedListener;
        private Function1 onMenuHoverListener;
        private Function0 onOutsideTouchListener;
        private final int outlineRadius;
        private final int outlineStroke;
        private final CaptionMenuLayout rootView;
        private final Button sizeToggleButton;
        private final TextView sizeToggleButtonText;
        private final View sizeToggleContainer;
        private final SizeToggleDirection sizeToggleDirection;
        private final View snapButtonsLayout;
        private final View snapContainer;
        private final Button snapLeftButton;
        private final Button snapRightButton;
        private final TextView snapWindowText;
        private final SplitScreenController splitScreenController;
        private MenuStyle style;
        private ActivityManager.RunningTaskInfo taskInfo;
        private final WindowDecorationActions windowDecorationActions;
        private final WindowingPillView windowingPillView;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ImmersiveToggleDirection {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ImmersiveToggleDirection[] $VALUES;
            public static final ImmersiveToggleDirection ENTER = new ImmersiveToggleDirection("ENTER", 0);
            public static final ImmersiveToggleDirection EXIT = new ImmersiveToggleDirection("EXIT", 1);

            private static final /* synthetic */ ImmersiveToggleDirection[] $values() {
                return new ImmersiveToggleDirection[]{ENTER, EXIT};
            }

            static {
                ImmersiveToggleDirection[] immersiveToggleDirectionArr$values = $values();
                $VALUES = immersiveToggleDirectionArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(immersiveToggleDirectionArr$values);
            }

            private ImmersiveToggleDirection(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static ImmersiveToggleDirection valueOf(String str) {
                return (ImmersiveToggleDirection) Enum.valueOf(ImmersiveToggleDirection.class, str);
            }

            public static ImmersiveToggleDirection[] values() {
                return (ImmersiveToggleDirection[]) $VALUES.clone();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class MenuStyle {
            private final int backgroundColor;
            private final ImmersiveOption immersiveOption;
            private final MaximizeOption maximizeOption;
            private final SnapOptions snapOptions;
            private final int textColor;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class ImmersiveOption {
                private final StateListDrawable drawable;

                public ImmersiveOption(StateListDrawable stateListDrawable) {
                    this.drawable = stateListDrawable;
                }

                public static /* synthetic */ ImmersiveOption copy$default(ImmersiveOption immersiveOption, StateListDrawable stateListDrawable, int i, Object obj) {
                    if ((i & 1) != 0) {
                        stateListDrawable = immersiveOption.drawable;
                    }
                    return immersiveOption.copy(stateListDrawable);
                }

                public final StateListDrawable component1() {
                    return this.drawable;
                }

                public final ImmersiveOption copy(StateListDrawable stateListDrawable) {
                    return new ImmersiveOption(stateListDrawable);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof ImmersiveOption) && Intrinsics.areEqual(this.drawable, ((ImmersiveOption) obj).drawable);
                }

                public final StateListDrawable getDrawable() {
                    return this.drawable;
                }

                public int hashCode() {
                    return this.drawable.hashCode();
                }

                public String toString() {
                    return "ImmersiveOption(drawable=" + this.drawable + ")";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class MaximizeOption {
                private final StateListDrawable drawable;

                public MaximizeOption(StateListDrawable stateListDrawable) {
                    this.drawable = stateListDrawable;
                }

                public static /* synthetic */ MaximizeOption copy$default(MaximizeOption maximizeOption, StateListDrawable stateListDrawable, int i, Object obj) {
                    if ((i & 1) != 0) {
                        stateListDrawable = maximizeOption.drawable;
                    }
                    return maximizeOption.copy(stateListDrawable);
                }

                public final StateListDrawable component1() {
                    return this.drawable;
                }

                public final MaximizeOption copy(StateListDrawable stateListDrawable) {
                    return new MaximizeOption(stateListDrawable);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MaximizeOption) && Intrinsics.areEqual(this.drawable, ((MaximizeOption) obj).drawable);
                }

                public final StateListDrawable getDrawable() {
                    return this.drawable;
                }

                public int hashCode() {
                    return this.drawable.hashCode();
                }

                public String toString() {
                    return "MaximizeOption(drawable=" + this.drawable + ")";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class SnapOptions {
                private final int activeBackgroundColor;
                private final int activeSnapSideColor;
                private final int activeStrokeColor;
                private final int inactiveBackgroundColor;
                private final int inactiveSnapSideColor;
                private final int inactiveStrokeColor;
                private final int semiActiveSnapSideColor;

                public SnapOptions(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
                    this.inactiveSnapSideColor = i;
                    this.semiActiveSnapSideColor = i2;
                    this.activeSnapSideColor = i3;
                    this.inactiveStrokeColor = i4;
                    this.activeStrokeColor = i5;
                    this.inactiveBackgroundColor = i6;
                    this.activeBackgroundColor = i7;
                }

                public static /* synthetic */ SnapOptions copy$default(SnapOptions snapOptions, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
                    if ((i8 & 1) != 0) {
                        i = snapOptions.inactiveSnapSideColor;
                    }
                    if ((i8 & 2) != 0) {
                        i2 = snapOptions.semiActiveSnapSideColor;
                    }
                    if ((i8 & 4) != 0) {
                        i3 = snapOptions.activeSnapSideColor;
                    }
                    if ((i8 & 8) != 0) {
                        i4 = snapOptions.inactiveStrokeColor;
                    }
                    if ((i8 & 16) != 0) {
                        i5 = snapOptions.activeStrokeColor;
                    }
                    if ((i8 & 32) != 0) {
                        i6 = snapOptions.inactiveBackgroundColor;
                    }
                    if ((i8 & 64) != 0) {
                        i7 = snapOptions.activeBackgroundColor;
                    }
                    int i9 = i6;
                    int i10 = i7;
                    int i11 = i5;
                    int i12 = i3;
                    return snapOptions.copy(i, i2, i12, i4, i11, i9, i10);
                }

                public final int component1() {
                    return this.inactiveSnapSideColor;
                }

                public final int component2() {
                    return this.semiActiveSnapSideColor;
                }

                public final int component3() {
                    return this.activeSnapSideColor;
                }

                public final int component4() {
                    return this.inactiveStrokeColor;
                }

                public final int component5() {
                    return this.activeStrokeColor;
                }

                public final int component6() {
                    return this.inactiveBackgroundColor;
                }

                public final int component7() {
                    return this.activeBackgroundColor;
                }

                public final SnapOptions copy(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
                    return new SnapOptions(i, i2, i3, i4, i5, i6, i7);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof SnapOptions)) {
                        return false;
                    }
                    SnapOptions snapOptions = (SnapOptions) obj;
                    return this.inactiveSnapSideColor == snapOptions.inactiveSnapSideColor && this.semiActiveSnapSideColor == snapOptions.semiActiveSnapSideColor && this.activeSnapSideColor == snapOptions.activeSnapSideColor && this.inactiveStrokeColor == snapOptions.inactiveStrokeColor && this.activeStrokeColor == snapOptions.activeStrokeColor && this.inactiveBackgroundColor == snapOptions.inactiveBackgroundColor && this.activeBackgroundColor == snapOptions.activeBackgroundColor;
                }

                public final int getActiveBackgroundColor() {
                    return this.activeBackgroundColor;
                }

                public final int getActiveSnapSideColor() {
                    return this.activeSnapSideColor;
                }

                public final int getActiveStrokeColor() {
                    return this.activeStrokeColor;
                }

                public final int getInactiveBackgroundColor() {
                    return this.inactiveBackgroundColor;
                }

                public final int getInactiveSnapSideColor() {
                    return this.inactiveSnapSideColor;
                }

                public final int getInactiveStrokeColor() {
                    return this.inactiveStrokeColor;
                }

                public final int getSemiActiveSnapSideColor() {
                    return this.semiActiveSnapSideColor;
                }

                public int hashCode() {
                    return Integer.hashCode(this.activeBackgroundColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.inactiveBackgroundColor, MonoSpline$$ExternalSyntheticOutline0.m(this.activeStrokeColor, MonoSpline$$ExternalSyntheticOutline0.m(this.inactiveStrokeColor, MonoSpline$$ExternalSyntheticOutline0.m(this.activeSnapSideColor, MonoSpline$$ExternalSyntheticOutline0.m(this.semiActiveSnapSideColor, Integer.hashCode(this.inactiveSnapSideColor) * 31, 31), 31), 31), 31), 31);
                }

                public String toString() {
                    int i = this.inactiveSnapSideColor;
                    int i2 = this.semiActiveSnapSideColor;
                    int i3 = this.activeSnapSideColor;
                    int i4 = this.inactiveStrokeColor;
                    int i5 = this.activeStrokeColor;
                    int i6 = this.inactiveBackgroundColor;
                    int i7 = this.activeBackgroundColor;
                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("SnapOptions(inactiveSnapSideColor=", i, i2, ", semiActiveSnapSideColor=", ", activeSnapSideColor=");
                    RectList$$ExternalSyntheticOutline0.m(i3, i4, ", inactiveStrokeColor=", ", activeStrokeColor=", sbM);
                    RectList$$ExternalSyntheticOutline0.m(i5, i6, ", inactiveBackgroundColor=", ", activeBackgroundColor=", sbM);
                    return SurfaceContainer$$ExternalSyntheticOutline0.m(i7, ")", sbM);
                }
            }

            public MenuStyle(int i, int i2, MaximizeOption maximizeOption, ImmersiveOption immersiveOption, SnapOptions snapOptions) {
                this.backgroundColor = i;
                this.textColor = i2;
                this.maximizeOption = maximizeOption;
                this.immersiveOption = immersiveOption;
                this.snapOptions = snapOptions;
            }

            public static /* synthetic */ MenuStyle copy$default(MenuStyle menuStyle, int i, int i2, MaximizeOption maximizeOption, ImmersiveOption immersiveOption, SnapOptions snapOptions, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = menuStyle.backgroundColor;
                }
                if ((i3 & 2) != 0) {
                    i2 = menuStyle.textColor;
                }
                if ((i3 & 4) != 0) {
                    maximizeOption = menuStyle.maximizeOption;
                }
                if ((i3 & 8) != 0) {
                    immersiveOption = menuStyle.immersiveOption;
                }
                if ((i3 & 16) != 0) {
                    snapOptions = menuStyle.snapOptions;
                }
                SnapOptions snapOptions2 = snapOptions;
                MaximizeOption maximizeOption2 = maximizeOption;
                return menuStyle.copy(i, i2, maximizeOption2, immersiveOption, snapOptions2);
            }

            public final int component1() {
                return this.backgroundColor;
            }

            public final int component2() {
                return this.textColor;
            }

            public final MaximizeOption component3() {
                return this.maximizeOption;
            }

            public final ImmersiveOption component4() {
                return this.immersiveOption;
            }

            public final SnapOptions component5() {
                return this.snapOptions;
            }

            public final MenuStyle copy(int i, int i2, MaximizeOption maximizeOption, ImmersiveOption immersiveOption, SnapOptions snapOptions) {
                return new MenuStyle(i, i2, maximizeOption, immersiveOption, snapOptions);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MenuStyle)) {
                    return false;
                }
                MenuStyle menuStyle = (MenuStyle) obj;
                return this.backgroundColor == menuStyle.backgroundColor && this.textColor == menuStyle.textColor && Intrinsics.areEqual(this.maximizeOption, menuStyle.maximizeOption) && Intrinsics.areEqual(this.immersiveOption, menuStyle.immersiveOption) && Intrinsics.areEqual(this.snapOptions, menuStyle.snapOptions);
            }

            public final int getBackgroundColor() {
                return this.backgroundColor;
            }

            public final ImmersiveOption getImmersiveOption() {
                return this.immersiveOption;
            }

            public final MaximizeOption getMaximizeOption() {
                return this.maximizeOption;
            }

            public final SnapOptions getSnapOptions() {
                return this.snapOptions;
            }

            public final int getTextColor() {
                return this.textColor;
            }

            public int hashCode() {
                return this.snapOptions.hashCode() + ((this.immersiveOption.hashCode() + ((this.maximizeOption.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.textColor, Integer.hashCode(this.backgroundColor) * 31, 31)) * 31)) * 31);
            }

            public String toString() {
                int i = this.backgroundColor;
                int i2 = this.textColor;
                MaximizeOption maximizeOption = this.maximizeOption;
                ImmersiveOption immersiveOption = this.immersiveOption;
                SnapOptions snapOptions = this.snapOptions;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("MenuStyle(backgroundColor=", i, i2, ", textColor=", ", maximizeOption=");
                sbM.append(maximizeOption);
                sbM.append(", immersiveOption=");
                sbM.append(immersiveOption);
                sbM.append(", snapOptions=");
                sbM.append(snapOptions);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SizeToggleDirection {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ SizeToggleDirection[] $VALUES;
            public static final SizeToggleDirection MAXIMIZE = new SizeToggleDirection("MAXIMIZE", 0);
            public static final SizeToggleDirection RESTORE = new SizeToggleDirection("RESTORE", 1);

            private static final /* synthetic */ SizeToggleDirection[] $values() {
                return new SizeToggleDirection[]{MAXIMIZE, RESTORE};
            }

            static {
                SizeToggleDirection[] sizeToggleDirectionArr$values = $values();
                $VALUES = sizeToggleDirectionArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(sizeToggleDirectionArr$values);
            }

            private SizeToggleDirection(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static SizeToggleDirection valueOf(String str) {
                return (SizeToggleDirection) Enum.valueOf(SizeToggleDirection.class, str);
            }

            public static SizeToggleDirection[] values() {
                return (SizeToggleDirection[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SnapToHalfSelection {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ SnapToHalfSelection[] $VALUES;
            public static final SnapToHalfSelection NONE = new SnapToHalfSelection("NONE", 0);
            public static final SnapToHalfSelection LEFT = new SnapToHalfSelection("LEFT", 1);
            public static final SnapToHalfSelection RIGHT = new SnapToHalfSelection("RIGHT", 2);

            private static final /* synthetic */ SnapToHalfSelection[] $values() {
                return new SnapToHalfSelection[]{NONE, LEFT, RIGHT};
            }

            static {
                SnapToHalfSelection[] snapToHalfSelectionArr$values = $values();
                $VALUES = snapToHalfSelectionArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(snapToHalfSelectionArr$values);
            }

            private SnapToHalfSelection(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static SnapToHalfSelection valueOf(String str) {
                return (SnapToHalfSelection) Enum.valueOf(SnapToHalfSelection.class, str);
            }

            public static SnapToHalfSelection[] values() {
                return (SnapToHalfSelection[]) $VALUES.clone();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;

            static {
                int[] iArr = new int[ImmersiveToggleDirection.values().length];
                try {
                    iArr[ImmersiveToggleDirection.ENTER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ImmersiveToggleDirection.EXIT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[SnapToHalfSelection.values().length];
                try {
                    iArr2[SnapToHalfSelection.NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[SnapToHalfSelection.LEFT.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[SnapToHalfSelection.RIGHT.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[SizeToggleDirection.values().length];
                try {
                    iArr3[SizeToggleDirection.MAXIMIZE.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr3[SizeToggleDirection.RESTORE.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$2 = iArr3;
            }
        }

        public LayoutMenuView(final Context context, WindowDecorationActions windowDecorationActions, DesktopModeUiEventLogger desktopModeUiEventLogger, SizeToggleDirection sizeToggleDirection, ImmersiveConfig immersiveConfig, boolean z, int i, SplitScreenController splitScreenController) throws Resources.NotFoundException {
            int i2;
            int i3;
            this.windowDecorationActions = windowDecorationActions;
            this.desktopModeUiEventLogger = desktopModeUiEventLogger;
            this.sizeToggleDirection = sizeToggleDirection;
            this.menuPadding = i;
            this.splitScreenController = splitScreenController;
            CaptionMenuLayout captionMenuLayout = (CaptionMenuLayout) LayoutInflater.from(context).inflate(R.layout.desktop_mode_window_decor_layout_menu_legacy, (ViewGroup) null);
            this.rootView = captionMenuLayout;
            this.container = requireViewById(R.id.container);
            View viewRequireViewById = requireViewById(R.id.layout_menu_immersive_toggle_container);
            this.immersiveToggleContainer = viewRequireViewById;
            this.immersiveToggleButtonText = (TextView) requireViewById(R.id.layout_menu_immersive_toggle_button_text);
            Button button = (Button) requireViewById(R.id.layout_menu_immersive_toggle_button);
            this.immersiveToggleButton = button;
            View viewRequireViewById2 = requireViewById(R.id.layout_menu_size_toggle_container);
            this.sizeToggleContainer = viewRequireViewById2;
            this.sizeToggleButtonText = (TextView) requireViewById(R.id.layout_menu_size_toggle_button_text);
            Button button2 = (Button) requireViewById(R.id.layout_menu_size_toggle_button);
            this.sizeToggleButton = button2;
            View viewRequireViewById3 = requireViewById(R.id.layout_menu_snap_container);
            this.snapContainer = viewRequireViewById3;
            this.snapWindowText = (TextView) requireViewById(R.id.layout_menu_snap_window_text);
            this.snapButtonsLayout = requireViewById(R.id.layout_menu_snap_menu_layout);
            this.windowingPillView = null;
            boolean z2 = ListPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
            this.isRtl = z2;
            Button button3 = z2 ? (Button) requireViewById(R.id.layout_menu_snap_left_button) : (Button) requireViewById(R.id.layout_menu_snap_right_button);
            this.snapRightButton = button3;
            Button button4 = z2 ? (Button) requireViewById(R.id.layout_menu_snap_right_button) : (Button) requireViewById(R.id.layout_menu_snap_left_button);
            this.snapLeftButton = button4;
            List<Button> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Button[]{button4, button3, button, button2});
            this.menuButtons = listListOf;
            this.decorThemeUtil = new DecorThemeUtil(context);
            this.outlineRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_layout_menu_buttons_outline_radius);
            this.outlineStroke = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_layout_menu_buttons_outline_stroke);
            this.fillRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_layout_menu_buttons_fill_radius);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_layout_menu_immersive_button_fill_padding);
            this.immersiveFillPadding = dimensionPixelSize;
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_layout_menu_snap_and_maximize_buttons_fill_padding);
            this.maximizeFillPaddingDefault = dimensionPixelSize2;
            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_layout_menu_restore_button_fill_vertical_padding);
            this.maximizeRestoreFillPaddingVertical = dimensionPixelSize3;
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_layout_menu_restore_button_fill_horizontal_padding);
            this.maximizeRestoreFillPaddingHorizontal = dimensionPixelSize4;
            this.maximizeFillPaddingRect = new Rect(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            this.maximizeRestoreFillPaddingRect = new Rect(dimensionPixelSize4, dimensionPixelSize3, dimensionPixelSize4, dimensionPixelSize3);
            this.immersiveFillPaddingRect = new Rect(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            this.hoverTempRect = new Rect();
            this.lastInputMethod = DesktopModeEventLogger.Companion.InputMethod.UNKNOWN_INPUT_METHOD;
            LayoutMenu$LayoutMenuView$$ExternalSyntheticLambda0 layoutMenu$LayoutMenuView$$ExternalSyntheticLambda0 = new LayoutMenu$LayoutMenuView$$ExternalSyntheticLambda0();
            layoutMenu$LayoutMenuView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            captionMenuLayout.setOnInterceptHoverListener(layoutMenu$LayoutMenuView$$ExternalSyntheticLambda0);
            viewRequireViewById.setVisibility(immersiveConfig instanceof ImmersiveConfig.Hidden ? 8 : 0);
            viewRequireViewById2.setVisibility(0);
            viewRequireViewById3.setVisibility(z ? 0 : 8);
            for (Button button5 : listListOf) {
                button5.setOnClickListener(this);
                button5.setOnTouchListener(this);
            }
            this.rootView.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu.LayoutMenuView.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() != 4) {
                        return true;
                    }
                    Function0 onOutsideTouchListener = LayoutMenuView.this.getOnOutsideTouchListener();
                    if (onOutsideTouchListener == null) {
                        return false;
                    }
                    onOutsideTouchListener.invoke();
                    return false;
                }
            });
            this.sizeToggleButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.LayoutMenu.LayoutMenuView.4
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.layout_menu_talkback_action_maximize_restore_text)));
                    view.setClickable(true);
                }

                @Override // android.view.View.AccessibilityDelegate
                public boolean performAccessibilityAction(View view, int i4, Bundle bundle) {
                    if (i4 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                        DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
                        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                        if (runningTaskInfo == null) {
                            runningTaskInfo = null;
                        }
                        desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_MAXIMIZE);
                        WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
                        windowDecorationActions2.onMaximizeOrRestore((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.MAXIMIZE_MENU, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                    }
                    return super.performAccessibilityAction(view, i4, bundle);
                }
            });
            this.snapLeftButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.LayoutMenu.LayoutMenuView.5
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.layout_menu_talkback_action_snap_left_text)));
                    view.setClickable(true);
                }

                @Override // android.view.View.AccessibilityDelegate
                public boolean performAccessibilityAction(View view, int i4, Bundle bundle) {
                    if (i4 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                        DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
                        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                        if (runningTaskInfo == null) {
                            runningTaskInfo = null;
                        }
                        desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_LEFT);
                        WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
                        windowDecorationActions2.onLeftSnap((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                    }
                    return super.performAccessibilityAction(view, i4, bundle);
                }
            });
            this.snapRightButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.LayoutMenu.LayoutMenuView.6
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), context.getString(R.string.layout_menu_talkback_action_snap_right_text)));
                    view.setClickable(true);
                }

                @Override // android.view.View.AccessibilityDelegate
                public boolean performAccessibilityAction(View view, int i4, Bundle bundle) {
                    if (i4 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                        DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
                        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                        if (runningTaskInfo == null) {
                            runningTaskInfo = null;
                        }
                        desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_MAXIMIZE_MENU_RESIZE_RIGHT);
                        WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
                        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
                        windowDecorationActions2.onRightSnap((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                    }
                    return super.performAccessibilityAction(view, i4, bundle);
                }
            });
            SizeToggleDirection sizeToggleDirection2 = this.sizeToggleDirection;
            SizeToggleDirection sizeToggleDirection3 = SizeToggleDirection.RESTORE;
            CharSequence text = context.getResources().getText(sizeToggleDirection2 == sizeToggleDirection3 ? R.string.desktop_mode_layout_menu_restore_button_text : R.string.desktop_mode_layout_menu_maximize_button_text);
            this.sizeToggleButton.setContentDescription(text);
            this.sizeToggleButtonText.setText(text);
            CharSequence text2 = context.getResources().getText(this.sizeToggleDirection == sizeToggleDirection3 ? R.string.app_header_talkback_action_restore_button_text : R.string.app_header_talkback_action_maximize_button_text);
            Button button6 = this.sizeToggleButton;
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
            ViewCompat.replaceAccessibilityAction(button6, accessibilityActionCompat, text2, null);
            if (immersiveConfig instanceof ImmersiveConfig.Visible) {
                ImmersiveConfig.Visible visible = (ImmersiveConfig.Visible) immersiveConfig;
                ImmersiveToggleDirection direction = visible.getDirection();
                int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                int i4 = iArr[direction.ordinal()];
                if (i4 == 1) {
                    i2 = R.string.desktop_mode_layout_menu_immersive_button_text;
                } else {
                    if (i4 != 2) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        throw null;
                    }
                    i2 = R.string.desktop_mode_layout_menu_immersive_restore_button_text;
                }
                CharSequence text3 = context.getResources().getText(i2);
                this.immersiveToggleButton.setContentDescription(text3);
                this.immersiveToggleButtonText.setText(text3);
                int i5 = iArr[visible.getDirection().ordinal()];
                if (i5 == 1) {
                    i3 = R.string.layout_menu_talkback_action_immersive_enter_text;
                } else {
                    if (i5 != 2) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        throw null;
                    }
                    i3 = R.string.layout_menu_talkback_action_immersive_restore_text;
                }
                ViewCompat.replaceAccessibilityAction(this.immersiveToggleButton, accessibilityActionCompat, context.getResources().getText(i3), null);
            }
            this.sizeToggleButton.setLayerType(1, null);
            this.sizeToggleButtonText.setLayerType(1, null);
            this.immersiveToggleButton.setLayerType(1, null);
            this.immersiveToggleButtonText.setLayerType(1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(LayoutMenuView layoutMenuView, MotionEvent motionEvent) {
            Function1 function1;
            int action = motionEvent.getAction();
            if (action == 9) {
                Function1 function12 = layoutMenuView.onMenuHoverListener;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
            } else if (action == 10 && (function1 = layoutMenuView.onMenuHoverListener) != null) {
                function1.invoke(Boolean.FALSE);
            }
            Rect rect = layoutMenuView.hoverTempRect;
            layoutMenuView.snapButtonsLayout.getDrawingRect(rect);
            layoutMenuView.rootView.offsetDescendantRectToMyCoords(layoutMenuView.snapButtonsLayout, rect);
            if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    layoutMenuView.updateSplitSnapSelection(SnapToHalfSelection.NONE);
                } else if (motionEvent.getX() < rect.centerX()) {
                    layoutMenuView.updateSplitSnapSelection(SnapToHalfSelection.LEFT);
                } else {
                    layoutMenuView.updateSplitSnapSelection(SnapToHalfSelection.RIGHT);
                }
            }
            return Unit.INSTANCE;
        }

        private static final Unit _init_$lambda$3(LayoutMenuView layoutMenuView) {
            Function0 function0 = layoutMenuView.onLayoutMenuClickedListener;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        private final void activateSnapOption(boolean z) {
            View view = this.snapButtonsLayout;
            view.setBackgroundResource(R.drawable.desktop_mode_layout_menu_layout_background_on_hover);
            GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
            MenuStyle menuStyle = this.style;
            if (menuStyle == null) {
                menuStyle = null;
            }
            gradientDrawable.setColor(menuStyle.getSnapOptions().getActiveBackgroundColor());
            int i = this.outlineStroke;
            MenuStyle menuStyle2 = this.style;
            if (menuStyle2 == null) {
                menuStyle2 = null;
            }
            gradientDrawable.setStroke(i, menuStyle2.getSnapOptions().getActiveStrokeColor());
            if (z) {
                Drawable background = this.snapLeftButton.getBackground();
                MenuStyle menuStyle3 = this.style;
                if (menuStyle3 == null) {
                    menuStyle3 = null;
                }
                background.setTint(menuStyle3.getSnapOptions().getActiveSnapSideColor());
                Drawable background2 = this.snapRightButton.getBackground();
                MenuStyle menuStyle4 = this.style;
                background2.setTint((menuStyle4 != null ? menuStyle4 : null).getSnapOptions().getSemiActiveSnapSideColor());
                return;
            }
            Drawable background3 = this.snapRightButton.getBackground();
            MenuStyle menuStyle5 = this.style;
            if (menuStyle5 == null) {
                menuStyle5 = null;
            }
            background3.setTint(menuStyle5.getSnapOptions().getActiveSnapSideColor());
            Drawable background4 = this.snapLeftButton.getBackground();
            MenuStyle menuStyle6 = this.style;
            background4.setTint((menuStyle6 != null ? menuStyle6 : null).getSnapOptions().getSemiActiveSnapSideColor());
        }

        private final MenuStyle calculateMenuStyle(ActivityManager.RunningTaskInfo runningTaskInfo) {
            Rect rect;
            ColorScheme colorScheme = this.decorThemeUtil.getColorScheme(runningTaskInfo);
            int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(colorScheme.m1194getSurfaceContainerLow0d7_KjU());
            int iM3041toArgb8_81llA2 = ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU());
            int i = WhenMappings.$EnumSwitchMapping$2[this.sizeToggleDirection.ordinal()];
            if (i == 1) {
                rect = this.maximizeFillPaddingRect;
            } else {
                if (i != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                rect = this.maximizeRestoreFillPaddingRect;
            }
            return new MenuStyle(iM3041toArgb8_81llA, iM3041toArgb8_81llA2, new MenuStyle.MaximizeOption(createMaximizeOrImmersiveDrawable(iM3041toArgb8_81llA, colorScheme, rect)), new MenuStyle.ImmersiveOption(createMaximizeOrImmersiveDrawable(iM3041toArgb8_81llA, colorScheme, this.immersiveFillPaddingRect)), new MenuStyle.SnapOptions(ColorKt.m3041toArgb8_81llA(colorScheme.m1179getOutlineVariant0d7_KjU()), ThemeUtilsKt.withAlpha(ColorKt.m3041toArgb8_81llA(colorScheme.m1180getPrimary0d7_KjU()), 102), ColorKt.m3041toArgb8_81llA(colorScheme.m1180getPrimary0d7_KjU()), ThemeUtilsKt.withAlpha(ColorKt.m3041toArgb8_81llA(colorScheme.m1179getOutlineVariant0d7_KjU()), ThemeUtilsKt.OPACITY_60), ColorKt.m3041toArgb8_81llA(colorScheme.m1180getPrimary0d7_KjU()), iM3041toArgb8_81llA, ThemeUtilsKt.withAlpha(ColorKt.m3041toArgb8_81llA(colorScheme.m1180getPrimary0d7_KjU()), 31)));
        }

        private final void cancelAnimation() {
            AnimatorSet animatorSet = this.menuAnimatorSet;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        }

        private final LayerDrawable createMaximizeOrImmersiveButtonDrawable(int i, int i2, int i3, Integer num, Rect rect) {
            ArrayList arrayList = new ArrayList();
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            float[] fArr = new float[8];
            for (int i4 = 0; i4 < 8; i4++) {
                fArr[i4] = this.outlineRadius;
            }
            shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(i);
            shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
            arrayList.add(shapeDrawable);
            if (num != null) {
                int iIntValue = num.intValue();
                ShapeDrawable shapeDrawable2 = new ShapeDrawable();
                float[] fArr2 = new float[8];
                for (int i5 = 0; i5 < 8; i5++) {
                    fArr2[i5] = this.outlineRadius;
                }
                shapeDrawable2.setShape(new RoundRectShape(fArr2, null, null));
                shapeDrawable2.getPaint().setColor(iIntValue);
                shapeDrawable2.getPaint().setStyle(Paint.Style.FILL);
                arrayList.add(shapeDrawable2);
            }
            ShapeDrawable shapeDrawable3 = new ShapeDrawable();
            float[] fArr3 = new float[8];
            for (int i6 = 0; i6 < 8; i6++) {
                fArr3[i6] = this.outlineRadius;
            }
            shapeDrawable3.setShape(new RoundRectShape(fArr3, null, null));
            shapeDrawable3.getPaint().setColor(i3);
            shapeDrawable3.getPaint().setStyle(Paint.Style.FILL);
            arrayList.add(shapeDrawable3);
            ShapeDrawable shapeDrawable4 = new ShapeDrawable();
            float[] fArr4 = new float[8];
            for (int i7 = 0; i7 < 8; i7++) {
                fArr4[i7] = this.fillRadius;
            }
            shapeDrawable4.setShape(new RoundRectShape(fArr4, null, null));
            shapeDrawable4.getPaint().setColor(i2);
            shapeDrawable4.getPaint().setStyle(Paint.Style.FILL);
            arrayList.add(shapeDrawable4);
            LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            if (numberOfLayers == 3) {
                setLayerInset(layerDrawable, 1, this.outlineStroke);
                layerDrawable.setLayerInset(2, rect.left, rect.top, rect.right, rect.bottom);
                return layerDrawable;
            }
            if (numberOfLayers != 4) {
                Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(layerDrawable.getNumberOfLayers(), "Unexpected number of layers: "));
                return null;
            }
            setLayerInset(layerDrawable, new int[]{1, 2}, this.outlineStroke);
            layerDrawable.setLayerInset(3, rect.left, rect.top, rect.right, rect.bottom);
            return layerDrawable;
        }

        private final StateListDrawable createMaximizeOrImmersiveDrawable(int i, ColorScheme colorScheme, Rect rect) {
            int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(colorScheme.m1180getPrimary0d7_KjU());
            LayerDrawable layerDrawableCreateMaximizeOrImmersiveButtonDrawable = createMaximizeOrImmersiveButtonDrawable(iM3041toArgb8_81llA, iM3041toArgb8_81llA, ThemeUtilsKt.withAlpha(ColorKt.m3041toArgb8_81llA(colorScheme.m1180getPrimary0d7_KjU()), 31), Integer.valueOf(i), rect);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_focused}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_hovered}, layerDrawableCreateMaximizeOrImmersiveButtonDrawable);
            stateListDrawable.addState(StateSet.WILD_CARD, createMaximizeOrImmersiveButtonDrawable(ThemeUtilsKt.withAlpha(ColorKt.m3041toArgb8_81llA(colorScheme.m1179getOutlineVariant0d7_KjU()), ThemeUtilsKt.OPACITY_60), ColorKt.m3041toArgb8_81llA(colorScheme.m1179getOutlineVariant0d7_KjU()), ColorKt.m3041toArgb8_81llA(colorScheme.m1194getSurfaceContainerLow0d7_KjU()), null, rect));
            return stateListDrawable;
        }

        private final void deactivateSnapOptions() {
            int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_selected}, new int[0]};
            MenuStyle menuStyle = this.style;
            if (menuStyle == null) {
                menuStyle = null;
            }
            int activeSnapSideColor = menuStyle.getSnapOptions().getActiveSnapSideColor();
            MenuStyle menuStyle2 = this.style;
            if (menuStyle2 == null) {
                menuStyle2 = null;
            }
            int activeSnapSideColor2 = menuStyle2.getSnapOptions().getActiveSnapSideColor();
            MenuStyle menuStyle3 = this.style;
            if (menuStyle3 == null) {
                menuStyle3 = null;
            }
            int activeSnapSideColor3 = menuStyle3.getSnapOptions().getActiveSnapSideColor();
            MenuStyle menuStyle4 = this.style;
            if (menuStyle4 == null) {
                menuStyle4 = null;
            }
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{activeSnapSideColor, activeSnapSideColor2, activeSnapSideColor3, menuStyle4.getSnapOptions().getInactiveSnapSideColor()});
            Drawable background = this.snapLeftButton.getBackground();
            if (background != null) {
                background.setTintList(colorStateList);
            }
            Drawable background2 = this.snapRightButton.getBackground();
            if (background2 != null) {
                background2.setTintList(colorStateList);
            }
            View view = this.snapButtonsLayout;
            view.setBackgroundResource(R.drawable.desktop_mode_layout_menu_layout_background);
            GradientDrawable gradientDrawable = (GradientDrawable) view.getBackground();
            MenuStyle menuStyle5 = this.style;
            if (menuStyle5 == null) {
                menuStyle5 = null;
            }
            gradientDrawable.setColor(menuStyle5.getSnapOptions().getInactiveBackgroundColor());
            int i = this.outlineStroke;
            MenuStyle menuStyle6 = this.style;
            gradientDrawable.setStroke(i, (menuStyle6 != null ? menuStyle6 : null).getSnapOptions().getInactiveStrokeColor());
        }

        private final int measureHeight(View view) {
            view.measure(0, 0);
            return view.getMeasuredHeight();
        }

        private final View requireViewById(int i) {
            return this.rootView.requireViewById(i);
        }

        private final WindowingPillView requireWindowingPillView() {
            WindowingPillView windowingPillView = this.windowingPillView;
            if (windowingPillView != null) {
                return windowingPillView;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("windowingPillView should not be null with flag enabled");
            return null;
        }

        private final void setLayerInset(LayerDrawable layerDrawable, int[] iArr, int i) {
            for (int i2 : iArr) {
                layerDrawable.setLayerInset(i2, i, i, i, i);
            }
        }

        private final void updateSplitSnapSelection(SnapToHalfSelection snapToHalfSelection) {
            int i = WhenMappings.$EnumSwitchMapping$1[snapToHalfSelection.ordinal()];
            if (i == 1) {
                deactivateSnapOptions();
                return;
            }
            if (i == 2) {
                activateSnapOption(true);
            } else if (i == 3) {
                activateSnapOption(false);
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            }
        }

        public final void animateCloseMenu(final Function0 function0) {
            boolean z = true;
            final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.sizeToggleButton, this.sizeToggleButtonText, this.immersiveToggleButton, this.immersiveToggleButtonText, this.snapButtonsLayout, this.snapWindowText);
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setLayerType(2, null);
            }
            cancelAnimation();
            this.menuAnimatorSet = new AnimatorSet();
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.8f);
            valueAnimatorOfFloat.setDuration(200L);
            Interpolator interpolator = Interpolators.FAST_OUT_LINEAR_IN;
            valueAnimatorOfFloat.setInterpolator(interpolator);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateCloseMenu$animators$1$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.container.setPadding(this.menuPadding, this.menuPadding - ((int) ((1.0f - ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue()) * this.measureHeight())), this.menuPadding, this.menuPadding);
                }
            });
            final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.25f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(interpolator);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateCloseMenu$animators$2$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimatorOfFloat2.getAnimatedValue()).floatValue();
                    Iterator<T> it2 = listMutableListOf.iterator();
                    while (it2.hasNext()) {
                        ((View) it2.next()).setScaleY(fFloatValue);
                    }
                }
            });
            final ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat3.setDuration(50L);
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateCloseMenu$animators$3$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimatorOfFloat3.getAnimatedValue()).floatValue();
                    Iterator<T> it2 = listMutableListOf.iterator();
                    while (it2.hasNext()) {
                        ((View) it2.next()).setAlpha(fFloatValue);
                    }
                }
            });
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.rootView);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                View view = (View) obj;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.8f);
                objectAnimatorOfFloat.setDuration(200L);
                Interpolator interpolator2 = Interpolators.FAST_OUT_LINEAR_IN;
                objectAnimatorOfFloat.setInterpolator(interpolator2);
                listMutableListOf2.add(objectAnimatorOfFloat);
                Property property = View.TRANSLATION_Y;
                boolean z2 = z;
                float[] fArr = new float[2];
                fArr[0] = 0.0f;
                fArr[z2 ? 1 : 0] = measureHeight(view) * (-0.19999999f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(interpolator2);
                listMutableListOf2.add(objectAnimatorOfFloat2);
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view.getBackground(), "alpha", 255, 0);
                objectAnimatorOfInt.setStartDelay(33L);
                objectAnimatorOfInt.setDuration(50L);
                listMutableListOf2.add(objectAnimatorOfInt);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Z, 1.0f, 0.0f);
                objectAnimatorOfFloat3.setDuration(50L);
                listMutableListOf2.add(objectAnimatorOfFloat3);
                z = z2 ? 1 : 0;
            }
            AnimatorSet animatorSet = this.menuAnimatorSet;
            if (animatorSet != null) {
                animatorSet.playTogether(listMutableListOf2);
            }
            AnimatorSet animatorSet2 = this.menuAnimatorSet;
            if (animatorSet2 != null) {
                animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateCloseMenu$$inlined$addListener$default$1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        Iterator it2 = listMutableListOf.iterator();
                        while (it2.hasNext()) {
                            ((View) it2.next()).setLayerType(1, null);
                        }
                        Function0 function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
            AnimatorSet animatorSet3 = this.menuAnimatorSet;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }

        public final void animateOpenMenu(final Function0 function0) {
            float f;
            boolean z = true;
            final List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.sizeToggleButton, this.sizeToggleButtonText, this.immersiveToggleButton, this.immersiveToggleButtonText, this.snapButtonsLayout, this.snapWindowText);
            Iterator it = listMutableListOf.iterator();
            while (true) {
                f = 0.0f;
                if (!it.hasNext()) {
                    break;
                }
                View view = (View) it.next();
                view.setLayerType(2, null);
                view.setAlpha(0.0f);
            }
            this.menuAnimatorSet = new AnimatorSet();
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            Interpolator interpolator = Interpolators.EMPHASIZED_DECELERATE;
            valueAnimatorOfFloat.setInterpolator(interpolator);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateOpenMenu$animators$1$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.container.setPadding(this.menuPadding, this.menuPadding - ((int) ((1.0f - ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue()) * this.measureHeight())), this.menuPadding, this.menuPadding);
                }
            });
            final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.25f, 1.0f);
            valueAnimatorOfFloat2.setDuration(300L);
            valueAnimatorOfFloat2.setInterpolator(interpolator);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateOpenMenu$animators$2$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimatorOfFloat2.getAnimatedValue()).floatValue();
                    Iterator<T> it2 = listMutableListOf.iterator();
                    while (it2.hasNext()) {
                        ((View) it2.next()).setScaleY(fFloatValue);
                    }
                }
            });
            final ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setDuration(50L);
            valueAnimatorOfFloat3.setStartDelay(33L);
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateOpenMenu$animators$3$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float fFloatValue = ((Float) valueAnimatorOfFloat3.getAnimatedValue()).floatValue();
                    Iterator<T> it2 = listMutableListOf.iterator();
                    while (it2.hasNext()) {
                        ((View) it2.next()).setAlpha(fFloatValue);
                    }
                }
            });
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.rootView);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                boolean z2 = z;
                View view2 = (View) obj;
                float f2 = f;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                Interpolator interpolator2 = Interpolators.EMPHASIZED_DECELERATE;
                objectAnimatorOfFloat.setInterpolator(interpolator2);
                listMutableListOf2.add(objectAnimatorOfFloat);
                Property property = View.TRANSLATION_Y;
                float[] fArr = new float[2];
                fArr[0] = measureHeight(view2) * (-0.19999999f);
                fArr[z2 ? 1 : 0] = f2;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, fArr);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(interpolator2);
                listMutableListOf2.add(objectAnimatorOfFloat2);
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view2.getBackground(), "alpha", 0, 255);
                objectAnimatorOfInt.setDuration(50L);
                listMutableListOf2.add(objectAnimatorOfInt);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f, 1.0f);
                objectAnimatorOfFloat3.setDuration(50L);
                objectAnimatorOfFloat3.setStartDelay(33L);
                listMutableListOf2.add(objectAnimatorOfFloat3);
                f = f2;
                z = z2 ? 1 : 0;
            }
            AnimatorSet animatorSet = this.menuAnimatorSet;
            if (animatorSet != null) {
                animatorSet.playTogether(listMutableListOf2);
            }
            AnimatorSet animatorSet2 = this.menuAnimatorSet;
            if (animatorSet2 != null) {
                animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$animateOpenMenu$$inlined$addListener$default$1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        Iterator it2 = listMutableListOf.iterator();
                        while (it2.hasNext()) {
                            ((View) it2.next()).setLayerType(1, null);
                        }
                        function0.invoke();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
            AnimatorSet animatorSet3 = this.menuAnimatorSet;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }

        public final void bind(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.taskInfo = runningTaskInfo;
            this.style = calculateMenuStyle(runningTaskInfo);
            Drawable background = this.rootView.getBackground();
            MenuStyle menuStyle = this.style;
            if (menuStyle == null) {
                menuStyle = null;
            }
            background.setTint(menuStyle.getBackgroundColor());
            Button button = this.sizeToggleButton;
            MenuStyle menuStyle2 = this.style;
            if (menuStyle2 == null) {
                menuStyle2 = null;
            }
            button.setBackground(menuStyle2.getMaximizeOption().getDrawable());
            TextView textView = this.sizeToggleButtonText;
            MenuStyle menuStyle3 = this.style;
            if (menuStyle3 == null) {
                menuStyle3 = null;
            }
            textView.setTextColor(menuStyle3.getTextColor());
            Button button2 = this.immersiveToggleButton;
            MenuStyle menuStyle4 = this.style;
            if (menuStyle4 == null) {
                menuStyle4 = null;
            }
            button2.setBackground(menuStyle4.getImmersiveOption().getDrawable());
            TextView textView2 = this.immersiveToggleButtonText;
            MenuStyle menuStyle5 = this.style;
            if (menuStyle5 == null) {
                menuStyle5 = null;
            }
            textView2.setTextColor(menuStyle5.getTextColor());
            TextView textView3 = this.snapWindowText;
            MenuStyle menuStyle6 = this.style;
            textView3.setTextColor((menuStyle6 != null ? menuStyle6 : null).getTextColor());
            updateSplitSnapSelection(SnapToHalfSelection.NONE);
        }

        public final Function0 getOnLayoutMenuClickedListener() {
            return this.onLayoutMenuClickedListener;
        }

        public final Function1 getOnMenuHoverListener() {
            return this.onMenuHoverListener;
        }

        public final Function0 getOnOutsideTouchListener() {
            return this.onOutsideTouchListener;
        }

        public final CaptionMenuLayout getRootView() {
            return this.rootView;
        }

        public final boolean isRtl() {
            return this.isRtl;
        }

        public final int measureWidth() {
            this.rootView.measure(0, 0);
            return this.rootView.getMeasuredWidth();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.layout_menu_immersive_toggle_button) {
                WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                windowDecorationActions.onImmersiveOrRestore(runningTaskInfo != null ? runningTaskInfo : null);
            } else if (id == R.id.layout_menu_size_toggle_button) {
                WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
                windowDecorationActions2.onMaximizeOrRestore((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.MAXIMIZE_MENU, this.lastInputMethod);
            } else if (id == R.id.layout_menu_snap_right_button) {
                WindowDecorationActions windowDecorationActions3 = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo3 = this.taskInfo;
                windowDecorationActions3.onRightSnap((runningTaskInfo3 != null ? runningTaskInfo3 : null).taskId, this.lastInputMethod);
            } else if (id == R.id.layout_menu_snap_left_button) {
                WindowDecorationActions windowDecorationActions4 = this.windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo4 = this.taskInfo;
                windowDecorationActions4.onLeftSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, this.lastInputMethod);
            }
            Function0 function0 = this.onLayoutMenuClickedListener;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            this.lastInputMethod = DesktopModeEventLogger.Companion.getInputMethodFromMotionEvent(motionEvent);
            return false;
        }

        public final void requestAccessibilityFocus() {
            if (this.immersiveToggleContainer.getVisibility() == 0) {
                this.immersiveToggleButton.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$requestAccessibilityFocus$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.this$0.immersiveToggleButton.sendAccessibilityEvent(8);
                    }
                });
            } else {
                this.sizeToggleButton.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.LayoutMenu$LayoutMenuView$requestAccessibilityFocus$2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.this$0.sizeToggleButton.sendAccessibilityEvent(8);
                    }
                });
            }
        }

        public final void setOnLayoutMenuClickedListener(Function0 function0) {
            this.onLayoutMenuClickedListener = function0;
        }

        public final void setOnMenuHoverListener(Function1 function1) {
            this.onMenuHoverListener = function1;
        }

        public final void setOnOutsideTouchListener(Function0 function0) {
            this.onOutsideTouchListener = function0;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class ImmersiveConfig {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Hidden extends ImmersiveConfig {
                public static final Hidden INSTANCE = new Hidden();

                private Hidden() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof Hidden);
                }

                public int hashCode() {
                    return 1347461401;
                }

                public String toString() {
                    return "Hidden";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Visible extends ImmersiveConfig {
                private final ImmersiveToggleDirection direction;

                public Visible(ImmersiveToggleDirection immersiveToggleDirection) {
                    super(null);
                    this.direction = immersiveToggleDirection;
                }

                public static /* synthetic */ Visible copy$default(Visible visible, ImmersiveToggleDirection immersiveToggleDirection, int i, Object obj) {
                    if ((i & 1) != 0) {
                        immersiveToggleDirection = visible.direction;
                    }
                    return visible.copy(immersiveToggleDirection);
                }

                public final ImmersiveToggleDirection component1() {
                    return this.direction;
                }

                public final Visible copy(ImmersiveToggleDirection immersiveToggleDirection) {
                    return new Visible(immersiveToggleDirection);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Visible) && this.direction == ((Visible) obj).direction;
                }

                public final ImmersiveToggleDirection getDirection() {
                    return this.direction;
                }

                public int hashCode() {
                    return this.direction.hashCode();
                }

                public String toString() {
                    return "Visible(direction=" + this.direction + ")";
                }
            }

            public /* synthetic */ ImmersiveConfig(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private ImmersiveConfig() {
            }
        }

        public final int measureHeight() {
            return measureHeight(this.rootView);
        }

        private final void setLayerInset(LayerDrawable layerDrawable, int i, int i2) {
            layerDrawable.setLayerInset(i, i2, i2, i2, i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ LayoutMenu(SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, WindowDecorationActions windowDecorationActions, ActivityManager.RunningTaskInfo runningTaskInfo, Context context, Function2 function2, Supplier supplier, DesktopModeUiEventLogger desktopModeUiEventLogger, SplitScreenController splitScreenController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, windowDecorationActions, runningTaskInfo, context, function2, (i & 128) != 0 ? new Supplier() { // from class: com.android.wm.shell.windowdecor.LayoutMenu.1
            @Override // java.util.function.Supplier
            public final SurfaceControl.Transaction get() {
                return new SurfaceControl.Transaction();
            }
        } : supplier, desktopModeUiEventLogger, splitScreenController);
    }
}
