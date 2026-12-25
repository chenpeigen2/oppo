package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import androidx.appcompat.widget.AppCompatTextView;
import com.oplus.deviceplugin.sdk.utils.FontSizeUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NoDeviceEntranceCardView$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ NoDeviceEntranceCardView f$0;
    public /* synthetic */ Ref$ObjectRef f$1;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        AppCompatTextView appCompatTextView;
        int i;
        NoDeviceEntranceCardView noDeviceEntranceCardView = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        if (FontSizeUtils.isTextLengthExceedLimit(noDeviceEntranceCardView.x, (String) ref$ObjectRef.element)) {
            ref$ObjectRef.element = "";
        }
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("NoDeviceEntranceCardView", "entranceTitleDecString " + ref$ObjectRef.element);
        if (((CharSequence) ref$ObjectRef.element).length() == 0) {
            pluginLog.w("NoDeviceEntranceCardView", "Entrance title length exceeds limit");
            appCompatTextView = noDeviceEntranceCardView.x;
            i = 8;
        } else {
            noDeviceEntranceCardView.x.setText((CharSequence) ref$ObjectRef.element);
            appCompatTextView = noDeviceEntranceCardView.x;
            i = 0;
        }
        appCompatTextView.setVisibility(i);
    }
}
