package com.oplus.systemui.edgepanel;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.oplus.channel.client.data.Action;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplusos.systemui.common.feature.EdgePanelFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class EdgePanelUI implements CoreStartable {
    public final Context mContext;
    public EdgePanelHelper mEdgePanelHelper;
    public final AnonymousClass1 mToggleObserver = new EdgePanelToggleObserver() { // from class: com.oplus.systemui.edgepanel.EdgePanelUI.1
        {
            this.mIsToggleOn = false;
        }

        @Override // com.oplusos.systemui.common.observer.AbstractObserver
        public final void onChange(boolean z) {
            Context context = getContext();
            if (context != null) {
                int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(context, "edge_panel_toggle", -1);
                this.mIsToggleOn = ((secureIntValue == 0 || secureIntValue == 1) ? secureIntValue : -1) == 1;
            }
            EdgePanelUI.this.updateToggle();
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oplus.systemui.edgepanel.EdgePanelUI$1] */
    public EdgePanelUI(Context context) {
        this.mContext = context;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_EP, "EdgePanelUI", Action.LIFE_CIRCLE_VALUE_START);
        }
        Context context = this.mContext;
        ArrayList arrayList = EdgePanelFeatureOption.APP_FEATURE_CACHE_LIST;
        if (AppFeatureProviderUtils.isFeatureSupport(context.getContentResolver(), AppFeatureProviderUtils.FeatureID.STATIC_COMPONENT, "com.oplus.smartsidebar_disable")) {
            return;
        }
        Context context2 = this.mContext;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_EP, "EdgePanelUI", "init()");
        }
        registerForUserSwitch(context2, -1, false);
        this.mEdgePanelHelper = new EdgePanelHelper(this.mContext);
        updateToggle();
    }

    public final void updateToggle() {
        boolean normalDebug = LogUtil.getNormalDebug();
        AnonymousClass1 anonymousClass1 = this.mToggleObserver;
        if (normalDebug) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_EP, "EdgePanelUI", new StringBuilder("updateToggle() toggle = "), anonymousClass1.mIsToggleOn);
        }
        EdgePanelHelper edgePanelHelper = this.mEdgePanelHelper;
        if (edgePanelHelper == null) {
            return;
        }
        boolean z = anonymousClass1.mIsToggleOn;
        String str = edgePanelHelper.mEdgePanelAction;
        if (!z) {
            if (str.isEmpty()) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "switchOff()");
            }
            edgePanelHelper.unbindService();
            edgePanelHelper.mHandler.removeCallbacksAndMessages((Object) null);
            return;
        }
        if (str.isEmpty()) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_EP, "EdgePanelHelper", "switchOn()");
        }
        edgePanelHelper.mRebindCount = 0;
        edgePanelHelper.mHandler.removeCallbacksAndMessages((Object) null);
        edgePanelHelper.mHandler.postDelayed(edgePanelHelper.mBindService, 1000L);
    }
}
