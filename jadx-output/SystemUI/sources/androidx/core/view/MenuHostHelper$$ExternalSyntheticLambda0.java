package androidx.core.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuHostHelper$$ExternalSyntheticLambda0 implements LifecycleEventObserver {
    public /* synthetic */ MenuHostHelper f$0;
    public /* synthetic */ Lifecycle.State f$1;
    public /* synthetic */ MenuProvider f$2;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        MenuHostHelper menuHostHelper = this.f$0;
        Lifecycle.State state = this.f$1;
        MenuProvider menuProvider = this.f$2;
        if (event == Lifecycle.Event.upTo(state)) {
            menuHostHelper.mMenuProviders.add(menuProvider);
            menuHostHelper.mOnInvalidateMenuCallback.run();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            menuHostHelper.removeMenuProvider(menuProvider);
        } else if (event == Lifecycle.Event.downFrom(state)) {
            menuHostHelper.mMenuProviders.remove(menuProvider);
            menuHostHelper.mOnInvalidateMenuCallback.run();
        }
    }
}
