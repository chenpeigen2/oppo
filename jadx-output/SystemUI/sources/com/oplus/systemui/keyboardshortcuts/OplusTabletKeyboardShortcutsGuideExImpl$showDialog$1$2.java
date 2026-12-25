package com.oplus.systemui.keyboardshortcuts;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusTabletKeyboardShortcutsGuideExImpl this$0;

    public /* synthetic */ OplusTabletKeyboardShortcutsGuideExImpl$showDialog$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.dismissKeyboardShortcutsGuideForTablet();
                break;
            default:
                OplusTabletKeyboardShortcutsGuideExImpl.access$onClick(this.this$0);
                break;
        }
    }
}
