package com.android.systemui.media.controls.ui.animation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffect;
import com.android.systemui.surfaceeffects.view.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.view.turbulencenoise.TurbulenceNoiseController;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ColorSchemeTransition {
    private final Function3 animatingColorTransitionFactory;
    private final Lazy backgroundColor$delegate;
    public final int backgroundDefault;
    public final int buttonStrokeWidth;
    private final Context context;
    private LoadingEffect loadingEffect;
    private final MediaViewHolder mediaViewHolder;
    private final MultiRippleController multiRippleController;
    private final Lazy onPrimaryColor$delegate;
    public final int onPrimaryDefault;
    private final Lazy outlineColor$delegate;
    public final int outlineDefault;
    private final Lazy primaryColor$delegate;
    public final int primaryDefault;
    private final TurbulenceNoiseController turbulenceNoiseController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.animation.ColorSchemeTransition$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(3, AnimatingColorTransition.class, "<init>", "<init>(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnimatingColorTransition(((Number) obj).intValue(), (Function1) obj2, (Function1) obj3);
        }
    }

    public static AnimatingColorTransition $r8$lambda$79HYfAq6kNm3wVHKyO56nmifkhM(ColorSchemeTransition colorSchemeTransition) {
        Function3 function3 = colorSchemeTransition.animatingColorTransitionFactory;
        Integer numValueOf = Integer.valueOf(colorSchemeTransition.outlineDefault);
        ColorSchemeTransition$outlineColor$2$1 colorSchemeTransition$outlineColor$2$1 = ColorSchemeTransition$outlineColor$2$1.INSTANCE;
        ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda4 = new ColorSchemeTransition$$ExternalSyntheticLambda4(0);
        colorSchemeTransition$$ExternalSyntheticLambda4.f$0 = colorSchemeTransition;
        VarHandle.storeStoreFence();
        return (AnimatingColorTransition) function3.invoke(numValueOf, colorSchemeTransition$outlineColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda4);
    }

    public static Unit $r8$lambda$IVa1loVPsCfUrdyYenRHKqsGF6Y(ColorSchemeTransition colorSchemeTransition, int i) {
        colorSchemeTransition.mediaViewHolder.getAlbumView().setBackgroundTintList(ColorStateList.valueOf(i));
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$TBHIQcNfksO8hU1Gy-fEN9mh0kE, reason: not valid java name */
    public static Unit m6090$r8$lambda$TBHIQcNfksO8hU1GyfEN9mh0kE(ColorSchemeTransition colorSchemeTransition, int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        colorSchemeTransition.mediaViewHolder.getActionPlayPause().setImageTintList(colorStateListValueOf);
        colorSchemeTransition.mediaViewHolder.getSeamlessText().setTextColor(i);
        colorSchemeTransition.mediaViewHolder.getSeamlessIcon().setImageTintList(colorStateListValueOf);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$a4XGP5CZQIDyhaJySm27OesU6pE(ColorSchemeTransition colorSchemeTransition, int i) {
        Drawable background = colorSchemeTransition.mediaViewHolder.getDeviceSuggestionButton().getBackground();
        RippleDrawable rippleDrawable = background instanceof RippleDrawable ? (RippleDrawable) background : null;
        if (rippleDrawable != null) {
            Drawable drawableFindDrawableByLayerId = rippleDrawable.findDrawableByLayerId(R.id.background);
            if (drawableFindDrawableByLayerId instanceof GradientDrawable) {
                ((GradientDrawable) drawableFindDrawableByLayerId).setStroke(colorSchemeTransition.buttonStrokeWidth, i);
            }
        }
        return Unit.INSTANCE;
    }

    public static AnimatingColorTransition $r8$lambda$hCzDZej7Jy6XpAq5HlJ0NE3nBOo(ColorSchemeTransition colorSchemeTransition) {
        Function3 function3 = colorSchemeTransition.animatingColorTransitionFactory;
        Integer numValueOf = Integer.valueOf(colorSchemeTransition.primaryDefault);
        ColorSchemeTransition$primaryColor$2$1 colorSchemeTransition$primaryColor$2$1 = ColorSchemeTransition$primaryColor$2$1.INSTANCE;
        ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda4 = new ColorSchemeTransition$$ExternalSyntheticLambda4(2);
        colorSchemeTransition$$ExternalSyntheticLambda4.f$0 = colorSchemeTransition;
        VarHandle.storeStoreFence();
        return (AnimatingColorTransition) function3.invoke(numValueOf, colorSchemeTransition$primaryColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda4);
    }

    /* renamed from: $r8$lambda$hjZr_b-QcQkmRRpGzjKR1YzyLO8, reason: not valid java name */
    public static Unit m6091$r8$lambda$hjZr_bQcQkmRRpGzjKR1YzyLO8(ColorSchemeTransition colorSchemeTransition, int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        colorSchemeTransition.mediaViewHolder.getActionPlayPause().setBackgroundTintList(colorStateListValueOf);
        colorSchemeTransition.mediaViewHolder.getSeamlessButton().setBackgroundTintList(colorStateListValueOf);
        Drawable background = colorSchemeTransition.mediaViewHolder.getSeamlessButton().getBackground();
        RippleDrawable rippleDrawable = background instanceof RippleDrawable ? (RippleDrawable) background : null;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListValueOf);
            rippleDrawable.setEffectColor(colorStateListValueOf);
        }
        colorSchemeTransition.mediaViewHolder.getSeekBar().setProgressBackgroundTintList(colorStateListValueOf);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$jN-DNZhLJIeyihcHfvKvklaitS8, reason: not valid java name */
    public static AnimatingColorTransition m6092$r8$lambda$jNDNZhLJIeyihcHfvKvklaitS8(ColorSchemeTransition colorSchemeTransition) {
        Function3 function3 = colorSchemeTransition.animatingColorTransitionFactory;
        Integer numValueOf = Integer.valueOf(colorSchemeTransition.onPrimaryDefault);
        ColorSchemeTransition$onPrimaryColor$2$1 colorSchemeTransition$onPrimaryColor$2$1 = ColorSchemeTransition$onPrimaryColor$2$1.INSTANCE;
        ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda4 = new ColorSchemeTransition$$ExternalSyntheticLambda4(3);
        colorSchemeTransition$$ExternalSyntheticLambda4.f$0 = colorSchemeTransition;
        VarHandle.storeStoreFence();
        return (AnimatingColorTransition) function3.invoke(numValueOf, colorSchemeTransition$onPrimaryColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda4);
    }

    public static AnimatingColorTransition $r8$lambda$os7DVtmRTKSj8qw1MIoDlBL4HyQ(ColorSchemeTransition colorSchemeTransition) {
        Function3 function3 = colorSchemeTransition.animatingColorTransitionFactory;
        Integer numValueOf = Integer.valueOf(colorSchemeTransition.backgroundDefault);
        ColorSchemeTransition$backgroundColor$2$1 colorSchemeTransition$backgroundColor$2$1 = ColorSchemeTransition$backgroundColor$2$1.INSTANCE;
        ColorSchemeTransition$$ExternalSyntheticLambda4 colorSchemeTransition$$ExternalSyntheticLambda4 = new ColorSchemeTransition$$ExternalSyntheticLambda4(1);
        colorSchemeTransition$$ExternalSyntheticLambda4.f$0 = colorSchemeTransition;
        VarHandle.storeStoreFence();
        return (AnimatingColorTransition) function3.invoke(numValueOf, colorSchemeTransition$backgroundColor$2$1, colorSchemeTransition$$ExternalSyntheticLambda4);
    }

    public ColorSchemeTransition(Context context, MediaViewHolder mediaViewHolder, MultiRippleController multiRippleController, TurbulenceNoiseController turbulenceNoiseController, Function3 function3) {
        this.context = context;
        this.mediaViewHolder = mediaViewHolder;
        this.multiRippleController = multiRippleController;
        this.turbulenceNoiseController = turbulenceNoiseController;
        this.animatingColorTransitionFactory = function3;
        this.buttonStrokeWidth = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.qs_media_button_stroke_width);
        this.backgroundDefault = context.getColor(R.color.system_on_surface_light);
        this.primaryDefault = context.getColor(R.color.system_primary_dark);
        this.onPrimaryDefault = context.getColor(R.color.system_on_primary_dark);
        this.outlineDefault = context.getColor(R.color.system_outline_dark);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda0 = new ColorSchemeTransition$$ExternalSyntheticLambda0(0);
        colorSchemeTransition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.backgroundColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda0);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda02 = new ColorSchemeTransition$$ExternalSyntheticLambda0(1);
        colorSchemeTransition$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.primaryColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda02);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda03 = new ColorSchemeTransition$$ExternalSyntheticLambda0(2);
        colorSchemeTransition$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.onPrimaryColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda03);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda04 = new ColorSchemeTransition$$ExternalSyntheticLambda0(3);
        colorSchemeTransition$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.outlineColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda04);
    }

    private final AnimatingColorTransition getBackgroundColor() {
        return (AnimatingColorTransition) this.backgroundColor$delegate.getValue();
    }

    private final AnimatingColorTransition[] getColorTransitions() {
        return new AnimatingColorTransition[]{getBackgroundColor(), getPrimaryColor(), getOnPrimaryColor(), getOutlineColor()};
    }

    private final AnimatingColorTransition getOnPrimaryColor() {
        return (AnimatingColorTransition) this.onPrimaryColor$delegate.getValue();
    }

    private final AnimatingColorTransition getOutlineColor() {
        return (AnimatingColorTransition) this.outlineColor$delegate.getValue();
    }

    private final AnimatingColorTransition getPrimaryColor() {
        return (AnimatingColorTransition) this.primaryColor$delegate.getValue();
    }

    public final Function3 getAnimatingColorTransitionFactory() {
        return this.animatingColorTransitionFactory;
    }

    public final int getAppIconColor() {
        return getPrimaryColor().getTargetColor();
    }

    public final int getDeviceIconColor() {
        return getOnPrimaryColor().getTargetColor();
    }

    public final int getGutsTextColor() {
        return this.context.getColor(com.android.systemui.R.color.media_on_background);
    }

    public final LoadingEffect getLoadingEffect() {
        return this.loadingEffect;
    }

    public final int getSurfaceEffectColor() {
        return getPrimaryColor().getTargetColor();
    }

    public final void setLoadingEffect(LoadingEffect loadingEffect) {
        this.loadingEffect = loadingEffect;
    }

    public final boolean updateColorScheme(ColorScheme colorScheme) {
        boolean z = false;
        for (AnimatingColorTransition animatingColorTransition : getColorTransitions()) {
            z = animatingColorTransition.updateColorScheme(colorScheme) || z;
        }
        int surfaceEffectColor = getSurfaceEffectColor();
        this.multiRippleController.updateColor(surfaceEffectColor);
        this.turbulenceNoiseController.updateNoiseColor(surfaceEffectColor);
        LoadingEffect loadingEffect = this.loadingEffect;
        if (loadingEffect != null) {
            loadingEffect.updateColor(surfaceEffectColor);
        }
        this.mediaViewHolder.getGutsViewHolder().setTextColor(getGutsTextColor());
        if (colorScheme != null) {
            this.mediaViewHolder.getGutsViewHolder().setColors(colorScheme);
        }
        return z;
    }

    public ColorSchemeTransition(Context context, MediaViewHolder mediaViewHolder, MultiRippleController multiRippleController, TurbulenceNoiseController turbulenceNoiseController) {
        this(context, mediaViewHolder, multiRippleController, turbulenceNoiseController, AnonymousClass1.INSTANCE);
    }
}
