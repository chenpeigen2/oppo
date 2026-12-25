package com.android.wm.shell.displayareahelper;

import android.view.SurfaceControl;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DisplayAreaHelperController implements DisplayAreaHelper {
    private final Executor mExecutor;
    private final RootDisplayAreaOrganizer mRootDisplayAreaOrganizer;

    public DisplayAreaHelperController(Executor executor, RootDisplayAreaOrganizer rootDisplayAreaOrganizer) {
        this.mExecutor = executor;
        this.mRootDisplayAreaOrganizer = rootDisplayAreaOrganizer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$attachToRootDisplayArea$0(int i, SurfaceControl.Builder builder, Consumer consumer) {
        this.mRootDisplayAreaOrganizer.attachToDisplayArea(i, builder);
        consumer.accept(builder);
    }

    @Override // com.android.wm.shell.displayareahelper.DisplayAreaHelper
    public void attachToRootDisplayArea(int i, SurfaceControl.Builder builder, Consumer<SurfaceControl.Builder> consumer) {
        Executor executor = this.mExecutor;
        DisplayAreaHelperController$$ExternalSyntheticLambda0 displayAreaHelperController$$ExternalSyntheticLambda0 = new DisplayAreaHelperController$$ExternalSyntheticLambda0();
        displayAreaHelperController$$ExternalSyntheticLambda0.f$0 = this;
        displayAreaHelperController$$ExternalSyntheticLambda0.f$1 = i;
        displayAreaHelperController$$ExternalSyntheticLambda0.f$2 = builder;
        displayAreaHelperController$$ExternalSyntheticLambda0.f$3 = consumer;
        VarHandle.storeStoreFence();
        executor.execute(displayAreaHelperController$$ExternalSyntheticLambda0);
    }
}
