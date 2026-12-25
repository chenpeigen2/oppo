package com.oplus.systemui.separate;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.lockscreen.effect.NotificationEffectRepository;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.res.model.DrawableStateKt;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.qs.pipeline.data.repository.WellBeingAssistantRepositoryImpl;
import com.oplus.systemui.qs.res.domain.util.ResourcesUtilKt;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplus.systemui.qs.widget.OplusQSDateView;
import com.oplus.systemui.separate.OplusQSSimpleHeader;
import com.oplus.systemui.statusbar.clock.ui.ClockSecondsViewBinder;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.MaskBlurDrawable;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.util.GradientStrokeLineAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSSimpleHeader extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String DISABLE_STATUS_BAR_ANIMATE_TAG = "notif_panel_clock";
    public static final String GOOGLE_CALENDAR_PKG_NAME = "com.google.android.calendar";
    public static final String KEY_CALENDAR_ENTER_TYPE = "calendar_enter_type";
    public static final String KEY_CHECK_PASSWORD = "KEY_CHECK_PASSWORD";
    public static final String TAG = "OplusQSSimpleHeader";
    private ActivityStarter activityStarter;
    private final ViewTreeObserver.OnGlobalLayoutListener clockPivotLayoutListener;
    private final Lazy clockSecondsViewBinder$delegate;
    private OplusQSClock clockView;
    private OplusQSDateView dateView;
    private final OplusQSSimpleHeader$elementShowingChangeListener$1 elementShowingChangeListener;
    private ViewGroup headerController;
    public boolean isInSuperPowerSaveMode;
    public boolean isInWellBeingAssistantMode;
    private SettingsBgApplyKey lastSettingsBgApplyKey;
    private final Lazy lightBarController$delegate;
    private final Lazy oplusQSActivityStarter$delegate;
    private final Lazy panelAnimationEx$delegate;
    private final OplusQSSimpleHeader$panelCollapseListener$1 panelCollapseListener;
    private ViewGroup qsButtonContainer;
    private final Lazy qsFakeController$delegate;
    private ViewGroup qsNITZContainer;
    private ViewGroup qsStatusIconsContainer;
    private ImageView settingsButton;
    private ViewGroup settingsContainer;
    private ViewGroup simpleQSContainer;
    private final View.OnLayoutChangeListener simpleQsLayoutChangeListener;
    public boolean statusBarAnimateDisabledForClock;
    private OplusQSSimpleHeader$superPowerListener$1 superPowerListener;
    private final Lazy viewBlurManager$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsBgApplyKey {
        public final int bgColor;
        private final ViewBlurProxy.BlurType blurType;
        public final int iconColor;
        public final boolean night;
        public final boolean stroke;
        public final int type;

        public SettingsBgApplyKey(int i, boolean z, ViewBlurProxy.BlurType blurType, boolean z2, int i2, int i3) {
            this.type = i;
            this.night = z;
            this.blurType = blurType;
            this.stroke = z2;
            this.iconColor = i2;
            this.bgColor = i3;
        }

        public final ViewBlurProxy.BlurType component3() {
            return this.blurType;
        }

        public final SettingsBgApplyKey copy(int i, boolean z, ViewBlurProxy.BlurType blurType, boolean z2, int i2, int i3) {
            return new SettingsBgApplyKey(i, z, blurType, z2, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SettingsBgApplyKey)) {
                return false;
            }
            SettingsBgApplyKey settingsBgApplyKey = (SettingsBgApplyKey) obj;
            return this.type == settingsBgApplyKey.type && this.night == settingsBgApplyKey.night && Intrinsics.areEqual(this.blurType, settingsBgApplyKey.blurType) && this.stroke == settingsBgApplyKey.stroke && this.iconColor == settingsBgApplyKey.iconColor && this.bgColor == settingsBgApplyKey.bgColor;
        }

        public final int getBgColor() {
            return this.bgColor;
        }

        public final ViewBlurProxy.BlurType getBlurType() {
            return this.blurType;
        }

        public final int getIconColor() {
            return this.iconColor;
        }

        public final boolean getNight() {
            return this.night;
        }

        public final boolean getStroke() {
            return this.stroke;
        }

        public final int getType() {
            return this.type;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.type) * 31, 31, this.night);
            ViewBlurProxy.BlurType blurType = this.blurType;
            return Integer.hashCode(this.bgColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.iconColor, ChangeSize$$ExternalSyntheticOutline0.m((iM + (blurType == null ? 0 : blurType.hashCode())) * 31, 31, this.stroke), 31);
        }

        public String toString() {
            ViewBlurProxy.BlurType blurType = this.blurType;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("SettingsBgApplyKey(type=", this.type, ", night=", ", blurType=", this.night);
            sbM.append(blurType);
            sbM.append(", stroke=");
            sbM.append(this.stroke);
            sbM.append(", iconColor=");
            return TimerSpan$$ExternalSyntheticOutline0.m(this.iconColor, this.bgColor, ", bgColor=", ")", sbM);
        }
    }

    public OplusQSSimpleHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OplusQSSimpleHeader$simpleQsLayoutChangeListener$1 oplusQSSimpleHeader$simpleQsLayoutChangeListener$1 = new OplusQSSimpleHeader$simpleQsLayoutChangeListener$1();
        oplusQSSimpleHeader$simpleQsLayoutChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.simpleQsLayoutChangeListener = oplusQSSimpleHeader$simpleQsLayoutChangeListener$1;
        OplusQSSimpleHeader$clockPivotLayoutListener$1 oplusQSSimpleHeader$clockPivotLayoutListener$1 = new OplusQSSimpleHeader$clockPivotLayoutListener$1();
        oplusQSSimpleHeader$clockPivotLayoutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clockPivotLayoutListener = oplusQSSimpleHeader$clockPivotLayoutListener$1;
        final int i = 0;
        this.viewBlurManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.separate.OplusQSSimpleHeader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 1:
                        OplusQSSimpleHeader.Companion companion2 = OplusQSSimpleHeader.Companion;
                        return (PanelAnimationEx) DependencyEx.sDependency.getDependency(PanelAnimationEx.class);
                    case 2:
                        OplusQSSimpleHeader.Companion companion3 = OplusQSSimpleHeader.Companion;
                        return (OplusSimpleQSFakeController) DependencyEx.sDependency.getDependency(OplusSimpleQSFakeController.class);
                    case 3:
                        OplusQSSimpleHeader.Companion companion4 = OplusQSSimpleHeader.Companion;
                        return (OplusQSActivityStarter) DependencyEx.sDependency.getDependency(OplusQSActivityStarter.class);
                    case 4:
                        OplusQSSimpleHeader.Companion companion5 = OplusQSSimpleHeader.Companion;
                        return (ClockSecondsViewBinder) DependencyEx.sDependency.getDependency(ClockSecondsViewBinder.class);
                    default:
                        OplusQSSimpleHeader.Companion companion6 = OplusQSSimpleHeader.Companion;
                        return (LightBarController) Dependency.sDependency.getDependencyInner(LightBarController.class);
                }
            }
        });
        OplusQSSimpleHeader$superPowerListener$1 oplusQSSimpleHeader$superPowerListener$1 = new OplusQSSimpleHeader$superPowerListener$1();
        oplusQSSimpleHeader$superPowerListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.superPowerListener = oplusQSSimpleHeader$superPowerListener$1;
        final int i2 = 1;
        this.panelAnimationEx$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.separate.OplusQSSimpleHeader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 1:
                        OplusQSSimpleHeader.Companion companion2 = OplusQSSimpleHeader.Companion;
                        return (PanelAnimationEx) DependencyEx.sDependency.getDependency(PanelAnimationEx.class);
                    case 2:
                        OplusQSSimpleHeader.Companion companion3 = OplusQSSimpleHeader.Companion;
                        return (OplusSimpleQSFakeController) DependencyEx.sDependency.getDependency(OplusSimpleQSFakeController.class);
                    case 3:
                        OplusQSSimpleHeader.Companion companion4 = OplusQSSimpleHeader.Companion;
                        return (OplusQSActivityStarter) DependencyEx.sDependency.getDependency(OplusQSActivityStarter.class);
                    case 4:
                        OplusQSSimpleHeader.Companion companion5 = OplusQSSimpleHeader.Companion;
                        return (ClockSecondsViewBinder) DependencyEx.sDependency.getDependency(ClockSecondsViewBinder.class);
                    default:
                        OplusQSSimpleHeader.Companion companion6 = OplusQSSimpleHeader.Companion;
                        return (LightBarController) Dependency.sDependency.getDependencyInner(LightBarController.class);
                }
            }
        });
        final int i3 = 2;
        this.qsFakeController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.separate.OplusQSSimpleHeader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 1:
                        OplusQSSimpleHeader.Companion companion2 = OplusQSSimpleHeader.Companion;
                        return (PanelAnimationEx) DependencyEx.sDependency.getDependency(PanelAnimationEx.class);
                    case 2:
                        OplusQSSimpleHeader.Companion companion3 = OplusQSSimpleHeader.Companion;
                        return (OplusSimpleQSFakeController) DependencyEx.sDependency.getDependency(OplusSimpleQSFakeController.class);
                    case 3:
                        OplusQSSimpleHeader.Companion companion4 = OplusQSSimpleHeader.Companion;
                        return (OplusQSActivityStarter) DependencyEx.sDependency.getDependency(OplusQSActivityStarter.class);
                    case 4:
                        OplusQSSimpleHeader.Companion companion5 = OplusQSSimpleHeader.Companion;
                        return (ClockSecondsViewBinder) DependencyEx.sDependency.getDependency(ClockSecondsViewBinder.class);
                    default:
                        OplusQSSimpleHeader.Companion companion6 = OplusQSSimpleHeader.Companion;
                        return (LightBarController) Dependency.sDependency.getDependencyInner(LightBarController.class);
                }
            }
        });
        final int i4 = 3;
        this.oplusQSActivityStarter$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.separate.OplusQSSimpleHeader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 1:
                        OplusQSSimpleHeader.Companion companion2 = OplusQSSimpleHeader.Companion;
                        return (PanelAnimationEx) DependencyEx.sDependency.getDependency(PanelAnimationEx.class);
                    case 2:
                        OplusQSSimpleHeader.Companion companion3 = OplusQSSimpleHeader.Companion;
                        return (OplusSimpleQSFakeController) DependencyEx.sDependency.getDependency(OplusSimpleQSFakeController.class);
                    case 3:
                        OplusQSSimpleHeader.Companion companion4 = OplusQSSimpleHeader.Companion;
                        return (OplusQSActivityStarter) DependencyEx.sDependency.getDependency(OplusQSActivityStarter.class);
                    case 4:
                        OplusQSSimpleHeader.Companion companion5 = OplusQSSimpleHeader.Companion;
                        return (ClockSecondsViewBinder) DependencyEx.sDependency.getDependency(ClockSecondsViewBinder.class);
                    default:
                        OplusQSSimpleHeader.Companion companion6 = OplusQSSimpleHeader.Companion;
                        return (LightBarController) Dependency.sDependency.getDependencyInner(LightBarController.class);
                }
            }
        });
        final int i5 = 4;
        this.clockSecondsViewBinder$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.separate.OplusQSSimpleHeader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 1:
                        OplusQSSimpleHeader.Companion companion2 = OplusQSSimpleHeader.Companion;
                        return (PanelAnimationEx) DependencyEx.sDependency.getDependency(PanelAnimationEx.class);
                    case 2:
                        OplusQSSimpleHeader.Companion companion3 = OplusQSSimpleHeader.Companion;
                        return (OplusSimpleQSFakeController) DependencyEx.sDependency.getDependency(OplusSimpleQSFakeController.class);
                    case 3:
                        OplusQSSimpleHeader.Companion companion4 = OplusQSSimpleHeader.Companion;
                        return (OplusQSActivityStarter) DependencyEx.sDependency.getDependency(OplusQSActivityStarter.class);
                    case 4:
                        OplusQSSimpleHeader.Companion companion5 = OplusQSSimpleHeader.Companion;
                        return (ClockSecondsViewBinder) DependencyEx.sDependency.getDependency(ClockSecondsViewBinder.class);
                    default:
                        OplusQSSimpleHeader.Companion companion6 = OplusQSSimpleHeader.Companion;
                        return (LightBarController) Dependency.sDependency.getDependencyInner(LightBarController.class);
                }
            }
        });
        final int i6 = 5;
        this.lightBarController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.separate.OplusQSSimpleHeader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        OplusQSSimpleHeader.Companion companion = OplusQSSimpleHeader.Companion;
                        return (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
                    case 1:
                        OplusQSSimpleHeader.Companion companion2 = OplusQSSimpleHeader.Companion;
                        return (PanelAnimationEx) DependencyEx.sDependency.getDependency(PanelAnimationEx.class);
                    case 2:
                        OplusQSSimpleHeader.Companion companion3 = OplusQSSimpleHeader.Companion;
                        return (OplusSimpleQSFakeController) DependencyEx.sDependency.getDependency(OplusSimpleQSFakeController.class);
                    case 3:
                        OplusQSSimpleHeader.Companion companion4 = OplusQSSimpleHeader.Companion;
                        return (OplusQSActivityStarter) DependencyEx.sDependency.getDependency(OplusQSActivityStarter.class);
                    case 4:
                        OplusQSSimpleHeader.Companion companion5 = OplusQSSimpleHeader.Companion;
                        return (ClockSecondsViewBinder) DependencyEx.sDependency.getDependency(ClockSecondsViewBinder.class);
                    default:
                        OplusQSSimpleHeader.Companion companion6 = OplusQSSimpleHeader.Companion;
                        return (LightBarController) Dependency.sDependency.getDependencyInner(LightBarController.class);
                }
            }
        });
        OplusQSSimpleHeader$panelCollapseListener$1 oplusQSSimpleHeader$panelCollapseListener$1 = new OplusQSSimpleHeader$panelCollapseListener$1();
        oplusQSSimpleHeader$panelCollapseListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.panelCollapseListener = oplusQSSimpleHeader$panelCollapseListener$1;
        OplusQSSimpleHeader$elementShowingChangeListener$1 oplusQSSimpleHeader$elementShowingChangeListener$1 = new OplusQSSimpleHeader$elementShowingChangeListener$1();
        oplusQSSimpleHeader$elementShowingChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.elementShowingChangeListener = oplusQSSimpleHeader$elementShowingChangeListener$1;
    }

    public static final void access$updateTiltShiftBlurHeight(OplusQSSimpleHeader oplusQSSimpleHeader) {
        int bottom;
        ViewGroup viewGroup = oplusQSSimpleHeader.simpleQSContainer;
        if (viewGroup != null && (bottom = viewGroup.getBottom()) > 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MobileInputLogger$$ExternalSyntheticOutline0.m(viewGroup.getHeight(), "OplusQSSimpleHeader-->", "SystemUi--Notification", FloatList$$ExternalSyntheticOutline0.m("updateTiltShiftBlurHeight, bottom: ", bottom, viewGroup.getTop(), ", top: ", ", measuredHeight: "));
            }
            oplusQSSimpleHeader.getQsFakeController().updateQsSimpleHeaderHeight(bottom);
        }
    }

    private final ClockSecondsViewBinder getClockSecondsViewBinder() {
        return (ClockSecondsViewBinder) this.clockSecondsViewBinder$delegate.getValue();
    }

    private final LightBarController getLightBarController() {
        return (LightBarController) this.lightBarController$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusQSActivityStarter getOplusQSActivityStarter() {
        return (OplusQSActivityStarter) this.oplusQSActivityStarter$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PanelAnimationEx getPanelAnimationEx() {
        return (PanelAnimationEx) this.panelAnimationEx$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusSimpleQSFakeController getQsFakeController() {
        return (OplusSimpleQSFakeController) this.qsFakeController$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewBlurManager getViewBlurManager() {
        return (ViewBlurManager) this.viewBlurManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatusBarAnimateChangeDisabled(boolean z) {
        if (this.statusBarAnimateDisabledForClock == z) {
            return;
        }
        this.statusBarAnimateDisabledForClock = z;
        LightBarControllerImpl lightBarControllerImpl = (LightBarControllerImpl) getLightBarController();
        lightBarControllerImpl.mDisableStatusBarAppearanceAnimate = z;
        lightBarControllerImpl.mDisableTag = DISABLE_STATUS_BAR_ANIMATE_TAG;
    }

    public final void applyHeaderLayoutFromResources() throws Resources.NotFoundException {
        updateSimpleQsContainerPadding();
        int iFixedDimen = fixedDimen(R.dimen.notification_center_button_container_padding_bottom);
        int iFixedDimen2 = fixedDimen(R.dimen.notification_center_button_container_padding_top);
        ViewGroup viewGroup = this.qsButtonContainer;
        int i = 0;
        if (viewGroup != null) {
            viewGroup.setPadding(0, iFixedDimen2, 0, iFixedDimen);
        }
        int iFixedDimen3 = fixedDimen(R.dimen.notification_center_button_container_margin_bottom);
        ViewGroup viewGroup2 = this.qsButtonContainer;
        if (viewGroup2 != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != iFixedDimen3) {
                marginLayoutParams.bottomMargin = iFixedDimen3;
                viewGroup2.setLayoutParams(marginLayoutParams);
            }
        }
        ViewGroup viewGroup3 = this.settingsContainer;
        ViewGroup.LayoutParams layoutParams2 = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.notification_center_text_padding_start);
        if (layoutParams2 != null) {
            layoutParams2.height = fixedDimen(R.dimen.notification_center_button_container_height);
        }
        ViewGroup viewGroup4 = this.settingsContainer;
        if (viewGroup4 != null) {
            viewGroup4.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        }
        Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
        OplusQSSimpleHeader$updateButtonAndDateView$1 oplusQSSimpleHeader$updateButtonAndDateView$1 = new OplusQSSimpleHeader$updateButtonAndDateView$1(i);
        oplusQSSimpleHeader$updateButtonAndDateView$1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(oplusQSSimpleHeader$updateButtonAndDateView$1);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.notification_center_text_padding_start);
        int iFixedDimen4 = fixedDimen(R.dimen.notification_center_header_height);
        ViewGroup viewGroup5 = this.headerController;
        if (viewGroup5 != null) {
            viewGroup5.setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            ViewGroup.LayoutParams layoutParams3 = viewGroup5.getLayoutParams();
            layoutParams3.height = iFixedDimen4;
            viewGroup5.setLayoutParams(layoutParams3);
        }
    }

    public final int fixedDimen(int i) {
        return ResourcesUtilKt.lockDpi(i, getContext());
    }

    public final OplusQSClock getClockView() {
        return this.clockView;
    }

    public final OplusQSDateView getDateView() {
        return this.dateView;
    }

    public final ViewGroup getNITZContainer() {
        return this.qsNITZContainer;
    }

    public final ImageView getSettingsButton() {
        return this.settingsButton;
    }

    public final int getSimpleQSHeight() {
        ViewGroup viewGroup = this.simpleQSContainer;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        int i = layoutParams2 != null ? layoutParams2.topMargin : 0;
        ViewGroup viewGroup2 = this.simpleQSContainer;
        return (viewGroup2 != null ? viewGroup2.getHeight() : 0) + i;
    }

    public final ViewGroup getStatusIconsContainer() {
        return this.qsStatusIconsContainer;
    }

    public final void onAZoneHeightChanged(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "updateMarginTop onAZoneHeightChanged height: ", "OplusQSSimpleHeader-->", "SystemUi--Notification");
        }
        updateMarginTop("aZoneHeightChanged", Integer.valueOf(i));
        getQsFakeController().updateFakeMarginTop("aZoneHeightChanged", Integer.valueOf(i));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup viewGroup = this.simpleQSContainer;
        if (viewGroup != null) {
            viewGroup.addOnLayoutChangeListener(this.simpleQsLayoutChangeListener);
        }
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(this.superPowerListener);
        getPanelAnimationEx().getElementShowState().addCallback(this.elementShowingChangeListener);
        getPanelAnimationEx().getPanelExpandFraction().addCallback(this.panelCollapseListener);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        this.isInSuperPowerSaveMode = SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel();
        WellBeingAssistantRepositoryImpl.Companion.getClass();
        this.isInWellBeingAssistantMode = WellBeingAssistantRepositoryImpl.isWellBeingAssistantState;
        updateClickAbilities();
        updateMarginTop("configChange", null);
        getQsFakeController().updateFakeMarginTop("configChange", null);
        updateTextColor();
        applyHeaderLayoutFromResources();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeClockPivotLayoutListener();
        ViewGroup viewGroup = this.simpleQSContainer;
        if (viewGroup != null) {
            viewGroup.removeOnLayoutChangeListener(this.simpleQsLayoutChangeListener);
        }
        super.onDetachedFromWindow();
        SuperPowerSaveSettingsObserver.Companion.getInstance().removeListener(this.superPowerListener);
        getPanelAnimationEx().getElementShowState().removeCallback(this.elementShowingChangeListener);
        getPanelAnimationEx().getPanelExpandFraction().removeCallback(this.panelCollapseListener);
        setStatusBarAnimateChangeDisabled(false);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "onFinishInflate", null, 8);
        onInit();
    }

    public final void onInit() {
        ViewTreeObserver viewTreeObserver;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "onInit", null, 8);
        this.simpleQSContainer = (ViewGroup) findViewById(R.id.simple_qs_container);
        this.qsStatusIconsContainer = (ViewGroup) findViewById(R.id.quick_qs_status_icons);
        this.qsNITZContainer = (ViewGroup) findViewById(R.id.qs_clock_container);
        this.qsButtonContainer = (ViewGroup) findViewById(R.id.button_container_parent);
        this.settingsContainer = (ViewGroup) findViewById(R.id.settings_button_container);
        this.headerController = (ViewGroup) findViewById(R.id.header_container);
        this.clockView = (OplusQSClock) findViewById(R.id.qs_footer_clock);
        this.dateView = (OplusQSDateView) findViewById(R.id.oplus_date);
        this.settingsButton = (ImageView) findViewById(R.id.settings_button);
        this.lastSettingsBgApplyKey = null;
        this.activityStarter = (ActivityStarter) Dependency.sDependency.getDependencyInner(ActivityStarter.class);
        updateMarginTop("onFinishInflate", null);
        getQsFakeController().initView(this);
        getQsFakeController().updateFakeMarginTop("onFinishInflate", null);
        OplusQSClock oplusQSClock = this.clockView;
        if (oplusQSClock != null) {
            OplusQSSimpleHeader$initDateView$1 oplusQSSimpleHeader$initDateView$1 = new OplusQSSimpleHeader$initDateView$1(1);
            oplusQSSimpleHeader$initDateView$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQSClock.setOnClickListener(oplusQSSimpleHeader$initDateView$1);
        }
        removeClockPivotLayoutListener();
        OplusQSClock oplusQSClock2 = this.clockView;
        if (oplusQSClock2 != null && (viewTreeObserver = oplusQSClock2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.clockPivotLayoutListener);
        }
        OplusQSDateView oplusQSDateView = this.dateView;
        if (oplusQSDateView != null) {
            OplusQSSimpleHeader$initDateView$1 oplusQSSimpleHeader$initDateView$12 = new OplusQSSimpleHeader$initDateView$1(0);
            oplusQSSimpleHeader$initDateView$12.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQSDateView.setOnClickListener(oplusQSSimpleHeader$initDateView$12);
        }
        ImageView imageView = this.settingsButton;
        if (imageView != null) {
            OplusQSSimpleHeader$initDateView$1 oplusQSSimpleHeader$initDateView$13 = new OplusQSSimpleHeader$initDateView$1(2);
            oplusQSSimpleHeader$initDateView$13.this$0 = this;
            VarHandle.storeStoreFence();
            imageView.setOnClickListener(oplusQSSimpleHeader$initDateView$13);
        }
        ImageView imageView2 = this.settingsButton;
        if (imageView2 != null) {
            OplusQSSimpleHeader$initSettingsButton$2 oplusQSSimpleHeader$initSettingsButton$2 = new OplusQSSimpleHeader$initSettingsButton$2();
            oplusQSSimpleHeader$initSettingsButton$2.this$0 = this;
            VarHandle.storeStoreFence();
            imageView2.addOnAttachStateChangeListener(oplusQSSimpleHeader$initSettingsButton$2);
        }
        updateTextColor();
        getQsFakeController().resetAllViewsTransitionAlpha(getPanelAnimationEx().getPanelExpandFraction().getRawFraction());
        OplusQSClock oplusQSClock3 = this.clockView;
        if (oplusQSClock3 != null) {
            getClockSecondsViewBinder().bindQsClock(oplusQSClock3);
        }
        updateClickAbilities();
        applyHeaderLayoutFromResources();
    }

    public final void refreshSettingsButtonBackground() {
        SettingsBgApplyKey settingsBgApplyKey;
        ImageView imageView = this.settingsButton;
        if (imageView != null && imageView.getVisibility() == 0) {
            QsColorUtil.INSTANCE.getClass();
            if (QsColorUtil.isSuperPowerSaveState) {
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->refreshSettingsButtonBackground");
            }
            int i = NotificationColorUtil.isGlobalThemeApplied(getContext()) ? 1 : (SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState || ScrimUtil.isLowGaussianLevel(getContext(), false)) ? 2 : 3;
            boolean zIsNightModeActive = getResources().getConfiguration().isNightModeActive();
            if (i == 1) {
                settingsBgApplyKey = new SettingsBgApplyKey(i, zIsNightModeActive, null, false, ((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_tile_icon_color_inactive), getContext().getColor(R.color.status_bar_qs_tile_bg_color_inactive));
            } else if (i != 2) {
                ViewBlurProxy.BlurType blurType = ScrimUtil.isBPAnimLevel(false) ? ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE : GaussBlurUtils.isGaussBlurDisabled() ? ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE : ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE;
                NotificationEffectRepository.Companion.getClass();
                settingsBgApplyKey = new SettingsBgApplyKey(i, zIsNightModeActive, blurType, !NotificationEffectRepository.isSupportBlurStroke ? false : ScrimUtil.isMiddleOrHighAnimLevel(getContext(), false), -1, 0);
            } else {
                settingsBgApplyKey = new SettingsBgApplyKey(i, zIsNightModeActive, null, false, -1, 0);
            }
            SettingsBgApplyKey settingsBgApplyKey2 = this.lastSettingsBgApplyKey;
            if (settingsBgApplyKey2 != null && settingsBgApplyKey2.getType() == i && settingsBgApplyKey.equals(settingsBgApplyKey2)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->".concat("updateSettingsButtonPlatformBlurDrawable skip, key=" + settingsBgApplyKey));
                    return;
                }
                return;
            }
            if (i == 1) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->applyGlobalThemeBackground");
                }
                ImageView imageView2 = this.settingsButton;
                if (imageView2 != null) {
                    getViewBlurManager().releaseBlurProxyForView(imageView2, true, "simpleQsHeader globalTheme");
                    GradientTileDrawable gradientTileDrawable = (GradientTileDrawable) QSDrawableBuilder.build$default(new GradientTileDrawable.Builder(MapsKt__MapsKt.linkedMapOf(TuplesKt.to(DrawableStateKt.toState(StateSet.WILD_CARD), Integer.valueOf(getContext().getColor(R.color.status_bar_qs_tile_bg_color_inactive))))), imageView2, true, 4);
                    imageView2.setBackground(gradientTileDrawable);
                    gradientTileDrawable.setPathProvider(new RoundRectOutlineProvider(fixedDimen(R.dimen.simple_qs_header_button_width) / 2, (Float) null));
                    imageView2.setImageTintList(ColorStateList.valueOf(((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_tile_icon_color_inactive)));
                }
            } else if (i != 2) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->applyMixColorBackground");
                }
                Drawable drawable = AppCompatResources.getDrawable(getContext(), R.drawable.simple_qs_settings_button_background_drawable);
                ImageView imageView3 = this.settingsButton;
                if (imageView3 != null) {
                    ViewBlurProxy viewBlurProxyRequireBlurProxyForView = getViewBlurManager().requireBlurProxyForView(imageView3, ViewBlurManager.CardType.SETTINGS);
                    viewBlurProxyRequireBlurProxyForView.setBlurType(ScrimUtil.isBPAnimLevel(false) ? ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE : GaussBlurUtils.isGaussBlurDisabled() ? ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE : ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
                    int iFixedDimen = fixedDimen(R.dimen.simple_qs_header_button_width);
                    BlurConfig blurConfig = viewBlurProxyRequireBlurProxyForView.getBlurConfig();
                    blurConfig.setCornerRadius(iFixedDimen >> 1);
                    blurConfig.setRadiusWeight(null);
                    NotificationEffectRepository.Companion.getClass();
                    if (!NotificationEffectRepository.isSupportBlurStroke ? false : ScrimUtil.isMiddleOrHighAnimLevel(getContext(), false)) {
                        GradientStrokeLineAdapter.INSTANCE.adaptGradientStrokeParams(blurConfig, blurConfig.getCornerRadius(), blurConfig.getRadiusWeight(), iFixedDimen, iFixedDimen, true, GradientStrokeLineAdapter.getNotificationBlurLightConfig(true, getContext().getResources().getConfiguration().isNightModeActive()));
                    } else {
                        GradientStrokeLineAdapter.clearGradientStrokeParams(blurConfig);
                        blurConfig.setGradientStrokeCornerParam(SmoothRoundEx.INSTANCE.createCornerParams(blurConfig.getCornerRadius(), false));
                    }
                    viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
                    Drawable background = imageView3.getBackground();
                    MaskBlurDrawable maskBlurDrawable = background instanceof MaskBlurDrawable ? (MaskBlurDrawable) background : null;
                    if (maskBlurDrawable != null) {
                        maskBlurDrawable.setDefaultDrawable(drawable);
                        maskBlurDrawable.setViewBlurProxy(viewBlurProxyRequireBlurProxyForView);
                        maskBlurDrawable.setMaskColor(0);
                    } else {
                        imageView3.setBackground(new MaskBlurDrawable(viewBlurProxyRequireBlurProxyForView, drawable, 0));
                    }
                    imageView3.setImageTintList(ColorStateList.valueOf(-1));
                }
            } else {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->applyNormalColorBackground");
                }
                Drawable drawable2 = AppCompatResources.getDrawable(getContext(), R.drawable.simple_qs_settings_button_background_drawable);
                ImageView imageView4 = this.settingsButton;
                if (imageView4 != null) {
                    getViewBlurManager().releaseBlurProxyForView(imageView4, true, "simpleQsHeader nonPlatform");
                    imageView4.setBackground(drawable2);
                    imageView4.setImageTintList(ColorStateList.valueOf(-1));
                }
            }
            this.lastSettingsBgApplyKey = settingsBgApplyKey;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->".concat("updateSettingsButtonPlatformBlurDrawable apply, last=" + settingsBgApplyKey2 + ", key=" + settingsBgApplyKey));
            }
        }
    }

    public final void removeClockPivotLayoutListener() {
        OplusQSClock oplusQSClock = this.clockView;
        ViewTreeObserver viewTreeObserver = oplusQSClock != null ? oplusQSClock.getViewTreeObserver() : null;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this.clockPivotLayoutListener);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getQsFakeController().updateQSFakeFixedContainerTy(f);
    }

    public final void updateClickAbilities() {
        boolean zIsElementShowing = getPanelAnimationEx().isElementShowing();
        boolean z = this.isInWellBeingAssistantMode;
        boolean z2 = (z || this.isInSuperPowerSaveMode) ? false : true;
        boolean z3 = z2 && zIsElementShowing;
        boolean z4 = this.isInSuperPowerSaveMode;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("deviceAllowsClick: ", ", shouldClick: ", ", isInSuperPowerSaveMode: ", z2, z3);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isInWellBeingAssistantMode: ", ", isElementShowing = ", sbM, z4, z);
        sbM.append(zIsElementShowing);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        OplusQSClock oplusQSClock = this.clockView;
        if (oplusQSClock != null) {
            oplusQSClock.setClickable(z3);
        }
        OplusQSDateView oplusQSDateView = this.dateView;
        if (oplusQSDateView != null) {
            oplusQSDateView.setClickable(z3);
        }
        ImageView imageView = this.settingsButton;
        if (imageView != null) {
            imageView.setClickable(z3);
        }
        ImageView imageView2 = this.settingsButton;
        if (imageView2 != null) {
            imageView2.setVisibility(z2 ? 0 : 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003 A[PHI: r7
  0x0003: PHI (r7v11 java.lang.Integer) = (r7v0 java.lang.Integer), (r7v5 java.lang.Integer) binds: [B:3:0x0001, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateMarginTop(java.lang.String r6, java.lang.Integer r7) {
        /*
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L8
        L3:
            int r7 = r7.intValue()
            goto L2c
        L8:
            java.lang.Class<com.android.systemui.shade.OplusSeparateNotificationAndQSEx> r7 = com.android.systemui.shade.OplusSeparateNotificationAndQSEx.class
            com.android.systemui.DependencyEx r1 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r7 = r1.getDependency(r7)
            com.android.systemui.shade.OplusSeparateNotificationAndQSEx r7 = (com.android.systemui.shade.OplusSeparateNotificationAndQSEx) r7
            if (r7 == 0) goto L19
            java.lang.Integer r7 = r7.getStatusBarTopSpacing()
            goto L1a
        L19:
            r7 = r0
        L1a:
            if (r7 == 0) goto L1d
            goto L3
        L1d:
            android.content.Context r7 = r5.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r1 = 2131170616(0x7f071538, float:1.7955595E38)
            int r7 = r7.getDimensionPixelSize(r1)
        L2c:
            android.view.ViewGroup r1 = r5.simpleQSContainer
            if (r1 == 0) goto L35
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            goto L36
        L35:
            r1 = r0
        L36:
            boolean r2 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r2 == 0) goto L3d
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            goto L3e
        L3d:
            r1 = r0
        L3e:
            if (r1 == 0) goto L43
            int r1 = r1.topMargin
            goto L44
        L43:
            r1 = 0
        L44:
            java.lang.String r2 = ", newMarginTop: "
            java.lang.String r3 = " currentMarginTop "
            java.lang.String r4 = "header updateMarginTop, reason: "
            java.lang.StringBuilder r6 = androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0.m4621m(r7, r4, r6, r2, r3)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            r2 = 8
            java.lang.String r3 = "Notification"
            java.lang.String r4 = "OplusQSSimpleHeader"
            com.oplusos.systemui.common.util.LogUtil.i$default(r3, r4, r6, r0, r2)
            if (r1 != r7) goto L61
            goto L7b
        L61:
            android.view.ViewGroup r5 = r5.simpleQSContainer
            if (r5 == 0) goto L7b
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            boolean r1 = r6 instanceof android.widget.FrameLayout.LayoutParams
            if (r1 == 0) goto L70
            r0 = r6
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
        L70:
            if (r0 == 0) goto L74
            r0.topMargin = r7
        L74:
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            r5.setLayoutParams(r6)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusQSSimpleHeader.updateMarginTop(java.lang.String, java.lang.Integer):void");
    }

    public final void updateSimpleQsContainerPadding() {
        int iFixedDimen = fixedDimen(R.dimen.notification_center_button_container_padding_top);
        ViewGroup viewGroup = this.simpleQSContainer;
        if (viewGroup != null) {
            viewGroup.setPaddingRelative(0, iFixedDimen, 0, 0);
        }
    }

    public final void updateTextColor() {
        refreshSettingsButtonBackground();
        if (QsColorUtil.isTextNeedUseLightColorWhenLight(getContext(), QsColorUtil.getQsColorState())) {
            int dateTimeDefaultColor = NotificationColorUtil.getDateTimeDefaultColor(getContext());
            OplusQSClock oplusQSClock = this.clockView;
            if (oplusQSClock != null) {
                oplusQSClock.setTextColor(dateTimeDefaultColor);
            }
            OplusQSDateView oplusQSDateView = this.dateView;
            if (oplusQSDateView != null) {
                oplusQSDateView.setTextColor(dateTimeDefaultColor);
                return;
            }
            return;
        }
        boolean zIsGlobalThemeApplied = NotificationColorUtil.isGlobalThemeApplied(getContext());
        Context context = ((FrameLayout) this).mContext;
        if (zIsGlobalThemeApplied) {
            int color = context.getColor(R.color.status_bar_qs_footer_text_color);
            OplusQSClock oplusQSClock2 = this.clockView;
            if (oplusQSClock2 != null) {
                oplusQSClock2.setTextColor(color);
            }
            OplusQSDateView oplusQSDateView2 = this.dateView;
            if (oplusQSDateView2 != null) {
                oplusQSDateView2.setTextColor(color);
                return;
            }
            return;
        }
        int color2 = context.getColor(R.color.status_bar_qs_footer_date);
        int color3 = ((FrameLayout) this).mContext.getColor(R.color.status_bar_qs_footer_clock);
        OplusQSClock oplusQSClock3 = this.clockView;
        if (oplusQSClock3 != null) {
            oplusQSClock3.setTextColor(color3);
        }
        OplusQSDateView oplusQSDateView3 = this.dateView;
        if (oplusQSDateView3 != null) {
            oplusQSDateView3.setTextColor(color2);
        }
    }
}
