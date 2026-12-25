package com.android.wm.shell.windowdecor.education;

import android.content.Context;
import android.graphics.Point;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopWindowingEducationTooltipController implements DisplayChangeController.OnDisplayChangingListener {
    private final AdditionalSystemViewContainer.Factory additionalSystemViewContainerFactory;
    private PhysicsAnimator<View> animator;
    private final Context context;
    private final DisplayController displayController;
    private AdditionalSystemViewContainer popupWindow;
    private final Lazy springConfig$delegate = LazyKt__LazyJVMKt.lazy(new DesktopWindowingEducationTooltipController$$ExternalSyntheticLambda0());
    private View tooltipView;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class TooltipArrowDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TooltipArrowDirection[] $VALUES;
        public static final TooltipArrowDirection UP = new TooltipArrowDirection("UP", 0);
        public static final TooltipArrowDirection HORIZONTAL = new TooltipArrowDirection("HORIZONTAL", 1);

        private static final /* synthetic */ TooltipArrowDirection[] $values() {
            return new TooltipArrowDirection[]{UP, HORIZONTAL};
        }

        static {
            TooltipArrowDirection[] tooltipArrowDirectionArr$values = $values();
            $VALUES = tooltipArrowDirectionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(tooltipArrowDirectionArr$values);
        }

        private TooltipArrowDirection(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TooltipArrowDirection valueOf(String str) {
            return (TooltipArrowDirection) Enum.valueOf(TooltipArrowDirection.class, str);
        }

        public static TooltipArrowDirection[] values() {
            return (TooltipArrowDirection[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class TooltipColorScheme {
        private final int container;
        private final int icon;
        private final int text;

        public TooltipColorScheme(int i, int i2, int i3) {
            this.container = i;
            this.text = i2;
            this.icon = i3;
        }

        public static /* synthetic */ TooltipColorScheme copy$default(TooltipColorScheme tooltipColorScheme, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = tooltipColorScheme.container;
            }
            if ((i4 & 2) != 0) {
                i2 = tooltipColorScheme.text;
            }
            if ((i4 & 4) != 0) {
                i3 = tooltipColorScheme.icon;
            }
            return tooltipColorScheme.copy(i, i2, i3);
        }

        public final int component1() {
            return this.container;
        }

        public final int component2() {
            return this.text;
        }

        public final int component3() {
            return this.icon;
        }

        public final TooltipColorScheme copy(int i, int i2, int i3) {
            return new TooltipColorScheme(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TooltipColorScheme)) {
                return false;
            }
            TooltipColorScheme tooltipColorScheme = (TooltipColorScheme) obj;
            return this.container == tooltipColorScheme.container && this.text == tooltipColorScheme.text && this.icon == tooltipColorScheme.icon;
        }

        public final int getContainer() {
            return this.container;
        }

        public final int getIcon() {
            return this.icon;
        }

        public final int getText() {
            return this.text;
        }

        public int hashCode() {
            return Integer.hashCode(this.icon) + MonoSpline$$ExternalSyntheticOutline0.m(this.text, Integer.hashCode(this.container) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.icon, ")", FloatList$$ExternalSyntheticOutline0.m("TooltipColorScheme(container=", this.container, this.text, ", text=", ", icon="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class TooltipEducationViewConfig {
        private final TooltipArrowDirection arrowDirection;
        private final Function0 onDismissAction;
        private final Function0 onEducationClickAction;
        private final TooltipColorScheme tooltipColorScheme;
        private final String tooltipText;
        private final Point tooltipViewGlobalCoordinates;
        private final int tooltipViewLayout;

        public TooltipEducationViewConfig(int i, TooltipColorScheme tooltipColorScheme, Point point, String str, TooltipArrowDirection tooltipArrowDirection, Function0 function0, Function0 function02) {
            this.tooltipViewLayout = i;
            this.tooltipColorScheme = tooltipColorScheme;
            this.tooltipViewGlobalCoordinates = point;
            this.tooltipText = str;
            this.arrowDirection = tooltipArrowDirection;
            this.onEducationClickAction = function0;
            this.onDismissAction = function02;
        }

        public static /* synthetic */ TooltipEducationViewConfig copy$default(TooltipEducationViewConfig tooltipEducationViewConfig, int i, TooltipColorScheme tooltipColorScheme, Point point, String str, TooltipArrowDirection tooltipArrowDirection, Function0 function0, Function0 function02, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tooltipEducationViewConfig.tooltipViewLayout;
            }
            if ((i2 & 2) != 0) {
                tooltipColorScheme = tooltipEducationViewConfig.tooltipColorScheme;
            }
            if ((i2 & 4) != 0) {
                point = tooltipEducationViewConfig.tooltipViewGlobalCoordinates;
            }
            if ((i2 & 8) != 0) {
                str = tooltipEducationViewConfig.tooltipText;
            }
            if ((i2 & 16) != 0) {
                tooltipArrowDirection = tooltipEducationViewConfig.arrowDirection;
            }
            if ((i2 & 32) != 0) {
                function0 = tooltipEducationViewConfig.onEducationClickAction;
            }
            if ((i2 & 64) != 0) {
                function02 = tooltipEducationViewConfig.onDismissAction;
            }
            Function0 function03 = function0;
            Function0 function04 = function02;
            TooltipArrowDirection tooltipArrowDirection2 = tooltipArrowDirection;
            Point point2 = point;
            return tooltipEducationViewConfig.copy(i, tooltipColorScheme, point2, str, tooltipArrowDirection2, function03, function04);
        }

        public final int component1() {
            return this.tooltipViewLayout;
        }

        public final TooltipColorScheme component2() {
            return this.tooltipColorScheme;
        }

        public final Point component3() {
            return this.tooltipViewGlobalCoordinates;
        }

        public final String component4() {
            return this.tooltipText;
        }

        public final TooltipArrowDirection component5() {
            return this.arrowDirection;
        }

        public final Function0 component6() {
            return this.onEducationClickAction;
        }

        public final Function0 component7() {
            return this.onDismissAction;
        }

        public final TooltipEducationViewConfig copy(int i, TooltipColorScheme tooltipColorScheme, Point point, String str, TooltipArrowDirection tooltipArrowDirection, Function0 function0, Function0 function02) {
            return new TooltipEducationViewConfig(i, tooltipColorScheme, point, str, tooltipArrowDirection, function0, function02);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TooltipEducationViewConfig)) {
                return false;
            }
            TooltipEducationViewConfig tooltipEducationViewConfig = (TooltipEducationViewConfig) obj;
            return this.tooltipViewLayout == tooltipEducationViewConfig.tooltipViewLayout && Intrinsics.areEqual(this.tooltipColorScheme, tooltipEducationViewConfig.tooltipColorScheme) && Intrinsics.areEqual(this.tooltipViewGlobalCoordinates, tooltipEducationViewConfig.tooltipViewGlobalCoordinates) && Intrinsics.areEqual(this.tooltipText, tooltipEducationViewConfig.tooltipText) && this.arrowDirection == tooltipEducationViewConfig.arrowDirection && Intrinsics.areEqual(this.onEducationClickAction, tooltipEducationViewConfig.onEducationClickAction) && Intrinsics.areEqual(this.onDismissAction, tooltipEducationViewConfig.onDismissAction);
        }

        public final TooltipArrowDirection getArrowDirection() {
            return this.arrowDirection;
        }

        public final Function0 getOnDismissAction() {
            return this.onDismissAction;
        }

        public final Function0 getOnEducationClickAction() {
            return this.onEducationClickAction;
        }

        public final TooltipColorScheme getTooltipColorScheme() {
            return this.tooltipColorScheme;
        }

        public final String getTooltipText() {
            return this.tooltipText;
        }

        public final Point getTooltipViewGlobalCoordinates() {
            return this.tooltipViewGlobalCoordinates;
        }

        public final int getTooltipViewLayout() {
            return this.tooltipViewLayout;
        }

        public int hashCode() {
            return this.onDismissAction.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.arrowDirection.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.tooltipViewGlobalCoordinates.hashCode() + ((this.tooltipColorScheme.hashCode() + (Integer.hashCode(this.tooltipViewLayout) * 31)) * 31)) * 31, 31, this.tooltipText)) * 31, 31, this.onEducationClickAction);
        }

        public String toString() {
            return "TooltipEducationViewConfig(tooltipViewLayout=" + this.tooltipViewLayout + ", tooltipColorScheme=" + this.tooltipColorScheme + ", tooltipViewGlobalCoordinates=" + this.tooltipViewGlobalCoordinates + ", tooltipText=" + this.tooltipText + ", arrowDirection=" + this.arrowDirection + ", onEducationClickAction=" + this.onEducationClickAction + ", onDismissAction=" + this.onDismissAction + ")";
        }
    }

    public DesktopWindowingEducationTooltipController(Context context, AdditionalSystemViewContainer.Factory factory, DisplayController displayController) {
        this.context = context;
        this.additionalSystemViewContainerFactory = factory;
        this.displayController = displayController;
    }

    private final void animateHideTooltipTransition(Function0 function0) {
        PhysicsAnimator<View> physicsAnimatorSpring;
        PhysicsAnimator<View> physicsAnimatorSpring2;
        PhysicsAnimator<View> physicsAnimatorSpring3;
        PhysicsAnimator<View> physicsAnimator = this.animator;
        if (physicsAnimator != null && (physicsAnimatorSpring = physicsAnimator.spring(DynamicAnimation.ALPHA, 0.0f)) != null && (physicsAnimatorSpring2 = physicsAnimatorSpring.spring(DynamicAnimation.SCALE_X, 0.0f)) != null && (physicsAnimatorSpring3 = physicsAnimatorSpring2.spring(DynamicAnimation.SCALE_Y, 0.0f)) != null) {
            physicsAnimatorSpring3.start();
        }
        function0.invoke();
    }

    private final void animateShowTooltipTransition() {
        PhysicsAnimator<View> physicsAnimatorSpring;
        PhysicsAnimator<View> physicsAnimatorSpring2;
        PhysicsAnimator<View> physicsAnimatorSpring3;
        PhysicsAnimator<View> physicsAnimator = this.animator;
        if (physicsAnimator == null || (physicsAnimatorSpring = physicsAnimator.spring(DynamicAnimation.ALPHA, 1.0f)) == null || (physicsAnimatorSpring2 = physicsAnimatorSpring.spring(DynamicAnimation.SCALE_X, 1.0f)) == null || (physicsAnimatorSpring3 = physicsAnimatorSpring2.spring(DynamicAnimation.SCALE_Y, 1.0f)) == null) {
            return;
        }
        physicsAnimatorSpring3.start();
    }

    private final void cleanUp() {
        this.tooltipView = null;
        this.animator = null;
        AdditionalSystemViewContainer additionalSystemViewContainer = this.popupWindow;
        if (additionalSystemViewContainer != null) {
            additionalSystemViewContainer.releaseView();
        }
        this.popupWindow = null;
        this.displayController.removeDisplayChangingController(this);
    }

    private final PhysicsAnimator<View> createAnimator() {
        View view = this.tooltipView;
        if (view == null) {
            return null;
        }
        PhysicsAnimator<View> companion = PhysicsAnimator.Companion.getInstance(view);
        companion.setDefaultSpringConfig(getSpringConfig());
        return companion;
    }

    private final View createEducationTooltipView(final TooltipEducationViewConfig tooltipEducationViewConfig, int i) {
        View viewInflate = LayoutInflater.from(this.context).inflate(tooltipEducationViewConfig.getTooltipViewLayout(), (ViewGroup) null, false);
        viewInflate.setAlpha(0.0f);
        viewInflate.setScaleX(0.0f);
        viewInflate.setScaleY(0.0f);
        ((TextView) viewInflate.requireViewById(R.id.tooltip_text)).setText(tooltipEducationViewConfig.getTooltipText());
        viewInflate.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController$createEducationTooltipView$tooltipView$1$2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 4) {
                    return false;
                }
                this.this$0.hideEducationTooltip();
                tooltipEducationViewConfig.getOnDismissAction().invoke();
                return true;
            }
        });
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController$createEducationTooltipView$tooltipView$1$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$0.hideEducationTooltip();
                tooltipEducationViewConfig.getOnEducationClickAction().invoke();
            }
        });
        setTooltipColorScheme(viewInflate, tooltipEducationViewConfig.getTooltipColorScheme());
        Size size = tooltipDimens(viewInflate, tooltipEducationViewConfig.getArrowDirection());
        createTooltipPopupWindow(i, tooltipViewGlobalCoordinates(tooltipEducationViewConfig.getTooltipViewGlobalCoordinates(), tooltipEducationViewConfig.getArrowDirection(), size), size, viewInflate);
        return viewInflate;
    }

    private final void createTooltipPopupWindow(int i, Point point, Size size, View view) {
        this.popupWindow = this.additionalSystemViewContainerFactory.create(new WindowManagerWrapper((WindowManager) this.context.getSystemService(WindowManager.class)), i, point.x, point.y, size.getWidth(), size.getHeight(), 262152, view);
    }

    private final PhysicsAnimator.SpringConfig getSpringConfig() {
        return (PhysicsAnimator.SpringConfig) this.springConfig$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hideEducationTooltip$lambda$1(DesktopWindowingEducationTooltipController desktopWindowingEducationTooltipController) {
        desktopWindowingEducationTooltipController.cleanUp();
        return Unit.INSTANCE;
    }

    private final boolean isRtl() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1;
    }

    private final int loadDimensionPixelSize(int i) {
        if (i == 0) {
            return 0;
        }
        return this.context.getResources().getDimensionPixelSize(i);
    }

    private final void setTooltipColorScheme(View view, TooltipColorScheme tooltipColorScheme) {
        ((LinearLayout) view.requireViewById(R.id.tooltip_container)).getBackground().setTint(tooltipColorScheme.getContainer());
        ImageView imageView = (ImageView) view.requireViewById(R.id.arrow_icon);
        imageView.getDrawable().setTint(tooltipColorScheme.getContainer());
        if (isRtl()) {
            imageView.setScaleX(-1.0f);
        }
        ((TextView) view.requireViewById(R.id.tooltip_text)).setTextColor(tooltipColorScheme.getText());
        ((ImageView) view.requireViewById(R.id.tooltip_icon)).getDrawable().setTint(tooltipColorScheme.getIcon());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhysicsAnimator.SpringConfig springConfig_delegate$lambda$0() {
        return new PhysicsAnimator.SpringConfig(1500.0f, 0.75f);
    }

    private final Size tooltipDimens(View view, TooltipArrowDirection tooltipArrowDirection) {
        LinearLayout linearLayout = (LinearLayout) view.requireViewById(R.id.tooltip_container);
        ImageView imageView = (ImageView) view.requireViewById(R.id.arrow_icon);
        linearLayout.measure(0, 0);
        imageView.measure(0, 0);
        int iLoadDimensionPixelSize = (loadDimensionPixelSize(R.dimen.desktop_windowing_education_tooltip_padding) * 2) + linearLayout.getMeasuredWidth();
        int iLoadDimensionPixelSize2 = (loadDimensionPixelSize(R.dimen.desktop_windowing_education_tooltip_padding) * 2) + linearLayout.getMeasuredHeight();
        if (tooltipArrowDirection == TooltipArrowDirection.UP) {
            iLoadDimensionPixelSize2 += imageView.getHeight();
        } else {
            iLoadDimensionPixelSize += imageView.getWidth();
        }
        return new Size(iLoadDimensionPixelSize, iLoadDimensionPixelSize2);
    }

    private final Point tooltipViewGlobalCoordinates(Point point, TooltipArrowDirection tooltipArrowDirection, Size size) {
        int width;
        int i = point.x;
        int height = point.y;
        if (tooltipArrowDirection != TooltipArrowDirection.UP) {
            height -= size.getHeight() / 2;
            if (isRtl()) {
                width = size.getWidth();
            }
            return new Point(i, height);
        }
        width = size.getWidth() / 2;
        i -= width;
        return new Point(i, height);
    }

    public final void hideEducationTooltip() {
        DesktopWindowingEducationTooltipController$$ExternalSyntheticLambda1 desktopWindowingEducationTooltipController$$ExternalSyntheticLambda1 = new DesktopWindowingEducationTooltipController$$ExternalSyntheticLambda1();
        desktopWindowingEducationTooltipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        animateHideTooltipTransition(desktopWindowingEducationTooltipController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i2 % 2 == i3 % 2) {
            return;
        }
        hideEducationTooltip();
    }

    public final void showEducationTooltip(TooltipEducationViewConfig tooltipEducationViewConfig, int i) {
        hideEducationTooltip();
        this.tooltipView = createEducationTooltipView(tooltipEducationViewConfig, i);
        this.animator = createAnimator();
        animateShowTooltipTransition();
        this.displayController.addDisplayChangingController(this);
    }
}
