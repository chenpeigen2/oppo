package com.oplus.systemui.qs.widget;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.qs.OplusBrightnessControllerEx;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.personality.OnPersonalityChangeListener;
import com.android.systemui.settings.brightness.BrightnessDialog;
import com.android.systemui.util.ColorUtilKt;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.qs.OplusQSSmallSpaceController;
import com.oplus.systemui.qs.base.seek.ClipBrightnessView;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.qs.utils.LocalLongClickHandler;
import com.oplus.systemui.qs.utils.OplusQSDisplayModeUtils;
import com.oplus.systemui.util.ScreenUtils;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import com.oplusos.systemui.util.OpUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusToggleSliderView extends RelativeLayout implements OnPersonalityChangeListener, Dumpable {
    public static final Interpolator ICON_COLOR_TRANSITION_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public final ClipBrightnessView mBrightnessIcon;
    public OplusBrightnessControllerEx mExt;
    public final TextView mHighBrightness;
    public OplusToggleSliderView$$ExternalSyntheticLambda0 mIconChangeRunnable;
    public final boolean mIsIconNeedUseLightColor;
    public final boolean mIsInBrightnessDialog;
    public boolean mIsMirror;
    public final LocalLongClickHandler mLongClickHandler;
    public MirrorController mMirrorController;
    public Gefingerpoken mOnInterceptListener;
    public final AnonymousClass2 mOnSeekBarChangeListener;
    public final AnonymousClass3 mOnTouchListener;
    public final AnonymousClass1 mOutlineProvider;
    public final float mRadius;
    public COUISeekBar.OnSeekBarChangeListener mSeekListener;
    public OplusToggleSliderView$$ExternalSyntheticLambda1 mSetupProgressDrawableRunnable;
    public int mShapeType;
    public final OplusToggleSeekBar mSlider;
    public final CheckBox mToggle;
    public final ShapeDrawable mToggleBackground;
    public boolean mTracking;
    public ValueAnimator mValueAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusToggleSliderView$2, reason: invalid class name */
    public final class AnonymousClass2 implements COUISeekBar.OnSeekBarChangeListener {
        public int mCurrentProgress;
        public /* synthetic */ OplusToggleSliderView this$0;

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
            OplusToggleSliderView oplusToggleSliderView = this.this$0;
            if (!oplusToggleSliderView.mTracking || z) {
                MirrorController mirrorController = oplusToggleSliderView.mMirrorController;
                if (mirrorController != null && mirrorController.getToggleSlider() != null) {
                    oplusToggleSliderView.mMirrorController.getToggleSlider().setValue(oplusToggleSliderView.mSlider.getProgress());
                }
                oplusToggleSliderView.setBrightnessIconAnimator(oplusToggleSliderView.mSlider.getProgress());
                COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = oplusToggleSliderView.mSeekListener;
                if (onSeekBarChangeListener != null) {
                    OplusToggleSeekBar oplusToggleSeekBar = oplusToggleSliderView.mSlider;
                    onSeekBarChangeListener.onProgressChanged(oplusToggleSeekBar, oplusToggleSeekBar.getProgress(), z);
                }
                FlavorOneFeatureOption flavorOneFeatureOption = FlavorOneFeatureOption.INSTANCE;
                if (flavorOneFeatureOption.isBrightnessSecMaxSupported()) {
                    OplusBrightnessControllerEx oplusBrightnessControllerEx = oplusToggleSliderView.getOplusBrightnessControllerEx();
                    if (!oplusBrightnessControllerEx.isHighBrightness(oplusToggleSliderView.mSlider.getProgress())) {
                        if (flavorOneFeatureOption.isBrightnessSecMaxSupported()) {
                            oplusToggleSliderView.mBrightnessIcon.updateHighBrightnessState(false);
                            return;
                        }
                        return;
                    }
                    boolean z2 = oplusToggleSliderView.mSlider.getProgress() > this.mCurrentProgress;
                    this.mCurrentProgress = oplusToggleSliderView.mSlider.getProgress();
                    oplusToggleSliderView.mBrightnessIcon.updateHighBrightnessState(true);
                    if (oplusBrightnessControllerEx.isLongLanguage()) {
                        return;
                    }
                    oplusToggleSliderView.mHighBrightness.setVisibility(z2 ? 0 : 8);
                    oplusToggleSliderView.mHighBrightness.setText(R.string.brightness_high_power_consumption);
                }
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
            OplusToggleSliderView oplusToggleSliderView = this.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusToggleSliderView", "onStartTrackingTouch");
            }
            oplusToggleSliderView.mTracking = true;
            this.mCurrentProgress = oplusToggleSliderView.mSlider.getProgress();
            COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = oplusToggleSliderView.mSeekListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(oplusToggleSliderView.mSlider);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
            OplusToggleSliderView oplusToggleSliderView = this.this$0;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusToggleSliderView", "onStopTrackingTouch");
            }
            if (oplusToggleSliderView.mTracking) {
                oplusToggleSliderView.mTracking = false;
                TextView textView = oplusToggleSliderView.mHighBrightness;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener = oplusToggleSliderView.mSeekListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStopTrackingTouch(oplusToggleSliderView.mSlider);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusToggleSliderView$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnTouchListener {
        public /* synthetic */ OplusToggleSliderView this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            this.this$0.mLongClickHandler.onTouch(view, motionEvent);
            if (this.this$0.mSlider.extracted()) {
                return true;
            }
            if (!this.this$0.isEnabled()) {
                this.this$0.setEnabled(true);
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.this$0.mSlider.performAccessibilityAction(64, null);
                this.this$0.mSlider.sendAccessibilityEvent(4);
                return false;
            }
            if (action != 1 && action != 3) {
                return false;
            }
            OplusToggleSliderView oplusToggleSliderView = this.this$0;
            if (oplusToggleSliderView.mTracking && oplusToggleSliderView.mMirrorController != null) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_QS, "OplusToggleSliderView", "Stop manually sliding the brightness bar");
                }
                this.this$0.mMirrorController.hideMirror();
            }
            this.this$0.mSlider.performAccessibilityAction(64, null);
            this.this$0.mSlider.sendAccessibilityEvent(4);
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.widget.OplusToggleSliderView$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ OplusToggleSliderView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.mToggleBackground.invalidateSelf();
            OplusToggleSliderView oplusToggleSliderView = this.this$0;
            oplusToggleSliderView.mToggle.setBackground(oplusToggleSliderView.mToggleBackground);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface DispatchTouchEventListener {
    }

    public static void $r8$lambda$igX4Djz0iLI9Pk8Tkm3WJ9GYG9M(OplusToggleSliderView oplusToggleSliderView) {
        if (oplusToggleSliderView.isAttachedToWindow()) {
            oplusToggleSliderView.setupSliderProgressDrawable(((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().getLastShapeType());
        }
    }

    /* renamed from: $r8$lambda$oCpi7e1DHBNL6ogDxZaTBvUh-5A, reason: not valid java name */
    public static void m10452$r8$lambda$oCpi7e1DHBNL6ogDxZaTBvUh5A(OplusToggleSliderView oplusToggleSliderView, Drawable drawable, boolean z) {
        boolean zIsPacManVersion = OpUtils.isPacManVersion();
        CheckBox checkBox = oplusToggleSliderView.mToggle;
        Context context = ((RelativeLayout) oplusToggleSliderView).mContext;
        int i = R.color.status_bar_qs_brightness_toggle_text_normal_color;
        if (zIsPacManVersion) {
            if (OpUtils.isGoogleDarkTheme(context)) {
                i = R.color.op_pm_turquoise;
            }
            drawable.mutate().setTint(context.getColor(i));
            checkBox.setForeground(drawable);
            return;
        }
        if (z) {
            i = R.color.status_bar_qs_brightness_toggle_text_checked_color;
        }
        drawable.mutate().setTint(context.getColor(i));
        checkBox.setForeground(drawable);
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [com.oplus.systemui.qs.widget.OplusToggleSliderView$1] */
    public OplusToggleSliderView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mOutlineProvider = new ViewOutlineProvider() { // from class: com.oplus.systemui.qs.widget.OplusToggleSliderView.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                int width = OplusToggleSliderView.this.mSlider.getWidth();
                int height = OplusToggleSliderView.this.mSlider.getHeight();
                OplusToggleSliderView oplusToggleSliderView = OplusToggleSliderView.this;
                outline.setRoundRect(0, 0, width, height, oplusToggleSliderView.getShapeRadius(oplusToggleSliderView.mShapeType));
            }
        };
        this.mLongClickHandler = new LocalLongClickHandler();
        this.mShapeType = 2;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        View.inflate(context, R.layout.status_bar_toggle_slider, this);
        this.mRadius = ScreenUtils.dip2pxFloat(((RelativeLayout) this).mContext, 21.0f);
        View viewFindViewById = findViewById(R.id.slider_container);
        viewFindViewById.setOnTouchListener(anonymousClass3);
        OplusToggleSeekBar oplusToggleSeekBar = (OplusToggleSeekBar) findViewById(R.id.slider);
        this.mSlider = oplusToggleSeekBar;
        int dimensionPixelSize = ((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_slider_max_height_deformed);
        oplusToggleSeekBar.setSupportDeformation(true);
        oplusToggleSeekBar.setMaxHeightDeformed(dimensionPixelSize);
        oplusToggleSeekBar.setMaxMovingDistance(dimensionPixelSize);
        oplusToggleSeekBar.setMoveType(2);
        oplusToggleSeekBar.setMoveDamping(1.0f);
        oplusToggleSeekBar.setOnSeekBarChangeListener(anonymousClass2);
        oplusToggleSeekBar.setOnTouchListener(anonymousClass3);
        int color = ((RelativeLayout) this).mContext.getColor(R.color.status_bar_qs_brightness_slider_bg_color);
        boolean z = getContext() instanceof BrightnessDialog;
        this.mIsInBrightnessDialog = z;
        int i2 = 0;
        boolean z2 = QsColorUtil.isIconNeedUseLightColor(((RelativeLayout) this).mContext, false) && !z;
        this.mIsIconNeedUseLightColor = z2;
        color = z2 ? QsColorUtil.BRIGHTNESS_SLIDER_BG_COLOR : color;
        LogUtil.i(LogUtil.TAG_QS, "OplusToggleSliderView", "bgColor=" + Integer.toHexString(color));
        OplusToggleSliderView$$ExternalSyntheticLambda1 oplusToggleSliderView$$ExternalSyntheticLambda1 = new OplusToggleSliderView$$ExternalSyntheticLambda1(i2);
        oplusToggleSliderView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        oplusToggleSeekBar.post(oplusToggleSliderView$$ExternalSyntheticLambda1);
        this.mShapeType = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().getLastShapeType();
        oplusToggleSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(color));
        oplusToggleSeekBar.setBackgroundRadius(getShapeRadius(this.mShapeType));
        oplusToggleSeekBar.setPaddingHorizontal(getShapeRadius(this.mShapeType));
        oplusToggleSeekBar.setAccessibilityLabel(getContentDescription().toString());
        oplusToggleSeekBar.setClickable(true);
        ViewCompat.setAccessibilityDelegate(oplusToggleSeekBar, new AccessibilityDelegateCompat() { // from class: com.oplus.systemui.qs.widget.OplusToggleSliderView.4
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setTraversalBefore(OplusToggleSliderView.this);
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            }
        });
        ClipBrightnessView clipBrightnessView = (ClipBrightnessView) findViewById(R.id.brightness_icon);
        this.mBrightnessIcon = clipBrightnessView;
        boolean z3 = QsSettingsValueProxy.getBrightnessMode(((RelativeLayout) this).mContext) != 0;
        if (z3 && QSFeatureOption.INSTANCE.getShouldRemoveAutoBrightness()) {
            clipBrightnessView.setAutoMode(true);
        } else {
            clipBrightnessView.setAutoMode(false);
        }
        if (FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported()) {
            this.mHighBrightness = (TextView) findViewById(R.id.high_power_consumption);
        }
        CheckBox checkBox = (CheckBox) findViewById(R.id.brightness_auto_icon);
        this.mToggle = checkBox;
        int width = checkBox.getWidth();
        ShapeDrawable shapeDrawable = new ShapeDrawable(((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().getLastShape(((RelativeLayout) this).mContext));
        shapeDrawable.setIntrinsicWidth(width);
        shapeDrawable.setIntrinsicHeight(width);
        this.mToggleBackground = shapeDrawable;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (QSFeatureOption.INSTANCE.getShouldRemoveAutoBrightness()) {
            layoutParams.setMarginEnd(0);
            checkBox.setVisibility(8);
            checkBox.setClickable(false);
        } else {
            layoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.qs_brightness_slider_bar_margin_end) - getResources().getDimensionPixelSize(R.dimen.qs_brightness_seek_bar_padding));
            checkBox.setVisibility(0);
            checkBox.setClickable(true);
            checkBox.setChecked(z3);
            updateToggleBackground(z3, false);
            checkBox.setOnLongClickListener(new OplusToggleSliderView$$ExternalSyntheticLambda2());
        }
        viewFindViewById.setLayoutParams(layoutParams);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet()) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.qs_brightness_mirror_brightness_icon_padding);
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.qs_brightness_mirror_side_padding);
            if (LogUtil.getNormalDebug()) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("mIconPadding = ", dimensionPixelSize2, dimensionPixelSize3, "  sliderSidePadding = ", " config of OplusToggleSliderView =  ");
                sbM.append(((RelativeLayout) this).mContext.getResources().getConfiguration());
                LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusToggleSliderView", sbM.toString());
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams2.setMarginStart(dimensionPixelSize3 - getResources().getDimensionPixelSize(R.dimen.qs_brightness_seek_bar_padding));
            viewFindViewById.setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) clipBrightnessView.getLayoutParams();
            layoutParams3.setMarginStart(dimensionPixelSize2);
            clipBrightnessView.setLayoutParams(layoutParams3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OplusBrightnessControllerEx getOplusBrightnessControllerEx() {
        if (this.mExt == null) {
            this.mExt = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getBrightnessControllerEx();
        }
        return this.mExt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightnessIconAnimator(int i) {
        int layoutDirection = getLayoutDirection();
        ClipBrightnessView clipBrightnessView = this.mBrightnessIcon;
        if (layoutDirection == 1) {
            clipBrightnessView.updateRotation(((this.mSlider.getMax() - i) / this.mSlider.getMax()) * 360.0f);
        } else {
            clipBrightnessView.updateRotation((i / this.mSlider.getMax()) * 360.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupSliderProgressDrawable(int i) {
        if (OpUtils.isPacManVersion() && (i == 2 || i == 4)) {
            this.mSlider.setProgressColor(ColorStateList.valueOf(((RelativeLayout) this).mContext.getColor(R.color.op_turquoise)));
            this.mSlider.setThumbColor(ColorStateList.valueOf(((RelativeLayout) this).mContext.getColor(R.color.op_turquoise)));
            return;
        }
        int i2 = this.mIsIconNeedUseLightColor ? 204 : 255;
        int i3 = (!QsColorUtil.isIconNeedUseLightColorWhenDarkMode(((RelativeLayout) this).mContext, false) || this.mIsInBrightnessDialog) ? 78 : 204;
        boolean z = this.mIsMirror;
        Context context = ((RelativeLayout) this).mContext;
        if (z) {
            boolean zIsNightMode = OplusDarkModeUtil.isNightMode(context);
            OplusToggleSeekBar oplusToggleSeekBar = this.mSlider;
            if (zIsNightMode) {
                oplusToggleSeekBar.setProgressColor(ColorStateList.valueOf(((RelativeLayout) this).mContext.getColor(R.color.status_bar_qs_brightness_slider_mirror_progress_color)));
                this.mSlider.setThumbColor(ColorStateList.valueOf(0));
                return;
            } else {
                oplusToggleSeekBar.setProgressColor(ColorStateList.valueOf(ColorUtilKt.getColorWithAlpha(i2 / 255.0f, ((RelativeLayout) this).mContext.getColor(R.color.status_bar_qs_brightness_slider_progress_color))));
                this.mSlider.setThumbColor(ColorStateList.valueOf(0));
                return;
            }
        }
        boolean zIsNightMode2 = OplusDarkModeUtil.isNightMode(context);
        OplusToggleSeekBar oplusToggleSeekBar2 = this.mSlider;
        if (zIsNightMode2) {
            oplusToggleSeekBar2.setProgressColor(ColorStateList.valueOf(ColorUtilKt.getColorWithAlpha(i3 / 255.0f, ((RelativeLayout) this).mContext.getColor(R.color.status_bar_qs_brightness_slider_progress_color))));
            this.mSlider.setThumbColor(ColorStateList.valueOf(0));
        } else {
            oplusToggleSeekBar2.setProgressColor(ColorStateList.valueOf(ColorUtilKt.getColorWithAlpha(i2 / 255.0f, ((RelativeLayout) this).mContext.getColor(R.color.status_bar_qs_brightness_slider_progress_color))));
            this.mSlider.setThumbColor(ColorStateList.valueOf(0));
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("OplusToggleSliderView: ", "    height of mSlider: ", printWriter);
        OplusToggleSeekBar oplusToggleSeekBar = this.mSlider;
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM, oplusToggleSeekBar == null ? 0 : oplusToggleSeekBar.getHeight(), printWriter, "    width of mSlider: ");
        OplusToggleSeekBar oplusToggleSeekBar2 = this.mSlider;
        StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM2, oplusToggleSeekBar2 == null ? 0 : oplusToggleSeekBar2.getWidth(), printWriter, "    lp of mSlider: ");
        OplusToggleSeekBar oplusToggleSeekBar3 = this.mSlider;
        StringBuilder sbM4 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM3, oplusToggleSeekBar3 == null ? 0 : oplusToggleSeekBar3.getLayoutParams().width, printWriter, "    mIsMirror: ");
        sbM4.append(this.mIsMirror);
        sbM4.append(" this:");
        sbM4.append(this);
        printWriter.println(sbM4.toString());
        printWriter.println("    height of OplusToggleSliderView: " + getHeight());
        printWriter.println("    width of OplusToggleSliderView: " + getWidth());
        StringBuilder sb = new StringBuilder("    lp of OplusToggleSliderView: ");
        sb.append(getLayoutParams() != null ? getLayoutParams().width : 0);
        printWriter.println(sb.toString());
        if (getResources() != null) {
            printWriter.println("    getResourcesIconPadding: " + getResources().getDimensionPixelSize(R.dimen.qs_brightness_mirror_brightness_icon_padding));
            printWriter.println("    getResourcesSliderSidePadding: " + getResources().getDimensionPixelSize(R.dimen.qs_brightness_mirror_side_padding));
            printWriter.println("    config of OplusToggleSliderView: " + getResources().getConfiguration());
        }
        View viewFindViewById = findViewById(R.id.slider_container);
        if (viewFindViewById != null) {
            printWriter.println("    height of sliderContainer: " + viewFindViewById.getHeight());
            printWriter.println("    width of sliderContainer: " + viewFindViewById.getWidth());
            OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    lp of sliderContainer: "), viewFindViewById.getLayoutParams().width, printWriter);
        }
    }

    public int getMax() {
        return this.mSlider.getMax();
    }

    public View.OnLongClickListener getOnLongClickListener() {
        return this.mLongClickHandler.getLongClickListener();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float getShapeRadius(int r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L19
            r0 = 1
            if (r2 == r0) goto L16
            r0 = 2
            if (r2 == r0) goto L13
            r0 = 3
            if (r2 == r0) goto L16
            r0 = 4
            if (r2 == r0) goto L13
            r0 = 5
            if (r2 == r0) goto L19
            r2 = 0
            goto L1b
        L13:
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L1b
        L16:
            r2 = 1056964608(0x3f000000, float:0.5)
            goto L1b
        L19:
            r2 = 1048576000(0x3e800000, float:0.25)
        L1b:
            float r1 = r1.mRadius
            float r1 = r1 * r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.widget.OplusToggleSliderView.getShapeRadius(int):float");
    }

    public int getValue() {
        return this.mSlider.getProgress();
    }

    @Override // android.view.View
    public final boolean hasOnLongClickListeners() {
        return getOnLongClickListener() != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().addListener(this);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        Resources resources = ((RelativeLayout) this).mContext.getResources();
        int i = 0;
        boolean z = OplusQSSmallSpaceController.isSmallSpace(((RelativeLayout) this).mContext) && OplusQSDisplayModeUtils.isBigDisplayMode(((RelativeLayout) this).mContext);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int dimensionPixelSize = resources.getDimensionPixelSize(z ? R.dimen.qs_brightness_slider_bar_height_simple_mode_smallspace : R.dimen.qs_brightness_slider_bar_height_simple_mode);
        if (layoutParams.height != dimensionPixelSize) {
            layoutParams.height = dimensionPixelSize;
            setLayoutParams(layoutParams);
        }
        View viewFindViewById = findViewById(R.id.slider_container);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        if (!QSFeatureOption.INSTANCE.getShouldRemoveAutoBrightness()) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.qs_brightness_slider_bar_margin_end);
            updateToggleBackground(QsSettingsValueProxy.getBrightnessMode(((RelativeLayout) this).mContext) != 0, false);
            i = dimensionPixelSize2;
        }
        if (i != layoutParams2.getMarginEnd()) {
            viewFindViewById.setLayoutParams(layoutParams2);
        }
        ClipBrightnessView clipBrightnessView = this.mBrightnessIcon;
        clipBrightnessView.init();
        clipBrightnessView.requestLayout();
        ViewGroup.LayoutParams layoutParams3 = this.mSlider.getLayoutParams();
        int dimensionPixelSize3 = resources.getDimensionPixelSize(z ? R.dimen.brightness_toggle_slider_height_smallspace : R.dimen.brightness_toggle_slider_height);
        if (layoutParams3.height != dimensionPixelSize3) {
            layoutParams3.height = dimensionPixelSize3;
            this.mSlider.setLayoutParams(layoutParams3);
        }
        this.mSlider.setBackgroundHeight(dimensionPixelSize3);
        this.mSlider.setBackgroundRadius(getShapeRadius(this.mShapeType));
        this.mSlider.setPaddingHorizontal(getShapeRadius(this.mShapeType));
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "OplusToggleSliderView", "updateResource mSlider's height: " + this.mSlider.getHeight() + " width: " + this.mSlider.getWidth() + " mIsMirror: " + this.mIsMirror + " this: " + this);
        }
        ViewGroup.LayoutParams layoutParams4 = this.mToggle.getLayoutParams();
        if (layoutParams4.height != dimensionPixelSize) {
            layoutParams4.height = dimensionPixelSize;
            layoutParams4.width = dimensionPixelSize;
            this.mToggle.setLayoutParams(layoutParams4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().removeListener(this);
        this.mSlider.setOnSeekBarChangeListener((COUISeekBar.OnSeekBarChangeListener) null);
        OplusToggleSliderView$$ExternalSyntheticLambda1 oplusToggleSliderView$$ExternalSyntheticLambda1 = this.mSetupProgressDrawableRunnable;
        if (oplusToggleSliderView$$ExternalSyntheticLambda1 != null) {
            removeCallbacks(oplusToggleSliderView$$ExternalSyntheticLambda1);
            this.mSetupProgressDrawableRunnable = null;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Gefingerpoken gefingerpoken = this.mOnInterceptListener;
        return gefingerpoken != null ? gefingerpoken.onInterceptTouchEvent(motionEvent) : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Runnable runnable = this.mSetupProgressDrawableRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        OplusToggleSliderView$$ExternalSyntheticLambda1 oplusToggleSliderView$$ExternalSyntheticLambda1 = new OplusToggleSliderView$$ExternalSyntheticLambda1(1);
        oplusToggleSliderView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSetupProgressDrawableRunnable = oplusToggleSliderView$$ExternalSyntheticLambda1;
        postDelayed(oplusToggleSliderView$$ExternalSyntheticLambda1, 1000L);
    }

    @Override // com.android.systemui.qs.personality.OnPersonalityChangeListener
    public final void onShapeChanged(int i) {
        this.mToggleBackground.setShape(((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().getLastShape(((RelativeLayout) this).mContext));
        OplusToggleSeekBar oplusToggleSeekBar = this.mSlider;
        OplusToggleSliderView$$ExternalSyntheticLambda4 oplusToggleSliderView$$ExternalSyntheticLambda4 = new OplusToggleSliderView$$ExternalSyntheticLambda4();
        oplusToggleSliderView$$ExternalSyntheticLambda4.f$0 = this;
        oplusToggleSliderView$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        oplusToggleSeekBar.post(oplusToggleSliderView$$ExternalSyntheticLambda4);
        this.mShapeType = i;
        if (this.mIsMirror) {
            this.mSlider.invalidateOutline();
        }
        this.mSlider.setBackgroundRadius(getShapeRadius(this.mShapeType));
        this.mSlider.setPaddingHorizontal(getShapeRadius(this.mShapeType));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent viewParent = ((RelativeLayout) this).mParent;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAutoBrightness(boolean z) throws Resources.NotFoundException {
        if (QSFeatureOption.INSTANCE.getShouldRemoveAutoBrightness()) {
            this.mBrightnessIcon.setAutoMode(z);
        } else if (this.mToggle.isChecked() != z) {
            this.mToggle.setChecked(z);
            updateToggleBackground(z, true);
        }
    }

    public void setEnforcedAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        this.mToggle.setEnabled(enforcedAdmin == null);
        this.mSlider.setEnabled(enforcedAdmin == null);
        this.mSlider.setEnforcedAdmin(enforcedAdmin);
    }

    @Override // android.view.View
    public void setLongClickable(boolean z) {
        this.mLongClickHandler.setEnable(z);
    }

    public void setMax(int i) {
        this.mSlider.setMax(i);
    }

    public void setMirrorControllerAndMirror(MirrorController mirrorController) {
        this.mMirrorController = mirrorController;
    }

    public void setOnDispatchTouchEventListener(DispatchTouchEventListener dispatchTouchEventListener) {
    }

    public void setOnInterceptListener(Gefingerpoken gefingerpoken) {
        this.mOnInterceptListener = gefingerpoken;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mLongClickHandler.setLongClickListener(onLongClickListener);
    }

    public void setOnSeekBarChangeListener(COUISeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mSeekListener = onSeekBarChangeListener;
    }

    public void setOnToggleCheckListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.mToggle.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public void setValue(int i) {
        setBrightnessIconAnimator(i);
        this.mSlider.setProgress(i);
    }

    public final void setValue$1(int i) {
        setBrightnessIconAnimator(i);
        this.mSlider.setProgress(i, true, false);
    }

    public final void updateToggleBackground(boolean z, boolean z2) throws Resources.NotFoundException {
        Drawable drawable = ((RelativeLayout) this).mContext.getDrawable(R.drawable.status_bar_toggle_slider_auto_icon);
        int activeColorWithDarkMode = QSFragmentHelper.getInstance().getActiveColorWithDarkMode(((RelativeLayout) this).mContext);
        boolean z3 = ((RelativeLayout) this).mContext.getResources().getBoolean(R.bool.status_bar_qs_icon_bg_drawable_global_theme);
        if (activeColorWithDarkMode == 0 || z3) {
            activeColorWithDarkMode = ((RelativeLayout) this).mContext.getColor(R.color.status_bar_qs_brightness_toggle_checked_bg_color);
        }
        int color = ((RelativeLayout) this).mContext.getColor(R.color.status_bar_qs_brightness_toggle_normal_bg_color);
        if (this.mIsIconNeedUseLightColor) {
            color = QsColorUtil.QS_TILE_BG_INACTIVE_COLOR;
        }
        ShapeDrawable shapeDrawable = this.mToggleBackground;
        if (z) {
            shapeDrawable.getPaint().setColor(activeColorWithDarkMode);
            int i = color;
            color = activeColorWithDarkMode;
            activeColorWithDarkMode = i;
        } else {
            shapeDrawable.getPaint().setColor(color);
        }
        if (drawable != null) {
            Runnable runnable = this.mIconChangeRunnable;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            OplusToggleSliderView$$ExternalSyntheticLambda0 oplusToggleSliderView$$ExternalSyntheticLambda0 = new OplusToggleSliderView$$ExternalSyntheticLambda0();
            oplusToggleSliderView$$ExternalSyntheticLambda0.f$0 = this;
            oplusToggleSliderView$$ExternalSyntheticLambda0.f$1 = drawable;
            oplusToggleSliderView$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            this.mIconChangeRunnable = oplusToggleSliderView$$ExternalSyntheticLambda0;
            postDelayed(oplusToggleSliderView$$ExternalSyntheticLambda0, 50L);
        }
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            this.mToggle.setBackground(this.mToggleBackground);
            return;
        }
        ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(this.mToggleBackground.getPaint(), LauncherMessenger.KEY_COLOR, activeColorWithDarkMode, color);
        this.mValueAnimator = objectAnimatorOfArgb;
        objectAnimatorOfArgb.setDuration(z ? 250L : 200L);
        this.mValueAnimator.setInterpolator(ICON_COLOR_TRANSITION_INTERPOLATOR);
        ValueAnimator valueAnimator2 = this.mValueAnimator;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(anonymousClass5);
        this.mValueAnimator.start();
    }

    public final void updateViewState(boolean z) {
        if (!QSFeatureOption.INSTANCE.getShouldRemoveAutoBrightness() && z) {
            this.mToggle.setOnLongClickListener(null);
            this.mToggle.setClickable(false);
            this.mToggle.setLongClickable(false);
        }
        if (z) {
            int lastShapeType = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().getLastShapeType();
            this.mShapeType = lastShapeType;
            setupSliderProgressDrawable(lastShapeType);
            boolean zIsNightMode = OplusDarkModeUtil.isNightMode(((RelativeLayout) this).mContext);
            OplusToggleSeekBar oplusToggleSeekBar = this.mSlider;
            Context context = ((RelativeLayout) this).mContext;
            if (zIsNightMode) {
                oplusToggleSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(context.getColor(R.color.status_bar_qs_brightness_slider_mirror_bg_color)));
            } else {
                oplusToggleSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(ColorUtilKt.getColorWithAlpha(0.9019608f, context.getColor(R.color.status_bar_qs_brightness_slider_mirror_bg_color))));
            }
            this.mSlider.setBackgroundRadius(getShapeRadius(this.mShapeType));
            this.mSlider.setPaddingHorizontal(getShapeRadius(this.mShapeType));
            this.mSlider.setOutlineProvider(this.mOutlineProvider);
        }
        this.mIsMirror = z;
    }

    public OplusToggleSliderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusToggleSliderView(Context context) {
        this(context, null);
    }
}
