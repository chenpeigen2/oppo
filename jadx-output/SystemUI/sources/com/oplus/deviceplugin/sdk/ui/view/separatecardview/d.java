package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.entity.SmoothRoundCorner;
import com.oplus.deviceplugin.sdk.ui.panel.m;
import com.oplus.deviceplugin.sdk.ui.view.drawable.SmoothViewOutlineProvider;
import com.oplus.deviceplugin.sdk.ui.view.drawable.g;
import com.oplus.deviceplugin.sdk.ui.view.drawable.h;
import com.oplus.deviceplugin.sdk.utils.AnimatorHelper;
import com.oplus.deviceplugin.sdk.utils.FluidGlassFeature;
import com.oplus.deviceplugin.sdk.utils.GlobalManager;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.plugins.drawable.PluginDrawable;
import com.oplus.view.inputmethod.OplusInputMethodManager;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class d extends ConstraintLayout {
    public boolean a;
    public boolean b;
    public boolean c;
    public PluginDrawable d;
    public COUISpotLightEffectDrawable e;
    public View f;
    public final ShapeDrawable g;
    public final SmoothViewOutlineProvider h;
    public boolean i;
    public int j;
    public ValueAnimator k;
    public g l;
    public COUIShadowEdgeDrawable m;
    public com.oplus.deviceplugin.sdk.ui.view.drawable.d n;
    public View o;
    public final com.oplus.deviceplugin.sdk.ui.view.drawable.c p;
    public final View.OnLayoutChangeListener q;
    public final Integer r;

    public d(Context context) {
        super(context);
        this.a = PlatformUtils.isBlurEnable(getContext(), getResources());
        this.b = PlatformUtils.isGlobalThemeApplied(getResources());
        this.c = PlatformUtils.isLightBlurEnable(getContext(), getResources());
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RectShape());
        shapeDrawable.getPaint().setColor(getContext().getColor(R.color.light_os_low_separate_general_color));
        this.g = shapeDrawable;
        SmoothViewOutlineProvider smoothViewOutlineProvider = new SmoothViewOutlineProvider();
        smoothViewOutlineProvider.setSmoothCorner(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()));
        this.h = smoothViewOutlineProvider;
        this.i = true;
        this.j = Integer.MIN_VALUE;
        this.p = new com.oplus.deviceplugin.sdk.ui.view.drawable.c();
        d$$ExternalSyntheticLambda0 d__externalsyntheticlambda0 = new d$$ExternalSyntheticLambda0();
        d__externalsyntheticlambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.q = d__externalsyntheticlambda0;
        this.r = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
    }

    public final void a(View view, int i, g gVar, boolean z) {
        ValueAnimator valueAnimator;
        a(view);
        view.setOutlineProvider(this.h);
        view.setClipToOutline(true);
        if (!PlatformUtils.isLightBlurStrokeEnable(getContext())) {
            View view2 = this.o;
            if (view2 != null) {
                view2.removeOnLayoutChangeListener(this.q);
            }
            this.o = null;
            this.l = null;
            this.m = null;
            this.n = null;
            com.oplus.deviceplugin.sdk.ui.view.drawable.c cVar = this.p;
            cVar.a = null;
            cVar.b = Float.NaN;
            cVar.c = Float.NaN;
            a(i, view);
            return;
        }
        ValueAnimator valueAnimator2 = this.k;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.k) != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            i = R.color.light_os_separate_shadow_edge_bg;
        }
        int color = GlobalManager.Companion.getInstance().getPluginContext().getColor(i);
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.m;
        if (cOUIShadowEdgeDrawable == null) {
            cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
            this.m = cOUIShadowEdgeDrawable;
            com.oplus.deviceplugin.sdk.ui.view.drawable.c cVar2 = this.p;
            cVar2.a = null;
            cVar2.b = Float.NaN;
            cVar2.c = Float.NaN;
        }
        com.oplus.deviceplugin.sdk.ui.view.drawable.d dVar = this.n;
        if (dVar == null) {
            dVar = new com.oplus.deviceplugin.sdk.ui.view.drawable.d(cOUIShadowEdgeDrawable);
            this.n = dVar;
        }
        dVar.c = color;
        dVar.b.setColor(color);
        dVar.invalidateSelf();
        this.l = gVar;
        a(view, gVar);
        if (view.getBackground() != dVar) {
            view.setBackground(dVar);
        }
        View view3 = this.o;
        if (view3 != view) {
            if (view3 != null) {
                view3.removeOnLayoutChangeListener(this.q);
            }
            view.addOnLayoutChangeListener(this.q);
            this.o = view;
        }
        PluginLog.INSTANCE.i(getTag(), "bindShadowEdgeBackground color=" + Integer.toHexString(color) + " style=" + gVar);
    }

    public void a$2() {
        float radius;
        Float fValueOf;
        if (this.d == null) {
            PluginDrawable pluginDrawableA = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(GlobalManager.Companion.getInstance().getSysUiContext(), this, h.a);
            SystemPropertiesUtils systemPropertiesUtils = SystemPropertiesUtils.INSTANCE;
            if (!systemPropertiesUtils.isBrandOnePlus() || systemPropertiesUtils.isRegionDomestic()) {
                radius = PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getRadius();
                fValueOf = Float.valueOf(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getWeight());
            } else {
                radius = com.oplus.deviceplugin.sdk.ui.adapter.d.h / 2.0f;
                fValueOf = null;
            }
            pluginDrawableA.setCornerRadius(radius, fValueOf);
            this.d = pluginDrawableA;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        Intent intent;
        if (PlatformUtils.getIsEditMode()) {
            PluginLog.INSTANCE.i("AbstractNewSeparateCardView", "jumpToDiscoveryActivity isEditMode return");
            return;
        }
        try {
            OplusInputMethodManager.getInstance().hideCurrentInputMethod();
        } catch (Exception e) {
            PluginLog.INSTANCE.e("AbstractNewSeparateCardView", "jumpToDiscoveryActivity e " + e);
        }
        if (PluginUtils.isSelectDeviceTypeActionValid(getContext())) {
            intent = new Intent("com.oplus.mydevices.ACTION_SELECT_DEVICE_TYPE_ACTIVITY");
            intent.setPackage("com.heytap.mydevices");
            intent.setFlags(268468224);
        } else {
            intent = new Intent(PluginUtils.isNewDiscoverActionValid(getContext()) ? "com.oplus.linker.action.NEW_SHOW_DEVICE_DISCOVERY" : "com.oplus.linker.action.SHOW_DEVICE_DISCOVERY");
            intent.setPackage(MediaProjectionAppSelectorActivity.NOT_SUPPORT_SYSTEMCAST_APP);
            intent.setFlags(805306368);
            intent.putExtra("event_enter_from", 1);
        }
        PluginUtils.unlockSecurityOrCollapsePanelsBeforeStartActivity(getContext(), intent);
    }

    public final void f() {
        if (PlatformUtils.getIsEditMode()) {
            PluginLog.INSTANCE.i("AbstractNewSeparateCardView", "jumpToHomePage isEditMode return");
            return;
        }
        Intent intent = new Intent("com.oplus.mydevices.ACTION_DEVICE_CARD_HOME_ACTIVITY");
        intent.setPackage("com.heytap.mydevices");
        intent.setFlags(805306368);
        intent.putExtra("event_enter_from", 1);
        PluginUtils.unlockSecurityOrCollapsePanelsBeforeStartActivity(getContext(), intent);
    }

    public void g() {
        h();
    }

    public final PluginDrawable getBlurDrawable() {
        return this.d;
    }

    public abstract View getContentView();

    public abstract CustomConfig getCustomConfig();

    public int getShapeType() {
        return 3;
    }

    public final SmoothViewOutlineProvider getSmoothViewOutlineProvider() {
        return this.h;
    }

    public final COUISpotLightEffectDrawable getSpotLightDrawable() {
        return this.e;
    }

    public final Integer getSystemUIColor() {
        return this.r;
    }

    @Override // android.view.View
    public abstract String getTag();

    public final void h() {
        boolean zIsBlurEnable = PlatformUtils.isBlurEnable(getContext(), getResources());
        this.a = zIsBlurEnable;
        if (!zIsBlurEnable) {
            setOutlineProvider(null);
            setClipToOutline(false);
            this.h.setSmoothCorner(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()));
            return;
        }
        PluginDrawable pluginDrawable = this.d;
        if (pluginDrawable != null) {
            setOutlineProvider(pluginDrawable.getPathProvider());
            setClipToOutline(true);
            SystemPropertiesUtils systemPropertiesUtils = SystemPropertiesUtils.INSTANCE;
            if (systemPropertiesUtils.isBrandOnePlus() && !systemPropertiesUtils.isRegionDomestic()) {
                pluginDrawable.setCornerRadius(com.oplus.deviceplugin.sdk.ui.adapter.d.h / 2.0f, null);
                return;
            }
            float radius = PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getRadius();
            float weight = PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getWeight();
            pluginDrawable.setCornerRadius(radius, Float.valueOf(weight));
            PluginLog.INSTANCE.i(getTag(), "refreshCorner radius " + radius + " weight " + weight);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        PluginLog.INSTANCE.i(getTag(), "onAttachedToWindow");
        a$2();
        g();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i(getTag(), "onConfigurationChanged");
        CustomConfig customConfig = PluginUtils.getCustomConfig(getResources(), configuration);
        this.a = PlatformUtils.isBlurEnable(getContext(), getResources());
        this.b = PlatformUtils.isGlobalThemeApplied(getResources());
        this.c = PlatformUtils.isLightBlurEnable(getContext(), getResources());
        if (!Intrinsics.areEqual(getCustomConfig().getLanguage(), customConfig.getLanguage())) {
            pluginLog.i(getTag(), "onLanguageChanged");
            g();
        }
        if (getCustomConfig().getNightMode() != customConfig.getNightMode()) {
            pluginLog.i(getTag(), "onUIModeChanged");
            g();
        }
        if (getCustomConfig().isGlobalTheme != customConfig.isGlobalTheme) {
            pluginLog.i(getTag(), "onGlobalThemeChanged");
            g();
        }
        if (getCustomConfig().getDensityDpi() != customConfig.getDensityDpi()) {
            pluginLog.i(getTag(), "onDensityDpiChanged");
            g();
        }
        setCustomConfig(customConfig);
    }

    public final void setBlurDrawable(PluginDrawable pluginDrawable) {
        this.d = pluginDrawable;
    }

    public final void setBlurEnable(boolean z) {
        this.a = z;
    }

    public final void setCornerRadiusToDrawable(PluginDrawable pluginDrawable) {
        pluginDrawable.setCornerRadius(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getRadius(), Float.valueOf(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()).getWeight()));
    }

    public abstract void setCustomConfig(CustomConfig customConfig);

    public final void setGlobalTheme(boolean z) {
        this.b = z;
    }

    public final void setLightBlur(boolean z) {
        this.c = z;
    }

    public final void setSpotLightDrawable(COUISpotLightEffectDrawable cOUISpotLightEffectDrawable) {
        this.e = cOUISpotLightEffectDrawable;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = PlatformUtils.isBlurEnable(getContext(), getResources());
        this.b = PlatformUtils.isGlobalThemeApplied(getResources());
        this.c = PlatformUtils.isLightBlurEnable(getContext(), getResources());
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RectShape());
        shapeDrawable.getPaint().setColor(getContext().getColor(R.color.light_os_low_separate_general_color));
        this.g = shapeDrawable;
        SmoothViewOutlineProvider smoothViewOutlineProvider = new SmoothViewOutlineProvider();
        smoothViewOutlineProvider.setSmoothCorner(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()));
        this.h = smoothViewOutlineProvider;
        this.i = true;
        this.j = Integer.MIN_VALUE;
        this.p = new com.oplus.deviceplugin.sdk.ui.view.drawable.c();
        d$$ExternalSyntheticLambda0 d__externalsyntheticlambda0 = new d$$ExternalSyntheticLambda0();
        d__externalsyntheticlambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.q = d__externalsyntheticlambda0;
        this.r = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
    }

    public d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = PlatformUtils.isBlurEnable(getContext(), getResources());
        this.b = PlatformUtils.isGlobalThemeApplied(getResources());
        this.c = PlatformUtils.isLightBlurEnable(getContext(), getResources());
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RectShape());
        shapeDrawable.getPaint().setColor(getContext().getColor(R.color.light_os_low_separate_general_color));
        this.g = shapeDrawable;
        SmoothViewOutlineProvider smoothViewOutlineProvider = new SmoothViewOutlineProvider();
        smoothViewOutlineProvider.setSmoothCorner(PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType()));
        this.h = smoothViewOutlineProvider;
        this.i = true;
        this.j = Integer.MIN_VALUE;
        this.p = new com.oplus.deviceplugin.sdk.ui.view.drawable.c();
        d$$ExternalSyntheticLambda0 d__externalsyntheticlambda0 = new d$$ExternalSyntheticLambda0();
        d__externalsyntheticlambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.q = d__externalsyntheticlambda0;
        this.r = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
    }

    public final void a(View view, COUISpotLightEffect.SpotLightType spotLightType) {
        ViewOutlineProvider pathProvider;
        if (!FluidGlassFeature.INSTANCE.isSpotLightDisabledFeature(getContext()) || !PlatformUtils.getSpotLightEffectEnable()) {
            a(view);
            return;
        }
        if (this.e == null) {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
            cOUISpotLightEffectDrawable.setSpotLightType(getContext(), spotLightType);
            this.e = cOUISpotLightEffectDrawable;
        }
        PluginDrawable pluginDrawable = this.d;
        if (pluginDrawable != null && (pathProvider = pluginDrawable.getPathProvider()) != null) {
            view.setOutlineProvider(pathProvider);
            view.setClipToOutline(true);
        }
        view.setForeground(this.e);
        this.f = view;
    }

    public static Drawable a(String str) {
        Context sysUiContext = GlobalManager.Companion.getInstance().getSysUiContext();
        return sysUiContext.getDrawable(sysUiContext.getResources().getIdentifier(str, PresentationLockIconView.DRAWABLE_DEF_TYPE, "com.android.systemui"));
    }

    public final void a(ConstraintLayout constraintLayout, int i) {
        IHostAbility.LayoutConstraint layoutInfo;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i(getTag(), "bindDeviceName isEdit " + PlatformUtils.getIsEditMode() + " itemViewHeight " + com.oplus.deviceplugin.sdk.ui.adapter.d.h + " ");
        if (com.oplus.deviceplugin.sdk.ui.adapter.d.h == 0) {
            IHostAbility iHostAbility = m.D;
            com.oplus.deviceplugin.sdk.ui.adapter.d.h = (iHostAbility == null || (layoutInfo = iHostAbility.getLayoutInfo(new SpanSizeInPlugin(2, 1))) == null) ? 186 : layoutInfo.getCapsuleHeight();
        }
        pluginLog.i("AbstractNewSeparateCardView", "specification specification = " + i + " mHostAbility = " + m.D);
        int i2 = com.oplus.deviceplugin.sdk.ui.adapter.d.h;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = 0;
        }
        if (layoutParams2 != null) {
            layoutParams2.height = i2;
        }
        constraintLayout.setLayoutParams(layoutParams2);
    }

    public final void a(View view) {
        view.setForeground(null);
        view.setOutlineProvider(null);
        view.setClipToOutline(false);
        this.e = null;
        if (Intrinsics.areEqual(this.f, view)) {
            this.f = null;
        }
    }

    public final void a(int i) {
        PluginLog.INSTANCE.i(getTag(), "updateCardCorner: shapeType=" + i);
        h();
    }

    public final void a(View view, g gVar) throws Resources.NotFoundException {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.m;
        if (cOUIShadowEdgeDrawable == null) {
            return;
        }
        SmoothRoundCorner separateSmoothCorner = PluginUtils.getSeparateSmoothCorner(getResources(), getShapeType());
        if (view.getWidth() > 0 && view.getHeight() > 0 && (separateSmoothCorner.getRadius() > view.getWidth() / 2.0f || separateSmoothCorner.getRadius() > view.getHeight() / 2.0f)) {
            separateSmoothCorner = separateSmoothCorner.copy(view.getHeight() / 2.0f, separateSmoothCorner.weight);
        }
        com.oplus.deviceplugin.sdk.ui.view.drawable.e eVar = com.oplus.deviceplugin.sdk.ui.view.drawable.f.a;
        com.oplus.deviceplugin.sdk.ui.view.drawable.f.a(cOUIShadowEdgeDrawable, gVar == g.a ? com.oplus.deviceplugin.sdk.ui.view.drawable.f.a : com.oplus.deviceplugin.sdk.ui.view.drawable.f.b, separateSmoothCorner.getRadius(), separateSmoothCorner.getWeight(), this.p);
    }

    public final void a(MotionEvent motionEvent) {
        View view;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.e;
        if (cOUISpotLightEffectDrawable == null || (view = this.f) == null) {
            return;
        }
        float left = 0.0f;
        float top = 0.0f;
        while (view != null && !view.equals(this)) {
            left += view.getLeft() - view.getScrollX();
            top += view.getTop() - view.getScrollY();
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        Pair pair = TuplesKt.to(Float.valueOf(left), Float.valueOf(top));
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(-fFloatValue, -fFloatValue2);
        cOUISpotLightEffectDrawable.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public final void a(int i, View view) {
        int i2;
        ValueAnimator valueAnimator;
        PluginLog.INSTANCE.i(getTag(), "setColorBackground");
        int color = GlobalManager.Companion.getInstance().getPluginContext().getColor(i);
        ValueAnimator valueAnimator2 = this.k;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.k) != null) {
            valueAnimator.cancel();
        }
        if (!this.i && (i2 = this.j) != color) {
            ValueAnimator cardItemBackgroundAnimator = AnimatorHelper.INSTANCE.getCardItemBackgroundAnimator(i2, color, new a(this), b.a, new c(this, color));
            cardItemBackgroundAnimator.start();
            this.k = cardItemBackgroundAnimator;
        } else {
            this.g.getPaint().setColor(color);
            this.g.invalidateSelf();
            this.i = false;
            this.j = color;
            view.setBackground(this.g);
        }
    }
}
