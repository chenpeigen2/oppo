package com.google.android.setupdesign.template;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Trace;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.google.android.setupcompat.partnerconfig.PartnerConfigHelper;
import com.google.android.setupcompat.template.Mixin;
import com.google.android.setupcompat.util.DelightHelper;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.util.LottieAnimationHelper;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class IconMixin implements Mixin {
    public static final Logger LOG = new Logger("IconMixin");
    public Context context;
    public Handler handler;
    public boolean isAnimatedIconDelayed;
    public boolean isSetAnimatedIcon;
    public LottieAnimationView lottieView;
    public int originalHeight;
    public ImageView.ScaleType originalScaleType;
    public IconMixin$$ExternalSyntheticLambda0 playAnimationRunnable;
    public int staticResIcon;
    public GlifLayout templateLayout;

    private void setIconContainerVisibility(int i) {
        if (getContainerView() != null) {
            getContainerView().setVisibility(i);
        }
    }

    public final void applyDynamicColor() {
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView != null) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, this.context.getResources().getStringArray(R.array.layout_animated_icon_customization));
            LottieAnimationHelper.get().applyColor(this.context, lottieAnimationView, arrayList);
        }
    }

    public FrameLayout getContainerView() {
        return (FrameLayout) this.templateLayout.findManagedViewById(R.id.sud_layout_icon_container);
    }

    public CharSequence getContentDescription() {
        ImageView view = getView();
        if (view != null) {
            return view.getContentDescription();
        }
        return null;
    }

    public Drawable getIcon() {
        ImageView view = getView();
        if (view != null) {
            return view.getDrawable();
        }
        return null;
    }

    public ImageView getView() {
        return (ImageView) this.templateLayout.findManagedViewById(R.id.sud_layout_icon);
    }

    public void setAnimatedIcon(int i) {
        updateLottieView(i, false);
    }

    public void setAnimatedIconDelayed(boolean z) {
        this.isAnimatedIconDelayed = z;
        Handler handler = this.handler;
        IconMixin$$ExternalSyntheticLambda0 iconMixin$$ExternalSyntheticLambda0 = this.playAnimationRunnable;
        handler.removeCallbacks(iconMixin$$ExternalSyntheticLambda0);
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setProgress(0.0f);
            applyDynamicColor();
        }
        if (this.isAnimatedIconDelayed) {
            handler.postDelayed(iconMixin$$ExternalSyntheticLambda0, this.context.getResources().getInteger(R.integer.sud_lottie_animation_delay_ms));
        } else {
            handler.post(iconMixin$$ExternalSyntheticLambda0);
        }
    }

    public void setContentDescription(CharSequence charSequence) {
        ImageView view = getView();
        if (view != null) {
            view.setContentDescription(charSequence);
        }
    }

    public void setIcon(Drawable drawable) {
        LottieAnimationView lottieAnimationView = this.lottieView;
        ImageView view = getView();
        if (view != null) {
            if (drawable != null) {
                drawable.applyTheme(this.context.getTheme());
            }
            view.setImageDrawable(drawable);
            if (!PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
                view.setVisibility(drawable != null ? 0 : 8);
                setIconContainerVisibility(view.getVisibility());
            } else if (DelightHelper.shouldApplyAnimatedIcon(this.context)) {
                view.setVisibility(8);
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(0);
                    if (!this.isSetAnimatedIcon) {
                        lottieAnimationView.setImageDrawable(drawable);
                    }
                }
                setIconContainerVisibility(0);
            } else {
                view.setVisibility(drawable == null ? 4 : 0);
                setIconContainerVisibility(view.getVisibility());
            }
            tryApplyPartnerCustomizationStyle();
        }
    }

    public void setIconTint(int i) {
        ImageView view = getView();
        if (view != null) {
            view.setColorFilter(i);
        }
    }

    public void setUpscaleIcon(boolean z) {
        ImageView view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int maxHeight = view.getMaxHeight();
            if (!z) {
                maxHeight = this.originalHeight;
            }
            layoutParams.height = maxHeight;
            view.setLayoutParams(layoutParams);
            view.setScaleType(z ? ImageView.ScaleType.FIT_CENTER : this.originalScaleType);
        }
    }

    public void setVisibility(int i) {
        ImageView view = getView();
        if (!PartnerConfigHelper.isGlifExpressiveEnabled(this.context) || !DelightHelper.shouldApplyAnimatedIcon(this.context)) {
            if (view != null) {
                view.setVisibility(i);
                setIconContainerVisibility(i);
                return;
            }
            return;
        }
        view.setVisibility(8);
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(i);
        }
        setIconContainerVisibility(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryApplyPartnerCustomizationStyle() {
        /*
            r6 = this;
            com.google.android.setupdesign.GlifLayout r0 = r6.templateLayout
            boolean r0 = com.google.android.setupdesign.util.PartnerStyleHelper.shouldApplyPartnerResource(r0)
            if (r0 == 0) goto Lc8
            android.widget.ImageView r0 = r6.getView()
            android.widget.FrameLayout r6 = r6.getContainerView()
            if (r0 == 0) goto Lc8
            if (r6 != 0) goto L16
            goto Lc8
        L16:
            android.content.Context r1 = r0.getContext()
            int r2 = com.google.android.setupdesign.util.PartnerStyleHelper.getLayoutGravity(r1)
            if (r2 == 0) goto L39
            boolean r3 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.isGlifExpressiveEnabled(r1)
            if (r3 != 0) goto L39
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            boolean r3 = r3 instanceof android.widget.FrameLayout.LayoutParams
            if (r3 == 0) goto L39
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            r3.gravity = r2
            r0.setLayoutParams(r3)
        L39:
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r2 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r1)
            com.google.android.setupcompat.partnerconfig.PartnerConfig r3 = com.google.android.setupcompat.partnerconfig.PartnerConfig.CONFIG_ICON_SIZE
            boolean r2 = r2.isPartnerConfigAvailable(r3)
            r4 = 0
            if (r2 == 0) goto L94
            android.view.ViewTreeObserver r2 = r0.getViewTreeObserver()
            com.google.android.setupdesign.util.HeaderAreaStyler$1 r5 = new com.google.android.setupdesign.util.HeaderAreaStyler$1
            r5.<init>()
            r5.val$imageView = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.addOnPreDrawListener(r5)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r5 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r1)
            float r3 = r5.getDimension(r1, r3, r4)
            int r3 = (int) r3
            r2.height = r3
            r3 = -2
            r2.width = r3
            android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.FIT_CENTER
            r0.setScaleType(r3)
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L94
            int r3 = r0.getIntrinsicWidth()
            int r0 = r0.getIntrinsicHeight()
            int r0 = r0 * 2
            if (r3 <= r0) goto L94
            android.content.res.Resources r0 = r1.getResources()
            r3 = 2131173465(0x7f072059, float:1.7961374E38)
            float r0 = r0.getDimension(r3)
            int r0 = (int) r0
            int r3 = r2.height
            if (r3 <= r0) goto L94
            int r3 = r3 - r0
            r2.height = r0
            goto L95
        L94:
            r3 = 0
        L95:
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r0 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r1)
            com.google.android.setupcompat.partnerconfig.PartnerConfig r2 = com.google.android.setupcompat.partnerconfig.PartnerConfig.CONFIG_ICON_MARGIN_TOP
            boolean r0 = r0.isPartnerConfigAvailable(r2)
            if (r0 == 0) goto Lc8
            boolean r0 = r6 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto Lc8
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            com.google.android.setupcompat.partnerconfig.PartnerConfigHelper r0 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.get(r1)
            float r0 = r0.getDimension(r1, r2, r4)
            int r0 = (int) r0
            boolean r1 = com.google.android.setupcompat.partnerconfig.PartnerConfigHelper.isGlifExpressiveEnabled(r1)
            if (r1 == 0) goto Lbe
            int r3 = r3 / 2
            int r3 = r3 + r0
            goto Lbf
        Lbe:
            int r3 = r3 + r0
        Lbf:
            int r0 = r6.leftMargin
            int r1 = r6.rightMargin
            int r2 = r6.bottomMargin
            r6.setMargins(r0, r3, r1, r2)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.setupdesign.template.IconMixin.tryApplyPartnerCustomizationStyle():void");
    }

    public final void updateLottieView(int i, boolean z) {
        IconMixin$$ExternalSyntheticLambda0 iconMixin$$ExternalSyntheticLambda0 = this.playAnimationRunnable;
        Handler handler = this.handler;
        LottieAnimationView lottieAnimationView = this.lottieView;
        if (DelightHelper.shouldApplyAnimatedIcon(this.context) && PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            try {
                if (i != 0) {
                    InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(i);
                    Trace.beginSection("IconMixin#setAnimation");
                    try {
                        lottieAnimationView.setAnimation(inputStreamOpenRawResource, (String) null);
                        Trace.endSection();
                        this.isSetAnimatedIcon = true;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    int i2 = this.staticResIcon;
                    if (i2 != 0 && z) {
                        lottieAnimationView.setImageResource(i2);
                    }
                }
                applyDynamicColor();
                handler.removeCallbacks(iconMixin$$ExternalSyntheticLambda0);
                if (this.isAnimatedIconDelayed) {
                    handler.postDelayed(iconMixin$$ExternalSyntheticLambda0, this.context.getResources().getInteger(R.integer.sud_lottie_animation_delay_ms));
                } else {
                    handler.post(iconMixin$$ExternalSyntheticLambda0);
                }
            } catch (Resources.NotFoundException | IllegalStateException | NullPointerException e) {
                LOG.e("Fail to display the lottie icon from partner overlay, e=" + e.getMessage());
            }
        }
    }

    public void setIcon(int i) {
        LottieAnimationView lottieAnimationView = this.lottieView;
        ImageView view = getView();
        if (view != null) {
            view.setImageResource(i);
            if (PartnerConfigHelper.isGlifExpressiveEnabled(this.context)) {
                if (DelightHelper.shouldApplyAnimatedIcon(this.context)) {
                    view.setVisibility(8);
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(0);
                        if (!this.isSetAnimatedIcon) {
                            lottieAnimationView.setImageResource(i);
                        }
                    }
                    setIconContainerVisibility(0);
                } else {
                    view.setVisibility(i == 0 ? 4 : 0);
                    setIconContainerVisibility(view.getVisibility());
                }
            } else {
                view.setVisibility(i != 0 ? 0 : 8);
                setIconContainerVisibility(view.getVisibility());
            }
            tryApplyPartnerCustomizationStyle();
        }
    }
}
