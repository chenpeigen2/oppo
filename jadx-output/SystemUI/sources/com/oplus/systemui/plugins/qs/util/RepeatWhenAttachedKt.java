package com.oplus.systemui.plugins.qs.util;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class RepeatWhenAttachedKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.util.RepeatWhenAttachedKt$repeatWhenAttached$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ Ref$ObjectRef $lifecycleOwner;
        public /* synthetic */ RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 $onAttachListener;
        public /* synthetic */ View $view;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            Assert.isMainThread();
            Ref$ObjectRef ref$ObjectRef = this.$lifecycleOwner;
            ViewLifecycleOwner viewLifecycleOwner = (ViewLifecycleOwner) ref$ObjectRef.element;
            if (viewLifecycleOwner != null) {
                viewLifecycleOwner.onDestroy();
            }
            ref$ObjectRef.element = null;
            this.$view.removeOnAttachStateChangeListener(this.$onAttachListener);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.lifecycle.LifecycleOwner, com.oplus.systemui.plugins.qs.util.ViewLifecycleOwner] */
    public static final DisposableHandle repeatWhenAttached(View view, CoroutineContext coroutineContext, Function3 function3) {
        Assert.isMainThread();
        CoroutineContext coroutineContextPlus = Dispatchers.getMain().plus(coroutineContext);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 = new RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1();
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$lifecycleOwner = ref$ObjectRef;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$view = view;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$lifecycleCoroutineContext = coroutineContextPlus;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$block = function3;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1);
        if (view.isAttachedToWindow()) {
            ?? viewLifecycleOwner = new ViewLifecycleOwner(view);
            viewLifecycleOwner.onCreate();
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), coroutineContextPlus, null, new RepeatWhenAttachedKt$createLifecycleOwnerAndRun$1$1(function3, viewLifecycleOwner, view, null), 2);
            ref$ObjectRef.element = viewLifecycleOwner;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$lifecycleOwner = ref$ObjectRef;
        anonymousClass1.$view = view;
        anonymousClass1.$onAttachListener = repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
