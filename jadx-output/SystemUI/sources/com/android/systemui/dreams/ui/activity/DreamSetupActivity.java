package com.android.systemui.dreams.ui.activity;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.ViewModelLazy;
import com.android.systemui.dreams.ui.viewmodel.DreamSetupEvent;
import com.android.systemui.dreams.ui.viewmodel.DreamSetupViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamSetupActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy viewModel$delegate;
    private final DreamSetupViewModel.Factory viewModelFactory;

    public static Unit $r8$lambda$BL76DvAUi55ip_K2H9zRjL8YeBs(DreamSetupActivity dreamSetupActivity, DreamSetupEvent dreamSetupEvent) {
        dreamSetupActivity.getViewModel().onEvent(dreamSetupEvent);
        dreamSetupActivity.finish();
        return Unit.INSTANCE;
    }

    public DreamSetupActivity(DreamSetupViewModel.Factory factory) {
        this.viewModelFactory = factory;
        DreamSetupActivity$$ExternalSyntheticLambda0 dreamSetupActivity$$ExternalSyntheticLambda0 = new DreamSetupActivity$$ExternalSyntheticLambda0();
        dreamSetupActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DreamSetupViewModel.class);
        DreamSetupActivity$special$$inlined$viewModels$default$2 dreamSetupActivity$special$$inlined$viewModels$default$2 = new DreamSetupActivity$special$$inlined$viewModels$default$2(0);
        dreamSetupActivity$special$$inlined$viewModels$default$2.$this_viewModels = this;
        VarHandle.storeStoreFence();
        DreamSetupActivity$special$$inlined$viewModels$default$2 dreamSetupActivity$special$$inlined$viewModels$default$22 = new DreamSetupActivity$special$$inlined$viewModels$default$2(1);
        dreamSetupActivity$special$$inlined$viewModels$default$22.$this_viewModels = this;
        VarHandle.storeStoreFence();
        this.viewModel$delegate = new ViewModelLazy(orCreateKotlinClass, dreamSetupActivity$special$$inlined$viewModels$default$2, dreamSetupActivity$$ExternalSyntheticLambda0, dreamSetupActivity$special$$inlined$viewModels$default$22);
    }

    private final DreamSetupViewModel getViewModel() {
        return (DreamSetupViewModel) this.viewModel$delegate.getValue();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable$default(this, null, 3);
        DreamSetupActivity$$ExternalSyntheticLambda1 dreamSetupActivity$$ExternalSyntheticLambda1 = new DreamSetupActivity$$ExternalSyntheticLambda1(0);
        dreamSetupActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent(this, null, ComposableLambdaKt.composableLambdaInstance(-632485780, true, dreamSetupActivity$$ExternalSyntheticLambda1));
    }
}
