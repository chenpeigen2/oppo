package com.oplus.deviceplugin.sdk.ui.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.oplus.deviceplugin.sdk.entity.PanelStyle;
import com.oplus.deviceplugin.sdk.ui.view.drawable.SmoothViewOutlineProvider;
import com.oplus.deviceplugin.sdk.utils.DisplayUtils;
import com.oplus.deviceplugin.sdk.utils.FluidGlassFeature;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import kotlin.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class n {
    public Context a;
    public Context b;
    public com.oplus.deviceplugin.sdk.ui.panel.h c;
    public Lazy d;
    public GradientDrawable e;
    public PluginDrawable f;
    public COUISpotLightEffectDrawable g;

    public final int a() throws Resources.NotFoundException {
        Resources resources;
        int i;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("UiAdapter", "calculateItemWidth");
        pluginLog.i("UiAdapter", "getPaddingStart");
        boolean zIsGenericStyle = PanelStyle.Companion.isGenericStyle((PanelStyle) this.d.getValue());
        Context context = this.b;
        if (zIsGenericStyle) {
            resources = context.getResources();
            i = R.dimen.list_padding_start;
        } else {
            resources = context.getResources();
            i = R.dimen.flat_list_padding_start;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(i);
        pluginLog.i("UiAdapter", "getMaxShowItem");
        PluginUtils.INSTANCE.getClass();
        int i2 = (PluginUtils.isTablet() || (PluginUtils.isMediumFold() && DisplayUtils.isFoldOpen(this.a))) ? 3 : 2;
        int dimensionPixelSize2 = this.b.getResources().getDimensionPixelSize(R.dimen.device_item_gap);
        com.oplus.deviceplugin.sdk.ui.panel.h hVar = this.c;
        if (hVar == null) {
            hVar = null;
        }
        return ((hVar.getWidth() - (dimensionPixelSize * 2)) - ((i2 - 1) * dimensionPixelSize2)) / i2;
    }

    public final void a(ViewGroup viewGroup, float f, float f2) {
        PluginLog.INSTANCE.i("UiAdapter", "setBlurDrawable");
        viewGroup.getWidth();
        viewGroup.getHeight();
        PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(this.a, viewGroup, com.oplus.deviceplugin.sdk.ui.view.drawable.h.c);
        viewGroup.setOutlineProvider(pluginDrawableA.getPathProvider());
        viewGroup.setClipToOutline(true);
        pluginDrawableA.setCornerRadius(f, Float.valueOf(f2));
        viewGroup.setBackground(pluginDrawableA);
        this.f = pluginDrawableA;
    }

    public final void a(ViewGroup viewGroup, int i, SmoothViewOutlineProvider smoothViewOutlineProvider) {
        boolean z;
        PluginLog.INSTANCE.i("UiAdapter", "setCustomDrawable");
        this.e.setColor(this.b.getColor(i));
        viewGroup.setBackground(PlatformUtils.isGlobalThemeApplied(viewGroup.getResources()) ? PlatformUtils.getSystemUIDrawable(PlatformUtils.COLORS_CARD_BG) : this.e);
        if (PlatformUtils.isGlobalThemeApplied(viewGroup.getResources())) {
            viewGroup.setOutlineProvider(null);
            z = false;
        } else {
            viewGroup.setOutlineProvider(smoothViewOutlineProvider);
            z = true;
        }
        viewGroup.setClipToOutline(z);
    }

    public static void a(int i, View view) {
        PluginLog.INSTANCE.i("UiAdapter", "setRecyclerViewItemWidth width=" + i);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        view.setLayoutParams(layoutParams);
    }

    public static void a(n nVar, ViewGroup viewGroup) {
        COUISpotLightEffect.SpotLightType spotLightType = COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_LARGE_1;
        nVar.getClass();
        if (!FluidGlassFeature.INSTANCE.isSpotLightDisabledFeature(nVar.a) || !PlatformUtils.getSpotLightEffectEnable()) {
            PluginLog.INSTANCE.i("UiAdapter", "removeSpotLightDrawable");
            viewGroup.setForeground(null);
            nVar.g = null;
        } else {
            if (nVar.g == null) {
                COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
                cOUISpotLightEffectDrawable.setSpotLightType(viewGroup.getContext(), spotLightType);
                nVar.g = cOUISpotLightEffectDrawable;
            }
            viewGroup.setForeground(nVar.g);
        }
    }
}
