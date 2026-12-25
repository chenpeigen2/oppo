package com.android.systemui.accessibility;

import android.widget.CompoundButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda2 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowMagnificationSettings f$0;

    public /* synthetic */ WindowMagnificationSettings$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = this.$r8$classId;
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        switch (i) {
            case 0:
                windowMagnificationSettings.setDiagonalScrolling(z);
                break;
            case 1:
                windowMagnificationSettings.setMagnifyKeyboard(z);
                break;
            default:
                windowMagnificationSettings.setMagnifyTyping(z);
                break;
        }
    }
}
