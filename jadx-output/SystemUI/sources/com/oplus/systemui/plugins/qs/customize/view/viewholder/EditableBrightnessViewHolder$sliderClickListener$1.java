package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.view.View;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl;
import com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EditableBrightnessViewHolder$sliderClickListener$1 implements View.OnClickListener {
    public /* synthetic */ EditableBrightnessViewHolder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditableBrightnessViewHolder editableBrightnessViewHolder = this.this$0;
        if (editableBrightnessViewHolder.isListening) {
            OplusQsToggleSliderLayout oplusQsToggleSliderLayout = editableBrightnessViewHolder.toggleSliderLayout;
            OplusSeparateQSPlugin.IStub proxy = OplusSeparateQSPluginImpl.Companion.getProxy();
            if (proxy != null) {
                OplusSeparateQSPlugin.IStub.showBrightnessDialog$default(proxy, this.this$0.getQsBrightness(), oplusQsToggleSliderLayout, false, 4, null);
            }
        }
    }
}
