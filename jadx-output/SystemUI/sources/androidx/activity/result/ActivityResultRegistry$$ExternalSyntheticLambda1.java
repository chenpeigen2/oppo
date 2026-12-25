package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ActivityResultRegistry$$ExternalSyntheticLambda1 implements LifecycleEventObserver {
    public /* synthetic */ ActivityResultRegistry f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ ActivityResultCallback f$2;
    public /* synthetic */ ActivityResultContract f$3;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        ActivityResultRegistry.m2$r8$lambda$TWvtyPFkiHdx0RbtWVLevVLT0(this.f$0, this.f$1, this.f$2, this.f$3, event);
    }
}
