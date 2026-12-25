package com.oplus.deviceplugin.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.annotations.Requires;
import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.QsPanelPlugin;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.oplus.deviceplugin.sdk.data.i;
import com.oplus.deviceplugin.sdk.entity.PanelBuildInfo;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.entity.PanelState;
import com.oplus.deviceplugin.sdk.entity.PanelStyle;
import com.oplus.deviceplugin.sdk.port.IPanelLifeCycle;
import com.oplus.deviceplugin.sdk.presenter.l;
import com.oplus.deviceplugin.sdk.ui.adapter.g;
import com.oplus.deviceplugin.sdk.ui.adapter.j;
import com.oplus.deviceplugin.sdk.ui.adapter.n;
import com.oplus.deviceplugin.sdk.ui.panel.h;
import com.oplus.deviceplugin.sdk.ui.panel.h$$ExternalSyntheticLambda0;
import com.oplus.deviceplugin.sdk.ui.panel.m;
import com.oplus.deviceplugin.sdk.ui.panel.m$$ExternalSyntheticLambda0;
import com.oplus.deviceplugin.sdk.ui.view.drawable.SmoothViewOutlineProvider;
import com.oplus.deviceplugin.sdk.utils.FluidGlassFeature;
import com.oplus.deviceplugin.sdk.utils.GlobalManager;
import com.oplus.deviceplugin.sdk.utils.MaterialStateHelper;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.deviceplugin.sdk.utils.ThemeUtils;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Requires(target = QsPanelPlugin.class, version = 1)
/* loaded from: classes2.dex */
public final class SysUiPluginService extends Service implements QsPanelPlugin {
    public static final a Companion = new a();
    public static final String DEVICE_SPEC = "innerFake_device";
    private static final String TAG = "SysUiPluginService";
    public static boolean isStopOver;
    private com.oplus.deviceplugin.sdk.port.a _dataInterface;
    private IPanelLifeCycle _devicesPanel;
    private IHostAbility _hostAbility;
    public boolean _isCreated;
    private Context _pluginContext;
    private Context _sysuiContext;
    private Context _userContext;
    private CoroutineScope _workScope;
    public float lastExpansion;
    public boolean _isSubscribedClassic = true;
    public boolean _isSubscribedSeparate = true;
    public boolean _isSeparateMode = true;
    private final e subscriptionObserver = new e(this);

