package com.android.systemui.statusbar;

import android.content.Context;
import android.content.res.Configuration;
import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AbstractLockscreenShadeTransitionController implements Dumpable {
    private final CoroutineScope backgroundScope;
    private final Context context;
    public float dragDownAmount;
    private final ShadeModeInteractor shadeModeInteractor;
    private final SplitShadeStateController splitShadeStateController;
    public boolean useSplitShade;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ AbstractLockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.updateResourcesInternal();
        }
    }

    public AbstractLockscreenShadeTransitionController(Context context, ConfigurationController configurationController, DumpManager dumpManager, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, CoroutineScope coroutineScope) {
        this.context = context;
        this.splitShadeStateController = splitShadeStateController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.backgroundScope = coroutineScope;
        updateResourcesInternal();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        dumpManager.registerDumpable(this);
    }

    public abstract void dump(IndentingPrintWriter indentingPrintWriter);

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        dump(new IndentingPrintWriter(printWriter, "  "));
    }

    public final Context getContext() {
        return this.context;
    }

    public final float getDragDownAmount() {
        return this.dragDownAmount;
    }

    public final boolean getUseSplitShade() {
        return this.useSplitShade;
    }

    public abstract void onDragDownAmountChanged(float f);

    public final void setDragDownAmount(float f) {
        if (f == this.dragDownAmount) {
            return;
        }
        this.dragDownAmount = f;
        onDragDownAmountChanged(f);
    }

    public final void setUseSplitShade(boolean z) {
        this.useSplitShade = z;
    }

    public abstract void updateResources();

    public final void updateResourcesInternal() {
        this.useSplitShade = this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources());
        updateResources();
    }
}
