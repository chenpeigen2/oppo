package com.oplus.systemui.qs.customize;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.android.systemui.statusbar.AlphaOptimizedImageView;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.StdQSResPool;
import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.MixColorTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout;
import com.oplus.systemui.qs.base.tile.PressFeedbackHelper;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.util.GradientStrokeLineAdapter;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.QSBlurConfigProvider;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSCustomizerToolbar extends ConstraintLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSToolbar";
    private SpotLightFrameLayout backButton;
    private AlphaOptimizedImageView backButtonIcon;
    public boolean isBound;
    private Boolean lastGlobalThemeApplied;
    private SpotLightFrameLayout moreButton;
    private AlphaOptimizedImageView moreButtonIcon;
    private COUIPopupListWindow moreButtonPopupWindow;
    private AdapterView.OnItemClickListener onItemClickListener;
    private TextView subTitle;
    private TextView title;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ OplusQSCustomizerToolbar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static final COUIPopupListWindow access$createPopupWindow(OplusQSCustomizerToolbar oplusQSCustomizerToolbar) {
        oplusQSCustomizerToolbar.dismissPopupWindow();
        if (oplusQSCustomizerToolbar.moreButtonPopupWindow == null) {
            COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(oplusQSCustomizerToolbar.getContext());
            ArrayList arrayList = new ArrayList();
            PopupListItem.Builder builder = new PopupListItem.Builder();
            builder.setTitle(oplusQSCustomizerToolbar.getContext().getString(R.string.status_bar_qs_customizer_menu_reset));
            arrayList.add(builder.build());
            QSFeatureOption.INSTANCE.getClass();
            if (!QSFeatureOption.isDisableBGBlurNonAnim) {
                cOUIPopupListWindow.setUseBackgroundBlur(true, AnimLevel.MID_END);
            }
            cOUIPopupListWindow.setItemList(arrayList);
            cOUIPopupListWindow.setOnItemClickListener(oplusQSCustomizerToolbar.onItemClickListener);
            oplusQSCustomizerToolbar.moreButtonPopupWindow = cOUIPopupListWindow;
        }
        return oplusQSCustomizerToolbar.moreButtonPopupWindow;
    }

    public static void applyButtonBackground(SpotLightFrameLayout spotLightFrameLayout, QSDrawableBuilder qSDrawableBuilder, float f) {
        if (spotLightFrameLayout == null) {
            return;
        }
        Drawable background = spotLightFrameLayout.getBackground();
        TileDrawableWrapper tileDrawableWrapper = background instanceof TileDrawableWrapper ? (TileDrawableWrapper) background : null;
        if (tileDrawableWrapper == null) {
            tileDrawableWrapper = new TileDrawableWrapper(null);
        }
        spotLightFrameLayout.setBackground(tileDrawableWrapper);
        tileDrawableWrapper.setDrawable(QSDrawableBuilder.build$default(qSDrawableBuilder, spotLightFrameLayout, true, 4));
        RoundRectOutlineProvider roundRectOutlineProvider = new RoundRectOutlineProvider(f, (Float) null);
        if (tileDrawableWrapper.getPathProvider() != roundRectOutlineProvider) {
            tileDrawableWrapper.setPathProvider(roundRectOutlineProvider);
        } else {
            tileDrawableWrapper.invalidatePath();
        }
    }

    public final void dismissPopupWindow() {
        COUIPopupListWindow cOUIPopupListWindow;
        COUIPopupListWindow cOUIPopupListWindow2 = this.moreButtonPopupWindow;
        if (cOUIPopupListWindow2 == null || !cOUIPopupListWindow2.isShowing() || (cOUIPopupListWindow = this.moreButtonPopupWindow) == null) {
            return;
        }
        cOUIPopupListWindow.dismiss();
    }

    public final void ensureInitialized() {
        if (this.isBound) {
            return;
        }
        this.backButton = (SpotLightFrameLayout) findViewById(R.id.back_button);
        this.backButtonIcon = (AlphaOptimizedImageView) findViewById(R.id.back_button_icon);
        this.title = (TextView) findViewById(R.id.title);
        this.subTitle = (TextView) findViewById(R.id.sub_title);
        this.moreButton = (SpotLightFrameLayout) findViewById(R.id.more_button);
        this.moreButtonIcon = (AlphaOptimizedImageView) findViewById(R.id.more_button_icon);
        SpotLightFrameLayout spotLightFrameLayout = this.moreButton;
        if (spotLightFrameLayout != null) {
            PressFeedbackHelper.attachPressFeedback(spotLightFrameLayout, spotLightFrameLayout);
            OplusQSCustomizerToolbar$setupButtonInteractions$1$1 oplusQSCustomizerToolbar$setupButtonInteractions$1$1 = new OplusQSCustomizerToolbar$setupButtonInteractions$1$1();
            oplusQSCustomizerToolbar$setupButtonInteractions$1$1.this$0 = this;
            oplusQSCustomizerToolbar$setupButtonInteractions$1$1.$button = spotLightFrameLayout;
            VarHandle.storeStoreFence();
            spotLightFrameLayout.setOnClickListener(oplusQSCustomizerToolbar$setupButtonInteractions$1$1);
        }
        SpotLightFrameLayout spotLightFrameLayout2 = this.backButton;
        if (spotLightFrameLayout2 != null) {
            PressFeedbackHelper.attachPressFeedback(spotLightFrameLayout2, spotLightFrameLayout2);
        }
        this.isBound = true;
    }

    public final SpotLightFrameLayout getBackButton() {
        return this.backButton;
    }

    public final SpotLightFrameLayout getMoreButton() {
        return this.moreButton;
    }

    public final TextView getSubTitleView() {
        return this.subTitle;
    }

    public final TextView getTitleView() {
        return this.title;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ensureInitialized();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dismissPopupWindow();
        SpotLightFrameLayout spotLightFrameLayout = this.moreButton;
        if (spotLightFrameLayout != null) {
            PressFeedbackHelper.clearPressFeedback(spotLightFrameLayout);
        }
        SpotLightFrameLayout spotLightFrameLayout2 = this.backButton;
        if (spotLightFrameLayout2 != null) {
            PressFeedbackHelper.clearPressFeedback(spotLightFrameLayout2);
        }
        COUIPopupListWindow cOUIPopupListWindow = this.moreButtonPopupWindow;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.setOnItemClickListener(null);
        }
        this.moreButtonPopupWindow = null;
        this.onItemClickListener = null;
        SpotLightFrameLayout spotLightFrameLayout3 = this.backButton;
        if (spotLightFrameLayout3 != null) {
            spotLightFrameLayout3.setOnClickListener(null);
        }
        SpotLightFrameLayout spotLightFrameLayout4 = this.moreButton;
        if (spotLightFrameLayout4 != null) {
            spotLightFrameLayout4.setOnClickListener(null);
        }
        this.backButton = null;
        this.backButtonIcon = null;
        this.title = null;
        this.subTitle = null;
        this.moreButton = null;
        this.moreButtonIcon = null;
        this.isBound = false;
        this.lastGlobalThemeApplied = null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(R.layout.status_bar_qs_customizer_toolbar, (ViewGroup) this, true);
        ensureInitialized();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQSToolbar-->init");
        }
    }

    public final void refreshToolbarIconsFromResources() {
        Drawable drawableMutate;
        AlphaOptimizedImageView alphaOptimizedImageView;
        Drawable drawableMutate2;
        AlphaOptimizedImageView alphaOptimizedImageView2;
        AlphaOptimizedImageView alphaOptimizedImageView3 = this.backButtonIcon;
        if (alphaOptimizedImageView3 != null) {
            alphaOptimizedImageView3.setImageTintList(null);
        }
        AlphaOptimizedImageView alphaOptimizedImageView4 = this.moreButtonIcon;
        if (alphaOptimizedImageView4 != null) {
            alphaOptimizedImageView4.setImageTintList(null);
        }
        Drawable drawable = getContext().getDrawable(R.drawable.status_bar_qs_back_arrow);
        if (drawable != null && (drawableMutate2 = drawable.mutate()) != null && (alphaOptimizedImageView2 = this.backButtonIcon) != null) {
            alphaOptimizedImageView2.setImageDrawable(drawableMutate2);
        }
        Drawable drawable2 = getContext().getDrawable(R.drawable.status_bar_qs_menu_icon_more);
        if (drawable2 == null || (drawableMutate = drawable2.mutate()) == null || (alphaOptimizedImageView = this.moreButtonIcon) == null) {
            return;
        }
        alphaOptimizedImageView.setImageDrawable(drawableMutate);
    }

    public final void resetPopupWindow() {
        dismissPopupWindow();
        COUIPopupListWindow cOUIPopupListWindow = this.moreButtonPopupWindow;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.setOnItemClickListener(null);
        }
        this.moreButtonPopupWindow = null;
    }

    public final void setOnBackClickListener(View.OnClickListener onClickListener) {
        SpotLightFrameLayout spotLightFrameLayout = this.backButton;
        if (spotLightFrameLayout != null) {
            spotLightFrameLayout.setOnClickListener(onClickListener);
        }
    }

    public final void setOnMoreItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
        COUIPopupListWindow cOUIPopupListWindow = this.moreButtonPopupWindow;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.setOnItemClickListener(onItemClickListener);
        }
    }

    public final void updateResources(int i) {
        QSDrawableBuilder defaultTypeBuilder;
        boolean zIsGlobalThemeApplied = QsColorUtil.isGlobalThemeApplied(getContext());
        boolean z = false;
        boolean zIsLowGaussianLevel = ScrimUtil.isLowGaussianLevel(getContext(), false);
        boolean zIsTextNeedUseLightColorWhenLight = QsColorUtil.isTextNeedUseLightColorWhenLight(getContext(), i);
        if ((zIsLowGaussianLevel || zIsGlobalThemeApplied) && !BaseQSResPool.isFluidGlassEnable(getContext())) {
            z = true;
        }
        int i2 = R.color.coui_color_primary_neutral;
        int i3 = z ? R.color.coui_color_primary_neutral : R.color.coui_color_primary_neutral_dark;
        if (zIsTextNeedUseLightColorWhenLight || !z) {
            i2 = R.color.coui_color_primary_neutral_dark;
        }
        int i4 = R.color.coui_color_secondary_neutral_dark;
        if (!zIsTextNeedUseLightColorWhenLight && z) {
            i4 = R.color.coui_color_secondary_neutral;
        }
        int color = getContext().getColor(i3);
        int color2 = getContext().getColor(i2);
        int color3 = getContext().getColor(i4);
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(getContext());
        if (zIsGlobalThemeApplied) {
            int color4 = getContext().getColor(R.color.status_bar_qs_tile_bg_color_inactive);
            defaultTypeBuilder = new GradientTileDrawable.TileTypeConfig(color4, color4, 0, 0, 0, 60, 0).getDefaultTypeBuilder();
        } else if (BaseQSResPool.isFluidGlassEnable(getContext())) {
            defaultTypeBuilder = new FluidGlassTileDrawable.TileTypeConfig(new GradientTileDrawable.TileTypeConfig(QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR, 0, 0, 0, 0, 62, 0), FluidGlassTileDrawable.Companion.getQS_TILE_STROKE_PARAMS()).getDefaultTypeBuilder();
        } else if (zIsLowGaussianLevel) {
            defaultTypeBuilder = new GradientTileDrawable.TileTypeConfig(zIsNightMode ? QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_DARK_COLOR : QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_COLOR, 0, 0, 0, 0, 62, 0).getDefaultTypeBuilder();
        } else {
            defaultTypeBuilder = new MixColorTileDrawable.TileTypeConfig(QSBlurConfigProvider.getStdInactiveBlurConfig(zIsNightMode, StdQSResPool.isSupportStrokeCorner(), 1.0f), null, 0, 0, null, GradientStrokeLineAdapter.getQsQuickEntranceBlurLightConfig(zIsNightMode, StdQSResPool.isSupportStrokeCorner()), 30).getDefaultTypeBuilder();
        }
        float dimension = getResources().getDimension(R.dimen.oplus_std_qs_btn_corner);
        applyButtonBackground(this.backButton, defaultTypeBuilder, dimension);
        applyButtonBackground(this.moreButton, defaultTypeBuilder, dimension);
        TextView textView = this.title;
        if (textView != null) {
            textView.setTextColor(color2);
        }
        TextView textView2 = this.subTitle;
        if (textView2 != null) {
            textView2.setTextColor(color3);
        }
        if (zIsGlobalThemeApplied) {
            refreshToolbarIconsFromResources();
        } else {
            if (!Intrinsics.areEqual(this.lastGlobalThemeApplied, Boolean.FALSE)) {
                refreshToolbarIconsFromResources();
            }
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
            AlphaOptimizedImageView alphaOptimizedImageView = this.backButtonIcon;
            if (alphaOptimizedImageView != null) {
                alphaOptimizedImageView.setImageTintList(colorStateListValueOf);
            }
            AlphaOptimizedImageView alphaOptimizedImageView2 = this.moreButtonIcon;
            if (alphaOptimizedImageView2 != null) {
                alphaOptimizedImageView2.setImageTintList(colorStateListValueOf);
            }
        }
        this.lastGlobalThemeApplied = Boolean.valueOf(zIsGlobalThemeApplied);
    }

    public OplusQSCustomizerToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusQSCustomizerToolbar(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusQSCustomizerToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
