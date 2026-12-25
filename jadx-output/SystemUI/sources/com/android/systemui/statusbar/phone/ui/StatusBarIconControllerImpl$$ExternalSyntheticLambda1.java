package com.android.systemui.statusbar.phone.ui;

import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarIconControllerImpl$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ StatusBarIconHolder f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f$0;
        String str = this.f$1;
        boolean z = this.f$2;
        StatusBarIconHolder statusBarIconHolder = this.f$3;
        String str2 = StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX;
        ((IconManager) obj).onIconAdded(i, str, z, statusBarIconHolder);
    }
}
