package com.android.wm.shell.hierarchy.modes.handheld;

import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.experimental.AlwaysOnTopMode;
import com.android.wm.shell.hierarchy.experimental.HandheldRootMode;
import com.android.wm.shell.hierarchy.experimental.MultiContainerMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.PipMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode;
import com.android.wm.shell.hierarchy.modes.FormFactorModes;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.sysui.ShellInit;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldModes implements FormFactorModes {
    private final AlwaysOnTopMode alwaysOnTopMode;
    private final ContainerHierarchy hierarchy;
    private final MultiContainerMode multiContainerMode;
    private final PipMode pipMode;
    private final HandheldRootMode rootMode;
    private final SplitMode splitMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.hierarchy.modes.handheld.HandheldModes$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final /* synthetic */ class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HandheldModes.this.onInit();
        }
    }

    public HandheldModes(ContainerHierarchy containerHierarchy, HandheldRootMode handheldRootMode, AlwaysOnTopMode alwaysOnTopMode, MultiContainerMode multiContainerMode, SplitMode splitMode, PipMode pipMode, ShellInit shellInit) {
        this.hierarchy = containerHierarchy;
        this.rootMode = handheldRootMode;
        this.alwaysOnTopMode = alwaysOnTopMode;
        this.multiContainerMode = multiContainerMode;
        this.splitMode = splitMode;
        this.pipMode = pipMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.hierarchy.getRoot().setMode(this.rootMode);
    }

    @Override // com.android.wm.shell.hierarchy.modes.FormFactorModes
    public List<Mode> getAvailableModesForDisplay(int i) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Mode[]{this.rootMode, this.alwaysOnTopMode, this.multiContainerMode, this.splitMode, this.pipMode});
    }
}
