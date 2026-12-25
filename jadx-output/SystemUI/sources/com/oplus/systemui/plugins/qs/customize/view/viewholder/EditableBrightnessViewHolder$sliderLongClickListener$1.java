package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.view.View;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl;
import com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EditableBrightnessViewHolder$sliderLongClickListener$1 implements View.OnLongClickListener {
    public /* synthetic */ EditableBrightnessViewHolder this$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        EditableBrightnessViewHolder editableBrightnessViewHolder = this.this$0;
        if (editableBrightnessViewHolder.isListening) {
            OplusQsToggleSliderLayout oplusQsToggleSliderLayout = editableBrightnessViewHolder.toggleSliderLayout;
            OplusSeparateQSPlugin.IStub proxy = OplusSeparateQSPluginImpl.Companion.getProxy();
            if (proxy != null) {
                proxy.showBrightnessDialog(this.this$0.getQsBrightness(), oplusQsToggleSliderLayout, true);
            }
        }
        return true;
    }
}
