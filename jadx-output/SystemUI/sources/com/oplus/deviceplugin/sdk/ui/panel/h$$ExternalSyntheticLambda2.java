package com.oplus.deviceplugin.sdk.ui.panel;

import android.content.Intent;
import android.view.View;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.view.inputmethod.OplusInputMethodManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class h$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ h f$0;

    public /* synthetic */ h$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent;
        int i = this.$r8$classId;
        h hVar = this.f$0;
        switch (i) {
            case 0:
                int i2 = a.a[hVar.d.b().getPanelState().ordinal()];
                if (i2 == 1) {
                    com.oplus.deviceplugin.sdk.presenter.l lVar = hVar.d;
                    lVar.getClass();
                    PluginLog.INSTANCE.i("DevicePanelPresenter", "to discovery activity hideCurrentInputMethod");
                    try {
                        OplusInputMethodManager.getInstance().hideCurrentInputMethod();
                    } catch (Exception e) {
                        PluginLog.INSTANCE.e("DevicePanelPresenter", "hideCurrentInputMethod e " + e);
                    }
                    if (PluginUtils.isSelectDeviceTypeActionValid(lVar.a)) {
                        intent = new Intent("com.oplus.mydevices.ACTION_SELECT_DEVICE_TYPE_ACTIVITY");
                        intent.setPackage("com.heytap.mydevices");
                        intent.setFlags(268468224);
                    } else {
                        intent = new Intent(PluginUtils.isNewDiscoverActionValid(lVar.a) ? "com.oplus.linker.action.NEW_SHOW_DEVICE_DISCOVERY" : "com.oplus.linker.action.SHOW_DEVICE_DISCOVERY");
                        intent.setPackage(MediaProjectionAppSelectorActivity.NOT_SUPPORT_SYSTEMCAST_APP);
                        intent.setFlags(805306368);
                        intent.putExtra("event_enter_from", 1);
                    }
                    PluginUtils.unlockSecurityOrCollapsePanelsBeforeStartActivity(lVar.a, intent);
                    break;
                } else if (i2 != 2 && i2 != 3 && i2 != 4) {
                    PluginLog.INSTANCE.d("ClassicModePanel", "No need to jump");
                    break;
                } else {
                    hVar.d.d();
                    break;
                }
                break;
            case 1:
                PluginLog.INSTANCE.d("ClassicModePanel", "nextLayout.setOnClickListener");
                hVar.d.d();
                break;
            default:
                PluginLog.INSTANCE.d("ClassicModePanel", "recyclerView.onClickListener");
                hVar.d.d();
                break;
        }
    }
}
