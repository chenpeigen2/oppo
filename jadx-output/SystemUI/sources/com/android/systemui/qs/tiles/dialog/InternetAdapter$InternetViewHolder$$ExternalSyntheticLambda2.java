package com.android.systemui.qs.tiles.dialog;

import android.content.Intent;
import com.android.systemui.qs.tiles.dialog.InternetAdapter;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ InternetAdapter.InternetViewHolder f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.mInternetDetailsContentController.mActivityStarter.startActivity((Intent) obj, false);
        return null;
    }
}
