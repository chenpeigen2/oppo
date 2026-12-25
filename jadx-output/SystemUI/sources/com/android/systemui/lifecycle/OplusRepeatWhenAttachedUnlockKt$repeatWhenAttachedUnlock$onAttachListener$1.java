package com.android.systemui.lifecycle;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.util.Assert;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusRepeatWhenAttachedUnlockKt$repeatWhenAttachedUnlock$onAttachListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ Function3 $block;
    public /* synthetic */ boolean $isInPreviewMode;
    public /* synthetic */ CoroutineContext $lifecycleCoroutineContext;
    public /* synthetic */ Ref$ObjectRef $lifecycleOwner;
    public /* synthetic */ View $view;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, androidx.lifecycle.LifecycleOwner, com.android.systemui.lifecycle.UnlockViewLifecycleOwner] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Assert.isMainThread();
        UnlockViewLifecycleOwner unlockViewLifecycleOwner = (UnlockViewLifecycleOwner) this.$lifecycleOwner.element;
        if (unlockViewLifecycleOwner != null) {
            unlockViewLifecycleOwner.onDestroy();
        }
        Ref$ObjectRef ref$ObjectRef = this.$lifecycleOwner;
        View view2 = this.$view;
        boolean z = this.$isInPreviewMode;
        CoroutineContext coroutineContext = this.$lifecycleCoroutineContext;
        Function3 function3 = this.$block;
        ?? unlockViewLifecycleOwner2 = new UnlockViewLifecycleOwner(view2, z);
        unlockViewLifecycleOwner2.onCreate();
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(unlockViewLifecycleOwner2), coroutineContext, null, new OplusRepeatWhenAttachedUnlockKt$createLifecycleOwnerAndRun$1$1(function3, unlockViewLifecycleOwner2, view2, null), 2);
        ref$ObjectRef.element = unlockViewLifecycleOwner2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        UnlockViewLifecycleOwner unlockViewLifecycleOwner = (UnlockViewLifecycleOwner) this.$lifecycleOwner.element;
        if (unlockViewLifecycleOwner != null) {
            unlockViewLifecycleOwner.onDestroy();
        }
        this.$lifecycleOwner.element = null;
    }
}