    public static final void access$onSubscriptionChanged(SysUiPluginService sysUiPluginService) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i(TAG, "onSubscriptionChanged");
        Context context = sysUiPluginService._userContext;
        if (context != null) {
            sysUiPluginService._isSubscribedClassic = PluginUtils.isSubscribedClassicDevicePanel(context);
            sysUiPluginService._isSubscribedSeparate = PluginUtils.isSubscribedSeparateDevicePanel(context) || !PluginUtils.isAlreadyAutoOpenDevicePanel(context);
            boolean zIsSeparateNotificationQsMode = PluginUtils.isSeparateNotificationQsMode(context);
            sysUiPluginService._isSeparateMode = zIsSeparateNotificationQsMode;
            boolean z = sysUiPluginService._isSubscribedSeparate;
            boolean z2 = sysUiPluginService._isSubscribedClassic;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onSubscriptionChanged: isSeparateMode=", ", isSubscribedSeparate=", ", isSubscribedClassic=", zIsSeparateNotificationQsMode, z);
            sbM.append(z2);
            pluginLog.i(TAG, sbM.toString());
        }
    }

    @Override // com.android.systemui.plugins.qs.IDeformation
    public List<SpanSizeInPlugin> getAllValidSize() {
        List<SpanSizeInPlugin> allValidSize;
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        return (iPanelLifeCycle == null || (allValidSize = iPanelLifeCycle.getAllValidSize()) == null) ? CollectionsKt__CollectionsKt.emptyList() : allValidSize;
    }

    @Override // com.android.systemui.plugins.qs.IExpandable
    public View getAnimatorView(int i) {
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            return iPanelLifeCycle.getAnimatorView(i);
        }
        return null;
    }

    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public String getLabel() {
        Context context = this._pluginContext;
        String string = context != null ? context.getString(R.string.device_space) : null;
        return string == null ? "设备空间" : string;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.drawable.Drawable getPreviewDrawable(com.android.systemui.plugins.qs.SpanSizeInPlugin r6) {
        /*
            r5 = this;
            android.content.Context r5 = r5._userContext
            r0 = 0
            if (r5 == 0) goto La
            android.content.res.Resources r5 = r5.getResources()
            goto Lb
        La:
            r5 = r0
        Lb:
            if (r5 != 0) goto Le
            return r0
        Le:
            com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils r1 = com.oplus.deviceplugin.sdk.utils.SystemPropertiesUtils.INSTANCE
            boolean r1 = r1.isRegionDomestic()
            int r2 = r6.getColSpan()
            r3 = 2
            if (r2 != r3) goto L23
            int r6 = r6.getRowSpan()
            r2 = 1
            if (r6 != r2) goto L23
            goto L24
        L23:
            r2 = 0
        L24:
            com.oplus.deviceplugin.sdk.utils.PluginLog r6 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.String r3 = "getPreviewDrawable isRegionDomestic:"
            java.lang.String r4 = ",is2x1Card:"
            java.lang.String r3 = com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m(r3, r4, r1, r2)
            java.lang.String r4 = "SysUiPluginService"
            r6.i(r4, r3)
            if (r2 == 0) goto L39
            r6 = 2131233398(0x7f080a76, float:1.8082932E38)
            goto L42
        L39:
            if (r1 == 0) goto L3f
            r6 = 2131233399(0x7f080a77, float:1.8082934E38)
            goto L42
        L3f:
            r6 = 2131233400(0x7f080a78, float:1.8082936E38)
        L42:
            android.graphics.drawable.Drawable r5 = r5.getDrawable(r6, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.SysUiPluginService.getPreviewDrawable(com.android.systemui.plugins.qs.SpanSizeInPlugin):android.graphics.drawable.Drawable");
    }

    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public String getSpec() {
        return "innerFake_device";
    }

    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public void injectHostAbility(IHostAbility iHostAbility) {
        PluginLog.INSTANCE.i(TAG, "injectHostAbility");
        this._hostAbility = iHostAbility;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.android.systemui.plugins.Plugin
    public void onCreate(Context context, Context context2) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i(TAG, "onCreate(), version:17.8.5-beta3b48aa0; object:" + this);
        Context contextApplyThemeOverlays = ThemeUtils.applyThemeOverlays(context2);
        if (contextApplyThemeOverlays != null) {
            GlobalManager.Companion.getInstance().init(context, contextApplyThemeOverlays);
        }
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus(Dispatchers.getIO()));
        Context contextCreateCurrentUserContext = PluginUtils.createCurrentUserContext(context);
        com.oplus.deviceplugin.sdk.data.a aVar = new com.oplus.deviceplugin.sdk.data.a(contextCreateCurrentUserContext);
        this._isSubscribedClassic = PluginUtils.isSubscribedClassicDevicePanel(contextCreateCurrentUserContext);
        this._isSubscribedSeparate = PluginUtils.isSubscribedSeparateDevicePanel(contextCreateCurrentUserContext) || !PluginUtils.isAlreadyAutoOpenDevicePanel(contextCreateCurrentUserContext);
        this._isSeparateMode = PluginUtils.isSeparateNotificationQsMode(contextCreateCurrentUserContext);
        FluidGlassFeature.INSTANCE.loadAppFeature(contextCreateCurrentUserContext);
        boolean z = this._isSubscribedClassic;
        boolean z2 = this._isSubscribedSeparate;
        boolean z3 = this._isSeparateMode;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onCreate: _isSubscribedClassic=", ", _isSubscribedSeparate=", ", _isSeparateMode=", z, z2);
        sbM.append(z3);
        pluginLog.i(TAG, sbM.toString());
        BuildersKt.launch$default(CoroutineScope, null, null, new c(aVar, this, null), 3);
        this._sysuiContext = context;
        this._pluginContext = context2;
        this._userContext = contextCreateCurrentUserContext;
        this._dataInterface = aVar;
        this._workScope = CoroutineScope;
        this._isCreated = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public void onCreateView(ViewGroup viewGroup, SpanSizeInPlugin spanSizeInPlugin, Bundle bundle) {
        m mVar;
        int i;
        LayoutInflater layoutInflater;
        PluginLog pluginLog = PluginLog.INSTANCE;
        boolean clipChildren = viewGroup.getClipChildren();
        boolean clipToPadding = viewGroup.getClipToPadding();
        StringBuilder sb = new StringBuilder("onCreateView code : spanSize = ");
        sb.append(spanSizeInPlugin);
        sb.append(", extras = ");
        sb.append(bundle);
        sb.append(" parent.clipChildren = ");
        pluginLog.i(TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(sb, clipChildren, " parent.clipToPadding = ", clipToPadding));
        super.onCreateView(viewGroup, spanSizeInPlugin, bundle);
        if (!this._isCreated) {
            pluginLog.e(TAG, "Cannot create duplicate!!");
            return;
        }
        int i2 = bundle.getInt("device_mode_key", 0);
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.onPause();
            IPanelLifeCycle iPanelLifeCycle2 = this._devicesPanel;
            if (iPanelLifeCycle2 != null) {
                iPanelLifeCycle2.onDestroy();
            }
        }
        CoroutineScope coroutineScope = this._workScope;
        Context context = this._sysuiContext;
        Context contextApplyThemeOverlays = ThemeUtils.applyThemeOverlays(this._pluginContext);
        Context context2 = this._userContext;
        com.oplus.deviceplugin.sdk.port.a aVar = this._dataInterface;
        PanelBuildInfo panelBuildInfo = new PanelBuildInfo(Integer.valueOf(i2), this._hostAbility);
        IPanelLifeCycle iPanelLifeCycle3 = null;
        if (coroutineScope == null || context == null || contextApplyThemeOverlays == null || context2 == null || aVar == null) {
            pluginLog.e("PanelFactory", "createPanel ,parameter is null");
            mVar = null;
        } else {
            MaterialStateHelper.INSTANCE.registerIfNeeded(context);
            Integer forcePanelMode = panelBuildInfo.getForcePanelMode();
            int iIntValue = forcePanelMode != null ? forcePanelMode.intValue() : PluginUtils.getSeparateNotificationQsMode(context2);
            pluginLog.d("PanelFactory", "createPanel, notificationMode: " + iIntValue);
            if (iIntValue == 0) {
                n nVar = new n();
                nVar.a = context;
                nVar.b = contextApplyThemeOverlays;
                Lazy lazy = LazyKt__LazyJVMKt.lazy(new com.oplus.deviceplugin.sdk.ui.adapter.m(nVar));
                nVar.d = lazy;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(contextApplyThemeOverlays.getColor(R.color.device_panel_bg_color));
                nVar.e = gradientDrawable;
                VarHandle.storeStoreFence();
                i iVar = new i();
                iVar.a = aVar;
                iVar.b = nVar;
                iVar.c = coroutineScope;
                iVar.d = new com.oplus.deviceplugin.sdk.data.c();
                VarHandle.storeStoreFence();
                l lVar = new l(context, context2, aVar, coroutineScope, 0);
                g gVar = new g(context, aVar, coroutineScope, false);
                j jVar = new j();
                jVar.a = context;
                jVar.b = contextApplyThemeOverlays;
                jVar.c = nVar;
                jVar.d = iVar;
                jVar.e = gVar;
                jVar.f = new ArrayList();
                jVar.g = new ArrayList();
                VarHandle.storeStoreFence();
                h hVar = new h(contextApplyThemeOverlays);
                hVar.a = context;
                hVar.b = contextApplyThemeOverlays;
                hVar.c = nVar;
                hVar.d = lVar;
                hVar.e = jVar;
                PluginUtils.INSTANCE.getClass();
                pluginLog.i("UiAdapter", "inflatePanelLayout isMediumFoldDevice=" + PluginUtils.isMediumFold());
                if (PanelStyle.Companion.isGenericStyle((PanelStyle) lazy.getValue())) {
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextApplyThemeOverlays);
                    i = R.layout.device_panel_layout;
                    layoutInflater = layoutInflaterFrom;
                } else {
                    LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(contextApplyThemeOverlays);
                    i = R.layout.device_panel_flat_layout;
                    layoutInflater = layoutInflaterFrom2;
                }
                View viewInflate = layoutInflater.inflate(i, hVar);
                viewInflate.getClass();
                hVar.f = viewInflate;
                hVar.g = (ConstraintLayout) viewInflate.findViewById(R.id.panel_layout);
                hVar.h = (LinearLayout) viewInflate.findViewById(R.id.next_layout);
                hVar.i = (COUIRecyclerView) viewInflate.findViewById(R.id.device_list_view);
                hVar.j = (LinearLayout) viewInflate.findViewById(R.id.extra_info_layout);
                hVar.k = (ImageView) viewInflate.findViewById(R.id.single_icon_img);
                hVar.l = (ImageView) viewInflate.findViewById(R.id.privacy_device_img);
                hVar.m = (TextView) viewInflate.findViewById(R.id.extra_info);
                hVar.n = (TextView) viewInflate.findViewById(R.id.panel_title);
                hVar.o = (ImageView) viewInflate.findViewById(R.id.expand_icon);
                hVar.p = (LinearLayout) viewInflate.findViewById(R.id.export_layout);
                hVar.q = (ImageView) viewInflate.findViewById(R.id.first_icon);
                hVar.r = (ImageView) viewInflate.findViewById(R.id.second_icon);
                hVar.s = (ImageView) viewInflate.findViewById(R.id.third_icon);
                hVar.t = PlatformUtils.isBlurEnable(context, hVar.getResources());
                hVar.u = PlatformUtils.isLightBlurEnable(context, hVar.getResources());
                hVar.v = PlatformUtils.isGlobalThemeApplied(hVar.getResources());
                hVar.w = PluginUtils.getCustomConfig(hVar.getResources(), hVar.getResources().getConfiguration());
                hVar.z = new com.oplus.deviceplugin.sdk.ui.view.drawable.c();
                SmoothViewOutlineProvider smoothViewOutlineProvider = new SmoothViewOutlineProvider();
                smoothViewOutlineProvider.setSmoothCorner(PluginUtils.getClassicSmoothCorner(hVar.getResources(), PluginUtils.safeGetSettingsSystemIntForUser(context2, CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE, 2), hVar.t));
                hVar.A = smoothViewOutlineProvider;
                com.oplus.deviceplugin.sdk.ui.panel.d dVar = new com.oplus.deviceplugin.sdk.ui.panel.d();
                dVar.a = hVar;
                VarHandle.storeStoreFence();
                hVar.B = dVar;
                h$$ExternalSyntheticLambda0 h__externalsyntheticlambda0 = new h$$ExternalSyntheticLambda0();
                h__externalsyntheticlambda0.f$0 = hVar;
                VarHandle.storeStoreFence();
                hVar.C = h__externalsyntheticlambda0;
                nVar.c = hVar;
                hVar.setClipChildren(false);
                hVar.setClipToPadding(false);
                VarHandle.storeStoreFence();
                mVar = hVar;
            } else {
                IHostAbility hostAbility = panelBuildInfo.getHostAbility();
                l lVar2 = new l(context, context2, aVar, coroutineScope, 1);
                g gVar2 = new g(context, aVar, coroutineScope, true);
                m mVar2 = new m(contextApplyThemeOverlays);
                mVar2.a = contextApplyThemeOverlays;
                mVar2.b = lVar2;
                mVar2.c = gVar2;
                mVar2.d = hostAbility;
                View viewInflate2 = LayoutInflater.from(contextApplyThemeOverlays).inflate(R.layout.fixed_separate_main_layout, mVar2);
                mVar2.e = viewInflate2;
                mVar2.f = (RecyclerView) viewInflate2.findViewById(R.id.recycler_view);
                mVar2.h = new ArrayList();
                mVar2.i = -1;
                mVar2.j = new ArrayList();
                mVar2.k = mVar2.getContext().getSharedPreferences("WithLabelView", 0);
                PanelState panelState = PanelState.INIT;
                mVar2.l = new PanelInfo(panelState, CollectionsKt__CollectionsKt.emptyList());
                mVar2.m = CollectionsKt__CollectionsKt.emptyList();
                mVar2.n = CollectionsKt__CollectionsKt.emptyList();
                mVar2.o = -1;
                mVar2.u = panelState;
                com.oplus.deviceplugin.sdk.ui.panel.j jVar2 = new com.oplus.deviceplugin.sdk.ui.panel.j();
                jVar2.a = mVar2;
                VarHandle.storeStoreFence();
                mVar2.y = jVar2;
                m$$ExternalSyntheticLambda0 m__externalsyntheticlambda0 = new m$$ExternalSyntheticLambda0();
                m__externalsyntheticlambda0.f$0 = mVar2;
                VarHandle.storeStoreFence();
                mVar2.z = m__externalsyntheticlambda0;
                VarHandle.storeStoreFence();
                mVar = mVar2;
            }
        }
        if (mVar != null) {
            mVar.onCreate();
            iPanelLifeCycle3 = mVar;
        }
        this._devicesPanel = iPanelLifeCycle3;
        if (iPanelLifeCycle3 != null) {
            iPanelLifeCycle3.onCreatePanel(viewGroup, this._hostAbility, spanSizeInPlugin);
        }
    }

    @Override // android.app.Service, com.android.systemui.plugins.Plugin
    public final void onDestroy() {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i(TAG, "onDestroy, object:" + this + ", _isCreated=" + this._isCreated);
        if (!this._isCreated) {
            pluginLog.d(TAG, "onDestroy: skip, onCreate not called");
            return;
        }
        CoroutineScope coroutineScope = this._workScope;
        if (coroutineScope != null) {
            BuildersKt.launch$default(coroutineScope, null, null, new d(this, null), 3);
        }
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.onDestroy();
        }
        this._devicesPanel = null;
        this._isCreated = false;
    }

    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public final void onEnterEditMode(boolean z) {
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.onEnterEditMode();
        }
    }

    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public final void onExitEditMode(boolean z) {
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.onExitEditMode();
        }
    }

    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public final void onLayoutChanged() {
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.onLayoutChanged(this._hostAbility);
        }
    }

    @Override // com.android.systemui.plugins.qs.IExpandable
    public final void setCusTranslationY(int i, float f) {
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.setCusTranslationY(i, f);
        }
    }

    @Override // com.android.systemui.plugins.qs.QsPanelPlugin
    public void setListening(boolean z) {
        boolean z2;
        PluginLog.INSTANCE.i(TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("setListening: isListening=", ", _isSeparateMode=", z, this._isSeparateMode));
        if (this._isSeparateMode) {
            IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
            if (z) {
                if (iPanelLifeCycle != null) {
                    iPanelLifeCycle.onCtrCenterShow();
                }
                IPanelLifeCycle iPanelLifeCycle2 = this._devicesPanel;
                if (iPanelLifeCycle2 != null) {
                    iPanelLifeCycle2.onResume();
                }
                IPanelLifeCycle iPanelLifeCycle3 = this._devicesPanel;
                if (iPanelLifeCycle3 != null) {
                    iPanelLifeCycle3.onLayoutChanged(this._hostAbility);
                }
                IPanelLifeCycle iPanelLifeCycle4 = this._devicesPanel;
                if (iPanelLifeCycle4 != null) {
                    iPanelLifeCycle4.onDeviceTitleSwitch(this._hostAbility);
                }
                z2 = true;
            } else {
                if (iPanelLifeCycle != null) {
                    iPanelLifeCycle.onCtrCenterHide();
                }
                IPanelLifeCycle iPanelLifeCycle5 = this._devicesPanel;
                if (iPanelLifeCycle5 != null) {
                    iPanelLifeCycle5.onPause();
                }
                z2 = false;
            }
            isStopOver = z2;
            m.B = z2;
        }
    }

    @Override // com.android.systemui.plugins.qs.IDeformation
    public void setNewSize(SpanSizeInPlugin spanSizeInPlugin) {
        super.setNewSize(spanSizeInPlugin);
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.setNewSize(spanSizeInPlugin);
        }
    }

    @Override // com.android.systemui.plugins.qs.IExpandable
    public void setQsExpansion(float f) {
        PluginLog.INSTANCE.i(TAG, "setQsExpansion: expansion = " + f);
        if (this._isSeparateMode) {
            return;
        }
        if (f != 1.0f) {
            if (f != 0.0f || this.lastExpansion == 0.0f) {
                return;
            }
            this.lastExpansion = 0.0f;
            IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
            if (iPanelLifeCycle != null) {
                iPanelLifeCycle.onCtrCenterHide();
            }
            IPanelLifeCycle iPanelLifeCycle2 = this._devicesPanel;
            if (iPanelLifeCycle2 != null) {
                iPanelLifeCycle2.onPause();
                return;
            }
            return;
        }
        if (this.lastExpansion == 1.0f) {
            return;
        }
        this.lastExpansion = 1.0f;
        IPanelLifeCycle iPanelLifeCycle3 = this._devicesPanel;
        if (iPanelLifeCycle3 != null) {
            iPanelLifeCycle3.onCtrCenterShow();
        }
        IPanelLifeCycle iPanelLifeCycle4 = this._devicesPanel;
        if (iPanelLifeCycle4 != null) {
            iPanelLifeCycle4.onResume();
        }
        IPanelLifeCycle iPanelLifeCycle5 = this._devicesPanel;
        if (iPanelLifeCycle5 != null) {
            iPanelLifeCycle5.onLayoutChanged(this._hostAbility);
        }
    }

    @Override // com.android.systemui.plugins.qs.IExpandable
    public final void updateInnerViewState(int i, float f, float f2, float f3) {
        IPanelLifeCycle iPanelLifeCycle = this._devicesPanel;
        if (iPanelLifeCycle != null) {
            iPanelLifeCycle.updateInnerViewState(i, f, f2, f3);
        }
    }
}
