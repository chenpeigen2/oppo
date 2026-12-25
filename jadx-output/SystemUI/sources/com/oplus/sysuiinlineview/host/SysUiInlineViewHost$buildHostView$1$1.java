package com.oplus.sysuiinlineview.host;

import android.view.View;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.oplus.sysuiinlineview.host.controller.SysUiInlineHostViewController;
import com.oplus.sysuiinlineview.host.view.SysUiInlineHostView;
import java.util.WeakHashMap;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUiInlineViewHost$buildHostView$1$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ SysUiInlineHostViewController $controller;
    public /* synthetic */ SysUiInlineViewHost this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.this$0.mHostViews.put(view instanceof SysUiInlineHostView ? (SysUiInlineHostView) view : null, this.$controller);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        WeakHashMap weakHashMap = this.this$0.mHostViews;
        if (weakHashMap != null) {
            TypeIntrinsics.asMutableMap(weakHashMap).remove(view);
        } else {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        }
    }
}
