package com.android.systemui.screenrecord;

import android.view.View;
import android.widget.AdapterView;
import android.widget.Switch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordPermissionContentManager$initRecordOptionsView$3 implements AdapterView.OnItemClickListener {
    public /* synthetic */ ScreenRecordPermissionContentManager this$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Switch r0 = this.this$0.audioSwitch;
        if (r0 == null) {
            r0 = null;
        }
        r0.setChecked(true);
    }
}
