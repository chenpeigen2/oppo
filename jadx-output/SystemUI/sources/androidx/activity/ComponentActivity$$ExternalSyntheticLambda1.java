package androidx.activity;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.navigationevent.DirectNavigationEventInput;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComponentActivity f$0;

    public /* synthetic */ ComponentActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ComponentActivity componentActivity = this.f$0;
        switch (i) {
            case 0:
                return ComponentActivity.$r8$lambda$Xj9c8VIP9DfEvaTmZt0ejAuC4a4(componentActivity);
            case 1:
                componentActivity.reportFullyDrawn();
                return Unit.INSTANCE;
            case 2:
                DirectNavigationEventInput directNavigationEventInput = new DirectNavigationEventInput();
                componentActivity.getNavigationEventDispatcher().addInput(directNavigationEventInput);
                return directNavigationEventInput;
            case 3:
                return new SavedStateViewModelFactory(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
            default:
                ComponentActivity$$ExternalSyntheticLambda0 componentActivity$$ExternalSyntheticLambda0 = new ComponentActivity$$ExternalSyntheticLambda0(1);
                componentActivity$$ExternalSyntheticLambda0.f$0 = componentActivity;
                VarHandle.storeStoreFence();
                OnBackPressedDispatcher onBackPressedDispatcher = new OnBackPressedDispatcher(componentActivity$$ExternalSyntheticLambda0);
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    Lifecycle lifecycle = componentActivity.getLifecycle();
                    ComponentActivity$$ExternalSyntheticLambda12 componentActivity$$ExternalSyntheticLambda12 = new ComponentActivity$$ExternalSyntheticLambda12();
                    componentActivity$$ExternalSyntheticLambda12.f$0 = onBackPressedDispatcher;
                    componentActivity$$ExternalSyntheticLambda12.f$1 = componentActivity;
                    VarHandle.storeStoreFence();
                    lifecycle.addObserver(componentActivity$$ExternalSyntheticLambda12);
                } else {
                    Handler handler = new Handler(Looper.getMainLooper());
                    ComponentActivity$$ExternalSyntheticLambda10 componentActivity$$ExternalSyntheticLambda10 = new ComponentActivity$$ExternalSyntheticLambda10();
                    componentActivity$$ExternalSyntheticLambda10.f$0 = componentActivity;
                    componentActivity$$ExternalSyntheticLambda10.f$1 = onBackPressedDispatcher;
                    VarHandle.storeStoreFence();
                    handler.post(componentActivity$$ExternalSyntheticLambda10);
                }
                return onBackPressedDispatcher;
        }
    }
}
