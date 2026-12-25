package com.oplus.deviceplugin.sdk.port;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.qs.IHostAbility;
import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IPanelLifeCycle {
    List<SpanSizeInPlugin> getAllValidSize();

    View getAnimatorView(int i);

    void onCreate();

    View onCreatePanel(ViewGroup viewGroup, IHostAbility iHostAbility, SpanSizeInPlugin spanSizeInPlugin);

    void onCtrCenterHide();

    void onCtrCenterShow();

    void onDestroy();

    void onDeviceTitleSwitch(IHostAbility iHostAbility);

    void onEnterEditMode();

    void onExitEditMode();

    void onLayoutChanged(IHostAbility iHostAbility);

    void onPause();

    void onResume();

    void setCusTranslationY(int i, float f);

    void setNewSize(SpanSizeInPlugin spanSizeInPlugin);

    void updateInnerViewState(int i, float f, float f2, float f3);
}
