package com.android.systemui.clipboardoverlay;

import android.app.RemoteAction;
import android.content.ComponentName;
import android.text.TextUtils;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayUtils$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        String str = this.f$0;
        ComponentName component = ((RemoteAction) obj).getActionIntent().getIntent().getComponent();
        return (component == null || TextUtils.equals(str, component.getPackageName())) ? false : true;
    }
}
