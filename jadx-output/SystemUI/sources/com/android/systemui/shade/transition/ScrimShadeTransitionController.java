package com.android.systemui.shade.transition;

import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.ShadeStateListener;
import com.android.systemui.statusbar.phone.ScrimController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScrimShadeTransitionController {
    private Integer currentPanelState;
    private final DumpManager dumpManager;
    private ShadeExpansionChangeEvent lastExpansionEvent;
    private Float lastExpansionFraction;
    private final Lazy scrimController;
    private final ShadeExpansionStateManager shadeExpansionStateManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.transition.ScrimShadeTransitionController$init$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 implements ShadeStateListener, FunctionAdapter {
        public /* synthetic */ ScrimShadeTransitionController $tmp0;

        public final boolean equals(Object obj) {
            if ((obj instanceof ShadeStateListener) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.$tmp0, ScrimShadeTransitionController.class, "onPanelStateChanged", "onPanelStateChanged(I)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // com.android.systemui.shade.ShadeStateListener
        public final void onPanelStateChanged(int i) {
            ScrimShadeTransitionController.access$onPanelStateChanged(this.$tmp0, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.transition.ScrimShadeTransitionController$init$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class AnonymousClass2 implements Dumpable {
        public /* synthetic */ ScrimShadeTransitionController $tmp0;

        @Override // com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            ScrimShadeTransitionController.access$dump(this.$tmp0, printWriter);
        }
    }

    public ScrimShadeTransitionController(ShadeExpansionStateManager shadeExpansionStateManager, DumpManager dumpManager, Lazy lazy) {
        this.shadeExpansionStateManager = shadeExpansionStateManager;
        this.dumpManager = dumpManager;
        this.scrimController = lazy;
    }

    public static final void access$dump(ScrimShadeTransitionController scrimShadeTransitionController, PrintWriter printWriter) {
        printWriter.println(StringsKt__IndentKt.trimIndent("\n                ScrimShadeTransitionController:\n                  State:\n                    currentPanelState: " + scrimShadeTransitionController.currentPanelState + "\n                    lastExpansionFraction: " + scrimShadeTransitionController.lastExpansionFraction + "\n                    lastExpansionEvent: " + scrimShadeTransitionController.lastExpansionEvent + "\n            "));
    }

    public static final void access$onPanelStateChanged(ScrimShadeTransitionController scrimShadeTransitionController, int i) {
        scrimShadeTransitionController.currentPanelState = Integer.valueOf(i);
        ShadeExpansionChangeEvent shadeExpansionChangeEvent = scrimShadeTransitionController.lastExpansionEvent;
        if (shadeExpansionChangeEvent == null) {
            return;
        }
        float fraction = shadeExpansionChangeEvent.getFraction();
        ((ScrimController) scrimShadeTransitionController.scrimController.get()).setRawPanelExpansionFraction(fraction);
        scrimShadeTransitionController.lastExpansionFraction = Float.valueOf(fraction);
    }

    public final void init() {
        ShadeExpansionStateManager shadeExpansionStateManager = this.shadeExpansionStateManager;
        ScrimShadeTransitionController$init$currentState$1 scrimShadeTransitionController$init$currentState$1 = new ScrimShadeTransitionController$init$currentState$1();
        scrimShadeTransitionController$init$currentState$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        onPanelExpansionChanged(shadeExpansionStateManager.addExpansionListener(scrimShadeTransitionController$init$currentState$1));
        ShadeExpansionStateManager shadeExpansionStateManager2 = this.shadeExpansionStateManager;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        shadeExpansionStateManager2.addStateListener(anonymousClass1);
        DumpManager dumpManager = this.dumpManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerNormalDumpable("ScrimShadeTransitionController", anonymousClass2);
    }

    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        this.lastExpansionEvent = shadeExpansionChangeEvent;
        if (shadeExpansionChangeEvent == null) {
            return;
        }
        float fraction = shadeExpansionChangeEvent.getFraction();
        ((ScrimController) this.scrimController.get()).setRawPanelExpansionFraction(fraction);
        this.lastExpansionFraction = Float.valueOf(fraction);
    }
}
