package com.oplus.keyguard.security.widget;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EditInputWidget$showPasswordSettingsChangedListener$1 implements IObserverListener {
    public /* synthetic */ EditInputWidget this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("showPasswordSettingsChangedListener onChange selfChange=", "EditInputWidget", z);
        EditInputWidget editInputWidget = this.this$0;
        EditInputWidget.Companion companion = EditInputWidget.Companion;
        editInputWidget.updatePasswordTransformationBySetting();
    }
}
