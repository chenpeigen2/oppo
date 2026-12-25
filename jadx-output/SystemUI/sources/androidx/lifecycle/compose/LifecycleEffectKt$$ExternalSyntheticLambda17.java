package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LifecycleEffectKt$$ExternalSyntheticLambda17 implements LifecycleEventObserver {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LifecycleOwner f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Function1 f$2;

    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, java.lang.Object] */
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.$r8$classId) {
            case 0:
                LifecycleStartStopEffectScope lifecycleStartStopEffectScope = (LifecycleStartStopEffectScope) this.f$0;
                Ref$ObjectRef ref$ObjectRef = this.f$1;
                Function1 function1 = this.f$2;
                int i = LifecycleEffectKt.WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                if (i == 1) {
                    ref$ObjectRef.element = function1.invoke(lifecycleStartStopEffectScope);
                    break;
                } else if (i == 2) {
                    LifecycleStopOrDisposeEffectResult lifecycleStopOrDisposeEffectResult = (LifecycleStopOrDisposeEffectResult) ref$ObjectRef.element;
                    if (lifecycleStopOrDisposeEffectResult != null) {
                        lifecycleStopOrDisposeEffectResult.runStopOrDisposeEffect();
                    }
                    ref$ObjectRef.element = null;
                    break;
                }
                break;
            default:
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = (LifecycleResumePauseEffectScope) this.f$0;
                Ref$ObjectRef ref$ObjectRef2 = this.f$1;
                Function1 function12 = this.f$2;
                int i2 = LifecycleEffectKt.WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                if (i2 == 3) {
                    ref$ObjectRef2.element = function12.invoke(lifecycleResumePauseEffectScope);
                    break;
                } else if (i2 == 4) {
                    LifecyclePauseOrDisposeEffectResult lifecyclePauseOrDisposeEffectResult = (LifecyclePauseOrDisposeEffectResult) ref$ObjectRef2.element;
                    if (lifecyclePauseOrDisposeEffectResult != null) {
                        LifecycleResumePauseEffectScope.AnonymousClass1 anonymousClass1 = (LifecycleResumePauseEffectScope.AnonymousClass1) lifecyclePauseOrDisposeEffectResult;
                        anonymousClass1.$onPauseOrDisposeEffect.invoke(anonymousClass1.this$0);
                    }
                    ref$ObjectRef2.element = null;
                    break;
                }
                break;
        }
    }
}
