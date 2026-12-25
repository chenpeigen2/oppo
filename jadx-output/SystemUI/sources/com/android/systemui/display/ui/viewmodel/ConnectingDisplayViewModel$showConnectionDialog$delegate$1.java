package com.android.systemui.display.ui.viewmodel;

import android.widget.CompoundButton;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConnectingDisplayViewModel$showConnectionDialog$delegate$1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ Ref$BooleanRef $saveChoice;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.$saveChoice.element = z;
    }
}
