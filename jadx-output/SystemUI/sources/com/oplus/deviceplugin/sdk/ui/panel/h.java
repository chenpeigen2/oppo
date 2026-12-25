package com.oplus.deviceplugin.sdk.ui.panel;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.oplus.deviceplugin.sdk.data.i$$ExternalSyntheticLambda0;
import com.oplus.deviceplugin.sdk.entity.CustomConfig;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.entity.SmoothRoundCorner;
import com.oplus.deviceplugin.sdk.port.IPanelLifeCycle;
import com.oplus.deviceplugin.sdk.presenter.i;
import com.oplus.deviceplugin.sdk.ui.adapter.l$$ExternalSyntheticLambda0;
import com.oplus.deviceplugin.sdk.ui.adapter.n;
import com.oplus.deviceplugin.sdk.ui.view.drawable.SmoothViewOutlineProvider;
import com.oplus.deviceplugin.sdk.utils.DisplayUtils;
import com.oplus.deviceplugin.sdk.utils.MaterialStateHelper;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class h extends FrameLayout implements IPanelLifeCycle {
    public static final /* synthetic */ int $r8$clinit = 0;
    public SmoothViewOutlineProvider A;
    public d B;
    public h$$ExternalSyntheticLambda0 C;
    public Context a;
    public Context b;
    public n c;
    public com.oplus.deviceplugin.sdk.presenter.l d;
    public com.oplus.deviceplugin.sdk.ui.adapter.j e;
    public View f;
    public ConstraintLayout g;
    public LinearLayout h;
    public COUIRecyclerView i;
    public LinearLayout j;
    public ImageView k;
    public ImageView l;
    public TextView m;
    public TextView n;
    public ImageView o;
    public LinearLayout p;
    public ImageView q;
    public ImageView r;
    public ImageView s;
    public boolean t;
    public boolean u;
    public boolean v;
    public CustomConfig w;
    public COUIShadowEdgeDrawable x;
    public com.oplus.deviceplugin.sdk.ui.view.drawable.d y;
    public com.oplus.deviceplugin.sdk.ui.view.drawable.c z;

    private final float getFlingFriction() {
        PluginLog.INSTANCE.i("ClassicModePanel", "getFlingFriction");
        return ViewConfiguration.getScrollFriction() * 1.5f;
    }

    public final void a(PanelInfo panelInfo, boolean z) {
        PluginLog.INSTANCE.i("ClassicModePanel", "updateView forceRefresh=" + z);
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new g(this, panelInfo, z, null), 3);
    }

    public final void b(int i) throws Resources.NotFoundException {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("ClassicModePanel", KeyguardLogger$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m("refreshPanelBackground shapeType=", i, "  isBlurEnable ", "  isLightBlur ", this.t), this.u, " isGlobalTheme ", this.v));
        this.A.setSmoothCorner(PluginUtils.getClassicSmoothCorner(getResources(), PluginUtils.safeGetSettingsSystemIntForUser(this.d.b, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2), this.t));
        if (this.t) {
            this.c.a(this.g, PluginUtils.getClassicSmoothCorner(getResources(), i, this.t).getRadius(), PluginUtils.getClassicSmoothCorner(getResources(), i, this.t).getWeight());
            n.a(this.c, this.g);
        } else {
            boolean z = this.u;
            n nVar = this.c;
            ConstraintLayout constraintLayout = this.g;
            if (z) {
                nVar.getClass();
                pluginLog.i("UiAdapter", "removeSpotLightDrawable");
                constraintLayout.setForeground(null);
                nVar.g = null;
                if (PlatformUtils.isLightBlurStrokeEnable(getContext())) {
                    SmoothRoundCorner classicSmoothCorner = PluginUtils.getClassicSmoothCorner(getResources(), i, this.t);
                    COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.x;
                    if (cOUIShadowEdgeDrawable == null) {
                        cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
                        this.x = cOUIShadowEdgeDrawable;
                        com.oplus.deviceplugin.sdk.ui.view.drawable.c cVar = this.z;
                        cVar.a = null;
                        cVar.b = Float.NaN;
                        cVar.c = Float.NaN;
                    }
                    com.oplus.deviceplugin.sdk.ui.view.drawable.f.a(cOUIShadowEdgeDrawable, com.oplus.deviceplugin.sdk.ui.view.drawable.f.b, classicSmoothCorner.getRadius(), classicSmoothCorner.getWeight(), this.z);
                    com.oplus.deviceplugin.sdk.ui.view.drawable.d dVar = this.y;
                    if (dVar == null) {
                        dVar = new com.oplus.deviceplugin.sdk.ui.view.drawable.d(cOUIShadowEdgeDrawable);
                        this.y = dVar;
                    }
                    int color = this.b.getColor(R.color.light_os_separate_shadow_edge_bg);
                    dVar.c = color;
                    dVar.b.setColor(color);
                    dVar.invalidateSelf();
                    this.g.setOutlineProvider(this.A);
                    this.g.setClipToOutline(true);
                    if (this.g.getBackground() != dVar) {
                        this.g.setBackground(dVar);
                    }
                    pluginLog.i("ClassicModePanel", "bindPanelShadowEdgeBackground shapeType=" + i + " radius=" + classicSmoothCorner.getRadius());
                } else {
                    this.c.a(this.g, R.color.light_os_high_classic_panel_color, this.A);
                }
            } else {
                nVar.a(constraintLayout, R.color.device_panel_bg_color, this.A);
                n nVar2 = this.c;
                ConstraintLayout constraintLayout2 = this.g;
                nVar2.getClass();
                pluginLog.i("UiAdapter", "removeSpotLightDrawable");
                constraintLayout2.setForeground(null);
                nVar2.g = null;
            }
        }
        if (!this.v) {
            this.k.setColorFilter((ColorFilter) null);
            this.k.setImageDrawable(PlatformUtils.getDrawable(this.b, R.drawable.ic_add_device));
            return;
        }
        Integer systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
        if (systemUIColor != null) {
            int iIntValue = systemUIColor.intValue();
            this.n.setTextColor(iIntValue);
            this.o.setColorFilter(iIntValue);
        }
        Integer systemUIColor2 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
        if (systemUIColor2 != null) {
            this.k.setColorFilter(systemUIColor2.intValue());
        }
        this.k.setImageDrawable(PlatformUtils.getDrawable(this.b, R.drawable.ic_add_device));
        Integer systemUIColor3 = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UNTITLE, 1.0f);
        if (systemUIColor3 != null) {
            this.m.setTextColor(systemUIColor3.intValue());
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public List<SpanSizeInPlugin> getAllValidSize() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final View getAnimatorView(int i) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        PluginLog.INSTANCE.i("ClassicModePanel", "onAttachedToWindow");
        n nVar = this.c;
        if (nVar.f == null) {
            nVar.f = com.oplus.deviceplugin.sdk.ui.view.drawable.b.a(this.a, this, com.oplus.deviceplugin.sdk.ui.view.drawable.h.c);
        }
        if (this.t) {
            this.c.a(this.g, PluginUtils.getClassicSmoothCorner(getResources(), PluginUtils.safeGetSettingsSystemIntForUser(this.d.b, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2), false).getRadius(), PluginUtils.getClassicSmoothCorner(getResources(), PluginUtils.safeGetSettingsSystemIntForUser(this.d.b, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2), false).getWeight());
            n.a(this.c, this.g);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("ClassicModePanel", "onConfigurationChanged");
        CustomConfig customConfig = PluginUtils.getCustomConfig(getResources(), configuration);
        this.t = PlatformUtils.isBlurEnable(this.a, getResources());
        this.u = PlatformUtils.isLightBlurEnable(this.a, getResources());
        this.v = PlatformUtils.isGlobalThemeApplied(getResources());
        if (this.w.getNightMode() != customConfig.getNightMode()) {
            pluginLog.i("ClassicModePanel", "onUIModeChanged");
            a(this.d.b(), true);
        }
        if (this.w.isGlobalTheme != customConfig.isGlobalTheme) {
            pluginLog.i("ClassicModePanel", "onGlobalThemeChanged");
            a(this.d.b(), true);
        }
        b(PluginUtils.safeGetSettingsSystemIntForUser(this.d.b, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2));
        this.o.setImageDrawable(PlatformUtils.getDrawable(this.b, R.drawable.ic_my_device_arrow));
        this.w = customConfig;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onCreate() throws Resources.NotFoundException {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("ClassicModePanel", "object onCreate, hashCode:" + hashCode());
        pluginLog.i("ClassicModePanel", "initView");
        COUIRecyclerView cOUIRecyclerView = this.i;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.b);
        linearLayoutManager.setOrientation(0);
        cOUIRecyclerView.setLayoutManager(linearLayoutManager);
        cOUIRecyclerView.setAdapter(this.e);
        cOUIRecyclerView.setHorizontalItemAlign(1);
        cOUIRecyclerView.setItemAnimator(null);
        cOUIRecyclerView.setBackgroundColor(0);
        cOUIRecyclerView.setClipChildren(false);
        cOUIRecyclerView.setClipToPadding(false);
        int dimensionPixelSize = this.b.getResources().getDimensionPixelSize(R.dimen.device_item_gap);
        com.oplus.deviceplugin.sdk.ui.decoration.a aVar = new com.oplus.deviceplugin.sdk.ui.decoration.a();
        aVar.a = dimensionPixelSize;
        VarHandle.storeStoreFence();
        cOUIRecyclerView.addItemDecoration(aVar);
        cOUIRecyclerView.setEnableVibrator(false);
        cOUIRecyclerView.setHorizontalFlingFriction(getFlingFriction());
        this.g.setClipChildren(false);
        this.g.setClipToPadding(false);
        com.oplus.deviceplugin.sdk.ui.adapter.j jVar = this.e;
        b bVar = new b();
        bVar.a = this;
        VarHandle.storeStoreFence();
        jVar.registerAdapterDataObserver(bVar);
        View view = this.f;
        h$$ExternalSyntheticLambda1 h__externalsyntheticlambda1 = new h$$ExternalSyntheticLambda1();
        h__externalsyntheticlambda1.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnTouchListener(h__externalsyntheticlambda1);
        View view2 = this.f;
        h$$ExternalSyntheticLambda2 h__externalsyntheticlambda2 = new h$$ExternalSyntheticLambda2(0);
        h__externalsyntheticlambda2.f$0 = this;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(h__externalsyntheticlambda2);
        LinearLayout linearLayout = this.h;
        h$$ExternalSyntheticLambda2 h__externalsyntheticlambda22 = new h$$ExternalSyntheticLambda2(1);
        h__externalsyntheticlambda22.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(h__externalsyntheticlambda22);
        Context context = this.b;
        COUIRecyclerView cOUIRecyclerView2 = this.i;
        h$$ExternalSyntheticLambda2 h__externalsyntheticlambda23 = new h$$ExternalSyntheticLambda2(2);
        h__externalsyntheticlambda23.f$0 = this;
        VarHandle.storeStoreFence();
        c cVar = new c(this);
        com.oplus.deviceplugin.sdk.ui.adapter.k kVar = new com.oplus.deviceplugin.sdk.ui.adapter.k();
        kVar.a = cOUIRecyclerView2;
        kVar.b = h__externalsyntheticlambda23;
        VarHandle.storeStoreFence();
        GestureDetector gestureDetector = new GestureDetector(context, kVar);
        l$$ExternalSyntheticLambda0 l__externalsyntheticlambda0 = new l$$ExternalSyntheticLambda0();
        l__externalsyntheticlambda0.f$0 = cVar;
        l__externalsyntheticlambda0.f$1 = gestureDetector;
        VarHandle.storeStoreFence();
        cOUIRecyclerView2.setOnTouchListener(l__externalsyntheticlambda0);
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.d;
        lVar.h = this.B;
        BuildersKt.launch$default(lVar.d, null, null, new com.oplus.deviceplugin.sdk.presenter.g(lVar, null), 3);
        MaterialStateHelper.INSTANCE.addOnSpotLightStateChangedListener(this.C);
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final View onCreatePanel(ViewGroup viewGroup, IHostAbility iHostAbility, SpanSizeInPlugin spanSizeInPlugin) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("ClassicModePanel", TextFieldBuffer$$ExternalSyntheticOutline0.m(viewGroup.getWidth(), viewGroup.getHeight(), "onCreatePanel, width: ", "; height:"));
        ViewParent parent = this.f.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null && !viewGroup2.equals(viewGroup)) {
            pluginLog.w("ClassicModePanel", "Detected view leak! Old parent:" + viewGroup2.getId());
            viewGroup2.removeView(this.f);
        }
        viewGroup.addView(this.f, new LinearLayout.LayoutParams(-1, -2));
        a(this.d.b(), false);
        this.d.b(1);
        return this.f;
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onCtrCenterHide() {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("ClassicModePanel", "onCtrCenterHide");
        pluginLog.i("ClassicModePanel", "scrollToTop");
        if (this.i.getVisibility() == 0) {
            RecyclerView.LayoutManager layoutManager = this.i.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition()) : null;
            pluginLog.d("ClassicModePanel", "firstVisibleItemPosition:" + numValueOf);
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return;
            }
            pluginLog.d("ClassicModePanel", "scrollToTop");
            this.i.scrollToPosition(0);
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onCtrCenterShow() {
        PluginLog.INSTANCE.i("ClassicModePanel", "onCtrCenterShow");
        PlatformUtils.refreshBlurStrokeEnable(this.a);
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onDestroy() {
        PluginLog.INSTANCE.i("ClassicModePanel", "object onDestroy, hashcode:" + hashCode());
        ViewParent parent = this.f.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.f);
        }
        MaterialStateHelper.INSTANCE.removeOnSpotLightStateChangedListener(this.C);
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.d;
        lVar.h = null;
        BuildersKt.launch$default(lVar.d, null, null, new i(lVar, null), 3);
        com.oplus.deviceplugin.sdk.data.i iVar = this.e.d;
        synchronized (iVar.d) {
            com.oplus.deviceplugin.sdk.data.c cVar = iVar.d;
            com.oplus.deviceplugin.sdk.data.h hVar = com.oplus.deviceplugin.sdk.data.h.a;
            i$$ExternalSyntheticLambda0 i__externalsyntheticlambda0 = new i$$ExternalSyntheticLambda0();
            i__externalsyntheticlambda0.f$0 = hVar;
            VarHandle.storeStoreFence();
            cVar.forEach(i__externalsyntheticlambda0);
            iVar.d.clear();
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onDeviceTitleSwitch(IHostAbility iHostAbility) {
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onEnterEditMode() {
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onExitEditMode() {
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onLayoutChanged(IHostAbility iHostAbility) {
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onPause() {
        PluginLog.INSTANCE.i("ClassicModePanel", "onPause");
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.d;
        BuildersKt.launch$default(lVar.d, null, null, new com.oplus.deviceplugin.sdk.presenter.h(lVar, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void onResume() {
        PluginLog.INSTANCE.i("ClassicModePanel", "onResume");
        com.oplus.deviceplugin.sdk.presenter.l lVar = this.d;
        BuildersKt.launch$default(lVar.d, null, null, new com.oplus.deviceplugin.sdk.presenter.f(lVar, null), 3);
        com.oplus.deviceplugin.sdk.ui.adapter.j jVar = this.e;
        COUIRecyclerView cOUIRecyclerView = this.i;
        jVar.getClass();
        if (cOUIRecyclerView.getVisibility() == 0) {
            try {
                int childCount = cOUIRecyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = cOUIRecyclerView.getChildAt(i);
                    PanelDevice panelDevice = (PanelDevice) CollectionsKt___CollectionsKt.getOrNull(jVar.f, cOUIRecyclerView.getChildAdapterPosition(childAt));
                    if ((childAt instanceof com.oplus.deviceplugin.sdk.port.g) && panelDevice != null) {
                        ((com.oplus.deviceplugin.sdk.port.g) childAt).a(panelDevice);
                    }
                }
            } catch (Exception e) {
                PluginLog.INSTANCE.e("PanelDeviceAdapter", "notify recyclerview resume error:" + e.getMessage());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        String str;
        super.onSizeChanged(i, i2, i3, i4);
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("ClassicModePanel", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i3, "onSizeChanged, w:", ", oldw:"));
        if (i != i3) {
            n nVar = this.c;
            COUIRecyclerView cOUIRecyclerView = this.i;
            com.oplus.deviceplugin.sdk.ui.adapter.j jVar = this.e;
            nVar.getClass();
            pluginLog.i("UiAdapter", "adapterWhenWidthSizeChanged");
            if (PluginUtils.isSmallPhoneDevice() && DisplayUtils.isLandScape(nVar.a)) {
                str = "small phone device is landscape, just return";
            } else {
                if (cOUIRecyclerView.getVisibility() != 8) {
                    pluginLog.i("UiAdapter", "adapterWhenWidthSizeChanged");
                    int iA = nVar.a();
                    ArrayList arrayList = jVar.g;
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        n.a(iA, ((com.oplus.deviceplugin.sdk.ui.adapter.h) obj).a.getContentView());
                    }
                    return;
                }
                str = "recyclerView isGone";
            }
            pluginLog.d("UiAdapter", str);
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void setCusTranslationY(int i, float f) {
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public void setNewSize(SpanSizeInPlugin spanSizeInPlugin) {
    }

    @Override // com.oplus.deviceplugin.sdk.port.IPanelLifeCycle
    public final void updateInnerViewState(int i, float f, float f2, float f3) {
    }

    public static final void a(h hVar) {
        hVar.getClass();
        PluginLog.INSTANCE.i("ClassicModePanel", "clearRecycleView");
        if (hVar.i.getChildCount() > 0) {
            hVar.i.removeAllViews();
            hVar.e.b(CollectionsKt__CollectionsKt.emptyList());
        }
    }
}
