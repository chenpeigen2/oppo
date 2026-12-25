package com.android.systemui.display.domain.interactor;

import com.android.systemui.unfold.updates.FoldProvider;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DisplayStateInteractorImpl$sam$com_android_systemui_unfold_updates_FoldProvider_FoldCallback$0 implements FoldProvider.FoldCallback, FunctionAdapter {
    public /* synthetic */ DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0 function;

    public final boolean equals(Object obj) {
        if ((obj instanceof FoldProvider.FoldCallback) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
    public final /* synthetic */ void onFoldUpdated(boolean z) {
        this.function.invoke(Boolean.valueOf(z));
    }
}
