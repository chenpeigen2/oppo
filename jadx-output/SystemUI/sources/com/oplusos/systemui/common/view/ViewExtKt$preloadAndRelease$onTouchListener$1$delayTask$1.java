package com.oplusos.systemui.common.view;

import android.view.View;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1 implements Runnable {
    public /* synthetic */ Function0 $preloadCancelAction;
    public /* synthetic */ View $this_preloadAndRelease;

    @Override // java.lang.Runnable
    public final void run() {
        Object tag = this.$this_preloadAndRelease.getTag(R.id.perform_clicked_flag);
        if (Intrinsics.areEqual(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE)) {
            return;
        }
        this.$preloadCancelAction.invoke();
    }
}
