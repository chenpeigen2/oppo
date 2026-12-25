package com.android.systemui.lifecycle;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusRepeatWhenAttachedUnlockKt {
    private static final String TAG = "OplusRepeatWhenAttachedUnlock";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.OplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$1, reason: invalid class name */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ Ref$ObjectRef $lifecycleOwner;
        public /* synthetic */ OplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1 $onAttachListener;
        public /* synthetic */ View $view;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            Assert.isMainThread();
            Ref$ObjectRef ref$ObjectRef = this.$lifecycleOwner;
            UnlockViewLifecycleOwner unlockViewLifecycleOwner = (UnlockViewLifecycleOwner) ref$ObjectRef.element;
            if (unlockViewLifecycleOwner != null) {
                unlockViewLifecycleOwner.onDestroy();
            }
            ref$ObjectRef.element = null;
            this.$view.removeOnAttachStateChangeListener(this.$onAttachListener);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, androidx.lifecycle.LifecycleOwner, com.android.systemui.lifecycle.UnlockViewLifecycleOwner] */
    public static final DisposableHandle repeatWhenAttachedUnlock(View view, boolean z, CoroutineContext coroutineContext, Function3 function3) {
        CoroutineContext coroutineContextPlus = Dispatchers.getMain().plus(coroutineContext);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        OplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1 oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1 = new OplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1();
        oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1.$lifecycleOwner = ref$ObjectRef;
        oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1.$view = view;
        oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1.$isInPreviewMode = z;
        oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1.$lifecycleCoroutineContext = coroutineContextPlus;
        oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1.$block = function3;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1);
        if (view.isAttachedToWindow()) {
            ?? unlockViewLifecycleOwner = new UnlockViewLifecycleOwner(view, z);
            unlockViewLifecycleOwner.onCreate();
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(unlockViewLifecycleOwner), coroutineContextPlus, null, new OplusRepeatWhenAttachedUnlockKt$createLifecycleOwnerAndRun$1$1(function3, unlockViewLifecycleOwner, view, null), 2);
            ref$ObjectRef.element = unlockViewLifecycleOwner;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$lifecycleOwner = ref$ObjectRef;
        anonymousClass1.$view = view;
        anonymousClass1.$onAttachListener = oplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
