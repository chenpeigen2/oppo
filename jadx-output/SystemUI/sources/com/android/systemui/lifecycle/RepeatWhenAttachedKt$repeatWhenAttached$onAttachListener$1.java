package com.android.systemui.lifecycle;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.util.Assert;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ Function3 $block;
    public /* synthetic */ CoroutineContext $lifecycleCoroutineContext;
    public /* synthetic */ Ref$ObjectRef $lifecycleOwner;
    public /* synthetic */ View $view;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, androidx.lifecycle.LifecycleOwner, com.android.systemui.lifecycle.ViewLifecycleOwner] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Assert.isMainThread();
        ViewLifecycleOwner viewLifecycleOwner = (ViewLifecycleOwner) this.$lifecycleOwner.element;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.onDestroy();
        }
        Ref$ObjectRef ref$ObjectRef = this.$lifecycleOwner;
        View view2 = this.$view;
        CoroutineContext coroutineContext = this.$lifecycleCoroutineContext;
        Function3 function3 = this.$block;
        ?? viewLifecycleOwner2 = new ViewLifecycleOwner(view2, false);
        viewLifecycleOwner2.onCreate();
        CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, coroutineContext, null, new RepeatWhenAttachedKt$createLifecycleOwnerAndRun$1$1(function3, viewLifecycleOwner2, view2, null), 5);
        ref$ObjectRef.element = viewLifecycleOwner2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewLifecycleOwner viewLifecycleOwner = (ViewLifecycleOwner) this.$lifecycleOwner.element;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.onDestroy();
        }
        this.$lifecycleOwner.element = null;
    }
}
