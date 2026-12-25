package com.oplusos.systemui.common.view;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewExtKt$preloadAndRelease$onTouchListener$1 implements View.OnTouchListener {
    public /* synthetic */ Function0 $preloadAction;
    public /* synthetic */ Function0 $preloadCancelAction;
    public /* synthetic */ View $this_preloadAndRelease;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ViewExtKt.setPerformClickedFlag(this.$this_preloadAndRelease, false);
            Object tag = this.$this_preloadAndRelease.getTag(R.id.delayed_release_preloaded_task);
            this.$this_preloadAndRelease.removeCallbacks(tag instanceof Runnable ? (Runnable) tag : null);
            this.$preloadCancelAction.invoke();
            this.$preloadAction.invoke();
        } else if (actionMasked == 1 || actionMasked == 3) {
            View view2 = this.$this_preloadAndRelease;
            Function0 function0 = this.$preloadCancelAction;
            ViewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1 viewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1 = new ViewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1();
            viewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1.$this_preloadAndRelease = view2;
            viewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1.$preloadCancelAction = function0;
            VarHandle.storeStoreFence();
            view2.setTag(R.id.delayed_release_preloaded_task, viewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1);
            this.$this_preloadAndRelease.postDelayed(viewExtKt$preloadAndRelease$onTouchListener$1$delayTask$1, 1000L);
        }
        return false;
    }
}
